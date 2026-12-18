package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N5 extends WebViewClient {
    public static byte[] A0B;
    public static String[] A0C = {"dutFbLT0SJ7F8tp2omMpyLiOAYVHs", "eQZAVGISCoayl61p0XGnY6zF77MwgQ", "oGFUl4XXjxY0ysGh9uHTM5Bs0jmGzYfS", "nw1FzUJk4sGWtK2y2h7dLK31U1IoYOTN", "MQohGS04hBsrr", "rz5lEB2hDVgjaI0SM6Y5mQ12Lmz2ba", "Gakm8d7sZsS0Gn2hVSl3GYNL92Z8TRo6", "Ty7sQNcmLenaFb4R0BQbvtPuiVx7Fgst"};
    public Date A00;
    public boolean A01 = false;
    public final C1059Xc A02;
    public final WeakReference<C0938Sh> A03;
    public final WeakReference<N3> A04;
    public final WeakReference<AtomicBoolean> A05;
    public final WeakReference<LD> A06;
    public final WeakReference<QA> A07;
    public final AtomicInteger A08;
    public final AtomicReference<String> A09;
    public final boolean A0A;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0B = new byte[]{Field.BIDIOUTLINE, 126, 124, 119, 122, Field.GOTOBUTTON, Field.BIDIOUTLINE, 112, 113, 107, 109, 112, 115, Field.FORMDROPDOWN, 114, 121, 126, 114, 115, Field.IMPORT, 4, 19, 30, 7, 19, 6, Field.NUMWORDS, Field.NUMCHARS, 21, 82, Field.FILLIN, 32, 59, 82, 34, 19, 6, 26, 82, 20, 29, 0, 82, Field.AUTONUMOUT, Field.NUMWORDS, 30, 23, 82, Field.MACROBUTTON, 17, 17, 23, 1, 1, 82, Field.FORMCHECKBOX, 122, 118, 112, 99, 34, 102, 99, 118, 99, 56, 34, Field.AUTONUMLGL, 41, 41, Field.DDE, Field.ADDRESSBLOCK, 56, 15, 15, 18, 15, Field.AUTONUMLGL, 14, 19, 1, 6, 5, 64, Field.GOTOBUTTON, 5, 17, 21, 5, 19, 20, 64, 6, 15, 18, 64, Field.ASK, 9, 12, 5, 64, 33, 3, 3, 5, 19, 19, 64, Field.EQ, 10, 23, 5, 2, 1, Field.INCLUDETEXT, Field.AUTONUM, 1, 21, 17, 1, 23, 16, Field.INCLUDETEXT, 2, 11, 22, Field.INCLUDETEXT, 34, 13, 8, 1, Field.INCLUDETEXT, Field.PAGEREF, 7, 7, 1, 23, 23, Field.INCLUDETEXT, 0, 1, 10, 13, 1, 0, 98, 99, 104, 111, 99, 98, Field.AUTOTEXTLIST, 115, 116, 111, Field.AUTOTEXTLIST, 118, 103, 114, 110, 33, Field.AUTONUM, Field.AUTONUM, 43, Field.AUTONUM, Field.NUMWORDS, Field.FILLIN, 43, 32, 33, 16, 7, 7, 26, 7, 42, 17, 16, 6, 22, 7, Field.NUMCHARS, 5, 1, Field.NUMCHARS, 26, Field.NUMWORDS, Field.DATA, Field.GLOSSARY, 56, Field.FILLIN, Field.DDE, 33, 32, 96, Field.FILLIN, Field.DDE, 33, 126, 113, 116, 125, 99, 121, Field.DOCPROPERTY, 125, 111, 104, Field.DOCPROPERTY, 120, 111, 121, 101, 127, 120, 105, 111, Field.DOCPROPERTY, 111, 120, 120, 101, 120, 102, 101, 107, 110, 99, 100, 109, Field.DOCPROPERTY, 126, 99, 103, 111, Field.DOCPROPERTY, 99, 100, Field.DOCPROPERTY, 103, 99, 102, 102, 99, 121, 18, 25, 8, Field.FORMTEXT, Field.FORMTEXT, Field.SYMBOL, Field.DDEAUTO, Field.DDEAUTO, Field.QUOTE, Field.SYMBOL, Field.EQ, 44, Field.DATA, Field.PAGEREF, Field.QUOTE, Field.DDEAUTO, Field.SYMBOL, Field.GLOSSARY, 44, Field.MACROBUTTON, Field.GOTOBUTTON, Field.GLOSSARY, Field.SYMBOL, 2, 3, Field.SECTION, 31, 24, 3, 30, 9, 58, Field.DDE, Field.SYMBOL, 61, Field.DDE, 59, 60, 23, 33, 44, 29, 12, 17, 29, Field.FORMTEXT, 25, 5, 8, 0, 7, 6, 17, Field.NUMCHARS, 25, 20, Field.GLOSSARY, 0, 17, 4, 24, 29, 15, 8, Field.AUTONUMLGL, Field.NUMCHARS, 3, 15, 29};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0A(String str, List<String> list) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (lowerCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    static {
        A02();
    }

    public N5(C1059Xc c1059Xc, WeakReference<N3> weakReference, WeakReference<QA> weakReference2, WeakReference<LD> weakReference3, WeakReference<AtomicBoolean> checkAssetsByJavascriptBridge, WeakReference<C0938Sh> weakReference4, AtomicInteger atomicInteger, AtomicReference<String> requestId, boolean z10) {
        this.A02 = c1059Xc;
        this.A04 = weakReference;
        this.A07 = weakReference2;
        this.A06 = weakReference3;
        this.A05 = checkAssetsByJavascriptBridge;
        this.A03 = weakReference4;
        this.A08 = atomicInteger;
        this.A09 = requestId;
        this.A0A = z10;
    }

    @RequiresApi(api = 21)
    private WebResourceResponse A00() {
        return new WebResourceResponse(A01(286, 10, 35), StandardCharsets.UTF_8.name(), 403, A01(13, 6, 93), Collections.singletonMap(A01(0, 13, 85), A01(268, 8, 38)), new ByteArrayInputStream(A01(13, 6, 93).getBytes()));
    }

    private void A03(int i10, CharSequence charSequence, long j10) {
        JSONObject jSONObject = new JSONObject();
        boolean z10 = charSequence != null;
        try {
            jSONObject.put(A01(160, 10, 14), i10);
            jSONObject.put(A01(ShapeTypes.ACTION_BUTTON_DOCUMENT, 17, 63), charSequence);
            jSONObject.put(A01(202, 21, 64), z10);
            jSONObject.put(A01(223, 22, 64), j10);
            jSONObject.put(A01(276, 10, 2), this.A09.get());
        } catch (JSONException unused) {
        }
        this.A02.A07().A9C(A01(306, 8, 32), C04347s.A2c, new C04357t(AdErrorType.WEB_VIEW_FAILED_TO_LOAD.getDefaultErrorMessage(), A01(55, 12, 72) + jSONObject.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i10, @Nullable String str) {
        if (A01(245, 23, 54).equals(str)) {
            this.A02.A0E().AFz();
            return;
        }
        this.A02.A0E().AG0(i10, str);
        Date finishTime = new Date();
        long time = finishTime.getTime();
        Date finishTime2 = this.A00;
        A03(i10, str, time - finishTime2.getTime());
        if (this.A04.get() != null) {
            this.A04.get().AB0(i10, str);
        }
    }

    @RequiresApi(api = 21)
    private final void A05(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest.getUrl().toString().toLowerCase(Locale.US).contains(A01(ShapeTypes.CHART_PLUS, 11, 4))) {
            return;
        }
        this.A02.A0E().AG4(webResourceResponse.getStatusCode(), C0738Ko.A01(webResourceResponse.getStatusCode(), A01(67, 10, 55), A01(0, 0, 49) + webResourceRequest.getUrl()));
    }

    private void A07(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A01(ShapeTypes.FLOW_CHART_PUNCHED_TAPE, 15, 76), str);
            jSONObject.put(A01(296, 10, 58), str2);
            jSONObject.put(A01(276, 10, 2), this.A09.get());
        } catch (JSONException unused) {
        }
        C1059Xc c1059Xc = this.A02;
        if (c1059Xc != null) {
            c1059Xc.A07().A9C(A01(306, 8, 32), C04347s.A2Z, new C04357t(AdErrorType.WEB_VIEW_CACHE_FILE_WAS_DENIED.getDefaultErrorMessage(), A01(55, 12, 72) + jSONObject.toString()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    private boolean A08(Uri uri) {
        String scheme;
        String path = uri.getPath();
        String scheme2 = uri.getScheme();
        if (path == null || scheme2 == null) {
            scheme = A0C[7];
            if (scheme.charAt(29) != 'S') {
                A0C[2] = "yXDUwGubOAV6buqiBYARa4GXiUTiAdtJ";
                return true;
            }
        } else {
            String strA01 = A01(198, 4, 82);
            String path2 = A0C[4];
            if (path2.length() != 8) {
                A0C[6] = "e0NZ0IpncKNbspdHVbaE77hYKi1pXgCT";
                if (scheme2.equals(strA01)) {
                    if (BuildConfigApi.isDebug()) {
                        StringBuilder sb2 = new StringBuilder();
                        String path3 = A01(19, 36, 56);
                        sb2.append(path3);
                        sb2.append(path);
                        sb2.toString();
                    }
                    List<String> listA09 = C6M.A09(this.A02);
                    boolean zA0A = A0A(path, listA09);
                    if (!zA0A) {
                        if (BuildConfigApi.isDebug()) {
                            StringBuilder sb3 = new StringBuilder();
                            String path4 = A01(77, 31, 42);
                            sb3.append(path4);
                            sb3.append(path);
                            sb3.toString();
                        }
                        String str = C0938Sh.A0H;
                        String path5 = A01(108, 37, 46);
                        Log.w(str, path5);
                        String path6 = listA09.toString();
                        A07(path, path6);
                    }
                    return zA0A;
                }
                scheme = A0C[7];
                if (scheme.charAt(29) != 'S') {
                    A0C[2] = "yXDUwGubOAV6buqiBYARa4GXiUTiAdtJ";
                    return true;
                }
            }
        }
        throw new RuntimeException();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.A02.A0E().AG1(this.A03.get() != null);
        if (this.A03.get() != null && this.A05.get() != null && !this.A05.get().get()) {
            this.A03.get().A0F();
        }
        this.A01 = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.A02.A0E().AG2();
        this.A00 = new Date();
        new Handler().postDelayed(new C0939Si(this), this.A08.get());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.A01 = true;
        A04(i10, str);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        boolean zA0u = IK.A0u(this.A02);
        String strA01 = A01(0, 0, 49);
        if (zA0u || webResourceRequest.isForMainFrame()) {
            this.A01 = true;
            A04(webResourceError.getErrorCode(), strA01 + ((Object) webResourceError.getDescription()));
            return;
        }
        this.A02.A0E().AG3(C0738Ko.A01(webResourceError.getErrorCode(), strA01 + ((Object) webResourceError.getDescription()), strA01 + webResourceRequest.getUrl()));
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        A05(webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.A02.A0E().AG5();
        sslErrorHandler.cancel();
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        N0.A02(C04347s.A2Y);
        N3 adWebViewListener = this.A04.get();
        if (adWebViewListener != null) {
            adWebViewListener.ADD();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    @RequiresApi(api = 21)
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (this.A0A && !A08(url)) {
            WebResourceResponse webResourceResponseA00 = A00();
            A05(webResourceRequest, webResourceResponseA00);
            return webResourceResponseA00;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (this.A04.get() != null) {
            this.A04.get().AAV(str, new NA().A03(this.A07.get()).A02(this.A06.get()).A05());
            return true;
        }
        return true;
    }
}
