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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://simmagang.vokasioner.my.id/login')

WebUI.setText(findTestObject('web magang/Page_SUPER APPS - Vokasi UB/input_namaemail.com'), 'oliviafauziah@student.ub.ac.id')

WebUI.setEncryptedText(findTestObject('web magang/Page_SUPER APPS - Vokasi UB/input_Masukkan password'), 'OhASs1hvMu6/tM/8g0d2jg==')

WebUI.click(findTestObject('web magang/Page_SUPER APPS - Vokasi UB/button_login'))

WebUI.click(findTestObject('web magang/Page_SUPER_APPS/a_event_note'))

WebUI.click(findTestObject('web magang/Page_SUPER_APPS/a_add'))

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/input_Masukkan nama pembimbing lapang'), Pembimbing)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/input_Tanggal Logbook _'), Deadline)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/input_Waktu Mulai _'), Waktu_Mulai)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/input_Waktu Berakhir _'), Waktu_Akhir)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/input_Alokasi Jam (Berapa Jam Anda Bekerja)_'), Alokasi_Jam)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/input_Alokasi Menit _'), Alokasi_Menit)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/textarea_Tuliskan topik diskusi dan detail kegia'), Topik)

WebUI.setText(findTestObject('web magang/Page_SUPER_APPS/textarea_Tuliskan detail aktivitas yang dilakuka'), Detail)

WebUI.click(findTestObject('web magang/Page_SUPER_APPS/button_Simpan Logbook'))

WebUI.acceptAlert()

