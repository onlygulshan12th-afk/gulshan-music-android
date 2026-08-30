package com.gulshan.music;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public final class WebViewHolder {
    public static final String HOME_URL = "https://gulshan-music.vercel.app/";
    private static WebView webView;
    private static MutableContextWrapper wrapper;

    private WebViewHolder() {}

    public static synchronized WebView obtain(Context context) {
        if (webView == null) {
            wrapper = new MutableContextWrapper(context);
            webView = new WebView(wrapper);
            configure(webView);
            webView.loadUrl(HOME_URL);
        } else {
            wrapper.setBaseContext(context);
            detach();
        }
        return webView;
    }

    public static synchronized void moveToApplicationContext(Context context) {
        detach();
        if (wrapper != null) wrapper.setBaseContext(context.getApplicationContext());
    }

    private static void configure(WebView wv) {
        WebSettings s = wv.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
        wv.setWebViewClient(new WebViewClient());
        wv.setWebChromeClient(new WebChromeClient());
        wv.setBackgroundColor(0xFF050507);
    }

    public static synchronized void detach() {
        if (webView != null && webView.getParent() instanceof ViewGroup) {
            ((ViewGroup) webView.getParent()).removeView(webView);
        }
    }

    public static void togglePlayback() {
        evaluate("(function(){var a=document.querySelector('audio');if(!a)return; if(a.paused){a.play().catch(function(){});}else{a.pause();}})();");
    }

    public static void stopPlayback() {
        evaluate("(function(){document.querySelectorAll('audio').forEach(function(a){a.pause();});})();");
    }

    private static void evaluate(final String js) {
        new Handler(Looper.getMainLooper()).post(() -> {
            synchronized (WebViewHolder.class) {
                if (webView != null) webView.evaluateJavascript(js, null);
            }
        });
    }

    public static synchronized boolean canGoBack() {
        return webView != null && webView.canGoBack();
    }

    public static synchronized void goBack() {
        if (webView != null) webView.goBack();
    }

    public static synchronized void destroy() {
        detach();
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
        }
        webView = null;
        wrapper = null;
    }
}
