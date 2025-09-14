# Script to generate Email after execution via Bamboo
import os
import sys
import datetime
import time
import smtplib
import requests
import json
import re
from os.path import basename
from datetime import datetime, timedelta
from email.mime.application import MIMEApplication
from email.mime.multipart import MIMEMultipart
from email.mime.text import MIMEText
from email.utils import COMMASPACE, formatdate

from pypac import PACSession, get_pac
from bs4 import BeautifulSoup
from requests.packages.urllib3.exceptions import InsecureRequestWarning

#Use this to suppress https warning.
requests.packages.urllib3.disable_warnings(InsecureRequestWarning)

# Feature tags that should follow strict naming conventions. Only these keywords to be considered (or ignored) for test execution tags. (NOTE: Update this list in future if required)
tags_keyword = ['Sanity-', 'Regression-', 'Prod-', 'BOS-', 'CHS-', "HealthCheck-","Web-","Mobile-", "DataClean-"]
ignore_tags_keyword = ['BDBN']

#***************************************************************************************
# function to set the PAC file path for proxy settings
#***************************************************************************************
def get_pac_request():
    pac = get_pac(url='http://entswg.bmogc.net/pac/accelerated_pac_base.pac')
    pac_requests = PACSession(pac)
    return pac_requests


#***************************************************************************************
# function to send email with execution results and attachments
#***************************************************************************************
def send_email_results(send_from, send_to, subject, mail_body, files=[], server="172.21.160.23"):
   # assert isinstance(send_to, list)

    msg = MIMEMultipart()
    msg['From'] = send_from
    msg['To'] = COMMASPACE.join(send_to)
    msg['Date'] = formatdate(localtime=True)
    msg['Subject'] = subject

    msg.attach(MIMEText(mail_body, "html"))
    print "Mail Body HTML attached"

#     for f in files or []:
#         with open(f, "rb") as fil:
#             part = MIMEApplication(
#                 fil.read(),
#                 Name=basename(f)
#             )
#         # After the file is closed
#         part['Content-Disposition'] = 'attachment; filename="%s"' % basename(f)
#         msg.attach(part)

    print "Email attachments complete"
    smtp = smtplib.SMTP(server)
    smtp.sendmail(send_from, send_to, msg.as_string())
    smtp.close()
    print "Email Notification Sent to: " + str(send_to)

#***************************************************************************************
# function to get execution results from Perfecto and sort them based on features / tags
#***************************************************************************************
def get_results_json(job_name, job_number, token):
    page = 1
    test_cases = []
    start_execution_time = get_desired_start_time()

    # Loop through to check pagination of results. Default page = 1. But if more than 500 results, then page = 2 .. and so on. metadata['truncated'] = True if pagination , else False
    while True:
        resultsURL = "https://bmo-qaed.app.perfectomobile.com/export/api/v1/test-executions?jobName[0]={}&jobNumber[0]={}&_page={}&startExecutionTime[0]={}".format(job_name, job_number, page, start_execution_time)
        print "Page {} Results (GET) via perfecto REST API url: {}".format(page, resultsURL)

        # Use 'requests and pypac' library to connect to Perfecto Reporting REST API
        # Set PAC file to configure proxy setting.
        pac_requests = get_pac_request()
        headers = {'PERFECTO_AUTHORIZATION':token}
        response = pac_requests.get(resultsURL, headers=headers, verify=False)
#         print response.json()

        if response.ok:
            print "Connection Established to reports REST API for page '{}'".format(page)
        else:
            print "##### FAILURE - Unable to connect to Get Results of Execution from Perfecto"
            raise ValueError("##### FAILURE - Unable to connect to Get Results of Execution from Perfecto")

        executionResults = response.json()
#         return executionResults['resources']

        test_cases = test_cases + executionResults['resources']
#         print test_cases

        #Sort Test Cases based on Time Stamp and Feature.
        test_cases.sort(key=lambda s: (s['platforms'][0], s['startTime']))

        # Check metadata['truncated'] if True = get to next page, or if False then break loop.
        page += 1
        metadata = executionResults['metadata']
        if not metadata['truncated']:
            break

    return test_cases

#***************************************************************************************
# function to get total execution time
#***************************************************************************************
def get_execution_time_format(start_time, end_time):
    start = datetime.fromtimestamp(start_time/1000.0)
    end = datetime.fromtimestamp(end_time/1000.0)

    start = datetime.strptime(start.strftime('%Y-%m-%d %H:%M:%S'), "%Y-%m-%d %H:%M:%S")
    end = datetime.strptime(end.strftime('%Y-%m-%d %H:%M:%S'), "%Y-%m-%d %H:%M:%S")

    #  timedelta, datetime object. Will need to convert for formatting.
    duration = end - start
    duration = str(duration)
    duration = duration.split(":")

    # formatting for hh:mm:sec styling
    if duration[0] is "0":
        format = "%sm : %ss" % (duration[1], duration[2])
    else:
        format = "%sh : %sm : %ss" % (duration[0], duration[1], duration[2])

    return format

#***************************************************************************************
# function to get desired start time - to be used for property 'startExecutionTime[0]'
# We would get start time of 1 day prior from current datetime
#***************************************************************************************
def get_desired_start_time():
    start_time = datetime.now() - timedelta(days = 3)
    return int(start_time.strftime("%s")) * 1000

#***************************************************************************************
# function to get the tag to re-run from all the test tags that are associated with the test scenario
# We match with the tags keyword. (NOTE - update this keyword list in future if needed. )
# All tags for scenarios to follow strict naming convention
#***************************************************************************************
def get_re_run_test_tag(all_test_tags):
    test_tags = all_test_tags.split(" ")
    for tag in test_tags:
        if any(keyword in tag for keyword in tags_keyword):
            return tag.replace("@", "")

#***************************************************************************************
# function to get the test execution tag from all tags that are associated with the test scenario
# We match with the tags keyword. All tags for scenarios to follow strict naming convention
#***************************************************************************************
def get_test_tag(all_test_tags):
    for tag in all_test_tags:
        if any(keyword in tag for keyword in tags_keyword) and '@' in tag:
            return tag

#***************************************************************************************
# function to get the non test execution tags (ALM ID's) from all the tags that are associated with the test scenario. Will ignore strings in ignore_tags_keyword
# We match with the tags keyword. All tags for scenarios to follow strict naming convention
#***************************************************************************************
def get_automation_id_tags(all_test_tags):
    other_tags = ""
    for tag in all_test_tags:
        if (not any(keyword in tag for keyword in tags_keyword) and '@' in tag) and (not any(keyword in tag for keyword in ignore_tags_keyword)):
            other_tags =  other_tags + " " + tag
    return other_tags

#***************************************************************************************
# function to build the html results table
#***************************************************************************************
def build_html_results_table(execution_tag, job_name, job_number, token, extra_info):

    test_cases = get_results_json(job_name, job_number, token)

    ignore_strings = ["<", "This could have happened for a number of reasons. Usually, an error or pop-up blocked the access to the screen. It's also possible the environment is down / encountering outages", "Stack Trace: com.qmetry.qaf.automation.step.StepInvocationException:"]
    disclaimer_message = "Note - Only Perfecto users have access to links. These Reports powered by <strong>Drogon - BMO's Test Automation</strong>. If you do not wish to get them, reply with subject 'unsubscribe'"

    # convert the comments into separate lines for report
    comments = ""
    if extra_info:
        extra_lines = extra_info.split(",")
        # Added logic to check for OLB and BOS build versions
        for line in extra_lines:
            # check UI build
            print "Extra line: " + line
            if "olb-ui" in line:
                comments += "UI build --> " + line + "<br>"
                continue

            # check BOS build
            if bool(re.match(r'[0-9]+\.[0-9]+\.[0-9]*', line)):
                comments += "BOS build --> " + line + "<br>"
                continue

            if len(line) < 9:
                comments += "Test Execution Triggered by user --> " + line + "<br>"

    # Begin building html results table
    table = ""
    pass_count = 0
    fail_count = 0
    unknown_count = 0
    test_count = 0
    test_tag = ""
    test_count_in_tag = 0
    startTimes = []
    endTimes = []
    customField = ""
    re_run_tags = []

    # Loop to go through details of each test case
    for test_case in test_cases:
        # We skip the iteration if we encounter any test case with name 'RemoteWebDriver' since this is a BLOCKED or UNKNOWN test
        if test_case['name'] == "RemoteWebDriver":
            continue

        # We get the custom field value to be used in the report url later so we get only the current execution runs.
        if customField is "":
            customField = test_case['customFields'][0]['value']

        startTimes.append(test_case['startTime'])
        endTimes.append(test_case['endTime'])

        test_count += 1
        automation_ids = get_automation_id_tags(test_case['tags'])
        if automation_ids is not "":
            automation_ids = "ALM ID: " + automation_ids + "<br>"

        # Get Test Tags
        if test_tag != get_test_tag(test_case['tags']):
            test_count_in_tag = 0
            test_tag = get_test_tag(test_case['tags'])
            table = table + "<tr><td bgcolor='#FCF3CF' colspan = '3'><em>" + test_tag + "</em></td></tr>"

        test_count_in_tag += 1
        if test_case['status'] == "PASSED":
            # build the pass test row
            table = table + "<tr><td style='text-align: center;' bgcolor='#ABEBC6'>" + str(test_count_in_tag) + "</td><td bgcolor='#ABEBC6'>"
            table = table + test_case['name'] + "</td><td bgcolor='#ABEBC6'>"
            table = table + automation_ids + test_case['status'] + "</td></tr>"
            pass_count += 1

        elif test_case['status'] == "FAILED":
            # Get only relevant information from failure stack trace message
            message_line2 = test_case['message'].splitlines()[1]
            for words in ignore_strings:
                message_line2 = message_line2.replace(words, "")
            additional_info = test_case['message'].splitlines()[0] + "<br>" + message_line2

            # build the fail test row
            table = table + "<tr><td style='text-align: center;' bgcolor='#EC7063'>" + str(test_count_in_tag) + "</td><td bgcolor='#EC7063'>"
            table = table + test_case['name'] + "</td><td bgcolor='#EC7063'>"
            table = table + automation_ids + additional_info + "<a href=" + test_case['reportURL'] + "> click for logs </a>" +  "</td></tr>"
            fail_count += 1
            re_run_tags.append(get_re_run_test_tag(test_tag))

        else:
            # build the unknown test row (Skipped or Blocked tests are counted as Unknown)
            table = table + "<tr><td style='text-align: center;' bgcolor='#d3d3d3'>" + str(test_count_in_tag) + "</td><td bgcolor='#d3d3d3'>"
            table = table + "UNKNOWN: " + test_case['name'] + "</td><td bgcolor='#d3d3d3'>"
            table = table + automation_ids
            unknown_count += 1
            re_run_tags.append(get_re_run_test_tag(test_tag))

    # If this statement is encountered, means none of the tests executed, we return with an error message.
    if test_count == 0:
        abort_message = "HOUSTON WE HAVE A PROBLEM !!! Your Execution '{}' had major issues, none of the tests executed properly on Perfecto. Check your Test Execution configuration".format(execution_tag)
        print abort_message
        return abort_message

    # This section is to get comma separated tags to re-run and build the message to print those tags in email
    re_run_tags = sorted(set(re_run_tags))
    re_run_message = ""

    # Handle the exception when feature tags do NOT follow naming convention
    try:
        if re_run_tags:
            re_run_tags = ",".join(re_run_tags)
            re_run_message = "<u><br><br>Tags to re-run (only for failed tests):</u><br>" + re_run_tags
    except TypeError:
        re_run_message = "<u><br><br>Tags to re-run (only for failed tests):</u><br>" + "(WARNING: Could not get failure tags since they did not follow naming convention)"

    # Get the formatted duration string for total execution duration
    formatted_duration = get_execution_time_format(min(startTimes), max(endTimes))

    # Get test counts and percentages to populate result summary table
    fail_str = "<td style=\"text-align:center\">{} <td style=\"text-align:center\"><b> {}% </b></td> ".format(str(fail_count), round(((fail_count * 100.00) / test_count), 2))
    pass_str = "<td style=\"text-align:center\">{} <td style=\"text-align:center\"><b> {}% </b></td> ".format(str(pass_count), round(((pass_count * 100.00) / test_count), 2))
    unknown_str = "<td style=\"text-align:center\">{} <td style=\"text-align:center\"><b> {}% </b></td> ".format(str(unknown_count), round(((unknown_count * 100.00) / test_count), 2))
    total_str = "<td style=\"text-align:center\">{} <td style=\"text-align:center\"><b> 100.0% </b></td> ".format(str(test_count))

    # perfecto dashboard UI for more detailed execution results
    dashboardURL = "https://bmo-qaed.app.perfectomobile.com/reporting/library?jobName[0]={}&jobNumber[0]={}&customField.reference[0]={}&startExecutionTime[0]={}".format(job_name, job_number, customField, get_desired_start_time())

    # To handle unknown test counts
    if unknown_count > 0:
        table_summary = "<p><b>Summary:</b></p><table border='1' color='#00F;'><tr><td ><b>Test Status </b></td><td ><b># of Tests</b></td><td ><b> % of Tests </b></td></tr><tr><td bgcolor='#EC7063'>Failed: </td>" + fail_str + "</td></tr><tr><td bgcolor='#ABEBC6'>Passed: </td>" + pass_str + "</td></tr><tr><td bgcolor='#d3d3d3'>Unknown: </td>" + unknown_str + "</td></tr><tr><td>Total: </td>" + total_str + "</td></tr></table>"
    else:
        table_summary = "<p><b>Summary:</b></p><table border='1' color='#00F;'><tr><td ><b>Test Status </b></td><td ><b># of Tests</b></td><td ><b> % of Tests </b></td></tr><tr><td bgcolor='#EC7063'>Failed: </td>" + fail_str + "</td></tr><tr><td bgcolor='#ABEBC6'>Passed: </td>" + pass_str + "</td></tr><tr><td>Total: </td>" + total_str + "</td></tr></table>"

    table_final = "<html><body><table border='3'><tr><td><span style='background-color: #000000; color: #ffffff;'><b>&nbsp;Execution of ==> " + execution_tag + " - complete in - " + formatted_duration + "&nbsp;</b></span></td></tr></table>" + comments + table_summary + "<br><a href=" + dashboardURL + ">Perfecto Results Dashboard</a><br><em><sub>" + disclaimer_message + re_run_message + "</sub></em>" +"<p><b>Detailed Results:</b></p><table border='1'><tr><th>Sr. No.</th><th>Test Scenarios</th><th>Additional Information</th></tr>" + table + "</body></html>"
    table_final = table_final.encode('utf-8').strip()
#     print table_final
    return table_final

#***************************************************************************************
# main function that gets arguments and triggers results email
#***************************************************************************************
if __name__== "__main__":
    print "Number of Arguments available: " + str(len(sys.argv))
    print "Arguments: " + str(sys.argv[1:])
    if(len(sys.argv) < 7):
		print "##### Failure ==> Usage: Email_Reports.py [ExecutionTag] [Job Name] [Job Number] [PerfectoToken] [List of Receiver Emails sep by comma] [List of attachments sep by comma]"
		exit()

    execution_tag = sys.argv[1]
    job_name = sys.argv[2]
    job_number = sys.argv[3]
    perfecto_token = sys.argv[4]
    emails = sys.argv[5]
    attachment_files = sys.argv[6]

    # Use the extra_info argument to pass any additional information and commentary as comma separated
    if(len(sys.argv) is 8):
        extra_info = sys.argv[7]
    else:
        extra_info = ""

    subject = "[Automation] Execution: " + execution_tag + " : is complete"
    mail_body = build_html_results_table(execution_tag, job_name, job_number, perfecto_token, extra_info)
    send_email_results('test.automation@bmo.com', emails.split(","), subject, mail_body, attachment_files.split(","))