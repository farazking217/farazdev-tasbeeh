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
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;

public class MainActivity extends Activity {

        private static final String TEST_BANNER_AD_UNIT_ID = "ca-app-pub-5007443391629716/9978644243";

    private WebView webView;
    private AdView adView;
    private FrameLayout adContainer;
    private volatile boolean volumeCountEnabled = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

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
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);

        webView.addJavascriptInterface(new Bridge(), "AndroidBridge");
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri != null ? uri.getScheme() : "";
                if ("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme) || "mailto".equalsIgnoreCase(scheme)) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                        startActivity(intent);
                        return true;
                    } catch (Exception ignored) {
                        return true;
                    }
                }
                return false;
            }
        });
        webView.loadUrl("file:///android_asset/index.html");

        adContainer = new FrameLayout(this);
        adContainer.setBackgroundColor(Color.parseColor("#050706"));
        adContainer.setVisibility(View.GONE);
        LinearLayout.LayoutParams adContainerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        adContainer.setLayoutParams(adContainerParams);

        root.addView(webView);
        root.addView(adContainer);
        setContentView(root);

        initBannerAd();
    }

    private void initBannerAd() {
        try {
            MobileAds.initialize(this, status -> runOnUiThread(this::loadBannerAd));
        } catch (Exception ignored) {
            adContainer.setVisibility(View.GONE);
        }
    }

    private void loadBannerAd() {
        try {
            adView = new AdView(this);
            adView.setAdUnitId(TEST_BANNER_AD_UNIT_ID);
            adView.setAdSize(AdSize.BANNER);

            FrameLayout.LayoutParams adParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.CENTER_HORIZONTAL
            );
            adView.setLayoutParams(adParams);

            adView.setAdListener(new AdListener() {
                @Override
                public void onAdLoaded() {
                    if (adContainer.getVisibility() != View.VISIBLE) {
                        adContainer.setAlpha(0f);
                        adContainer.setVisibility(View.VISIBLE);
                        adContainer.animate().alpha(1f).setDuration(260).start();
                    }
                }

                @Override
                public void onAdFailedToLoad(LoadAdError adError) {
                    adContainer.setVisibility(View.GONE);
                }
            });

            adContainer.removeAllViews();
            adContainer.addView(adView);
            adView.loadAd(new AdRequest.Builder().build());
        } catch (Exception ignored) {
            adContainer.setVisibility(View.GONE);
        }
    }

    public class Bridge {
        @JavascriptInterface
        public void setVolumeCount(boolean enabled) {
            volumeCountEnabled = enabled;
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (volumeCountEnabled &&
                (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN)) {
            if (webView != null) {
                webView.evaluateJavascript("if (window.tasbeehVolumeTap) window.tasbeehVolumeTap();", null);
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    protected void onPause() {
        if (adView != null) adView.pause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adView != null) adView.resume();
    }

    @Override
    protected void onDestroy() {
        if (adView != null) {
            adView.destroy();
            adView = null;
        }
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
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
