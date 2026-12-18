package com.facebook.ads.redexgen.X;

import android.R;
import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(19)
public final class TH implements InterfaceC0760Lk {
    public static byte[] A0C;
    public static String[] A0D = {"VjNTozFJBHBTAbZvfj55MfAwGP9LBSf6", "Pq0aBOwFzXTv3d8c4kUbGJ29Dl7JaeBe", "6Jh9GB1FdSmhvo4jirjJmKwQUVM2B32M", "TGGBgusTs1FvyAgmLwAY3Gsc6eBuJSRW", "x90wDNv6CtBtNBa5WCDyDNAaFj8t5cCY", "GDNjvFSJPJLifqCEdIwxfegvvEeKItWd", "ZGbO0A4ZRQBBFZeQfXm02pkO19XETszh", "zRbEM6nv1u3uOOYe"};
    public static final String A0E;
    public long A00;
    public String A02;
    public String A03;
    public final C5F A07;
    public final InterfaceC0677Ia A08;
    public final C0788Mm A09;
    public final C0789Mn A0A;
    public final C0947Sq A0B;
    public final C5D A06 = new TK(this);
    public boolean A05 = true;
    public long A01 = -1;
    public boolean A04 = true;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0D;
            if (strArr[1].charAt(18) == strArr[4].charAt(18)) {
                throw new RuntimeException();
            }
            A0D[7] = "WrA4t0RN";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 62);
            i13++;
        }
    }

    public static void A04() {
        A0C = new byte[]{114, -120, -120, -107, -120, -84, -41, -43, -120, -85, -41, -42, -36, -51, -42, -36, -120, -76, -41, -55, -52, -51, -52, -120, -68, -47, -43, -51, -94, -120, -70, -48, -48, -35, -48, -4, 31, 17, 20, -48, -10, 25, 30, 25, Field.QUOTE, 24, -48, 4, 25, 29, 21, -22, -48, -98, -76, -76, -63, -76, -32, 3, -11, -8, -76, -25, 8, -11, 6, 8, -76, -24, -3, 1, -7, -50, -76, -101, -79, -79, -66, -79, -29, -10, 4, 1, 0, -1, 4, -10, -79, -42, -1, -11, -79, -27, -6, -2, -10, -53, -79, -57, -35, -35, -22, -35, 16, 32, Field.GLOSSARY, 44, 41, 41, -35, 15, 34, 30, 33, Field.AUTONUM, -35, 17, Field.ASK, 42, 34, -9, -35, -112, -90, -90, -77, -90, -39, -21, -7, -7, -17, -11, -12, -90, -52, -17, -12, -17, -7, -18, -90, -38, -17, -13, -21, -64, -90, -116, Field.BIDIOUTLINE, 114, 114, 127, 114, -102, -77, -64, -74, -66, -73, -60, 114, -90, -69, -65, -73, -116, 114, -90, -42, -45, -37, -41, -55, -42, -124, -41, -55, -41, -41, -51, -45, -46, -124, -56, -59, -40, -59, -124, -48, -45, -53, -53, -55, -56, -124, -92, -124, -58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 9, 25, 22, 30, 26, 12, 25, -4, -7, -13, 24, 33, 30, 26, Field.QUOTE, 41, 9, 36, 32, 26, Field.QUOTE, -54, -61, -48, -58, -50, -57, -44, -74, -53, -49, -57};
    }

    static {
        A04();
        A0E = TH.class.getSimpleName();
    }

    public TH(C5F c5f, C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj) {
        C0947Sq c0947Sq;
        this.A07 = c5f;
        this.A08 = interfaceC0677Ia;
        int i10 = (int) (Kk.A02 * 2.0f);
        TJ tj = new TJ(this, interfaceC0759Lj);
        if (c1059Xc.A0D() == null) {
            c1059Xc.A0E().A8L();
        }
        if (IL.A02(c1059Xc) || c1059Xc.A0D() == null) {
            c0947Sq = new C0947Sq(c1059Xc, tj);
        } else {
            c0947Sq = new C0947Sq(c1059Xc, c1059Xc.A0D(), tj);
        }
        this.A0B = c0947Sq;
        this.A09 = new C0788Mm(c1059Xc, this.A0B);
        C0788Mm c0788Mm = this.A09;
        int progressBarHeightPx = View.generateViewId();
        c0788Mm.setId(progressBarHeightPx);
        RelativeLayout.LayoutParams controlsViewParams = new RelativeLayout.LayoutParams(-1, -2);
        controlsViewParams.addRule(10);
        this.A09.setListener(new TI(this, c5f));
        interfaceC0759Lj.A3J(this.A09, controlsViewParams);
        this.A0B.setBrowserNavigationListener(this.A09.getBrowserNavigationListener());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int progressBarHeightPx2 = this.A09.getId();
        layoutParams.addRule(3, progressBarHeightPx2);
        layoutParams.addRule(12);
        interfaceC0759Lj.A3J(this.A0B, layoutParams);
        this.A0A = new C0789Mn(c1059Xc, null, R.attr.progressBarStyleHorizontal);
        RelativeLayout.LayoutParams controlsViewParams2 = new RelativeLayout.LayoutParams(-1, i10);
        int progressBarHeightPx3 = this.A09.getId();
        controlsViewParams2.addRule(3, progressBarHeightPx3);
        this.A0A.setProgress(0);
        interfaceC0759Lj.A3J(this.A0A, controlsViewParams2);
        c5f.A0K(this.A06);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void A92(Intent intent, Bundle bundle, C5F c5f) {
        if (this.A01 < 0) {
            this.A01 = System.currentTimeMillis();
        }
        String strA03 = A03(231, 11, 36);
        String strA04 = A03(220, 11, ShapeTypes.WEDGE_ELLIPSE_CALLOUT);
        String strA05 = A03(210, 10, 105);
        if (bundle == null) {
            this.A02 = intent.getStringExtra(strA05);
            this.A03 = intent.getStringExtra(strA04);
            String[] strArr = A0D;
            if (strArr[0].charAt(28) != strArr[2].charAt(28)) {
                throw new RuntimeException();
            }
            A0D[5] = "h34ynCyxETZN0C4DuHOjqZ0ETc7IsjOt";
            this.A00 = intent.getLongExtra(strA03, -1L);
        } else {
            this.A02 = bundle.getString(strA05);
            this.A03 = bundle.getString(strA04);
            this.A00 = bundle.getLong(strA03, -1L);
        }
        String strA06 = this.A02;
        if (strA06 == null) {
            strA06 = A03(199, 11, 39);
        }
        this.A09.setUrl(strA06);
        this.A0B.loadUrl(strA06);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ABw(boolean z10) {
        this.A0B.onPause();
        if (this.A04) {
            this.A04 = false;
            C0792Mq c0792MqA07 = new C0791Mp(this.A0B.getFirstUrl()).A01(this.A00).A03(this.A01).A04(this.A0B.getResponseEndMs()).A00(this.A0B.getDomContentLoadedMs()).A05(this.A0B.getScrollReadyMs()).A02(this.A0B.getLoadFinishMs()).A06(System.currentTimeMillis()).A07();
            this.A08.A97(this.A03, c0792MqA07.A02());
            if (BuildConfigApi.isDebug()) {
                String str = A03(ShapeTypes.ACTION_BUTTON_RETURN, 30, 38) + System.currentTimeMillis() + A03(ShapeTypes.FLOW_CHART_SORT, 20, 20) + c0792MqA07.A01 + A03(53, 22, 86) + c0792MqA07.A03 + A03(75, 24, 83) + c0792MqA07.A04 + A03(0, 30, 42) + c0792MqA07.A00 + A03(99, 24, ShapeTypes.VERTICAL_SCROLL) + c0792MqA07.A05 + A03(30, 23, ShapeTypes.ACCENT_BORDER_CALLOUT_1) + c0792MqA07.A02 + A03(ShapeTypes.RIBBON_2, 26, 72) + c0792MqA07.A06;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ACM(boolean z10) {
        this.A0B.onResume();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void AEZ(Bundle bundle) {
        bundle.putString(A03(210, 10, 105), this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void onDestroy() {
        this.A07.A0L(this.A06);
        N6.A03(this.A0B);
        this.A0B.destroy();
    }
}
