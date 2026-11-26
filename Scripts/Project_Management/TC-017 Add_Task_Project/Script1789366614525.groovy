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

WebUI.click(findTestObject('Task/Add Task/Page_Laravel/span_'))

WebUI.click(findTestObject('Task/Add Task/Page_Laravel/button_Add Task'))

WebUI.setText(findTestObject('Task/Add Task/Page_Laravel/input_nama_task'), Task_Name)

WebUI.setText(findTestObject('Task/Add Task/Page_Laravel/input_deadline_task'), Deadline)

WebUI.selectOptionByValue(findTestObject('Task/Add Task/Page_Laravel/select_id_priority'), Priority, false)

WebUI.selectOptionByValue(findTestObject('Task/Add Task/Page_Laravel/select_id_status'), Status, false)

WebUI.click(findTestObject('Task/Add Task/Page_Laravel/input_Select assignees'))

WebUI.click(findTestObject('Task/Add Task/Page_Laravel/div_Junior UI UX Designer'))

WebUI.setText(findTestObject('Task/Add Task/Page_Laravel/div_ql-editor'), Note)

WebUI.click(findTestObject('Task/Add Task/Page_Laravel/button_Create Task'))

WebUI.assertElementText(findTestObject('Task/Add Task/Page_Laravel/div_Task berhasil dibuat'), 'Task berhasil dibuat', 0)

WebUI.closeBrowser()

