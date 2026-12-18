package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.EnumSet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZI implements InterfaceC02961x {
    public static byte[] A0B;
    public static String[] A0C = {"Q9RghtL5kPMxXUG2hlpmHrVaJwYYGwGq", "TIO3FaU0Mikock0w3rckrPhiuYRMfGhJ", "k6SAISDvmHdOF1rkjeEeymm6HvDlJVR0", "eDRhFd25R2oFsFg27vb0d5UADzs1KoZv", "MaVPWgska1IH7XOKtPwNB8GdxIWUIxDt", "dS1g8OO0fBonmOwqVSSlXi39LbvMIXQb", "JdFW5Fpsu4G", "QGzwgj8zvaLwI8"};
    public static final String A0D;

    @Nullable
    public InterstitialAd A01;

    @Nullable
    public AbstractC1124Zs A02;

    @Nullable
    public C0597Es A03;

    @Nullable
    public YN A04;
    public boolean A06;
    public boolean A07;
    public final C1059Xc A08;
    public final InterstitialAdExtendedListener A09;
    public final AnonymousClass20 A0A;
    public long A00 = -1;
    public LD A05 = new LD();

    public static String A0A(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0B = new byte[]{-59, -14, -92, -27, -24, -92, -16, -13, -27, -24, -92, -19, -9, -92, -27, -16, -10, -23, -27, -24, -3, -92, -19, -14, -92, -12, -10, -13, -21, -10, -23, -9, -9, -78, -92, -35, -13, -7, -92, -9, -20, -13, -7, -16, -24, -92, -5, -27, -19, -8, -92, -22, -13, -10, -92, -27, -24, -48, -13, -27, -24, -23, -24, -84, -83, -92, -8, -13, -92, -26, -23, -92, -25, -27, -16, -16, -23, -24, -4, 33, Field.FILLIN, 24, Field.PAGEREF, Field.ASK, Field.FILLIN, Field.NUMCHARS, Field.FILLIN, Field.NUMCHARS, 20, 31, -45, 31, 34, 20, 23, -45, 22, 20, 31, 31, 24, 23, -45, 42, Field.NUMWORDS, Field.NUMCHARS, 31, 24, -45, Field.ASK, Field.NUMWORDS, 34, 42, Field.NUMCHARS, 33, 26, -45, Field.NUMCHARS, 33, Field.FILLIN, 24, Field.PAGEREF, Field.ASK, Field.FILLIN, Field.NUMCHARS, Field.FILLIN, Field.NUMCHARS, 20, 31, -31, 13, Field.NUMCHARS, 21};
    }

    static {
        A0B();
        A0D = ZI.class.getSimpleName();
    }

    public ZI(AnonymousClass20 anonymousClass20, AnonymousClass27 anonymousClass27, String str) {
        this.A0A = anonymousClass20;
        this.A08 = anonymousClass20.A05();
        this.A09 = new Z9(str, anonymousClass27, this);
    }

    public final long A0E() {
        C0597Es c0597Es = this.A03;
        if (c0597Es != null) {
            return c0597Es.A0D();
        }
        return -1L;
    }

    public final void A0F() {
        C0597Es c0597Es = this.A03;
        if (c0597Es != null) {
            c0597Es.A0O(new ZJ(this));
            this.A03.A0T(true);
            this.A03 = null;
            this.A07 = false;
            this.A06 = false;
        }
    }

    public final void A0G() {
        YN yn = this.A04;
        if (yn != null) {
            yn.A02();
        }
    }

    public final void A0H(AdCompanionView adCompanionView) {
        AbstractC1124Zs abstractC1124Zs;
        this.A04 = (YN) adCompanionView.getAdCompanionViewApi();
        C1059Xc c1059Xc = this.A08;
        if (c1059Xc != null && (abstractC1124Zs = this.A02) != null) {
            this.A04.A03(c1059Xc, abstractC1124Zs);
        }
    }

    public final void A0I(@Nullable EnumSet<CacheFlag> enumSet, @Nullable String str) {
        String strA02;
        this.A00 = System.currentTimeMillis();
        if (!this.A07 && this.A03 != null) {
            Log.w(A0D, A0A(0, 78, 22));
        }
        this.A07 = false;
        if (this.A06 && !IK.A0g(this.A08)) {
            this.A08.A07().A9C(A0A(ShapeTypes.DOUBLE_WAVE, 3, 62), C04347s.A0L, new C04357t(A0A(78, 52, 69)));
            AdErrorType adErrorType = AdErrorType.LOAD_CALLED_WHILE_SHOWING_AD;
            this.A08.A0E().A2b(LC.A01(this.A00), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
            this.A09.onError(this.A0A.A01(), new AdError(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage()));
            return;
        }
        C0597Es c0597Es = this.A03;
        if (c0597Es != null) {
            c0597Es.A0O(new ZN(this));
            this.A03.A0J();
            this.A03 = null;
        }
        C02881p c02881p = new C02881p(this.A0A.A09(), JH.A00(this.A08.getResources().getDisplayMetrics()), AdPlacementType.INTERSTITIAL, JD.A07, 1, enumSet);
        if (IK.A1x(this.A08) && (strA02 = KU.A02(this.A08, this.A0A.A07())) != null) {
            AnonymousClass20 anonymousClass20 = this.A0A;
            if (A0C[6].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[3] = "6YCA3PHZSlLj0jmN2b2hvaW99ZyRMwjh";
            strArr[5] = "7PoIPIeUN8KAt8vfreK3c69iBAU82q7R";
            anonymousClass20.A0H(strA02);
        }
        c02881p.A06(this.A0A.A07());
        c02881p.A07(this.A0A.A08());
        c02881p.A04(this.A0A.A03());
        this.A03 = new C0597Es(this.A08, c02881p);
        this.A03.A0O(new ZK(this));
        this.A03.A0R(str);
    }

    public final boolean A0J() {
        C0597Es c0597Es = this.A03;
        return c0597Es == null || c0597Es.A0U();
    }

    public final boolean A0K() {
        return this.A07;
    }

    public final boolean A0L() {
        AdError adError = AdError.SHOW_CALLED_BEFORE_LOAD_ERROR;
        if (!this.A07) {
            this.A08.A0E().A2b(LC.A01(this.A00), adError.getErrorCode(), adError.getErrorMessage());
            this.A09.onError(this.A0A.A01(), adError);
            return false;
        }
        C0597Es c0597Es = this.A03;
        if (c0597Es == null) {
            this.A08.A07().A9C(A0A(ShapeTypes.DOUBLE_WAVE, 3, 62), C04347s.A0S, new C04357t(AdErrorType.INTERSTITIAL_CONTROLLER_IS_NULL.getDefaultErrorMessage()));
            this.A08.A0E().A2b(LC.A01(this.A00), adError.getErrorCode(), adError.getErrorMessage());
            this.A09.onError(this.A0A.A01(), adError);
            return false;
        }
        c0597Es.A0I();
        this.A06 = true;
        this.A07 = false;
        return true;
    }
}
