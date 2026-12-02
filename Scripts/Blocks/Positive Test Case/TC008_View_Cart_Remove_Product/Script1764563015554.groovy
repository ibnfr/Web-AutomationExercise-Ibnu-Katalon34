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

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Add_Product_To_Cart'), [('productId') : firstProductId, ('quantity') : '1'], FailureHandling.STOP_ON_FAILURE)
WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Add_Product_To_Cart'), [('productId') : secondProductId, ('quantity') : '1'], FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl(GlobalVariable.baseUrl + 'view_cart')
CustomKeywords.'com.automationexercise.Utilities.removeAds'()

int rowCount = WebUI.findWebElements(findTestObject('Page_Cart/table_cart_rows'), GlobalVariable.timeout).size()
KeywordUtil.logInfo('Jumlah produk di cart: ' + rowCount)
WebUI.verifyEqual(rowCount, 2)
WebUI.verifyElementText(findTestObject('Page_Cart/txt_cart_product_name', [('productId') : firstProductId]), firstProductName)
WebUI.verifyElementText(findTestObject('Page_Cart/txt_cart_product_name', [('productId') : secondProductId]), secondProductName)

'Hapus produk pertama'
WebUI.click(findTestObject('Page_Cart/btn_delete_product', [('productId') : firstProductId]))
WebUI.waitForElementNotPresent(findTestObject('Page_Cart/row_product', [('productId') : firstProductId]), GlobalVariable.timeout)

WebUI.verifyElementPresent(findTestObject('Page_Cart/row_product', [('productId') : secondProductId]), GlobalVariable.timeout)
CustomKeywords.'com.automationexercise.Utilities.screenshot'('cart_after_remove')

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
