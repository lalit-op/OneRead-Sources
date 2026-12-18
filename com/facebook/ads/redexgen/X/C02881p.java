package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.AdSettings;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02881p {
    public static String[] A0D = {"erlsxJKV5RGKo0fyhsjft4C8myFkBTFD", "xxCOSS58nTJL4g358MAx2boWparhVsnt", "50HA7KO7TX73z1", "kwTSvTyvqMkAeNvnsZNufhK8xoNKpC5A", "CvvJJ5wn5WoPjh", "PJeUG8MSArG13FCqdbuWaTyquTMQa3YW", "KbVXHt7uQSAfPtAdYM2eE220TAgmiqZ3", "QWgxf2msfb1fWKXeTjGnwNJbVHOPLzwf"};
    public int A00;
    public long A01;

    @Nullable
    public RewardData A02;

    @Nullable
    public EnumC0695Is A03;

    @Nullable
    public String A04;

    @Nullable
    public String A05;
    public boolean A06;
    public final JD A07;
    public final JF A08;
    public final String A09;

    @Nullable
    public final EnumSet<CacheFlag> A0A;
    public final int A0B;
    public final AdPlacementType A0C;

    public C02881p(String str, JF jf2, AdPlacementType adPlacementType, JD jd2, int i10) {
        this(str, jf2, adPlacementType, jd2, i10, EnumSet.of(CacheFlag.NONE));
    }

    public C02881p(String str, JF jf2, AdPlacementType adPlacementType, JD jd2, int i10, @Nullable EnumSet<CacheFlag> cacheFlags) {
        this.A09 = str;
        this.A0C = adPlacementType;
        this.A07 = jd2;
        this.A0B = i10;
        this.A0A = cacheFlags;
        this.A08 = jf2;
        this.A00 = -1;
    }

    public final AdPlacementType A00() {
        AdPlacementType adPlacementType = this.A0C;
        if (adPlacementType != null) {
            return adPlacementType;
        }
        JD jd2 = this.A07;
        if (jd2 == null) {
            return AdPlacementType.NATIVE;
        }
        if (jd2 == JD.A07) {
            return AdPlacementType.INTERSTITIAL;
        }
        return AdPlacementType.BANNER;
    }

    public final C0703Ja A01(C1059Xc c1059Xc, JK jk, @Nullable AdExperienceType adExperienceType) {
        C0747Kx c0747Kx;
        String adTypeString;
        String str = this.A09;
        JD jd2 = this.A07;
        if (jd2 != null) {
            c0747Kx = new C0747Kx(jd2.A03(), this.A07.A02());
        } else {
            c0747Kx = null;
        }
        JF jf2 = this.A08;
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) {
            adTypeString = AdSettings.getTestAdType().getAdTypeString();
        } else {
            adTypeString = null;
        }
        C0703Ja c0703Ja = new C0703Ja(c1059Xc, str, c0747Kx, jf2, adTypeString, this.A0B, AdSettings.isTestMode(c1059Xc), AdSettings.isMixedAudience(), jk, L3.A01(IK.A0I(c1059Xc)), this.A04, adExperienceType != null ? adExperienceType.getAdExperienceType() : null);
        String[] strArr = A0D;
        if (strArr[2].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[0] = "1YKhexqCB6oyofjWexJTrFb8PReFz0lW";
        strArr2[3] = "PDYLpd11u8hpbIrKg4rw9QV8MRNrtAlX";
        return c0703Ja;
    }

    public final void A02(int i10) {
        this.A00 = i10;
    }

    public final void A03(long j10) {
        this.A01 = j10;
    }

    public final void A04(@Nullable RewardData rewardData) {
        this.A02 = rewardData;
    }

    public final void A05(@Nullable EnumC0695Is enumC0695Is) {
        this.A03 = enumC0695Is;
    }

    public final void A06(@Nullable String str) {
        this.A04 = str;
    }

    public final void A07(@Nullable String str) {
        this.A05 = str;
    }

    public final void A08(boolean z10) {
        this.A06 = z10;
    }
}
