package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.proguard.annotations.DoNotStrip;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F6 extends AbstractC1128Zw {
    public static C6M A0D;
    public static byte[] A0E;
    public static String[] A0F = {"YJVWhBFSVFKs7NrWmWULGh", "0GvTyPfIpVaCupDTXIuhVv", "vKmpQ0k2zgunQxdAFsx7Wlk6dmYtSCUc", "dqRYVPDeGy45RCRFCWIUPRHRtp9NBigI", "NSweCua6lZ8ChPFZ3cKnaOBscLcsrWLc", "HenZyTRrHhMHTWT00jKprDJGPW9d4C4V", "lvvcgtkpn6JHhS0LrJ19j3FN0lJsZZOv", "GmBDkEWrzwPugE8SLtTHysECIxUFQGpg"};
    public long A00;
    public AnonymousClass14 A01;
    public AnonymousClass15 A02;
    public C1B A03;
    public C1059Xc A04;
    public EnumC0711Jj A05;

    @Nullable
    @DoNotStrip
    public OM A06;
    public String A07;

    @Nullable
    public String A08;

    @Nullable
    public String A09;
    public String A0A;
    public final String A0B = UUID.randomUUID().toString();
    public final AtomicBoolean A0C = new AtomicBoolean();

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.LEFT_RIGHT_RIBBON);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0E = new byte[]{56, Field.AUTONUMOUT, Field.AUTONUM, Field.AUTONUM, 48, Field.SYMBOL, 48, Field.FILLIN, 58, 56, 48, 33, 48, Field.FILLIN, 10, Field.FILLIN, 58, 33, Field.AUTONUMOUT, 33, 60, 58, 59, 108, 99, 82, 108, 110, 121, 100, 123, 100, 121, 116, 9, 2, 11, 3, 4, 15, 14, 43, 14, Field.DDEAUTO, 11, 30, 11, Field.DATA, 31, 4, 14, 6, 15, Field.INCLUDETEXT, 76, 77, 64, Field.NOTEREF, Field.ADDRESSBLOCK, 64, Field.FORMTEXT, Field.FORMCHECKBOX, 109, Field.NOTEREF, Field.ADDRESSBLOCK, Field.NOTEREF, 12, 16, 29, 31, 25, 17, 25, 18, 8, Field.AUTONUMLGL, 24, Field.CONTROL, Field.DOCPROPERTY, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.SECTION, 78, Field.TOA, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 104, Field.DOCPROPERTY, 78, Field.SECTIONPAGES, Field.TOA, Field.FORMDROPDOWN, Field.FORMTEXT, Field.FORMDROPDOWN, 78, Field.NOTEREF, Field.TOA, 108, Field.SECTIONPAGES, Field.GREETINGLINE, 4, 19, 7, 3, 19, 5, 2, 34, 31, Field.NUMWORDS, 19, 104, 127, 109, 123, 104, 126, Field.TOA, 127, 104, 108, 127, 104, Field.AUTOTEXT, Field.NOTEREF, 86, 25, 14, Field.NUMCHARS, 10, 25, 15, 14, 15, 61, 2, 15, 14, 4, 42, 15, Field.GLOSSARY, 10, 31, 10, 41, 30, 5, 15, 7, 14, Field.CONTROL, 64, 82, Field.INCLUDETEXT, Field.CONTROL, Field.SECTION, 64, Field.SECTION, 122, Field.FORMDROPDOWN, 76, Field.SECTION, 64, 74, 124, 103, 96, 120, 124, 108, 64, 109, Field.FORMDROPDOWN, 76, 64, 82, 113, Field.BIDIOUTLINE, Field.DOCPROPERTY, 64};
    }

    static {
        A08();
    }

    private void A06() {
        C2Z c2zA00 = C2Z.A00(this.A04);
        AnonymousClass15 anonymousClass15 = this.A02;
        c2zA00.A06(anonymousClass15, anonymousClass15.A00());
    }

    private void A07() {
        if (this.A02 != null) {
            try {
                C2Z.A00(this.A04).A05(this.A02);
            } catch (Exception unused) {
            }
        }
    }

    private void A09(Intent intent) {
        int i10 = super.A00;
        String strA04 = A04(77, 24, 89);
        if (i10 != -1) {
            ContentResolver contentResolver = this.A04.getContentResolver();
            if (A0F[3].charAt(29) != 'i') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[7] = "ryaiaZaF8EzuUPZd67FeoIG9jUALGHZG";
            strArr[6] = "XITZtpYy2wf6QHmOozCOnY6Xlkm3ca51";
            if (Settings.System.getInt(contentResolver, A04(1, 22, 43), 0) != 1) {
                int i11 = super.A00;
                if (A0F[2].charAt(2) != 'm') {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0F;
                strArr2[1] = "mo2n49jFbf8CHvb7nubztA";
                strArr2[0] = "3h0LYrxRFByrgEG7Z48zJG";
                intent.putExtra(strA04, i11);
                return;
            }
        }
        if (!IK.A0f(this.A04)) {
            intent.putExtra(strA04, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B(C1059Xc c1059Xc, C1122Zq c1122Zq, int i10) {
        if (i10 >= c1122Zq.A0c()) {
            return;
        }
        C0599Eu c0599EuA0e = c1122Zq.A0e(i10);
        A0D = new C6M(c1059Xc);
        A0D.A0d(new C0685Ii(c0599EuA0e.A0m(), c1059Xc.A09()));
        C02871o.A02(c1059Xc, A0D, c0599EuA0e);
        A0D.A0W(new F7(this, i10 == 0, c1059Xc, c0599EuA0e, c1122Zq, i10), new C6F(c0599EuA0e.A0L(), A04(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 14, 91)));
    }

    private void A0C(boolean z10) {
        if (this.A05 == EnumC0711Jj.A0C) {
            A0E(z10);
            return;
        }
        EnumC0711Jj enumC0711Jj = this.A05;
        String[] strArr = A0F;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[4] = "1yOiFacRiwJanRzqDJ6A5hJ77lYfziAe";
        strArr2[5] = "McEelBumOV7dKb1zb6BdvUT5HG6VvrgI";
        if (enumC0711Jj == EnumC0711Jj.A0E) {
            A0F(z10);
        } else if (this.A05 == EnumC0711Jj.A0D) {
            A0D(z10);
        } else {
            A0F(z10);
        }
    }

    private void A0D(boolean z10) {
        C6M c6m = new C6M(this.A04);
        boolean z11 = IK.A1c(this.A04) && C03865m.A0A(this.A03.A0N());
        if (z11) {
            C03865m unifiedAssetsLoader = new C03865m(c6m, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z11, new C1134a2(this));
            c6m.A0d(new C0685Ii(((AbstractC1124Zs) this.A03).A0m(), this.A04.A09()));
            unifiedAssetsLoader.A0B();
            return;
        }
        C02861n.A02(this.A04, (AbstractC1124Zs) this.A03, z10, new C1133a1(this));
    }

    private void A0E(boolean z10) {
        C6M c6m = new C6M(this.A04);
        c6m.A0d(new C0685Ii(((AbstractC1124Zs) this.A03).A0m(), this.A04.A09()));
        C02871o.A03(this.A04, c6m, (C0599Eu) this.A03);
        c6m.A0W(new C1138a6(this), new C6F(this.A03.A0L(), A04(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 14, 91)));
    }

    private void A0F(boolean z10) {
        boolean z11 = false;
        if (this.A03.A0Z()) {
            C1122Zq c1122Zq = (C1122Zq) this.A03;
            for (int i10 = 0; i10 < c1122Zq.A0c(); i10++) {
                if (TextUtils.isEmpty(c1122Zq.A0e(i10).A0h().A0D().A08())) {
                    this.A01.ACT(this, AdError.INTERNAL_ERROR);
                    return;
                }
            }
            A0B(this.A04, c1122Zq, 0);
            return;
        }
        C6M c6m = new C6M(this.A04);
        c6m.A0d(new C0685Ii(((AbstractC1124Zs) this.A03).A0m(), this.A04.A09()));
        if (IK.A1c(this.A04) && C03865m.A0A(this.A03.A0N())) {
            z11 = true;
        }
        boolean zA0a = this.A03.A0a();
        if (z11) {
            C03865m unifiedAssetsLoader = new C03865m(c6m, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z11, new C1136a4(this, zA0a));
            unifiedAssetsLoader.A0B();
            return;
        }
        C0599Eu c0599Eu = (C0599Eu) this.A03;
        if (TextUtils.isEmpty(c0599Eu.A0h().A0D().A08())) {
            this.A01.ACT(this, AdError.INTERNAL_ERROR);
        } else {
            C02871o.A02(this.A04, c6m, c0599Eu);
            c6m.A0W(new F8(this, z10, zA0a, c0599Eu, this), new C6F(c0599Eu.A0L(), A04(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 14, 91)));
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1128Zw
    public final int A0G() {
        C1B c1b = this.A03;
        if (c1b != null) {
            return c1b.A0D();
        }
        String[] strArr = A0F;
        if (strArr[4].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0F[3] = "zy8kAWNFspHhc9OUOOhBHMIK4AaCMilm";
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1128Zw
    public final C1B A0H() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1128Zw
    public final boolean A0I() {
        if (!this.A0C.get()) {
            return false;
        }
        this.A03.A0P(super.A01);
        String strA03 = P5.A03(super.A02, this.A0B, this.A07);
        this.A03.A0Q(super.A02);
        this.A03.A0T(strA03);
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A04);
        adActivityIntentA04.putExtra(A04(ShapeTypes.GEAR_9, 8, 91), this.A05);
        adActivityIntentA04.putExtra(A04(ShapeTypes.VERTICAL_SCROLL, 25, 21), this.A03);
        adActivityIntentA04.putExtra(A04(34, 19, 20), this.A03);
        adActivityIntentA04.putExtra(A04(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 8, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), this.A0B);
        if (strA03 != null) {
            adActivityIntentA04.putExtra(A04(ShapeTypes.BORDER_CALLOUT_2, 15, 100), strA03);
        }
        adActivityIntentA04.putExtra(A04(66, 11, 2), this.A0A);
        adActivityIntentA04.putExtra(A04(101, 11, 8), this.A00);
        String str = this.A09;
        if (str != null) {
            adActivityIntentA04.putExtra(A04(53, 13, 87), str);
        }
        A09(adActivityIntentA04);
        adActivityIntentA04.setFlags(adActivityIntentA04.getFlags() | 268435456);
        ActivityUtils.A03(this.A04);
        try {
            KG.A09(this.A04, adActivityIntentA04);
        } catch (KE e4) {
            Throwable cause = e4.getCause();
            KE cause2 = e4;
            if (cause != null) {
                cause2 = e4.getCause();
            }
            this.A04.A07().A9C(A04(23, 11, ShapeTypes.ACCENT_BORDER_CALLOUT_2), C04347s.A01, new C04357t(cause2));
        }
        String[] strArr = A0F;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[1] = "L0ou65zbaEHIK9W1EiRqjH";
        strArr2[0] = "MlzKsAmmQguOmiSj0COpPP";
        return true;
    }

    public final void A0J(C1059Xc c1059Xc, AnonymousClass14 anonymousClass14, C02891q c02891q, boolean z10, @Nullable String str, @Nullable String str2) {
        this.A0C.set(false);
        this.A04 = c1059Xc;
        this.A01 = anonymousClass14;
        this.A0A = c02891q.A02();
        this.A00 = c02891q.A00();
        this.A09 = str2;
        String str3 = this.A0A;
        this.A07 = str3 != null ? str3.split(A04(0, 1, 25))[0] : A04(0, 0, 20);
        this.A03 = C1B.A00(c02891q.A03(), this.A04);
        this.A03.A0R(str);
        this.A03.A0O(c02891q.A01().A06());
        if (this.A03.A0Z()) {
            this.A08 = ((C1122Zq) this.A03).A0e(0).A0m();
        } else {
            this.A08 = ((AbstractC1124Zs) this.A03).A0m();
        }
        boolean zA0a = this.A03.A0a();
        String[] strArr = A0F;
        if (strArr[7].charAt(31) == strArr[6].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[7] = "T6UzDEu82kzY1KsvV3iHB7OkWnIxnMBs";
        strArr2[6] = "PWXGgNcAlDXPEXP1mMx0dPQCA8p68UI5";
        if (zA0a) {
            this.A05 = EnumC0711Jj.A06;
            if (this.A03.A0W()) {
                this.A04.A0E().AFA(EnumC02500c.A04);
            } else {
                this.A04.A0E().AFA(EnumC02500c.A06);
            }
        } else {
            int experienceType = this.A03.A0C();
            if (experienceType == 0) {
                this.A05 = EnumC0711Jj.A0E;
                this.A04.A0E().AFA(EnumC02500c.A09);
            } else if (experienceType == 1) {
                this.A05 = EnumC0711Jj.A0D;
                this.A04.A0E().AFA(EnumC02500c.A08);
            } else if (experienceType == 2) {
                this.A05 = EnumC0711Jj.A03;
                C1059Xc c1059Xc2 = this.A04;
                String[] strArr3 = A0F;
                if (strArr3[7].charAt(31) != strArr3[6].charAt(31)) {
                    String[] strArr4 = A0F;
                    strArr4[7] = "FFkeuuVk1meHqgTyMiNT7tgr8739x7mc";
                    strArr4[6] = "JwuXN3bqyC9CcnquHiHDyzq7R0rb3kLZ";
                    c1059Xc2.A0E().AFA(EnumC02500c.A09);
                } else {
                    String[] strArr5 = A0F;
                    strArr5[7] = "QuYSy7nqZhyT9avsyztjWhd8F7hW1wjU";
                    strArr5[6] = "5b6UXiMlNaCol2aZqv4zpvCfEMtgCuxD";
                    c1059Xc2.A0E().AFA(EnumC02500c.A09);
                }
            } else if (experienceType == 3) {
                this.A05 = EnumC0711Jj.A0C;
                C0R c0rA0E = this.A04.A0E();
                if (A0F[3].charAt(29) != 105) {
                    A0F[3] = "i1vVIMuEE2CogviWDEosGc55NgD83ibP";
                    c0rA0E.AFA(EnumC02500c.A03);
                } else {
                    A0F[2] = "e7mQJdX4ST7JevLzoIctPRomcGPYY6Su";
                    c0rA0E.AFA(EnumC02500c.A03);
                }
            }
        }
        if (IK.A0q(c1059Xc)) {
            if (this.A03.A0Z()) {
                C1122Zq c1122Zq = (C1122Zq) this.A03;
                for (int i10 = c1122Zq.A0c() - 1; i10 >= 0; i10--) {
                    C0599Eu c0599EuA0e = c1122Zq.A0e(i10);
                    if (C02570j.A06(this.A04, C02570j.A01(c1059Xc, c0599EuA0e.A0N(), c0599EuA0e.A0m()), c1059Xc.A09())) {
                        this.A04.A0E().A44();
                        c1122Zq.A0g(i10);
                        return;
                    }
                }
                if (c1122Zq.A0c() == 0) {
                    this.A01.ACT(this, AdError.NO_FILL);
                    return;
                }
            } else if (C02570j.A06(this.A04, C02570j.A01(c1059Xc, c02891q.A03(), ((AbstractC1124Zs) this.A03).A0m()), c1059Xc.A09())) {
                this.A04.A0E().A44();
                this.A01.ACT(this, AdError.NO_FILL);
                return;
            }
        }
        this.A02 = new AnonymousClass15(this.A0B, this, anonymousClass14);
        A06();
        A0C(z10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    @Nullable
    public final String A6B() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final boolean AFX() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final void onDestroy() {
        A07();
    }
}
