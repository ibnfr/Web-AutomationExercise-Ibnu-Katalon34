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

WebUI.navigateToUrl(GlobalVariable.baseUrl + 'view_cart')
CustomKeywords.'com.automationexercise.Utilities.removeAds'()

int maxDelete = 20
while (WebUI.waitForElementPresent(findTestObject('Page_Cart/btn_delete_any_product'), 2, FailureHandling.OPTIONAL) && maxDelete > 0) {
    WebUI.click(findTestObject('Page_Cart/btn_delete_any_product'))
    WebUI.delay(1)
    maxDelete--
}

if (WebUI.waitForElementVisible(findTestObject('Page_Cart/txt_cart_empty'), GlobalVariable.shortTimeout, FailureHandling.OPTIONAL)) {
    KeywordUtil.logInfo('Cart kosong, siap dipakai')
} else {
    KeywordUtil.markWarning('Teks "Cart is empty!" tidak terlihat, cek cart secara manual')
}
