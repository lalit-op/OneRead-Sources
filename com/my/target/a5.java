package com.my.target;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.URI;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebViewClient f8772b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f8773c;
    public f5 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8775f;

    public interface b {
        void a(a5 a5Var, WebView webView);

        void a(boolean z10);

        boolean a(float f10, float f11);

        boolean a(int i10, int i11, int i12, int i13, boolean z10, int i14);

        boolean a(Uri uri);

        boolean a(ConsoleMessage consoleMessage, a5 a5Var);

        boolean a(String str);

        boolean a(String str, JsResult jsResult);

        boolean a(boolean z10, c5 c5Var);

        void b(Uri uri);

        void c();

        void d();

        boolean f();

        void g();
    }

    public class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            a5.this.b();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            c9.a("MraidBridge: Error - " + str);
            super.onReceivedError(webView, i10, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            a5.this.a(webResourceRequest.getUrl());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            a5.this.a(Uri.parse(str));
            return true;
        }
    }

    @SuppressLint({"RtlHardcoded"})
    public static class d {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:29:0x0058  */
        public static int a(String str) {
            byte b10;
            if (str == null) {
                return 53;
            }
            switch (str) {
                case "center":
                    b10 = 1;
                    break;
                case "top-right":
                    b10 = 6;
                    break;
                case "top-left":
                    b10 = 0;
                    break;
                case "bottom-left":
                    b10 = 2;
                    break;
                case "bottom-right":
                    b10 = 3;
                    break;
                case "bottom-center":
                    b10 = 5;
                    break;
                case "top-center":
                    b10 = 4;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                return 51;
            }
            if (b10 == 1) {
                return 17;
            }
            if (b10 == 2) {
                return 83;
            }
            if (b10 == 3) {
                return 85;
            }
            if (b10 != 4) {
                return b10 != 5 ? 53 : 81;
            }
            return 49;
        }
    }

    public class e extends WebChromeClient {
        public e() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            c9.a("MraidBridge: JS console message - " + consoleMessage.message() + " - at line " + consoleMessage.lineNumber());
            return a5.this.f8773c != null ? a5.this.f8773c.a(consoleMessage, a5.this) : super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return a5.this.f8773c != null ? a5.this.f8773c.a(str2, jsResult) : super.onJsAlert(webView, str, str2, jsResult);
        }
    }

    public class f implements f5.a {
        public f() {
        }

        @Override // com.my.target.f5.a
        public void a(boolean z10) {
            if (a5.this.f8773c != null) {
                a5.this.f8773c.a(z10);
            }
        }

        @Override // com.my.target.f5.a
        public void c() {
            if (a5.this.f8773c != null) {
                a5.this.f8773c.c();
            }
        }
    }

    public a5(String str) {
        this.f8771a = str;
    }

    public static a5 b(String str) {
        return new a5(str);
    }

    public final String a(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    public void a() {
        this.d = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    public void a(Uri uri) {
        b bVar;
        JSONObject jSONObject;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if ("mytarget".equals(scheme)) {
            if ("onloadmraidjs".equals(host)) {
                c9.a("MraidBridge: JS call onLoad");
            }
            c9.a("MraidBridge: Got mytarget scheme - " + uri);
            return;
        }
        if (!"mraid".equals(scheme)) {
            try {
                new URI(uri.toString());
                f5 f5Var = this.d;
                if (f5Var == null || !f5Var.g() || (bVar = this.f8773c) == null) {
                    return;
                }
                bVar.b(uri);
                return;
            } catch (Throwable unused) {
                c9.a("MraidBridge: Invalid MRAID URL - " + uri);
                a("", "Mraid command sent an invalid URL");
                return;
            }
        }
        if (host.contains(",")) {
            host = host.substring(0, host.indexOf(",")).trim();
        }
        c9.a("MraidBridge: Got mraid command - " + uri);
        String string = uri.toString();
        b5 b5Var = new b5(host, this.f8771a);
        c(b5Var.toString());
        int iIndexOf = string.indexOf("{");
        int iLastIndexOf = string.lastIndexOf("}") + 1;
        if (iIndexOf < 0 || iLastIndexOf <= 0 || iIndexOf >= iLastIndexOf) {
            jSONObject = null;
        } else {
            try {
                if (iLastIndexOf <= string.length()) {
                    jSONObject = new JSONObject(string.substring(iIndexOf, iLastIndexOf));
                } else {
                    jSONObject = null;
                }
            } catch (Throwable th2) {
                a(b5Var.toString(), th2.getMessage());
                return;
            }
        }
        a(b5Var, jSONObject);
    }

    public void a(b bVar) {
        this.f8773c = bVar;
    }

    public void a(e5 e5Var) {
        a("mraidbridge.setScreenSize(" + b(e5Var.d()) + ");window.mraidbridge.setMaxSize(" + b(e5Var.c()) + ");window.mraidbridge.setCurrentPosition(" + a(e5Var.a()) + ");window.mraidbridge.setDefaultPosition(" + a(e5Var.b()) + ")");
        StringBuilder sb2 = new StringBuilder("mraidbridge.fireSizeChangeEvent(");
        sb2.append(b(e5Var.a()));
        sb2.append(")");
        a(sb2.toString());
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void a(f5 f5Var) {
        this.d = f5Var;
        WebSettings settings = f5Var.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            if ("interstitial".equals(this.f8771a)) {
                settings.setMediaPlaybackRequiresUserGesture(false);
            }
        }
        this.d.setScrollContainer(false);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setHorizontalScrollBarEnabled(false);
        this.d.setWebViewClient(this.f8772b);
        this.d.setWebChromeClient(new e());
        this.d.setVisibilityChangedListener(new f());
    }

    public final void a(String str) {
        if (this.d == null) {
            c9.a("MraidBridge: Attempted to inject Javascript into MRAID WebView while was not attached - \n\t" + str);
            return;
        }
        String strI = androidx.appcompat.widget.wps.fc.codec.a.i("javascript:window.", str, ";");
        c9.a("MraidBridge: Injecting Javascript into MRAID WebView " + hashCode() + " - " + strI);
        this.d.a(strI);
    }

    public void a(String str, String str2) {
        a("mraidbridge.fireErrorEvent(" + JSONObject.quote(str2) + ", " + JSONObject.quote(str) + ")");
    }

    public void a(ArrayList<String> arrayList) {
        a("mraidbridge.setSupports(" + TextUtils.join(",", arrayList) + ")");
    }

    public void a(boolean z10) {
        if (z10 != this.f8775f) {
            a("mraidbridge.setIsViewable(" + z10 + ")");
        }
        this.f8775f = z10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean a(b5 b5Var, JSONObject jSONObject) throws JSONException {
        f5 f5Var;
        String string = b5Var.toString();
        if (b5Var.f8817a && (f5Var = this.d) != null && !f5Var.g()) {
            a(string, "Cannot execute this command unless the user clicks");
            return false;
        }
        if (this.f8773c == null) {
            a(string, "Invalid state to execute this command");
            return false;
        }
        if (this.d == null) {
            a(string, "The current WebView is being destroyed");
            return false;
        }
        string.getClass();
        switch (string) {
            case "vpaidInit":
                this.f8773c.g();
                return true;
            case "playVideo":
                c9.a("MraidBridge: playVideo is currently unsupported");
                return false;
            case "expand":
                return this.f8773c.a(jSONObject != null ? Uri.parse(jSONObject.getString("url")) : null);
            case "resize":
                return this.f8773c.f();
            case "createCalendarEvent":
                c9.a("MraidBridge: createCalendarEvent is currently unsupported");
                return false;
            case "":
                a(string, "Unspecified MRAID Javascript command");
                return false;
            case "open":
                if (jSONObject == null) {
                    a(string, "open params cannot be null");
                    return false;
                }
                this.f8773c.b(Uri.parse(jSONObject.getString("url")));
                return true;
            case "close":
                this.f8773c.d();
                return true;
            case "setOrientationProperties":
                if (jSONObject == null) {
                    a(string, "setOrientationProperties params cannot be null");
                    return false;
                }
                boolean z10 = jSONObject.getBoolean("allowOrientationChange");
                String string2 = jSONObject.getString("forceOrientation");
                c5 c5VarA = c5.a(string2);
                if (c5VarA != null) {
                    return this.f8773c.a(z10, c5VarA);
                }
                a(string, "wrong orientation " + string2);
                return false;
            case "storePicture":
                c9.a("MraidBridge: storePicture is currently unsupported");
                return false;
            case "setResizeProperties":
                if (jSONObject != null) {
                    return this.f8773c.a(jSONObject.getInt("width"), jSONObject.getInt("height"), jSONObject.getInt("offsetX"), jSONObject.getInt("offsetY"), jSONObject.optBoolean("allowOffscreen", false), d.a(jSONObject.optString("customClosePosition")));
                }
                a(string, "setResizeProperties params cannot be null");
                return false;
            case "vpaidEvent":
                if (jSONObject != null) {
                    return this.f8773c.a(jSONObject.getString("event"));
                }
                a(string, "vpaidEvent params cannot be null");
                return false;
            case "playheadEvent":
                if (jSONObject != null) {
                    return this.f8773c.a((float) jSONObject.getDouble("remain"), (float) jSONObject.getDouble("duration"));
                }
                a(string, "playheadEvent params cannot be null");
                return false;
            default:
                return true;
        }
    }

    public final String b(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    public final void b() {
        if (this.f8774e) {
            return;
        }
        this.f8774e = true;
        b bVar = this.f8773c;
        if (bVar != null) {
            bVar.a(this, this.d.getWebView());
        }
    }

    public final void c(String str) {
        a("mraidbridge.nativeComplete(" + JSONObject.quote(str) + ")");
    }

    public boolean c() {
        f5 f5Var = this.d;
        return f5Var != null && f5Var.h();
    }

    public void d() {
        a("mraidbridge.fireReadyEvent()");
    }

    public void d(String str) {
        a("mraidbridge.setPlacementType(" + JSONObject.quote(str) + ")");
    }

    public void e(String str) {
        a("mraidbridge.setState(" + JSONObject.quote(str) + ")");
    }

    public void f(String str) {
        f5 f5Var = this.d;
        if (f5Var == null) {
            c9.a("MraidBridge: MRAID bridge called setContentHtml before WebView was attached");
        } else {
            this.f8774e = false;
            f5Var.a("https://ad.mail.ru/", str, "text/html", "UTF-8", null);
        }
    }
}
