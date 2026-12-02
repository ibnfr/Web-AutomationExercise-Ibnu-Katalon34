package com.automationexercise

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

public class Utilities {

    /** Angka random dengan panjang tertentu (contoh dari materi Tema 3). */
    @Keyword
    def randomInt(int length) {
        String chars = "0123456789"
        Random rand = new Random()
        StringBuilder sb = new StringBuilder()
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())))
        }
        return sb.toString()
    }

    /** Email unik untuk register akun baru. */
    @Keyword
    def randomEmail(String prefix) {
        return prefix + '.' + System.currentTimeMillis() + randomInt(3) + '@yopmail.com'
    }

    /** 'Rs. 1500' -> 1500 */
    @Keyword
    int parsePrice(String text) {
        return Integer.parseInt(text.replaceAll('[^0-9]', ''))
    }

    /**
     * Web ini banyak iklan Google. Kalau iklan full-screen (#google_vignette) muncul, buka ulang URL-nya,
     * lalu hapus elemen iklan supaya tidak menutupi tombol yang mau diklik.
     */
    @Keyword
    def removeAds() {
        String url = WebUI.getUrl(FailureHandling.OPTIONAL)
        if (url != null && url.contains('#google_vignette')) {
            WebUI.navigateToUrl(url.replace('#google_vignette', ''))
        }
        WebUI.executeJavaScript("document.querySelectorAll('ins.adsbygoogle, iframe[id^=aswift], iframe[src*=googleads], iframe[src*=doubleclick], div[id^=google_ads]').forEach(function(e){ e.remove(); });", null, FailureHandling.OPTIONAL)
    }

    /** Ambil screenshot ke GlobalVariable.screenshotFolder kalau GlobalVariable.takeScreenshot = true. */
    @Keyword
    def screenshot(String name) {
        if (GlobalVariable.takeScreenshot) {
            String path = RunConfiguration.getProjectDir() + '/' + GlobalVariable.screenshotFolder + name + '_' + System.currentTimeMillis() + '.png'
            WebUI.takeScreenshot(path, FailureHandling.OPTIONAL)
            KeywordUtil.logInfo('Screenshot: ' + path)
        }
    }
}
