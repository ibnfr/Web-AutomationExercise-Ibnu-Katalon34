import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

'Precondition: pastikan akun test sudah terdaftar (kalau belum, otomatis didaftarkan)'
WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Ensure_Test_Account'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Open_Browser'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Go_To_Login_Page'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Page_Login/input_signup_name'), name)
WebUI.setText(findTestObject('Page_Login/input_signup_email'), email)
WebUI.click(findTestObject('Page_Login/btn_signup'))

'If Else: pesan error wajib muncul'
if (WebUI.waitForElementVisible(findTestObject('Page_Login/txt_signup_error'), GlobalVariable.timeout, FailureHandling.OPTIONAL)) {
    WebUI.verifyElementText(findTestObject('Page_Login/txt_signup_error'), expectedMessage)
    CustomKeywords.'com.automationexercise.Utilities.screenshot'('register_existing_email')
} else {
    KeywordUtil.markFailed('Pesan error tidak muncul, sistem menerima email yang sudah terdaftar')
}

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
