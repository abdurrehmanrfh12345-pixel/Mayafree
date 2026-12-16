package com.nayra.ai.app

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.PermissionRequest
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.Toast
import androidx.webkit.WebViewAssetLoader
import java.io.ByteArrayInputStream

/**
 * NAYRA AI PWA shell: serves the built web app from bundled assets and, when the
 * user configures a backend server URL, rewrites the app's same-origin /api and
 * /ws calls to that server via an injected fetch/XHR/WebSocket shim. Without a
 * backend URL the UI still runs; chat, live voice and saved state need a server.
 */
class MainActivity : Activity() {

    private lateinit var webView: WebView
    private val prefs by lazy { getSharedPreferences("nayra", MODE_PRIVATE) }
    private val assetLoader by lazy {
        WebViewAssetLoader.Builder()
            .setDomain(ASSET_DOMAIN)
            .addPathHandler("/www/", WebViewAssetLoader.AssetsPathHandler(this))
            .build()
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
            mediaPlaybackRequiresUserGesture = false
            allowFileAccess = false
            allowContentAccess = false
            safeBrowsingEnabled = true
            userAgentString = "$userAgentString NayraAndroid/1.0"
        }
        WebView.setWebContentsDebuggingEnabled(false)

        webView.webViewClient = NayraWebViewClient()
        webView.webChromeClient = NayraChromeClient()
        webView.addJavascriptInterface(Bridge(), "NayraAndroid")

        val root = FrameLayout(this)
        root.addView(
            webView,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT,
            ),
        )
        val gear = Button(this).apply {
            text = "\u2699"
            alpha = 0.35f
            textSize = 16f
            setOnClickListener { showServerDialog() }
        }
        val gearParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT,
        )
        gearParams.setMargins(0, 0, dp(8), dp(8))
        root.addView(gear, FrameLayout.LayoutParams(gearParams).also {
            it.gravity = android.view.Gravity.BOTTOM or android.view.Gravity.END
        })
        setContentView(root)

        if (savedInstanceState == null) {
            webView.loadUrl(START_URL)
            if (prefs.getString(KEY_BACKEND, "").isNullOrEmpty()) {
                showServerDialog(firstRun = true)
            }
        } else {
            webView.restoreState(savedInstanceState)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        webView.saveState(outState)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (webView.canGoBack()) webView.goBack() else super.onBackPressed()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun showServerDialog(firstRun: Boolean = false) {
        val input = EditText(this).apply {
            hint = "https://your-nayra-server.example.com"
            setText(prefs.getString(KEY_BACKEND, ""))
            setSingleLine(true)
        }
        val title = if (firstRun) {
            "NAYRA AI — backend server URL\n\nChat/voice memory ke liye apne hosted NAYRA server ka URL dalein (khali chhod sakte hain)."
        } else {
            "Backend server URL"
        }
        AlertDialog.Builder(this)
            .setTitle(title)
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val url = input.text.toString().trim()
                prefs.edit().putString(KEY_BACKEND, url).apply()
                Toast.makeText(this, if (url.isEmpty()) "Local-only mode" else "Backend: $url", Toast.LENGTH_SHORT).show()
                webView.loadUrl(START_URL)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun requestMic() {
        if (checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(android.Manifest.permission.RECORD_AUDIO), 1001)
        }
    }

    private inner class NayraWebViewClient : WebViewClient() {
        override fun shouldInterceptRequest(
            view: WebView,
            request: WebResourceRequest,
        ): WebResourceResponse? {
            val handled = assetLoader.shouldInterceptRequest(request.url)
            if (handled != null && request.url.path?.endsWith("index.html") == true) {
                val original = handled.data.readBytes()
                val html = String(original, Charsets.UTF_8)
                val shim = "<script>${buildShimJs(prefs.getString(KEY_BACKEND, "") ?: "")}</script>"
                val patched = if (html.contains("<head>", ignoreCase = true)) {
                    html.replaceFirst("<head>", "<head>$shim", ignoreCase = true)
                } else {
                    shim + html
                }
                return WebResourceResponse("text/html", "utf-8", ByteArrayInputStream(patched.toByteArray(Charsets.UTF_8)))
            }
            return handled
        }

        override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
            val url = request.url
            val scheme = url.scheme ?: return false
            if (scheme == "http" || scheme == "https") return false
            return try {
                startActivity(Intent(Intent.ACTION_VIEW, url))
                true
            } catch (_: Exception) {
                true
            }
        }
    }

    private inner class NayraChromeClient : WebChromeClient() {
        override fun onPermissionRequest(request: PermissionRequest) {
            runOnUiThread {
                val wanted = request.resources.filter {
                    it == PermissionRequest.RESOURCE_AUDIO_CAPTURE
                }
                if (wanted.isNotEmpty() &&
                    checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                ) {
                    request.grant(wanted.toTypedArray())
                } else {
                    request.deny()
                    requestMic()
                }
            }
        }
    }

    /** Lets the web app read the configured backend URL and prompt for it. */
    private inner class Bridge {
        @JavascriptInterface
        fun backendUrl(): String = prefs.getString(KEY_BACKEND, "") ?: ""

        @JavascriptInterface
        fun openServerSettings() {
            runOnUiThread { showServerDialog() }
        }
    }

    private fun buildShimJs(backend: String): String = """
        (function(){
          var base = ${jsonString(backend)};
          window.NayraAndroidShell = { backend: function(){ return ${jsonString(backend)}; } };
          if (!base) return;
          base = base.replace(/\/+$/, '');
          var wsBase = base.replace(/^http/, 'ws');
          var origFetch = window.fetch;
          window.fetch = function(input, init){
            try {
              if (typeof input === 'string' && input.charAt(0) === '/') input = base + input;
              else if (input && typeof input === 'object' && input.url && input.url.charAt(0) === '/') input = new Request(base + input.url, input);
            } catch(e) {}
            return origFetch.call(this, input, init);
          };
          var XHR = window.XMLHttpRequest;
          var oOpen = XHR.prototype.open;
          XHR.prototype.open = function(method, url){
            try {
              if (typeof url === 'string' && url.charAt(0) === '/') arguments[1] = base + url;
            } catch(e) {}
            return oOpen.apply(this, arguments);
          };
          var OrigWS = window.WebSocket;
          function PatchedWS(url, protocols){
            try {
              if (typeof url === 'string' && url.indexOf('/ws/') !== -1) {
                url = url.replace(/^wss?:\/\/[^\/]+/, wsBase);
              }
            } catch(e) {}
            return protocols === undefined ? new OrigWS(url) : new OrigWS(url, protocols);
          }
          PatchedWS.prototype = OrigWS.prototype;
          PatchedWS.CONNECTING = 0; PatchedWS.OPEN = 1; PatchedWS.CLOSING = 2; PatchedWS.CLOSED = 3;
          Object.defineProperty(PatchedWS, 'name', { value: 'WebSocket' });
          window.WebSocket = PatchedWS;
        })();
    """.trimIndent()

    private fun jsonString(s: String): String =
        "'" + s.replace("\\", "\\\\").replace("'", "\\'").replace("\n", "\\n") + "'"

    companion object {
        private const val ASSET_DOMAIN = "appassets.androidplatform.net"
        private const val START_URL = "https://appassets.androidplatform.net/www/index.html"
        private const val KEY_BACKEND = "backend_url"
    }
}
