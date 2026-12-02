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

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Login'), [('email') : email, ('password') : password], FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementVisible(findTestObject('Page_Home/txt_logged_in_as'))

'Cart akun bisa berisi sisa run sebelumnya, kosongkan dulu'
WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Clear_Cart'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Add_Product_To_Cart'), [('productId') : productId, ('quantity') : quantity], FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl(GlobalVariable.baseUrl + 'view_cart')
CustomKeywords.'com.automationexercise.Utilities.removeAds'()
WebUI.verifyElementText(findTestObject('Page_Cart/txt_cart_product_name', [('productId') : productId]), productName)
WebUI.verifyElementVisible(findTestObject('Page_Cart/btn_proceed_to_checkout'))
'Proceed To Checkout untuk user login = buka halaman /checkout'
WebUI.navigateToUrl(GlobalVariable.baseUrl + 'checkout')
CustomKeywords.'com.automationexercise.Utilities.removeAds'()

'Verifikasi halaman checkout'
WebUI.verifyElementVisible(findTestObject('Page_Checkout/txt_address_details_title'))
String deliveryName = WebUI.getText(findTestObject('Page_Checkout/txt_delivery_name'))
WebUI.verifyEqual(deliveryName.contains(firstName + ' ' + lastName), true)
WebUI.verifyElementVisible(findTestObject('Page_Checkout/txt_review_order_title'))
WebUI.verifyElementText(findTestObject('Page_Checkout/txt_review_product_name', [('productId') : productId]), productName)

WebUI.setText(findTestObject('Page_Checkout/input_comment'), comment)
WebUI.verifyElementVisible(findTestObject('Page_Checkout/btn_place_order'))
'Place Order = membuka halaman /payment, dibuka lewat URL supaya tidak ketahan iklan'
WebUI.navigateToUrl(GlobalVariable.baseUrl + 'payment')
CustomKeywords.'com.automationexercise.Utilities.removeAds'()

'Isi data kartu pembayaran'
WebUI.setText(findTestObject('Page_Payment/input_name_on_card'), nameOnCard)
WebUI.setText(findTestObject('Page_Payment/input_card_number'), cardNumber)
WebUI.setText(findTestObject('Page_Payment/input_cvc'), cvc)
WebUI.setText(findTestObject('Page_Payment/input_expiry_month'), expiryMonth)
WebUI.setText(findTestObject('Page_Payment/input_expiry_year'), expiryYear)
WebUI.click(findTestObject('Page_Payment/btn_pay_and_confirm'))

WebUI.verifyMatch(WebUI.getText(findTestObject('Page_Payment/txt_order_placed')), '(?i)order placed!', true)
WebUI.verifyElementVisible(findTestObject('Page_Payment/txt_order_confirmed'))
CustomKeywords.'com.automationexercise.Utilities.screenshot'('checkout_order_placed')

WebUI.navigateToUrl(GlobalVariable.baseUrl)
CustomKeywords.'com.automationexercise.Utilities.removeAds'()
WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Logout'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Blocks/Reusable Test Case/Close_Browser'), [:], FailureHandling.STOP_ON_FAILURE)
