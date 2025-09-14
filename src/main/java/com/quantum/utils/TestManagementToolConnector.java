package com.quantum.utils;
import com.quantum.listeners.CustomITestListener;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.BaseTest;
import com.quantum.steps.CreateTestNG;
import com.quantum.steps.Logger;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.w3c.dom.*;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Iterator;
import java.util.Map;

public class TestManagementToolConnector {

    /**
     * Add field and value to the XML document and append to Test Cases XML object
     * @param field   Object or field like "test case id"
     * @param value   Value or field like "passed" or "failed"
     * @param ObjectType  testing object like "Test case"
     */
    public static void addXMLTestObject(String field, String value, String reportUrl, String ObjectType) {
        Text valueText;
        Logger.logComment(String.format("adding field %s with value %s", field, value));
        //create object type element in XML file
        Element object = CreateTestNG.testManagementToolResultsDoc.createElement(ObjectType);
        //create Field element in XML
        Element fieldNode = CreateTestNG.testManagementToolResultsDoc.createElement("Field");
        //create Value element in XML
        Element valueNode = CreateTestNG.testManagementToolResultsDoc.createElement("Value");
        //Create a text entry for field and for value 'e.g. AUTOID and Passed
        Text fieldText = CreateTestNG.testManagementToolResultsDoc.createTextNode(field);
        if (reportUrl != null) {
            valueText = CreateTestNG.testManagementToolResultsDoc.createTextNode(value + "," + reportUrl);
        } else {
            valueText = CreateTestNG.testManagementToolResultsDoc.createTextNode(value);
        }
        //link text values to element nodes
        fieldNode.appendChild(fieldText);
        valueNode.appendChild(valueText);
        //append element node values to object e.g. "Test case"
        object.appendChild(fieldNode);
        object.appendChild(valueNode);
        //append "Test Case" to "Test Cases" element in xml
        CreateTestNG.testCases.appendChild(object);
    }

    /**
     * Read XML file with data/results and call update test results
     * @param FilePath
     * @throws Exception
     */
    public static void parseXMLAndUpdateResults(String FilePath) throws Exception {
        if (BaseTest.isALMIntegrated()) {
            // create the xml file
            //transform the DOM Object to an XML File
            CreateTestNG.root.appendChild(CreateTestNG.testCases);
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource domSource = new DOMSource(CreateTestNG.testManagementToolResultsDoc);

            if (new File(FilePath).delete()) {
                Logger.logComment(String.format("File with path %s was deleted successfully", FilePath));
            } else {
                Logger.logWarning("Failed to delete the file");
            }

            StreamResult streamResult = new StreamResult(new File(FilePath));
            transformer.transform(domSource, streamResult);
            Logger.logComment("Done creating XML File");

            updateResultsInTestManagementTool(FilePath);
        }
    }

    /**
     * Update results in Test case management tool> XML file then call update in ALM tool
     * @param filePath file path with file name
     * @throws Exception
     */
    public static void updateResultsInTestManagementTool(String filePath) throws Exception {
        if (BaseTest.isALMIntegrated()) {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(filePath));
            dbf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            doc.getDocumentElement().normalize();
            NodeList listFields = doc.getElementsByTagName("Field");
            int temp = 0;
            NodeList listFields1;

            String[] almValues = ALM_Connector.intializeAlmValues();
            String userid, password, domain, project, testSetId;
            Assert.assertNotNull(almValues,"ALM values are null or empty");
            userid = almValues[0];
            password = almValues[1];
            domain = almValues[2];
            project = almValues[3];
            testSetId = almValues[4];

            ALM_Connector almConnector = new ALM_Connector(userid, password, domain, project,null,testSetId);
            RequestSpecification requestHeader = almConnector.getHeaders();
            almConnector.almLogin(requestHeader);

            while( temp < listFields.getLength()) {
                String[] nodeFieldArr = new String[1];
                Node nodeValue = null;
                try {
                    listFields1 = doc.getElementsByTagName("Field").item(temp).getChildNodes();
                    NodeList listValues = doc.getElementsByTagName("Value").item(temp).getChildNodes();
                    Node nodeField = listFields1.item(0);
                    nodeValue = listValues.item(0);
                    nodeFieldArr[0]= nodeField.getNodeValue();
                    CustomITestListener.updateALMWithResults(almConnector, nodeFieldArr, nodeValue.getNodeValue().split(",")[0], nodeValue.getNodeValue().split(",")[1]);
                } catch (Exception e){
                    e.printStackTrace();
                }
                temp++;
            }
            almConnector.logout();
        }
    }
}
