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
WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Products/txt_all_products_title')), '(?i)all products', true)

KeywordUtil.logInfo('Data: productId=' + productId + ' | productName=' + productName + ' | price=' + price + ' | category=' + category)

'If Else: pastikan link View Product untuk productId ada di halaman All Products'
TestObject viewLink = findTestObject('Page_Products/link_view_product', [('productId') : productId])
if (WebUI.findWebElements(viewLink, GlobalVariable.timeout).size() > 0) {
    KeywordUtil.logInfo('Link View Product untuk productId ' + productId + ' ditemukan')
} else {
    KeywordUtil.markFailedAndStop('Link View Product untuk productId ' + productId + ' tidak ditemukan di halaman All Products')
}

'Buka halaman detail lewat URL (klik link di web ini sering ketahan iklan full-screen)'
WebUI.navigateToUrl(GlobalVariable.baseUrl + 'product_details/' + productId)
CustomKeywords.'com.automationexercise.Utilities.removeAds'()
WebUI.waitForElementVisible(findTestObject('Page_Product_Detail/txt_product_name'), GlobalVariable.timeout)

'Ambil nilai aktual dulu supaya kalau gagal terlihat jelas bedanya di log'
String actualName = WebUI.getText(findTestObject('Page_Product_Detail/txt_product_name')).trim()
String actualPrice = WebUI.getText(findTestObject('Page_Product_Detail/txt_product_price')).trim()
String actualCategory = WebUI.getText(findTestObject('Page_Product_Detail/txt_product_category')).trim()
KeywordUtil.logInfo('Aktual: ' + actualName + ' | ' + actualPrice + ' | ' + actualCategory)

WebUI.verifyMatch(actualName, productName.trim(), false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.verifyMatch(actualPrice, price.trim(), false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.verifyEqual(actualCategory.contains(category.trim()), true, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.verifyElementVisible(findTestObject('Page_Product_Detail/txt_product_availability'))

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
