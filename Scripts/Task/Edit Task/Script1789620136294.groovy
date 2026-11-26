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

WebUI.click(findTestObject('Task/Task List/Page_Laravel/a_Projects'))

WebUI.click(findTestObject('Task/Task List/Page_Laravel/span_'))

WebUI.click(findTestObject('Task/Task List/Page_Laravel/button_Add Task'))

WebUI.selectOptionByValue(findTestObject('Task/Task List/Page_Laravel/select_id_priority (1)'), '1', false)

WebUI.selectOptionByValue(findTestObject('Task/Task List/Page_Laravel/select_id_status (1)'), '5', false)

WebUI.setText(findTestObject('Task/Task List/Page_Laravel/input_nama_task'), 'Coloring')

WebUI.setText(findTestObject('Task/Task List/Page_Laravel/input_deadline_task (1)'), '2026-09-18')

WebUI.click(findTestObject('Task/Task List/Page_Laravel/div_ts-control (1)'))

WebUI.click(findTestObject('Task/Task List/Page_Laravel/div_Junior UI UX Designer'))

WebUI.click(findTestObject('Task/Task List/Page_Laravel/div_assignees-opt-9'))

WebUI.click(findTestObject('Task/Task List/Page_Laravel/button_Create Task'))

WebUI.click(findTestObject('Task/Task List/Page_Laravel/div_Rizky Pratama'))

WebUI.selectOptionByValue(findTestObject('Task/Task List/Page_Laravel/select_Not Planned'), '3', false)

WebUI.rightClick(findTestObject('Task/Task List/Page_Laravel/span_(1)'))

WebUI.assertElementText(findTestObject('Task/Task List/Page_Laravel/span_(1)'), '\n                (1)\n            ', 0)

WebUI.closeBrowser()

