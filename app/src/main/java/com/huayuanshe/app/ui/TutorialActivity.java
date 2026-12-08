package com.huayuanshe.app.ui;

import a0.c;
import android.os.Bundle;
import android.webkit.WebView;
import f.n;
import z.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class TutorialActivity extends n {
    @Override // androidx.fragment.app.v, androidx.activity.m, z.j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("软件教程 · 华缘社 4.9.71");
        WebView webView = new WebView(this);
        Object obj = e.f12568a;
        webView.setBackgroundColor(c.a(this, 2131099684));
        webView.getSettings().setJavaScriptEnabled(false);
        webView.getSettings().setAllowFileAccess(true);
        setContentView(webView);
        webView.loadUrl("file:///android_asset/tutorial.html");
    }
}
