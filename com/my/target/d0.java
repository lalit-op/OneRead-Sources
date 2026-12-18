package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class d0 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebView f8932a;

    public d0(Context context) {
        super(context);
        try {
            WebView webView = new WebView(a(context));
            this.f8932a = webView;
            webView.clearCache(true);
            addView(this.f8932a);
        } catch (Throwable th2) {
            c9.b("BaseWebView: Webview cannot be initialized, ad will not work properly - " + th2.getMessage());
            th2.printStackTrace();
        }
    }

    public static Context a(Context context) {
        return Build.VERSION.SDK_INT < 23 ? context.createConfigurationContext(new Configuration()) : context;
    }

    public static void a(Throwable th2) {
        c9.b("BaseWebView: WebView fail - " + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.destroy();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void a(int i10) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        if (i10 > 0) {
            z.a(new a.h(this, 12), i10);
            return;
        }
        try {
            webView.destroy();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void a(String str) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.loadUrl(str);
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public boolean a() {
        try {
            WebView webView = this.f8932a;
            return webView != null && webView.canGoBack();
        } catch (Throwable th2) {
            a(th2);
            return false;
        }
    }

    public void b() {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.goBack();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void d() {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.onPause();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void e() {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.onResume();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void f() {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.stopLoading();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public WebSettings getSettings() {
        try {
            WebView webView = this.f8932a;
            if (webView == null) {
                return null;
            }
            return webView.getSettings();
        } catch (Throwable th2) {
            a(th2);
            return null;
        }
    }

    public String getUrl() {
        try {
            WebView webView = this.f8932a;
            if (webView == null) {
                return null;
            }
            return webView.getUrl();
        } catch (Throwable th2) {
            a(th2);
            return null;
        }
    }

    public WebView getWebView() {
        return this.f8932a;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        webView.layout(0, 0, i12 - i10, i13 - i11);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        WebView webView = this.f8932a;
        if (webView == null) {
            setMeasuredDimension(0, 0);
        } else {
            webView.measure(i10, i11);
            setMeasuredDimension(this.f8932a.getMeasuredWidth(), this.f8932a.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean z10) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        webView.setHorizontalScrollBarEnabled(z10);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        webView.setOnTouchListener(onTouchListener);
    }

    @Override // android.view.View
    public void setScrollContainer(boolean z10) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        webView.setScrollContainer(z10);
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z10) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        webView.setVerticalScrollBarEnabled(z10);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.setWebChromeClient(webChromeClient);
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public void setWebViewBackgroundColor(int i10) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        webView.setBackgroundColor(i10);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        WebView webView = this.f8932a;
        if (webView == null) {
            return;
        }
        try {
            webView.setWebViewClient(webViewClient);
        } catch (Throwable th2) {
            a(th2);
        }
    }
}
