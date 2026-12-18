package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZR implements InterfaceC02941v {
    public static byte[] A04;
    public static String[] A05 = {"iEaWyjzULIZCFnp1nESlU5XZjwcvRjHd", "KbGYZiX8Pduw0KfpYwrRe1NWFWC1OMxy", "fhu9engps4P6WEn4zln6smGq5lQXex4h", "tbT6PfDqIL055", "rKa5gX4b0", "TAsNWcfBygYGmj6nueBPL3we7Mc4FYi0", "mn5595Nd0", "gAb4cPpeQcskkpTdmUE6rt9G8rZq3FNo"};
    public EnumC02931u A00 = EnumC02931u.A03;
    public EnumC02931u A01 = EnumC02931u.A03;
    public final ZO A02;
    public final C1059Xc A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A05;
            if (strArr[7].charAt(1) != strArr[5].charAt(1)) {
                throw new RuntimeException();
            }
            A05[0] = "d2XCtNqKB2PlkmIVLWNasBjUSsZJOiBr";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 29);
            i13++;
        }
    }

    public static void A01() {
        A04 = new byte[]{-73, 11, 6, -73, 118, 104, -95, -73, -67, 104, -85, -87, -74, 104, -85, -80, -87, -74, -81, -83, 104, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, 104, -115, -70, -70, -73, -70, 104, -75, -73, -84, -83, 104, -86, -63, 104, -69, -83, -68, -68, -79, -74, -81, 104, -119, -84, -101, -83, -68, -68, -79, -74, -81, -69, 118, -69, -83, -68, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, -115, -70, -70, -73, -70, -107, -73, -84, -83, 112, 113, 112, 108, 107, -97, -114, -109, -113, -104, -115, -113, 120, -113, -98, -95, -103, -100, -107, -103, -59, -62, -64, 115, -41, -14, -17, -18, -25, -96, -23, -18, -12, -27, -14, -18, -31, -20, -96, -12, -14, -31, -18, -13, -23, -12, -23, -17, -18, -82, -15, 0, -7, -67, -64, -78, -75, 121, 122, -63, -74, -67, -59, 118, 119, 15, 3, -4, 15, -69, 4, 14, -69, -4, 7, 13, 0, -4, -1, 20, -69, -25, -22, -36, -33, -28, -23, -30, -57, -69, -25, -22, -36, -33, -32, -33, -69, 10, 13, -69, -18, -29, -22, -14, -28, -23, -30, -45, -57, -64, -45, 127, -56, -46, 127, -64, -53, -47, -60, -64, -61, -40, 127, -78, -89, -82, -74, -88, -83, -90, -14, -26, -33, -14, -98, -25, -15, -98, -20, -19, -14, -98, -54, -51, -65, -62, -61, -62};
    }

    static {
        A01();
    }

    public ZR(C1059Xc c1059Xc, ZO zo) {
        this.A03 = c1059Xc;
        this.A02 = zo;
    }

    private void A02(EnumC02931u enumC02931u, EnumC02931u enumC02931u2) {
        String strA00 = A00(ShapeTypes.BORDER_CALLOUT_3, 26, 99);
        StringBuilder sb2 = new StringBuilder();
        String errorTitle = A00(108, 5, 54);
        sb2.append(errorTitle);
        sb2.append(enumC02931u);
        String errorTitle2 = A00(0, 4, ShapeTypes.RIBBON);
        sb2.append(errorTitle2);
        sb2.append(enumC02931u2);
        String string = sb2.toString();
        InterfaceC04337r interfaceC04337rA07 = this.A03.A07();
        int i10 = C04347s.A0e;
        C04357t c04357t = new C04357t(strA00, string);
        String errorTitle3 = A00(ShapeTypes.FLOW_CHART_TERMINATOR, 3, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        interfaceC04337rA07.A9C(errorTitle3, i10, c04357t);
        String errorTitle4 = strA00 + ' ' + string;
        this.A03.A0E().AGC(errorTitle4);
    }

    private void A03(String str, String str2, boolean z10) {
        AdSettings.IntegrationErrorMode integrationErrorModeA00 = C02901r.A00(this.A03);
        String str3 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), str, str2);
        String strA00 = A00(ShapeTypes.FLOW_CHART_TERMINATOR, 3, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        String strA01 = A00(91, 17, 13);
        if (!z10) {
            Log.e(strA01, str3);
            this.A03.A07().A9C(strA00, C04347s.A0c, new C04357t(str3));
            this.A03.A0E().AGB(str3);
            return;
        }
        int i10 = C02921t.A00[integrationErrorModeA00.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                this.A02.A05();
                this.A02.A06(10, AdErrorType.INCORRECT_STATE_ERROR, str3);
                this.A03.A0E().AGB(str3);
                Log.e(strA01, str3);
                this.A03.A07().A9C(strA00, C04347s.A0c, new C04357t(str3));
            }
            Log.e(strA01, str3);
            return;
        }
        String errorMessage = str3 + A00(4, 87, 43);
        throw new C02951w(errorMessage);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final boolean A5M() {
        boolean z10 = (this.A00 == EnumC02931u.A03 || this.A00 == EnumC02931u.A05) && this.A01 != EnumC02931u.A08;
        if (z10) {
            this.A00 = EnumC02931u.A07;
        } else {
            A03(A00(ShapeTypes.FLOW_CHART_MANUAL_OPERATION, 6, 52), A00(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 42, ShapeTypes.LEFT_RIGHT_RIBBON), false);
        }
        return !z10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final boolean A5N() {
        boolean z10 = this.A00 == EnumC02931u.A06 && (this.A01 != EnumC02931u.A08 || IK.A0g(this.A03));
        if (z10) {
            this.A00 = EnumC02931u.A03;
            this.A01 = EnumC02931u.A08;
        } else {
            EnumC02931u enumC02931u = this.A00;
            EnumC02931u enumC02931u2 = EnumC02931u.A06;
            String strA00 = A00(148, 6, 49);
            if (enumC02931u != enumC02931u2) {
                A03(strA00, A00(219, 18, 97), true);
            } else {
                A03(strA00, A00(196, 23, 66), false);
            }
        }
        return !z10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final EnumC02931u A5f() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final void AEr(EnumC02931u enumC02931u) {
        this.A00 = enumC02931u;
        this.A01 = enumC02931u;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final void AEv(AdError adError) {
        this.A00 = EnumC02931u.A05;
        this.A01 = EnumC02931u.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final void AEz() {
        if (this.A00 != EnumC02931u.A07) {
            A02(this.A00, EnumC02931u.A06);
        }
        this.A00 = EnumC02931u.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02941v
    public final void AF9() {
        if (this.A01 != EnumC02931u.A08) {
            A02(this.A00, EnumC02931u.A09);
        }
        this.A01 = EnumC02931u.A09;
    }
}
