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

WebUI.click(findTestObject('Page_Laravel/a_Projects'))

WebUI.click(findTestObject('Page_Laravel/td_PT Durjana'))

WebUI.click(findTestObject('Page_Laravel/button_View All'))

WebUI.click(findTestObject('Page_Laravel/button_Filters'))

WebUI.click(findTestObject('Page_Laravel/div_filter-dropdown'))

WebUI.selectOptionByValue(findTestObject('Page_Laravel/select_priority'), '1', false)

WebUI.selectOptionByValue(findTestObject('Page_Laravel/select_priority'), '1', false)

WebUI.selectOptionByValue(findTestObject('Page_Laravel/select_priority'), '2', false)

WebUI.selectOptionByValue(findTestObject('Page_Laravel/select_priority'), '2', false)

WebUI.click(findTestObject('Page_Laravel/button_Apply Filter'))

WebUI.closeBrowser()

