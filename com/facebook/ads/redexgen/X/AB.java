package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AB extends RA {
    public static byte[] A0F;
    public static final String A0G;

    @Nullable
    public Uri A00;

    @Nullable
    public NativeAd A01;
    public InterfaceC0677Ia A02;

    @Nullable
    public InterfaceC0768Ls A03;

    @Nullable
    public PB A04;

    @Nullable
    public AnonymousClass75 A05;

    @Nullable
    public String A06;

    @Nullable
    public String A07;

    @Nullable
    public String A08;
    public final AnonymousClass16 A09;
    public final C1059Xc A0A;
    public final PO A0B;
    public final NY A0C;
    public final AbstractC0795Mt A0D;
    public final String A0E;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0F = new byte[]{122, -104, -91, Field.GREETINGLINE, -85, Field.CONTROL, -86, -85, -104, -87, -85, Field.CONTROL, 120, -84, -101, -96, -100, -91, -102, -100, -123, -100, -85, -82, -90, -87, -94, 120, -102, -85, -96, -83, -96, -85, -80, 101, Field.CONTROL, -124, -104, -94, -100, Field.CONTROL, -86, -84, -87, -100, Field.CONTROL, -85, -97, -104, -85, Field.CONTROL, -96, -85, Field.GREETINGLINE, -86, Field.CONTROL, -96, -91, Field.CONTROL, -80, -90, -84, -87, Field.CONTROL, 120, -91, -101, -87, -90, -96, -101, -124, -104, -91, -96, -99, -100, -86, -85, 101, -81, -92, -93, Field.CONTROL, -99, -96, -93, -100, 101, -77, -32, -32, -35, -32, -88, -114, 109, 105, 104, -100, -117, -112, -116, -107, -118, -116, 117, -116, -101, -98, -106, -103, -110, 113, -103, -105, -104, Field.INCLUDETEXT, -105, -119, -104, 103, -112, -115, -119, -110, -104, 120, -109, -113, -119, -110, Field.INCLUDETEXT, -118, -115, -106, -105, -104, 113, -103, -105, -104, Field.INCLUDETEXT, -105, -119, -104, 122, -115, -120, -119, -109, 121, 118, 109, Field.INCLUDETEXT, -109, -106, Field.INCLUDETEXT, -105, -119, -104, 122, -115, -120, -119, -109, 113, 116, 104, Field.INCLUDETEXT, -118, -115, -106, -105, -104, -16, -3, -18, -16, -14, 3, -8, 5, -8, 3, 8, -80, -71, -74, -78, -69, -63, -95, -68, -72, -78, -69, -7, -22, -5, -4, -14, -9, -16, -107, -105, -118, -119, -118, -117, -114, -109, -118, -119, 116, -105, -114, -118, -109, -103, -122, -103, -114, -108, -109, 112, -118, -98, -48, -55, -60, -52, -48, -64, -92, -65, -39, -41, -55, -78, -59, -40, -51, -38, -55, -89, -40, -59, -90, -39, -40, -40, -45, -46, -41, -54, -59, -58, -48, -83, -48, -56, -56, -58, -45, -22, -35, -40, -39, -29, -63, -60, -72, -120, 123, 118, 119, -127, 101, 119, 119, 125, 102, 123, 127, 119, -40, -53, -58, -57, -47, -73, -76, -82, -3, -16, -21, -20, -10, -26, -5, -16, -12, -20, -26, -9, -10, -13, -13, -16, -11, -18, -26, -16, -11, -5, -20, -7, -3, -24, -13, -87, -100, -104, -86, -121, -84, -93, -104};
    }

    static {
        A03();
        A0G = AB.class.getSimpleName();
    }

    public AB(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new AW(this);
        this.A0C = new AT(this);
        this.A0B = new AC(this);
        this.A09 = new AnonymousClass16(this, c1059Xc);
        this.A0A = c1059Xc;
        A02();
    }

    public AB(C1059Xc c1059Xc, AttributeSet attributeSet) {
        super(c1059Xc, attributeSet);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new AW(this);
        this.A0C = new AT(this);
        this.A0B = new AC(this);
        this.A09 = new AnonymousClass16(this, c1059Xc);
        this.A0A = c1059Xc;
        A02();
    }

    public AB(C1059Xc c1059Xc, AttributeSet attributeSet, int i10) {
        super(c1059Xc, attributeSet, i10);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new AW(this);
        this.A0C = new AT(this);
        this.A0B = new AC(this);
        this.A09 = new AnonymousClass16(this, c1059Xc);
        this.A0A = c1059Xc;
        A02();
    }

    private void A02() {
        getEventBus().A03(this.A0D, this.A0C, this.A0B);
    }

    private void A04(Intent intent) {
        if (this.A05 == null) {
            A05(A01(ShapeTypes.ACCENT_BORDER_CALLOUT_1, 25, 19));
            return;
        }
        if (this.A00 == null && this.A08 == null) {
            A05(A01(ShapeTypes.FLOW_CHART_TERMINATOR, 37, 19));
            return;
        }
        intent.putExtra(A01(237, 18, 83), this.A07);
        intent.putExtra(A01(322, 8, 34), EnumC0711Jj.A07);
        intent.putExtra(A01(287, 8, 81), this.A00.toString());
        String strA01 = this.A06;
        if (strA01 == null) {
            strA01 = A01(0, 0, 39);
        }
        intent.putExtra(A01(ShapeTypes.CHART_PLUS, 11, 60), strA01);
        intent.putExtra(A01(266, 8, 99), this.A08);
        intent.putExtra(A01(205, 24, 20), Kk.A00(this.A0A));
        intent.putExtra(A01(274, 13, 1), getCurrentPositionInMillis());
        intent.putExtra(A01(229, 8, 74), this.A0E);
        intent.putExtra(A01(FunctionEval.FunctionID.EXTERNAL_FUNC, 11, 80), this.A05.A0W());
        intent.putExtra(A01(295, 27, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), getVideoProgressReportIntervalMs());
        intent.addFlags(268435456);
    }

    private void A05(String str) {
        this.A0A.A07().A9C(A01(198, 7, ShapeTypes.CLOUD_CALLOUT), C04347s.A27, new C04357t(AdErrorType.PARSER_FAILURE.getDefaultErrorMessage(), A01(90, 7, 93) + str));
        if (AdInternalSettings.isDebugBuild()) {
            Log.w(A0G, str);
        }
    }

    public final void A0m() {
        NativeAd nativeAd = this.A01;
        if (nativeAd != null) {
            nativeAd.onCtaBroadcast();
        }
    }

    public final void A0n() {
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A0A);
        A04(adActivityIntentA04);
        try {
            A0e(false, 6);
            setVisibility(8);
            KG.A09(this.A0A, adActivityIntentA04);
        } catch (Exception e4) {
            this.A0A.A07().A9C(A01(ShapeTypes.MATH_PLUS, 11, ShapeTypes.LEFT_RIGHT_RIBBON), C04347s.A0D, new C04357t(e4));
            Log.e(A01(97, 17, 22), A01(0, 90, 38), e4);
        }
    }

    @Nullable
    public InterfaceC0768Ls getListener() {
        return this.A03;
    }

    public String getUniqueId() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.RA, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09.A02();
    }

    @Override // com.facebook.ads.redexgen.X.RA, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.A09.A03();
        super.onDetachedFromWindow();
    }

    public void setAdEventManager(InterfaceC0677Ia interfaceC0677Ia) {
        this.A02 = interfaceC0677Ia;
    }

    public void setClientToken(@Nullable String str) {
        AnonymousClass75 anonymousClass75;
        PB pb2 = this.A04;
        if (pb2 != null) {
            pb2.A0A();
        }
        AnonymousClass75 anonymousClass76 = this.A05;
        if (anonymousClass76 != null) {
            anonymousClass76.A0g();
        }
        this.A06 = str;
        PB pb3 = null;
        if (str != null) {
            anonymousClass75 = new AnonymousClass75(this.A0A, this.A02, this, str);
        } else {
            anonymousClass75 = null;
        }
        this.A05 = anonymousClass75;
        if (IK.A1R(this.A0A)) {
            if (str != null) {
                pb3 = new PB(this.A0A, this.A02, this, str, null);
            }
            this.A04 = pb3;
            return;
        }
        this.A04 = null;
    }

    public void setEnableBackgroundVideo(boolean z10) {
        super.A0D.setBackgroundPlaybackEnabled(z10);
    }

    public void setListener(@Nullable InterfaceC0768Ls interfaceC0768Ls) {
        this.A03 = interfaceC0768Ls;
    }

    public void setNativeAd(@Nullable NativeAd nativeAd) {
        this.A01 = nativeAd;
    }

    public void setVideoCTA(@Nullable String str) {
        this.A07 = str;
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void setVideoMPD(@Nullable String str) {
        if (str != null && this.A05 == null) {
            A05(A01(ShapeTypes.ACCENT_BORDER_CALLOUT_1, 25, 19));
        } else {
            this.A08 = str;
            super.setVideoMPD(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void setVideoURI(@Nullable Uri uri) {
        if (uri != null && this.A05 == null) {
            A05(A01(ShapeTypes.ACCENT_BORDER_CALLOUT_1, 25, 19));
        } else {
            this.A00 = uri;
            super.setVideoURI(uri);
        }
    }
}
