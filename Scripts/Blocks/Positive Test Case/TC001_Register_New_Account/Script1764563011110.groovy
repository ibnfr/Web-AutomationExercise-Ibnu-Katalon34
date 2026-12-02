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

'Email dibuat unik setiap run supaya register selalu akun baru'
String email = CustomKeywords.'com.automationexercise.Utilities.randomEmail'(emailPrefix)
KeywordUtil.logInfo('Register dengan email: ' + email)

String result = WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Register_Account'), [('name') : name, ('email') : email, ('password') : password, ('title') : title, ('birthDay') : birthDay, ('birthMonth') : birthMonth, ('birthYear') : birthYear, ('firstName') : firstName, ('lastName') : lastName, ('company') : company, ('address') : address, ('address2') : address2, ('country') : country, ('state') : state, ('city') : city, ('zipcode') : zipcode, ('mobileNumber') : mobileNumber], FailureHandling.STOP_ON_FAILURE)
WebUI.verifyEqual(result, 'CREATED')
CustomKeywords.'com.automationexercise.Utilities.screenshot'('register_account_created')

'Tombol Continue = kembali ke Home. Dibuka lewat URL karena klik Continue sering ketahan iklan full-screen Google'
WebUI.navigateToUrl(GlobalVariable.baseUrl)
CustomKeywords.'com.automationexercise.Utilities.removeAds'()
WebUI.waitForElementVisible(findTestObject('Page_Home/txt_logged_in_as'), GlobalVariable.timeout)
WebUI.verifyElementText(findTestObject('Page_Home/txt_logged_in_as'), 'Logged in as ' + name)

'Cleanup: hapus akun supaya data test tidak menumpuk'
WebUI.navigateToUrl(GlobalVariable.baseUrl + 'delete_account')
WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Register/txt_account_deleted')), '(?i)account deleted!', true)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
