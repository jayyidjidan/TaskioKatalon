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

WebUI.click(findTestObject('Project/Project_List/a_Edit'))

WebUI.setText(findTestObject('Project/Form_Project/input_Project Name_nama_proyek'), 'Askio')

WebUI.setText(findTestObject('Project/Form_Project/input_Deadline'), '14-05-2028')

WebUI.selectOptionByValue(findTestObject('Project/Form_Project/select_Project Status'), '2', false)

WebUI.click(findTestObject('Project/Page_Laravel/button_Save Changes'))

WebUI.assertElementText(findTestObject('Project/Page_Laravel/div_Project berhasil diperbarui'), 'Project Berhasil Diperbarui', 
    0)

WebUI.closeBrowser()

