import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable as GlobalVariable

class Screenshot_On_Failure {

    @BeforeTestCase
    def beforeTestCase(TestCaseContext testCaseContext) {
        KeywordUtil.logInfo('[' + GlobalVariable.environment + '] Mulai: ' + testCaseContext.getTestCaseId())
    }

    /** Kalau test case gagal: ambil screenshot (selalu, tidak tergantung takeScreenshot) lalu tutup browser yang tertinggal. */
    @AfterTestCase
    def afterTestCase(TestCaseContext testCaseContext) {
        String status = testCaseContext.getTestCaseStatus()
        if (status == 'FAILED' || status == 'ERROR') {
            String tcName = testCaseContext.getTestCaseId().tokenize('/').last()
            String path = RunConfiguration.getProjectDir() + '/' + GlobalVariable.screenshotFolder + 'FAILED_' + tcName + '_' + System.currentTimeMillis() + '.png'
            WebUI.takeScreenshot(path, FailureHandling.OPTIONAL)
            WebUI.closeBrowser(FailureHandling.OPTIONAL)
        }
    }
}
