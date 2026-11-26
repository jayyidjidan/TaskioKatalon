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

WebUI.callTestCase(findTestCase('Authentication_Authrozition/Login/Login_Superadmin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_Laravel/summary_Master Data (1)'))

WebUI.click(findTestObject('Page_Laravel/a_Task Status (1)'))

WebUI.click(findTestObject('Page_Laravel/button_Add Task Status'))

WebUI.setText(findTestObject('Page_Laravel/input_Status Name (1)'), 'Not Planned')

WebUI.click(findTestObject('Page_Laravel/button_Save (1)'))

WebUI.assertElementText(findTestObject('Page_Laravel/div_Data berhasil ditambahkan'), 'Data berhasil ditambahkan', 0)

WebUI.callTestCase(findTestCase('Authentication_Authrozition/Login/Login_Superadmin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('MasterData/Page_Laravel/summary_Master Data'))

WebUI.click(findTestObject('MasterData/Page_Laravel/a_Task Status'))

WebUI.click(findTestObject('MasterData/Page_Laravel/button_Add Task Status'))

WebUI.click(findTestObject('MasterData/Page_Laravel/button_Save'))

WebUI.closeBrowser()

