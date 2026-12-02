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

WebUI.navigateToUrl(GlobalVariable.baseUrl + 'products')
CustomKeywords.'com.automationexercise.Utilities.removeAds'()
WebUI.setText(findTestObject('Page_Products/input_search_product'), keyword)
WebUI.click(findTestObject('Page_Products/btn_submit_search'))
CustomKeywords.'com.automationexercise.Utilities.removeAds'()

WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Products/txt_all_products_title')), '(?i)searched products', true)

int resultCount = WebUI.findWebElements(findTestObject('Page_Products/list_product_items'), GlobalVariable.shortTimeout).size()
KeywordUtil.logInfo('Jumlah hasil pencarian "' + keyword + '": ' + resultCount)

'If Else: hasil harus 0'
if (resultCount == 0) {
    KeywordUtil.markPassed('Tidak ada produk yang tampil, sesuai ekspektasi')
} else {
    KeywordUtil.markFailed('Seharusnya tidak ada produk, tapi tampil ' + resultCount)
}

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
