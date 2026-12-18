package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"ViewConstructor"})
public final class C0851Oy extends FrameLayout {
    public static byte[] A0C;
    public static String[] A0D = {"2LrpfYyae0azpeRldXrTpIs5j5WolZYJ", "aTWFoH17M5HvBaS06GyoTMgY8LK09kB1", "ZT9jJV1ne", "vwbwskwEgIVHj6V8wHV", "a8UIfMhCahgZVDol7QIaAFMNjSR7v8Rm", "pauq9xVSe1TSbn6Nh8iDWIypG", "tig0s2h3zWgeN1kA13N6tuAlrnUP1dby", "gu60Pcp0oAdbO9RcUpkXMIBgrMh0CW0V"};
    public static final float A0E;
    public static final RelativeLayout.LayoutParams A0F;
    public int A00;
    public long A01;
    public Map<String, String> A02;
    public final AbstractC1124Zs A03;
    public final C1X A04;
    public final C1059Xc A05;
    public final InterfaceC0677Ia A06;
    public final N3 A07;
    public final C0938Sh A08;
    public final InterfaceC0849Ow A09;
    public final AtomicBoolean A0A;
    public final AtomicBoolean A0B;

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            if (A0D[5].length() != 25) {
                throw new RuntimeException();
            }
            A0D[4] = "2xsSJQdmJTzWNKbVkLPVv70adF3crTtp";
            bArrCopyOfRange[i13] = (byte) (i14 ^ 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0C = new byte[]{11, Field.GLOSSARY, 29, 33, 44, Field.AUTONUMOUT, 44, Field.GLOSSARY, 33, Field.DATA, 12, 41, Field.AUTONUMOUT, 5, 22, 23, 13, 10, 3, Field.INCLUDETEXT, 1, 22, 22, 11, 22, Field.AUTONUMOUT, 8, 5, 29, 5, 6, 8, 1, Field.INCLUDETEXT, 0, 11, Field.FILLIN, 16, 5, Field.FILLIN, 8, 13, 7, 15, Field.INCLUDETEXT, 16, 22, 13, 3, 3, 1, 22, 1, 0, Field.INCLUDETEXT, 19, 13, 16, 12, Field.INCLUDETEXT, 20, 22, 1, Field.TOA, 1, 18, 1, 10, 16, Field.INCLUDETEXT, 7, 8, 13, 7, 15, 23, Field.INCLUDETEXT, 7, 11, 17, 10, 16, Field.INCLUDETEXT, 5, 10, 0, Field.INCLUDETEXT, 32, 1, 8, 5, 29, 106, 86, Field.HTMLCONTROL, Field.INCLUDEPICTURE, Field.HTMLCONTROL, Field.HYPERLINK, 86, Field.SHAPE, 123, Field.GREETINGLINE, Field.TOA, 108, Field.FORMDROPDOWN, Field.SHAPE, 77, 102, 97, 99, 109, 106, 36, 104, 107, 101, 96, 109, 106, 99, 36, 118, 97, 105, 107, 112, 97, 36, 116, 104, 101, 125, 101, 102, 104, 97, 61, Field.GOTOBUTTON, Field.IMPORT, 61, Field.AUTONUMLGL, Field.DDE, 112, 113, 120, 117, 109, Field.ADDRESSBLOCK, Field.SECTION, 76, Field.ADVANCE, 76, Field.AUTOTEXT, Field.SECTION, Field.NOTEREF, Field.IMPORT, 43, Field.ASK, Field.USERADDRESS, Field.ASK, Field.PAGEREF, 43, 34, 24, Field.AUTONUMLGL, 34, 42, Field.DATA, Field.MACROBUTTON, 34, 21, 2, 10, 8, 19, 2, 56, 20, 2, 20, 20, 14, 8, 9, 56, 14, 3, 20, 15, 11, 5, 14, 107, 121, 126, Field.INCLUDEPICTURE, 106, 117, 121, 107};
    }

    static {
        A09();
        A0E = (int) (Kk.A02 * 4.0f);
        A0F = new RelativeLayout.LayoutParams(-1, -1);
    }

    public C0851Oy(C1059Xc c1059Xc, AbstractC1124Zs abstractC1124Zs, C1X c1x, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0849Ow interfaceC0849Ow, Map<String, String> playableMetricsData) {
        super(c1059Xc);
        this.A0A = new AtomicBoolean(false);
        this.A0B = new AtomicBoolean(false);
        this.A01 = -1L;
        this.A00 = 0;
        this.A07 = new AbstractC0941Sk() { // from class: com.facebook.ads.redexgen.X.7D
            @Override // com.facebook.ads.redexgen.X.N3
            public final void AAF() {
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC0941Sk, com.facebook.ads.redexgen.X.N3
            public final void AB0(int i10, @Nullable String str) {
                this.A00.A0B.set(true);
                this.A00.A09.ABX();
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC0941Sk, com.facebook.ads.redexgen.X.N3
            public final void ABC() {
                if (this.A00.A0B.get() || !this.A00.A0A.compareAndSet(false, true)) {
                    return;
                }
                this.A00.A09.ABC();
            }

            @Override // com.facebook.ads.redexgen.X.N3
            public final void ADD() {
                this.A00.A09.ADD();
            }
        };
        this.A05 = c1059Xc;
        this.A03 = abstractC1124Zs;
        this.A04 = c1x;
        this.A06 = interfaceC0677Ia;
        this.A09 = interfaceC0849Ow;
        this.A02 = playableMetricsData;
        this.A08 = A04();
        if (IK.A1Q(this.A05)) {
            this.A05.A0A().AFp(this.A08, this.A03.A0m(), false);
        }
        addView(this.A08, A0F);
    }

    public static /* synthetic */ int A00(C0851Oy c0851Oy) {
        int i10 = c0851Oy.A00;
        c0851Oy.A00 = i10 + 1;
        return i10;
    }

    @SuppressLint({"AddJavascriptInterface", "ClickableViewAccessibility"})
    private C0938Sh A04() {
        C0938Sh c0938Sh = new C0938Sh(this.A05, (WeakReference<N3>) new WeakReference(this.A07), 10, IK.A1X(this.A05));
        c0938Sh.setCornerRadius(A0E);
        c0938Sh.setLogMultipleImpressions(false);
        c0938Sh.setCheckAssetsByJavascriptBridge(false);
        c0938Sh.setWebViewTimeoutInMillis(this.A04.A08());
        c0938Sh.setRequestId(this.A03.A0L());
        c0938Sh.setOnTouchListener(new ViewOnTouchListenerC0850Ox(this));
        WebSettings settings = c0938Sh.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT > 16) {
            c0938Sh.addJavascriptInterface(new C0852Oz(this.A05, this, this.A06, this.A02, this.A03.A0m()), A06(0, 12, 104));
        }
        return c0938Sh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b8, code lost:
    
        if (r3 <= com.facebook.ads.redexgen.X.IK.A0G(r8)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ba, code lost:
    
        r3 = r9.A09;
        r2 = com.facebook.ads.redexgen.X.C0851Oy.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ce, code lost:
    
        if (r2[0].charAt(14) == r2[7].charAt(14)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d0, code lost:
    
        r3.AAd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d3, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d4, code lost:
    
        r2 = com.facebook.ads.redexgen.X.C0851Oy.A0D;
        r2[0] = "1qrV4xG42mjJ5wR1PYF4mguO0xYm8sMw";
        r2[7] = "To2gWJFbGkwQ4PRGYAw3BZd3UXo54AHv";
        r3.AAd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00f2, code lost:
    
        if (r3 <= com.facebook.ads.redexgen.X.IK.A0G(r8)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f5, code lost:
    
        r6.A03(0);
        r9.A05.A07().A9C(r5, com.facebook.ads.redexgen.X.C04347s.A2D, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A0A() {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0851Oy.A0A():void");
    }

    public final void A0B() {
        String strA0E;
        if (this.A04.A0J()) {
            C04357t c04357t = new C04357t(A06(107, 29, 33));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(A06(ShapeTypes.ACTION_BUTTON_DOCUMENT, 17, 66), this.A04.A0F());
                jSONObject.put(A06(ShapeTypes.CHART_PLUS, 5, 69), this.A03.A0m());
            } catch (JSONException e4) {
                Log.e(A06(92, 15, 31), A06(12, 13, 65), e4);
            }
            c04357t.A05(jSONObject);
            c04357t.A03(1);
            InterfaceC04337r interfaceC04337rA07 = this.A05.A07();
            if (A0D[4].charAt(0) == 'P') {
                throw new RuntimeException();
            }
            A0D[1] = "TEDpWyR4sKSlO4xRZxixfnQAFgDgpHMF";
            int i10 = C04347s.A2F;
            String strA06 = A06(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 15, 98);
            interfaceC04337rA07.A9D(strA06, i10, c04357t);
            if (IK.A0n(this.A05) && LA.A00(this.A05) == L9.A07) {
                this.A05.A07().A9D(strA06, C04347s.A2E, c04357t);
                this.A07.AB0(0, null);
                return;
            }
        }
        try {
            C0938Sh c0938Sh = this.A08;
            if (!TextUtils.isEmpty(this.A04.A0B())) {
                strA0E = this.A04.A0B();
            } else {
                strA0E = this.A04.A0E();
            }
            c0938Sh.loadUrl(strA0E);
        } catch (Exception e10) {
            this.A05.A07().A9C(A06(192, 8, 57), C04347s.A2c, new C04357t(e10));
        }
    }

    public final void A0C() {
        if (IK.A1Q(this.A05)) {
            C1059Xc c1059Xc = this.A05;
            if (A0D[2].length() == 31) {
                throw new RuntimeException();
            }
            A0D[1] = "2a9geg5CZy9bcTekyOeVTlcxLNQduX9G";
            c1059Xc.A0A().AFe(this.A08);
        }
        this.A08.removeJavascriptInterface(A06(0, 12, 104));
        if (A0D[3].length() != 23) {
            A0D[6] = "33aduEcFLWt6pdjLdZ5sJJvVvr5WDkst";
            this.A08.destroy();
        } else {
            this.A08.destroy();
        }
    }

    public LD getTouchDataRecorder() {
        return this.A08.getTouchDataRecorder();
    }

    @Nullable
    public QA getViewabilityChecker() {
        return this.A08.getViewabilityChecker();
    }
}
