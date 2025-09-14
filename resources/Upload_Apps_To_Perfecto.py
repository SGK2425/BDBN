# Created by - Roland Castelino - 10/09/2019
# Script to download and upload the .apk and .ipa files to perfecto repository
# We use the 'requests' and 'pypac' libraries to download and upload files via proxy PAC file.pac_requests
# We use the 'BeautifulSoup4' library to get links from EDB server
#***************************************************************************************
# MUST HAVE - Pre-requisites: Please install these libraries
# easy_install pip
# pip install requests
# pip install BeautifulSoup4
# pip install pypac --ignore-installed six
#***************************************************************************************

import os
import sys
import requests
import shutil
import fnmatch

from pypac import PACSession, get_pac
from bs4 import BeautifulSoup
from requests.packages.urllib3.exceptions import InsecureRequestWarning

#Use this to suppress https warning.
requests.packages.urllib3.disable_warnings(InsecureRequestWarning)

#***************************************************************************************
# function to download the .apk or .ipa file from EDB server
#***************************************************************************************
def download_mobile_app_build_from_EDB(platform, environment, app_build_path, file_name):
    print "Getting app for platform: " + platform

    # EDB url that points to build files : https://mob1.dev.bmo.com/apps/EDB/
    build_EDB_URL = app_build_path
    print "Builds to be found on EDB Url: " + build_EDB_URL

    # To store Android OR iOS links that can download the installable files
    app_download_link = ""

    # Set PAC file to configure proxy setting.
    pac_requests = get_pac_request()

    # Connect to EDB server
    response = pac_requests.get(build_EDB_URL, auth=('mobapp', 'BMOAPPSTORE'), verify=False,stream=True)
    response.raw.decode_content = True

    # Check if connection established.
    if response.ok:
        print "Connection established to: " + build_EDB_URL
    else:
        print "############# FAILURE --> PLEASE CHECK PARAMETERS PASSED IN SCRIPT ARGUMENTS - OR - CHECK MANUALLY IF LINK IS ACTIVE: " + build_EDB_URL
        print "############# Response: " + str(response)
        raise ValueError("PLEASE CHECK PARAMETERS PASSED IN SCRIPT ARGUMENTS - OR - CHECK MANUALLY IF LINK IS ACTIVE: " + build_EDB_URL)

    # Get list of all links
    soup = BeautifulSoup(response.text, 'html.parser')
    links = soup.find_all('a')

    # Loop to get .apk and .ipa file links from the EDB build links based on platform
    for link in links:
        if platform == "android":
            # Get Android app link
            if ".apk" in link.get('href'):
                print "Android .apk file name: " + link.get('href')
                app_download_link = build_EDB_URL + link.get('href')
                print "Android .apk download url link: " + app_download_link
        elif platform == "ios":
            # Get iOS app link
            if ".ipa" in link.get('href'):
                print "iOS .ipa file name: " + link.get('href')
                app_download_link = build_EDB_URL + link.get('href')
                print "iOS .ipa download url link: " + app_download_link

    # Download build based on platform.
    print "Downloading " + platform +  " build --> " + file_name
    download_path = os.path.dirname(os.path.realpath(sys.argv[0])) + "/"
    print "Download path " + download_path

    with open(download_path + file_name, 'wb') as file:
        response = pac_requests.get(app_download_link, auth=('mobapp', 'BMOAPPSTORE'), verify=False,stream=True)
        response.raw.decode_content = True

        # Logic to show Download progress bar on local execution and NOT on CI. (We do not show this on CI since currently on OpenShift the download progress animation gets messed up)
        # Checking if execution on CI or local
        if 'job_name' in str(os.environ):
            print "=============================================="
            print "Downloading via CI - Download in Progress"
            print "=============================================="
        else:
            total_length = response.headers.get('content-length')
            # no content length header
            if total_length is None:
                file.write(response.content)
            else:
                dl = 0
                total_length = int(total_length)
                for data in response.iter_content(chunk_size=4096):
                    dl += len(data)
                    file.write(data)
                    done = int(50 * dl / total_length)
                    sys.stdout.write("\r[%s%s]" % ('=' * done, ' ' * (50-done)) )
                    sys.stdout.flush()
        shutil.copyfileobj(response.raw, file)
        print "\nFile Size is: " + file_name + " : " + str(os.path.getsize(download_path + file_name))
        print "Download complete: " + app_download_link


#***************************************************************************************
# function to upload the .apk or .ipa file to Perfecto Repository
#***************************************************************************************
def upload_mobile_app_to_perfecto_repository(perfecto_build_path, file_name, perfecto_token):
    upload_file_path = perfecto_build_path + "/" + file_name
    token = perfecto_token
    uploadURL = "https://bmo-qaed.perfectomobile.com/services/repositories/media/" + upload_file_path + "?operation=upload&securityToken=" + token + "&overwrite=true"
    print "Uploading (POST) via perfecto REST API url: " + uploadURL

    # Build app file path that has .apk or .ipa file
    app_file_path = os.path.dirname(os.path.realpath(sys.argv[0])) + "/" + file_name

    # Check if file to upload is available at location.
    if os.path.exists(app_file_path):
        print "App installable file path: " + app_file_path
    else:
        print "App installable file path NOT available !!!: " + app_file_path
        raise ValueError("App installable file path NOT available !!!: " + app_file_path)

    # Use 'requests and pypac' library to upload and POST .apk or .ipa file using Perfecto REST API url
    # Set PAC file to configure proxy setting.
    pac_requests = get_pac_request()

    # Set file and headers to upload
    files = open(app_file_path, 'rb').read()
    headers = {'Content-Type':'application/octet-stream'}
    response = pac_requests.post(uploadURL, data = files, headers = headers)
    print "Upload response: " + response.content

    # Check if upload was success
    if "Success" in response.content:
        print "Upload Success"
    else:
        print "Upload FAILURE !!!"
        raise ValueError("Unable to upload file: " + app_file_path)

#***************************************************************************************
# function to set the PAC file path for proxy settings
#***************************************************************************************
def get_pac_request():
    pac = get_pac(url='http://entswg.bmogc.net/pac/accelerated_pac_base.pac')
    pac_requests = PACSession(pac)
    return pac_requests


#***************************************************************************************
# Main function that calls the build download function based on platform.
#Throws exception if other than Android or iOS
#***************************************************************************************
if __name__== "__main__":
    if(len(sys.argv) <= 6):
        print "*********************************************************************************************************"
        print "FAILURE !!! --> " + ' '.join(sys.argv) + " \nUsage: Upload_Apps_To_Perfecto.py <platform> <environment> <app_download_build_path> <upload_file_path> <desired_file_name> <perfecto_token>"
        print "Please specify the following: \n platform: iOS or Android \n environment: Mobile Environment \n Mobile App download path \n upload_file_path: Perfecto Repository Path \n desired_file_name: File name is optional \n perfecto_token: Security Token"
        print "E.g: Upload_Apps_To_Perfecto.py android qa5 https://mobile1.qa.bmo.com/apps/CDB/QA7/latest/ PUBLIC:CDB/Apps/QABuild/ AndroidMOBQA.apk <perfecto token>"
        print "*********************************************************************************************************"
        exit()

    # Check if Platform specified is iOS or Android.
    platform = sys.argv[1]
    if platform.lower() in {"android", "ios"}:
        print "Platform is correct: " + platform
    else:
        print "######### FAILURE --> Platform is NOT correct / supported: " + platform
        raise ValueError("Platform NOT recognized or supported. Only iOS and Android supported: " + platform)

    # Get Download details - environment / application download build path
    environment = sys.argv[2]
    app_build_path = sys.argv[3]

    # Get Upload details - perfecto path / file name / perfecto security token
    perfecto_build_path = sys.argv[4]
    file_name = sys.argv[5]
    perfecto_token = sys.argv[6]

    # Download app file from EDB
    download_mobile_app_build_from_EDB(platform.lower(), environment.lower(), app_build_path, file_name)

    # Upload app file to Perfecto repository
    upload_mobile_app_to_perfecto_repository(perfecto_build_path, file_name, perfecto_token)
#***************************************************************************************
