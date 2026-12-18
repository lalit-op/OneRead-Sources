package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class N0 extends WebView {
    public static byte[] A01;
    public static String[] A02 = {"wCfyxoFTZ1jJ20JoleL2PfrggSS6BF65", "Rc2rUHoB5tN3gwl7phNiRTFEm74RUGaD", "k3E8g92vqjz0P264LqfNkGJlcmiFj3XN", "5IFC", "4VKGug1amLvDa4cy8fz1MnlZuIkeI9i2", "ilhy", "oZlIL0UAu4uBBRacqgrbUbhUTaUcQiCc", "IlF4AsfZVSat8w0D1JV7TLHsmvDiF9Hf"};
    public static final String A03;
    public boolean A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.CONTROL, 112, 120, 125, 116, 117, Field.EQ, 101, 126, Field.EQ, 120, 127, 120, 101, 120, 112, 125, 120, 107, 116, Field.EQ, 82, 126, 126, 122, 120, 116, Field.BIDIOUTLINE, 112, 127, 112, 118, 116, 99, Field.BARCODE, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 43, 104, 121, 106, 120, 99, 110, 111, Field.NUMWORDS, 16, 7, 16, 2, 18, 3, 24, 1, 5, Field.MERGESEQ, 82, 64, Field.FORMCHECKBOX, 122, Field.FORMDROPDOWN, 76, 64, 82};
    }

    static {
        A01();
        A03 = N0.class.getSimpleName();
    }

    public N0(Activity activity, C1059Xc c1059Xc) {
        super(activity);
        A03(c1059Xc);
    }

    public N0(C1059Xc c1059Xc) {
        super(c1059Xc);
        A03(c1059Xc);
    }

    public static void A02(int i10) {
        C1058Xb context = C7M.A00();
        if (context != null) {
            context.A07().A9C(A00(56, 8, 76), i10, new C04357t(A00(35, 10, 98)));
        }
    }

    private void A03(C7N c7n) {
        setWebChromeClient(A0D());
        setWebViewClient(A0E());
        N6.A04(this);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= 17) {
            WebSettings settings = getSettings();
            String[] strArr = A02;
            if (strArr[5].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "3VK0";
            strArr2[3] = "3PNm";
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (c7n.A04().A8f() && Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
            } catch (Exception unused) {
                Log.w(A03, A00(0, 35, ShapeTypes.CLOUD_CALLOUT));
            }
        }
    }

    private void A04(String str) {
        loadUrl(A00(45, 11, 24) + str);
    }

    public final void A05(String str) {
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                evaluateJavascript(str, null);
            } else {
                A04(str);
            }
        } catch (IllegalStateException unused) {
            A04(str);
        }
    }

    public final boolean A06() {
        return this.A00;
    }

    public WebChromeClient A0D() {
        return new WebChromeClient();
    }

    public WebViewClient A0E() {
        return new C0801Mz(this);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.A00 = true;
        super.destroy();
    }
}
