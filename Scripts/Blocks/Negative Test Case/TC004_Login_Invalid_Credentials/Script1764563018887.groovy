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

'Precondition: skenario password salah butuh akun yang sudah terdaftar'
if (scenario == 'WRONG_PASSWORD') {
    WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Ensure_Test_Account'), [:], FailureHandling.STOP_ON_FAILURE)
}

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Open_Browser'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Go_To_Login_Page'), [:], FailureHandling.STOP_ON_FAILURE)

KeywordUtil.logInfo('Skenario: ' + scenario + ' | email: ' + email)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Login'), [('email') : email, ('password') : password], FailureHandling.STOP_ON_FAILURE)

'Switch Case: verifikasi sesuai skenario'
switch (scenario) {
    case 'WRONG_PASSWORD':
    case 'UNREGISTERED_EMAIL':
        WebUI.verifyElementVisible(findTestObject('Page_Login/txt_login_error'))
        WebUI.verifyElementText(findTestObject('Page_Login/txt_login_error'), expectedMessage)
        break

    case 'EMPTY_EMAIL':
    case 'INVALID_EMAIL_FORMAT':
        String emailMsg = WebUI.executeJavaScript("return document.querySelector(\"input[data-qa='login-email']\").validationMessage", null)
        KeywordUtil.logInfo('Validasi browser: ' + emailMsg)
        WebUI.verifyNotEqual(emailMsg, '')
        break

    case 'EMPTY_PASSWORD':
        String passMsg = WebUI.executeJavaScript("return document.querySelector(\"input[data-qa='login-password']\").validationMessage", null)
        KeywordUtil.logInfo('Validasi browser: ' + passMsg)
        WebUI.verifyNotEqual(passMsg, '')
        break

    default:
        KeywordUtil.markFailed('Skenario tidak dikenal: ' + scenario)
        break
}

'User tidak boleh dalam kondisi login'
WebUI.verifyElementNotPresent(findTestObject('Page_Home/txt_logged_in_as'), 2)
WebUI.verifyElementVisible(findTestObject('Page_Login/txt_login_title'))

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
