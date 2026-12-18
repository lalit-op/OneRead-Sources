package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1141a9 implements InterfaceC02600n, InterfaceC02751c {
    public static byte[] A0B;
    public static String[] A0C = {"PgLDGrk3t3a26fQCrT3IpIrRB5PMNBKm", "uls9HIPpriPjzjIXJVTR7HWmS4IMGzWu", "f2YRmtND2fanruA3kJYGXgN9aGwgjawI", "EZdssni07U2TMPMup9RmA63S0tAhTBNo", "xilKUxawUAlWzUTJOedtCKHAHwNBDRxA", "SxIuirRfQS0L7ik0LzQXw", "dF8CYh", "NQmOIXzIEfwTEqDrM9Z7TuMEUTKSiMNX"};
    public long A00;
    public RewardData A01;
    public InterfaceC02700x A02;
    public C02710y A03;
    public C02761d A04;
    public C1059Xc A05;
    public String A06;

    @Nullable
    public String A07;
    public String A08;
    public boolean A09;
    public final String A0A = UUID.randomUUID().toString();

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {78, 108, 99, 42, 121, Field.DDE, 126, 121, 108, 127, 121, Field.DDE, 76, 120, 105, 100, 104, 99, 110, 104, Field.INCLUDEPICTURE, 104, 121, 122, 98, 127, 102, 76, 110, 121, 100, 123, 100, 121, 116, Field.QUOTE, Field.DDE, 64, 108, 102, 104, Field.DDE, 126, 120, 127, 104, Field.DDE, 121, 101, 108, 121, Field.DDE, 100, 121, 42, 126, Field.DDE, 100, 99, Field.DDE, 116, 98, 120, 127, Field.DDE, 76, 99, 105, 127, 98, 100, 105, 64, 108, 99, 100, 107, 104, 126, 121, Field.QUOTE, 117, 96, 97, Field.DDE, 107, 100, 97, 104, Field.QUOTE, Field.TOA, 77, 78, 122, 107, 102, 106, 97, 108, 106, Field.SECTION, 106, 123, 120, 96, 125, 100, Field.INCLUDETEXT, Field.PAGEREF, 42, Field.NUMWORDS, Field.PAGEREF, Field.FILLIN, 48, Field.DDE, Field.GOTOBUTTON, Field.DDE, 48, 61, Field.FORMDROPDOWN, Field.HTMLCONTROL, Field.LISTNUM, Field.CONTROL, Field.SHAPE, 74, Field.CONTROL, Field.ADDIN, 80, 122, Field.SHAPE, 74, Field.SHAPE, 12, 16, 29, 31, 25, 17, 25, 18, 8, Field.AUTONUMLGL, 24, Field.AUTONUMOUT, Field.AUTONUM, 33, 32, 33, 34, Field.DDE, 42, 33, 32, 11, Field.AUTONUM, Field.DDE, 33, 42, 48, Field.PAGEREF, 48, Field.DDE, 43, 42, 15, 33, 61, 6, 17, 5, 1, 17, 7, 0, 32, 29, 25, 17, 114, 105, 110, 118, 114, 98, 78, 99, 30, 1, 13, 31, 60, 17, 24, 13, Field.FILLIN, Field.SYMBOL, Field.USERADDRESS, Field.AUTONUMOUT, Field.BARCODE, Field.FILLIN};
        if (A0C[1].charAt(29) == 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "6qgGoSyjmuhDFT94hunOHzgd3UUS7LMQ";
        strArr[0] = "q1PjRK7gg6WFD8n4pAFO870HLaNMi7ir";
        A0B = bArr;
    }

    static {
        A05();
    }

    private int A00() {
        WindowManager windowManager = (WindowManager) this.A05.getSystemService(A03(194, 6, 88));
        int rotation = windowManager.getDefaultDisplay().getRotation();
        NB adOrientation = A02();
        if (adOrientation == NB.A06) {
            return -1;
        }
        if (adOrientation == NB.A04) {
            if (rotation != 2 && rotation != 3) {
                return 0;
            }
            int rotation2 = A0C[1].charAt(29);
            if (rotation2 == 103) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[3] = "WCZdwi0h9oyTFk4ywD5LtkOxTOpQ29Yc";
            strArr[7] = "4yy96Y2PoNFTEE84mLwUlYETryPZgGhE";
            return 8;
        }
        if (rotation != 2) {
            return 1;
        }
        return 9;
    }

    private final EnumC0711Jj A01() {
        return this.A04.A0C();
    }

    private NB A02() {
        return this.A04.A0D();
    }

    private void A04() {
        this.A09 = true;
    }

    private void A06(Intent intent) {
        C02761d c02761d = this.A04;
        RewardData rewardData = this.A01;
        c02761d.A0G(intent, rewardData, P5.A03(rewardData, this.A0A, this.A06));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    private final void A07(C1059Xc c1059Xc, InterfaceC02700x interfaceC02700x, C02891q c02891q, EnumSet<CacheFlag> enumSet, @Nullable String str) {
        String[] strArr;
        C02761d c02761d = new C02761d(c1059Xc, c02891q, this, str);
        if (IK.A0q(c1059Xc)) {
            C1059Xc c1059Xc2 = this.A05;
            InterfaceC02560i interfaceC02560iA01 = C02570j.A01(c1059Xc, c02891q.A03(), c02761d.A0E());
            InterfaceC0677Ia interfaceC0677IaA09 = c1059Xc.A09();
            String[] strArr2 = A0C;
            if (strArr2[3].charAt(11) == strArr2[7].charAt(11)) {
                A0C[2] = "TkuXboGIr4gI6uBXxoSPLVsF8oObr4N9";
                if (C02570j.A06(c1059Xc2, interfaceC02560iA01, interfaceC0677IaA09)) {
                    this.A05.A0E().A44();
                    this.A02.ABI(this, AdError.NO_FILL);
                    return;
                }
                this.A04 = c02761d;
                c02761d.A0H(c1059Xc, enumSet);
                strArr = A0C;
                if (strArr[3].charAt(11) == strArr[7].charAt(11)) {
                    A0C[1] = "78EqxHXjdVB4uq4fqkQnSqdXUgUnX7wU";
                    return;
                }
            }
        } else {
            this.A04 = c02761d;
            c02761d.A0H(c1059Xc, enumSet);
            strArr = A0C;
            if (strArr[3].charAt(11) == strArr[7].charAt(11)) {
                A0C[1] = "78EqxHXjdVB4uq4fqkQnSqdXUgUnX7wU";
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A08(EnumC0711Jj enumC0711Jj) {
        if (enumC0711Jj.equals(EnumC0711Jj.A08)) {
            this.A05.A0E().AFA(EnumC02500c.A03);
            return;
        }
        if (enumC0711Jj.equals(EnumC0711Jj.A09)) {
            this.A05.A0E().AFA(EnumC02500c.A07);
            return;
        }
        if (enumC0711Jj.equals(EnumC0711Jj.A0B)) {
            this.A05.A0E().AFA(EnumC02500c.A09);
            return;
        }
        if (enumC0711Jj.equals(EnumC0711Jj.A0A)) {
            this.A05.A0E().AFA(EnumC02500c.A08);
            return;
        }
        if (!enumC0711Jj.equals(EnumC0711Jj.A04)) {
            return;
        }
        if (this.A04.A0J()) {
            C0R c0rA0E = this.A05.A0E();
            String[] strArr = A0C;
            if (strArr[5].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A0C[2] = "SZ1DhKHJxqFOmux8c4F7iNiG5ZFRRvjL";
            c0rA0E.AFA(EnumC02500c.A04);
            return;
        }
        if (this.A04.A0I()) {
            this.A05.A0E().AFA(EnumC02500c.A06);
        } else {
            this.A05.A0E().AFA(EnumC02500c.A05);
        }
    }

    public final AbstractC1124Zs A09() {
        return this.A04.A0B();
    }

    public final void A0A(C1059Xc c1059Xc, InterfaceC02700x interfaceC02700x, C02891q c02891q, EnumSet<CacheFlag> enumSet, @Nullable String str, @Nullable String str2, @Nullable RewardData rewardData) {
        this.A05 = c1059Xc;
        this.A02 = interfaceC02700x;
        this.A08 = c02891q.A02();
        String str3 = this.A08;
        this.A06 = str3 != null ? str3.split(A03(107, 1, 19))[0] : A03(0, 0, 5);
        this.A00 = c02891q.A00();
        this.A07 = str2;
        this.A01 = rewardData;
        A07(c1059Xc, interfaceC02700x, c02891q, enumSet, str);
    }

    public final boolean A0B() {
        if (!this.A09) {
            InterfaceC02700x interfaceC02700x = this.A02;
            if (interfaceC02700x != null) {
                interfaceC02700x.ABI(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            }
            return false;
        }
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A05);
        adActivityIntentA04.putExtra(A03(ShapeTypes.FLOW_CHART_CONNECTOR, 24, 76), A00());
        adActivityIntentA04.putExtra(A03(ShapeTypes.MATH_MULTIPLY, 8, 15), this.A0A);
        adActivityIntentA04.putExtra(A03(ShapeTypes.FLOW_CHART_PROCESS, 11, ShapeTypes.ACCENT_BORDER_CALLOUT_3), this.A08);
        adActivityIntentA04.putExtra(A03(ShapeTypes.ACTION_BUTTON_END, 11, ShapeTypes.ELLIPSE_RIBBON), this.A00);
        EnumC0711Jj enumC0711JjA01 = A01();
        A08(enumC0711JjA01);
        adActivityIntentA04.putExtra(A03(ShapeTypes.CHART_STAR, 8, 96), enumC0711JjA01);
        String str = this.A07;
        if (str != null) {
            adActivityIntentA04.putExtra(A03(ShapeTypes.WEDGE_ELLIPSE_CALLOUT, 13, 54), str);
        }
        A06(adActivityIntentA04);
        adActivityIntentA04.addFlags(268435456);
        try {
            ActivityUtils.A03(this.A05);
            KG.A09(this.A05, adActivityIntentA04);
            return true;
        } catch (KE e4) {
            Throwable cause = e4.getCause();
            KE cause2 = e4;
            if (cause != null) {
                cause2 = e4.getCause();
            }
            this.A05.A07().A9C(A03(108, 11, 76), C04347s.A0D, new C04357t(cause2));
            Log.e(A03(90, 17, 7), A03(0, 90, 5), cause2);
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    @Nullable
    public final String A6B() {
        return this.A04.A0E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final AdPlacementType A7L() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02751c
    public final void AA6(AdError adError) {
        InterfaceC02700x interfaceC02700x = this.A02;
        if (interfaceC02700x != null) {
            interfaceC02700x.ABI(this, adError);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02751c
    public final void AA7() {
        A04();
        this.A02.ABH(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02751c
    public final void AE1() {
        this.A03 = new C02710y(this.A05, this.A0A, this, this.A02);
        this.A03.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final boolean AFX() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02751c
    public final void AFg() {
        C02710y c02710y = this.A03;
        if (c02710y != null) {
            c02710y.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final void onDestroy() {
        C02761d c02761d = this.A04;
        if (c02761d != null) {
            c02761d.A0F();
        }
    }
}
