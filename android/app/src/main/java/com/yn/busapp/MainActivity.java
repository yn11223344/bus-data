package com.yn.busapp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** 光联厂车 · WebView 外壳(加载线上页面,自动跟随数据更新) */
public class MainActivity extends Activity {

    private static final String APP_URL = "https://yn11223344.github.io/bus-data/";

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setSupportMultipleWindows(false);
        web.setWebViewClient(new WebViewClient() {
            /** 页面里的 tel: / mailto: 等交给系统处理,不要当成网页去加载(否则会白屏) */
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleUrl(url);
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) {
                return handleUrl(req.getUrl() == null ? null : req.getUrl().toString());
            }
        });
        setContentView(web);
        web.loadUrl(APP_URL);
    }

    private boolean handleUrl(String url) {
        if (url == null || url.isEmpty() || url.equals("about:blank")) return true;
        if (url.startsWith("http://") || url.startsWith("https://")) return false;  // 普通网页照常加载
        try {
            Intent i;
            if (url.startsWith("tel:")) i = new Intent(Intent.ACTION_DIAL, Uri.parse(url));
            else if (url.startsWith("mailto:")) i = new Intent(Intent.ACTION_SENDTO, Uri.parse(url));
            else if (url.startsWith("sms:")) i = new Intent(Intent.ACTION_SENDTO, Uri.parse(url));
            else i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        } catch (Exception e) {
            // 手机上没有能处理的应用:忽略,保持当前页面
        }
        return true;
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
