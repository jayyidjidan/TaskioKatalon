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

WebUI.click(findTestObject('Project/a_Projects'))

WebUI.click(findTestObject('Project/Form_Project/button_Add Project'))

WebUI.setText(findTestObject('Project/Form_Project/input_Project Name_nama_proyek'), 'PT Durjana')

WebUI.setText(findTestObject('Project/Form_Project/input_Deadline'), '13-10-2026')

WebUI.selectOptionByValue(findTestObject('Project/Form_Project/select_Project Status'), '1', false)

WebUI.selectOptionByValue(findTestObject('Project/Form_Project/select_Project Type'), '5', false)

WebUI.selectOptionByValue(findTestObject('Project/Form_Project/select_client_select'), 'Gibran', false)

WebUI.setText(findTestObject('Project/Form_Project/input_Total Payment_total_pembayaran'), '1000000')

WebUI.click(findTestObject('Project/Form_Project/input_Web Design'))

WebUI.click(findTestObject('Project/Form_Project/input_WebApp'))

WebUI.click(findTestObject('Project/Form_Project/button_Save'))

WebUI.assertElementText(findTestObject('Project/Form_Project/div_Project berhasil dibuat'), 'Project berhasil dibuat', 0)

WebUI.closeBrowser()

