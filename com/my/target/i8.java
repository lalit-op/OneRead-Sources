package com.my.target;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes2.dex */
public final class i8 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f9249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9250c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9251e;

    public interface a {
        void a(int i10, String str, String str2);

        void a(String str);
    }

    public static final class b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strMessage = consoleMessage.message();
            c9.a("JS Console Message at line " + consoleMessage.lineNumber() + ": " + strMessage);
            return false;
        }
    }

    public final class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            i8 i8Var = i8.this;
            if (i8Var.f9250c) {
                return;
            }
            i8Var.f9250c = true;
            c9.a("ShoppableWebView$MyWebViewClient: page loaded");
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            c9.a("ShoppableWebView$MyWebViewClient: page started");
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            c9.a("ShoppableWebView$MyWebViewClient: load failed, error - " + i10 + ", description - " + str + ", url - " + str2);
            super.onReceivedError(webView, i10, str, str2);
            a aVar = i8.this.f9249b;
            if (aVar != null) {
                aVar.a(i10, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            CharSequence description = webResourceError.getDescription();
            String string = description != null ? description.toString() : null;
            int errorCode = webResourceError.getErrorCode();
            String string2 = webResourceRequest.getUrl().toString();
            c9.a("ShoppableWebView$MyWebViewClient: load failed, error - " + errorCode + ", description - " + string + ", url - " + string2);
            a aVar = i8.this.f9249b;
            if (aVar != null) {
                aVar.a(errorCode, string, string2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f10, float f11) {
            super.onScaleChanged(webView, f10, f11);
            c9.a("ShoppableWebView$MyWebViewClient: new scale - " + f11 + ", old scale - " + f10);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            if (!i8.this.d || (url = webResourceRequest.getUrl()) == null) {
                return true;
            }
            i8.this.b(url.toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            i8 i8Var = i8.this;
            if (i8Var.d && str != null) {
                i8Var.b(str);
            }
            return true;
        }
    }

    @SuppressLint({"ClickableViewAccessibility", "SetJavaScriptEnabled"})
    public i8(Context context) {
        super(context);
        this.f9251e = 0L;
        b bVar = new b();
        c cVar = new c();
        new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener()).setIsLongpressEnabled(false);
        setOnTouchListener(new h.k(this, 2));
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setWebViewBackgroundColor(-16777216);
        WebSettings settings = getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setSupportZoom(false);
            settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        setWebChromeClient(bVar);
        setWebViewClient(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9251e = Long.MAX_VALUE;
            c9.a("ShoppableWebView: action down");
        } else {
            if (action == 1) {
                this.f9251e = System.currentTimeMillis();
                c9.a("ShoppableWebView: action up");
                this.d = true;
                return false;
            }
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
                this.f9251e = System.currentTimeMillis();
                c9.a("ShoppableWebView: action cancel");
                return false;
            }
            c9.a("ShoppableWebView: action move");
            this.f9251e = Long.MAX_VALUE;
            float x = motionEvent.getX();
            float y7 = motionEvent.getY();
            if (x < 0.0f || x > view.getWidth() || y7 < 0.0f || y7 > view.getHeight()) {
                return false;
            }
        }
        onTouchEvent(motionEvent);
        return false;
    }

    public void b(String str) {
        this.d = false;
        a aVar = this.f9249b;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public long getAndResetInteractionEnd() {
        long j10 = this.f9251e;
        this.f9251e = 0L;
        return j10;
    }

    @Override // com.my.target.d0, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    public void setListener(a aVar) {
        this.f9249b = aVar;
    }
}
