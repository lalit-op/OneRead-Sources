package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZF implements InterfaceC02961x {
    public static byte[] A0C;
    public static String[] A0D = {"gd6Snq8TqC5qGLc", "5Vo8FrFWo5Fl4YG5W1yHT6ZfMsOXSACT", "HYpFHiAeuVvng5d4eXQK0awgijL0SEef", "zgL9OdntC9Jt", "c4pha1QVXZPHNWU", "oPtBq8V8zceab2K03f0YSkruz1vfGvQp", "tGZii7gSURWSZ1CI0FSKqsks", "YmWpveYB3lCv"};
    public static final String A0E;
    public long A02;

    @Nullable
    public RewardedVideoAd A03;

    @Nullable
    public C1B A04;

    @Nullable
    public C0580Eb A05;

    @Nullable
    public YN A06;
    public final C1059Xc A09;
    public final S2SRewardedVideoAdExtendedListener A0A;
    public final AnonymousClass24 A0B;
    public int A00 = 0;
    public boolean A08 = false;
    public long A01 = -1;
    public LD A07 = new LD();

    public static String A0A(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0C = new byte[]{120, Field.CONTROL, 25, Field.HYPERLINK, Field.ADDRESSBLOCK, 25, Field.DOCPROPERTY, 86, Field.HYPERLINK, Field.ADDRESSBLOCK, 25, 80, 74, 25, Field.HYPERLINK, Field.DOCPROPERTY, Field.MERGESEQ, Field.BIDIOUTLINE, Field.HYPERLINK, Field.ADDRESSBLOCK, 64, 25, 80, Field.CONTROL, 25, Field.TOA, Field.MERGESEQ, 86, Field.GREETINGLINE, Field.MERGESEQ, Field.BIDIOUTLINE, 74, 74, 23, 25, 96, 86, 76, 25, 74, Field.ADDIN, 86, 76, Field.DOCPROPERTY, Field.ADDRESSBLOCK, 25, 78, Field.HYPERLINK, 80, 77, 25, Field.SHAPE, 86, Field.MERGESEQ, 25, Field.HYPERLINK, Field.ADDRESSBLOCK, 117, 86, Field.HYPERLINK, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 17, 16, 25, 77, 86, 25, Field.HTMLCONTROL, Field.BIDIOUTLINE, 25, Field.LISTNUM, Field.HYPERLINK, Field.DOCPROPERTY, Field.DOCPROPERTY, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, Field.GLOSSARY, 24, 24, 5, 24, 74, 6, 5, 11, 14, 3, 4, 13, 74, 24, 15, 29, 11, 24, 14, 15, 14, 74, Field.NUMCHARS, 3, 14, 15, 5, 74, 11, 14, Field.BIDIOUTLINE, 77, Field.ADVANCE};
        if (A0D[6].length() != 24) {
            throw new RuntimeException();
        }
        String[] strArr = A0D;
        strArr[4] = "OGOVhUIoezz1oHK";
        strArr[0] = "xl2MkcRK0CWEWUY";
    }

    static {
        A0B();
        A0E = ZF.class.getSimpleName();
    }

    public ZF(AnonymousClass24 anonymousClass24, AnonymousClass27 anonymousClass27, String str) {
        this.A0B = anonymousClass24;
        this.A09 = anonymousClass24.A0B;
        this.A0A = new Z8(str, anonymousClass27, this, anonymousClass24);
    }

    private void A0D(@Nullable String str, @Nullable AdExperienceType adExperienceType, boolean z10) {
        String strA02;
        if (!this.A08 && this.A05 != null) {
            Log.w(A0E, A0A(0, 78, 100));
        }
        A0E(false);
        this.A08 = false;
        C02881p c02881p = new C02881p(this.A0B.A0C, JF.A06, AdPlacementType.REWARDED_VIDEO, JD.A07, 1);
        c02881p.A08(z10);
        if (IK.A1x(this.A09) && (strA02 = KU.A02(this.A09, this.A0B.A06)) != null) {
            AnonymousClass24 anonymousClass24 = this.A0B;
            String[] strArr = A0D;
            String extraHints = strArr[2];
            if (extraHints.charAt(28) != strArr[1].charAt(28)) {
                throw new RuntimeException();
            }
            A0D[6] = "NRWBzlFLQPOGySbiiYXSLDN6";
            anonymousClass24.A06 = strA02;
        }
        c02881p.A06(this.A0B.A06);
        c02881p.A07(this.A0B.A07);
        this.A05 = new C0580Eb(this.A0B.A0B, c02881p);
        this.A05.A0O(new ZH(this));
        this.A05.A0S(str, adExperienceType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(boolean z10) {
        C0580Eb c0580Eb = this.A05;
        if (c0580Eb != null) {
            c0580Eb.A0O(new ZG(this));
            this.A05.A0T(z10);
            this.A05 = null;
        }
    }

    public final long A0G() {
        C0580Eb c0580Eb = this.A05;
        if (c0580Eb != null) {
            return c0580Eb.A0D();
        }
        return -1L;
    }

    public final void A0H() {
        A0E(true);
    }

    public final void A0I() {
        YN yn = this.A06;
        if (yn != null) {
            yn.A02();
        }
    }

    public final void A0J(RewardData rewardData) {
        C0580Eb c0580Eb;
        this.A0B.A03 = rewardData;
        if (this.A08 && (c0580Eb = this.A05) != null) {
            c0580Eb.A0V(rewardData);
        }
    }

    public final void A0K(AdCompanionView adCompanionView) {
        C1B c1b;
        this.A06 = (YN) adCompanionView.getAdCompanionViewApi();
        C1059Xc c1059Xc = this.A09;
        if (c1059Xc != null && (c1b = this.A04) != null) {
            this.A06.A03(c1059Xc, (AbstractC1124Zs) c1b);
        }
    }

    public final void A0L(@Nullable String str, @Nullable AdExperienceType adExperienceType, boolean z10) {
        this.A01 = System.currentTimeMillis();
        try {
            A0D(str, adExperienceType, z10);
        } catch (Exception e4) {
            Log.e(A0E, A0A(78, 31, 55), e4);
            this.A0B.A0B.A07().A9C(A0A(109, 3, 96), C04347s.A0b, new C04357t(e4));
            AdError adErrorInternalError = AdError.internalError(2004);
            this.A0B.A0B.A0E().A2b(LC.A01(this.A01), adErrorInternalError.getErrorCode(), adErrorInternalError.getErrorMessage());
            this.A0A.onError(this.A0B.A00(), adErrorInternalError);
        }
    }

    public final boolean A0M() {
        C0580Eb c0580Eb = this.A05;
        return c0580Eb == null || c0580Eb.A0U();
    }

    public final boolean A0N() {
        return this.A08;
    }

    public final boolean A0O(int i10, long j10) {
        if (!this.A08) {
            this.A0A.onError(this.A0B.A00(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        if (this.A05 != null) {
            this.A02 = System.currentTimeMillis();
            this.A05.A07.A02(i10);
            this.A05.A07.A03(j10);
            this.A05.A0I();
            this.A08 = false;
            return true;
        }
        this.A08 = false;
        return false;
    }
}
