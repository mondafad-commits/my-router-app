package com.myrouter.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.webkit.*
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var webView: WebView
    private val routerUrl = "http://192.168.1.1/"

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.WHITE
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        try {
            webView = WebView(this)
            webView.setBackgroundColor(Color.WHITE)
            webView.settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                databaseEnabled = true
                loadsImagesAutomatically = true
                mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                useWideViewPort = true
                loadWithOverviewMode = true
                builtInZoomControls = true
                displayZoomControls = false
                javaScriptCanOpenWindowsAutomatically = true
                setSupportMultipleWindows(false)
            }
            webView.webViewClient = object : WebViewClient() {
                override fun onReceivedError(
                    view: WebView,
                    request: WebResourceRequest,
                    error: WebResourceError
                ) {
                    if (request.isForMainFrame) showRouterHelp()
                }
            }
            webView.webChromeClient = WebChromeClient()
            setContentView(webView)

            if (savedInstanceState != null) {
                webView.restoreState(savedInstanceState)
            } else {
                webView.loadUrl(routerUrl)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "تعذر تشغيل صفحة الراوتر: ${e.message}", Toast.LENGTH_LONG).show()
            showRouterHelp()
        }
    }

    private fun showRouterHelp() {
        if (!::webView.isInitialized) return
        val html = """
            <html dir="rtl"><meta name="viewport" content="width=device-width, initial-scale=1">
            <body style="font-family:sans-serif;text-align:center;padding:28px;background:#f5f7fb;color:#172033">
            <h2>راوتري - Huawei B310</h2>
            <p>التطبيق يعمل، لكن لم يتمكن من الوصول إلى صفحة الراوتر.</p>
            <p>اتصل بشبكة Wi-Fi الخاصة بالراوتر، ثم اضغط إعادة المحاولة.</p>
            <button style="font-size:18px;padding:12px 24px" onclick="location.href='http://192.168.1.1/'">إعادة المحاولة</button>
            </body></html>
        """.trimIndent()
        webView.loadDataWithBaseURL("http://192.168.1.1/", html, "text/html", "UTF-8", null)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        if (::webView.isInitialized) webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) webView.goBack()
        else super.onBackPressed()
    }

    override fun onDestroy() {
        if (::webView.isInitialized) {
            webView.stopLoading()
            webView.destroy()
        }
        super.onDestroy()
    }
}
