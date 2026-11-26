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

WebUI.click(findTestObject('Sidebar/summary_Finance'))

WebUI.click(findTestObject('Payment/Dashboard/a_View'))

WebUI.click(findTestObject('Payment/Payment_Detail/button_Add Transaction'))

WebUI.setText(findTestObject('Payment/Add_Transaction/input_Transaction Date_tanggal_transaksi'), '14-9-2026')

WebUI.setText(findTestObject('Payment/Add_Transaction/input_Amount_jumlah_transaksi'), '23400')

WebUI.selectOptionByValue(findTestObject('Payment/Add_Transaction/select_Select Method                       _424377'), 
    '1', false)

WebUI.selectOptionByValue(findTestObject('Payment/Add_Transaction/select_Select Type                         _666f53'), 
    '1', false)

WebUI.setText(findTestObject('Payment/Add_Transaction/textarea_Note_note'), 'Tidak apa apa')

WebUI.click(findTestObject('Payment/Add_Transaction/button_Save'))

WebUI.assertElementText(findTestObject('Payment/Page_Laravel/div_Transaction added successfully'), 'Transaction added successfully', 
    0)

WebUI.closeBrowser()

