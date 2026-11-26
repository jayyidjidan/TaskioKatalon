import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('Authentication_Authrozition/Login/Login_PM'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.clickImage(findTestObject('Client/Page_Laravel/a_Clients'))

WebUI.click(findTestObject('Client/Dashboard_Client/Page_Laravel/button_Add Client'))

WebUI.setText(findTestObject('Client/Add_Client/input_Client Name_nama_klien'), 'Olivia')

WebUI.setText(findTestObject('Client/Add_Client/input_Country_asal_negara'), 'Indonesia')

WebUI.setText(findTestObject('Client/Add_Client/input_Phone Number_no_telp'), '091891331')

WebUI.setText(findTestObject('Client/Add_Client/input_Email_email'), 'Olivia@gmail.com')

WebUI.selectOptionByValue(findTestObject('Client/Add_Client/select_Select Source                       _2b3c5e'), '1', false)

WebUI.click(findTestObject('Client/Add_Client/button_Save'))

WebUI.closeBrowser()

