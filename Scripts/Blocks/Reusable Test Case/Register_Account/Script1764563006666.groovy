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

WebUI.setText(findTestObject('Page_Login/input_signup_name'), name)
WebUI.setText(findTestObject('Page_Login/input_signup_email'), email)
WebUI.click(findTestObject('Page_Login/btn_signup'))

'If Else: email sudah terdaftar -> stop di sini'
if (WebUI.waitForElementVisible(findTestObject('Page_Login/txt_signup_error'), GlobalVariable.shortTimeout, FailureHandling.OPTIONAL)) {
    KeywordUtil.logInfo('Email ' + email + ' sudah terdaftar')
    return 'EXISTS'
}

CustomKeywords.'com.automationexercise.Utilities.removeAds'()
WebUI.verifyElementVisible(findTestObject('Page_Register/txt_enter_account_information'))

'Switch Case: pilih title'
switch (title) {
    case 'Mr':
        WebUI.click(findTestObject('Page_Register/radio_title_mr'))
        break
    case 'Mrs':
        WebUI.click(findTestObject('Page_Register/radio_title_mrs'))
        break
    default:
        KeywordUtil.markWarning('Title tidak dikenal: ' + title + ', dilewati')
        break
}

WebUI.setText(findTestObject('Page_Register/input_password'), password)
WebUI.selectOptionByValue(findTestObject('Page_Register/select_days'), birthDay, false)
WebUI.selectOptionByValue(findTestObject('Page_Register/select_months'), birthMonth, false)
WebUI.selectOptionByValue(findTestObject('Page_Register/select_years'), birthYear, false)
WebUI.setText(findTestObject('Page_Register/input_first_name'), firstName)
WebUI.setText(findTestObject('Page_Register/input_last_name'), lastName)
WebUI.setText(findTestObject('Page_Register/input_company'), company)
WebUI.setText(findTestObject('Page_Register/input_address'), address)
WebUI.setText(findTestObject('Page_Register/input_address2'), address2)
WebUI.selectOptionByLabel(findTestObject('Page_Register/select_country'), country, false)
WebUI.setText(findTestObject('Page_Register/input_state'), state)
WebUI.setText(findTestObject('Page_Register/input_city'), city)
WebUI.setText(findTestObject('Page_Register/input_zipcode'), zipcode)
WebUI.setText(findTestObject('Page_Register/input_mobile_number'), mobileNumber)
WebUI.click(findTestObject('Page_Register/btn_create_account'))

WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Register/txt_account_created')), '(?i)account created!', true)
return 'CREATED'
