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

'1 - Open Browser'
WebUI.openBrowser('')

'2 - Navigate To Url (dari GlobalVariable.baseUrl sesuai Profile)'
WebUI.navigateToUrl(GlobalVariable.baseUrl)

'3 - Maximize Window'
WebUI.maximizeWindow()

'4 - If Else: tutup popup cookie consent jika muncul'
'findWebElements mengembalikan list kosong kalau popup tidak ada, jadi tidak muncul WARN di log'
if (WebUI.findWebElements(findTestObject('Page_Home/btn_consent_accept'), GlobalVariable.shortTimeout).size() > 0) {
    WebUI.click(findTestObject('Page_Home/btn_consent_accept'))
} else {
    KeywordUtil.logInfo('Popup consent tidak muncul')
}

CustomKeywords.'com.automationexercise.Utilities.removeAds'()
KeywordUtil.logInfo('Environment: ' + GlobalVariable.environment + ' | URL: ' + GlobalVariable.baseUrl)
