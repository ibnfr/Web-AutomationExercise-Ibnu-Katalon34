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

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Open_Browser'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Go_To_Login_Page'), [:], FailureHandling.STOP_ON_FAILURE)

String result = WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Register_Account'), [('name') : name, ('email') : email, ('password') : password, ('title') : title, ('birthDay') : birthDay, ('birthMonth') : birthMonth, ('birthYear') : birthYear, ('firstName') : firstName, ('lastName') : lastName, ('company') : company, ('address') : address, ('address2') : address2, ('country') : country, ('state') : state, ('city') : city, ('zipcode') : zipcode, ('mobileNumber') : mobileNumber], FailureHandling.STOP_ON_FAILURE)

'If Else: kalau akun baru dibuat, klik Continue lalu logout'
if (result == 'CREATED') {
    'Continue = kembali ke Home. Dibuka lewat URL supaya tidak ketahan iklan'
    WebUI.navigateToUrl(GlobalVariable.baseUrl)
    CustomKeywords.'com.automationexercise.Utilities.removeAds'()
    WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)
    KeywordUtil.logInfo('Akun test ' + email + ' berhasil dibuat')
} else {
    KeywordUtil.logInfo('Akun test ' + email + ' sudah ada, lanjut')
}

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
