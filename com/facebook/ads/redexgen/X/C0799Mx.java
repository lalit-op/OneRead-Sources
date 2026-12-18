package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0799Mx extends WebViewClient {
    public static byte[] A04;
    public WeakReference<InterfaceC0797Mv> A00 = new WeakReference<>(null);
    public final WeakReference<C1059Xc> A01;
    public final WeakReference<InterfaceC0796Mu> A02;
    public final WeakReference<C0793Mr> A03;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Field.AUTONUM, Field.IMPORT, Field.INCLUDETEXT, 74, Field.TOA, 15, Field.IMPORT, Field.SECTION, Field.AUTONUM, Field.INCLUDEPICTURE, 64, Field.FILLIN, Field.AUTONUMOUT, Field.PAGEREF, Field.FILLIN, 41, 58, Field.GLOSSARY, 60, Field.GLOSSARY, 58, Field.BARCODE, Field.MACROBUTTON, 64, Field.AUTONUM, Field.INCLUDETEXT, Field.SECTION, 59, Field.AUTONUM, 0, 59, 64, Field.FORMTEXT, Field.IMPORT, 64, Field.FORMTEXT, 0, Field.MACROBUTTON, Field.AUTONUMLGL, Field.FORMTEXT, 59, Field.SECTION, 64, 0, Field.DATA, Field.NUMWORDS, 23, 41, 9, 22, 12, 26, 23, 17, 12, -42, 17, 22, Field.NUMCHARS, 13, 22, Field.NUMCHARS, -42, 11, 9, Field.NUMCHARS, 13, 15, 23, 26, 33, -42, -22, -6, -9, -1, -5, -23, -22, -12, -19, 7, 23, 20, Field.NUMCHARS, 24, 10, 23, 4, 11, 6, 17, 17, 7, 6, 8, 16, 4, 26, 23, 17, -54, -57, -38, -57, Field.EQ, Field.AUTONUM, 60, Field.DDE, Field.AUTONUM, 60, -36, -39, -45, -95, -121, -30, -48, -51, -54, -31, -44, -48, -30};
    }

    public C0799Mx(WeakReference<C1059Xc> weakReference, WeakReference<InterfaceC0796Mu> weakReference2, WeakReference<C0793Mr> weakReference3) {
        this.A01 = weakReference;
        this.A02 = weakReference2;
        this.A03 = weakReference3;
    }

    private void A02(String str, C1059Xc c1059Xc) {
        c1059Xc.A07().A9C(A00(11, 11, 101), C04347s.A09, new C04357t(A00(111, 5, 6) + str));
    }

    @SuppressLint({"CatchGeneralException"})
    private boolean A03(WebView webView, String str) {
        Intent intent;
        String strA00 = A00(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 8, 10);
        C1059Xc c1059Xc = this.A01.get();
        if (c1059Xc == null) {
            return false;
        }
        if (C0947Sq.A0A && (TextUtils.isEmpty(str) || A00(0, 11, ShapeTypes.ACCENT_BORDER_CALLOUT_3).equals(str))) {
            return true;
        }
        try {
            Uri uri = KT.A00(str);
            String scheme = uri.getScheme();
            try {
                boolean zA0w = IK.A0w(c1059Xc);
                String strA01 = A00(48, 33, 71);
                String strA02 = A00(22, 26, ShapeTypes.BORDER_CALLOUT_3);
                String strA03 = A00(105, 6, 103);
                if (zA0w) {
                    if (!C0947Sq.A0D.contains(scheme) && !A00(101, 4, 5).equals(scheme)) {
                        if (strA03.equalsIgnoreCase(scheme)) {
                            intent = Intent.parseUri(str, 1);
                            intent.setComponent(null);
                            intent.setSelector(null);
                        } else {
                            intent = new Intent(strA02, uri);
                        }
                        intent.addCategory(strA01);
                        if (Build.VERSION.SDK_INT >= 30) {
                            intent.setFlags(268436480);
                        } else {
                            intent.setFlags(268435456);
                        }
                        try {
                            if (!KG.A0B(c1059Xc, intent)) {
                                A02(str, c1059Xc);
                            }
                            return true;
                        } catch (KE unused) {
                            if (strA03.equals(scheme)) {
                                String stringExtra = intent.getStringExtra(A00(81, 20, 68));
                                if (!TextUtils.isEmpty(stringExtra)) {
                                    if (!KG.A0B(c1059Xc, new Intent(strA02, KT.A00(stringExtra)))) {
                                        A02(str, c1059Xc);
                                    }
                                    return true;
                                }
                            }
                            C04357t c04357t = new C04357t(A00(111, 5, 6) + str);
                            c04357t.A03(1);
                            c1059Xc.A07().A9D(A00(11, 11, 101), C04347s.A06, c04357t);
                            return true;
                        }
                    }
                    return false;
                }
                if (C0947Sq.A0A && strA03.equalsIgnoreCase(scheme)) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    uri2.addCategory(strA01);
                    uri2.setComponent(null);
                    uri2.setSelector(null);
                    if (c1059Xc.getPackageManager().resolveActivity(uri2, 65536) != null && KG.A0B(c1059Xc, uri2)) {
                        webView.goBack();
                        return true;
                    }
                } else if ((C0947Sq.A0A && C0738Ko.A04(str)) || !C0947Sq.A0D.contains(scheme)) {
                    return KG.A0B(c1059Xc, new Intent(strA02, uri));
                }
                return false;
            } catch (Exception e4) {
                c1059Xc.A07().A9D(strA00, C04347s.A2a, new C04357t(e4));
                c1059Xc.A0E().A8R(e4.toString());
            }
        } catch (SecurityException e10) {
            c1059Xc.A07().A9D(strA00, C04347s.A2a, new C04357t(e10));
            return true;
        }
    }

    public final void A04(WeakReference<InterfaceC0797Mv> weakReference) {
        this.A00 = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C0793Mr timingLogger = this.A03.get();
        if (timingLogger != null) {
            timingLogger.A03();
        }
        InterfaceC0796Mu interfaceC0796Mu = this.A02.get();
        if (interfaceC0796Mu != null) {
            interfaceC0796Mu.ABt(str);
        }
        InterfaceC0797Mv interfaceC0797Mv = this.A00.get();
        if (interfaceC0797Mv != null) {
            interfaceC0797Mv.AAM(webView.canGoBack());
            interfaceC0797Mv.AB2(webView.canGoForward());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC0796Mu listener = this.A02.get();
        if (listener != null) {
            listener.ABv(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        C1059Xc c1059Xc = this.A01.get();
        if (c1059Xc != null) {
            StringBuilder sb2 = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            sb2.append(strA00);
            sb2.append(str);
            String errorMessage = C0738Ko.A01(i10, sb2.toString(), strA00 + str2);
            c1059Xc.A0E().A8O(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C1059Xc c1059Xc = this.A01.get();
        if (c1059Xc != null) {
            int errorCode = webResourceError.getErrorCode();
            StringBuilder sb2 = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            sb2.append(strA00);
            sb2.append((Object) webResourceError.getDescription());
            String errorMessage = C0738Ko.A01(errorCode, sb2.toString(), strA00 + webResourceRequest.getUrl());
            c1059Xc.A0E().A8O(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C1059Xc context = this.A01.get();
        if (context != null) {
            context.A0E().A8P();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C1059Xc context = this.A01.get();
        if (context != null) {
            context.A0E().A8Q();
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        N0.A02(C04347s.A2b);
        InterfaceC0796Mu listener = this.A02.get();
        if (listener != null) {
            listener.ACK();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return A03(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return A03(webView, str);
    }
}
