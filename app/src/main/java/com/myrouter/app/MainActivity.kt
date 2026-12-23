package com.myrouter.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.webkit.*
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var webView: WebView
    private val homeUrl = "file:///android_asset/index.html"

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16, 36, 58)
        window.decorView.systemUiVisibility = 0

        try {
            webView = WebView(this)
            webView.setBackgroundColor(Color.rgb(16, 36, 58))
            webView.settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                loadsImagesAutomatically = true
                mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                useWideViewPort = true
                loadWithOverviewMode = true
                builtInZoomControls = true
                displayZoomControls = false
                javaScriptCanOpenWindowsAutomatically = true
                setSupportMultipleWindows(false)
                allowFileAccess = true
            }
            webView.webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                    val url = request.url.toString()
                    return if (url.startsWith("http://192.168.1.1") || url.startsWith("https://192.168.1.1")) {
                        false
                    } else if (url.startsWith("file:///android_asset/")) {
                        false
                    } else {
                        true
                    }
                }

                override fun onReceivedError(
                    view: WebView,
                    request: WebResourceRequest,
                    error: WebResourceError
                ) {
                    if (request.isForMainFrame && !request.url.toString().startsWith("file:")) {
                        showRouterHelp()
                    }
                }
            }
            webView.webChromeClient = WebChromeClient()
            setContentView(webView)
            if (savedInstanceState != null) {
                val restored = webView.restoreState(savedInstanceState)
                if (restored == null) webView.loadUrl(homeUrl)
            } else {
                webView.loadUrl(homeUrl)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "تعذر تشغيل التطبيق: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun showRouterHelp() {
        if (!::webView.isInitialized) return
        val html = """
            <html lang="ar" dir="rtl"><meta name="viewport" content="width=device-width, initial-scale=1">
            <body style="font-family: sans-serif;text-align:center;padding:28px;background:#f1f5f9;color:#172536">
            <h2>تعذر الوصول إلى الراوتر</h2>
            <p>تأكد من اتصال الهاتف بشبكة Wi-Fi الخاصة بالراوتر.</p>
            <p>جرّب إيقاف بيانات الهاتف ثم أعد المحاولة.</p>
            <button style="font-size:18px;padding:12px 24px" onclick="location.href='file:///android_asset/index.html'">العودة إلى التطبيق</button>
            </body></html>
        """.trimIndent()
        webView.loadDataWithBaseURL("file:///android_asset/", html, "text/html", "UTF-8", null)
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
