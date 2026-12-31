package com.farazdev.tasbeehcounter;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;

import com.startapp.sdk.ads.banner.Banner;
import com.startapp.sdk.ads.banner.BannerListener;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.StartAppSDK;

public class MainActivity extends Activity {

    private static final String STARTIO_APP_ID = "211983182";

    private WebView webView;
    private LinearLayout adContainer;
    private Banner startAppBanner;
    private boolean volumeCountEnabled = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Sirf Banner chalane ke liye Return + Splash (full-screen) ads OFF
        StartAppSDK.init(this, STARTIO_APP_ID, false);
        StartAppAd.disableSplash();

        // Sirf test karne ke liye neeche wali line se // hata dena.
        // Release APK (Uptodown / GitHub Release) se pehle // wapas laga dena!
        // StartAppSDK.setTestAdsEnabled(true);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#050706"));
        root.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.parseColor("#050706"));
        LinearLayout.LayoutParams webParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
        );
        webView.setLayoutParams(webParams);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setDatabaseEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);

        webView.addJavascriptInterface(new AndroidBridge(), "AndroidBridge");
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url != null && (url.startsWith("http://") || url.startsWith("https://") || url.startsWith("mailto:"))) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
                return false;
            }
        });

        webView.loadUrl("file:///android_asset/index.html");

        // Banner container: WRAP_CONTENT taake Start.io banner ko poori width/height mile
        adContainer = new LinearLayout(this);
        adContainer.setOrientation(LinearLayout.VERTICAL);
        adContainer.setGravity(Gravity.CENTER);
        adContainer.setBackgroundColor(Color.parseColor("#050706"));
        adContainer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        startAppBanner = new Banner(this, new BannerListener() {
            @Override
            public void onReceiveAd(View view) {
                runOnUiThread(() -> {
                    if (startAppBanner != null) {
                        startAppBanner.showBanner();
                    }
                });
            }

            @Override
            public void onFailedToReceiveAd(View view) {}

            @Override
            public void onImpression(View view) {}

            @Override
            public void onClick(View view) {}
        });

        startAppBanner.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        adContainer.addView(startAppBanner);

        root.addView(webView);
        root.addView(adContainer);
        setContentView(root);

        // Explicitly load 320x50 banner
        startAppBanner.loadAd(320, 50);
    }

    public class AndroidBridge {
        @JavascriptInterface
        public void setVolumeCount(boolean enabled) {
            volumeCountEnabled = enabled;
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (volumeCountEnabled && (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN)) {
            if (webView != null) {
                webView.evaluateJavascript("if (typeof doTap === 'function') { doTap(); }", null);
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
