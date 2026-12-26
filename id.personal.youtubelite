package id.personal.youtubelite

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.WHITE)

        val header = LinearLayout(this)
        header.setPadding(16, 12, 16, 12)
        header.gravity = Gravity.CENTER_VERTICAL
        header.setBackgroundColor(Color.BLACK)

        val title = TextView(this)
        title.text = "▶ YT PERSONAL"
        title.textSize = 20f
        title.setTextColor(Color.WHITE)

        header.addView(title)

        val home = Button(this)
        home.text = "Beranda"

        header.addView(home)

        webView = WebView(this)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.mediaPlaybackRequiresUserGesture = true

        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()

        home.setOnClickListener {
            webView.loadUrl("https://m.youtube.com/")
        }

        layout.addView(header)
        layout.addView(
            webView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(layout)

        webView.loadUrl("https://m.youtube.com/")
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
