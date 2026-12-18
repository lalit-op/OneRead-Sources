package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GN {
    public static String[] A04 = {"1e59kXQlLqMkYu", "73uDxCsdQKWLV7ukq8JJdZs18UKd6swo", "mCuMZDHsEtXcrT2f0", "82", "pR5c7vVXcuaoTTpQp", "OeCOW4uYvzA4LVqnaAabDbQ1U", "2mUnq0j6yY0W6wQrn1U3Lg5rNBUJPBqf", "6oWLaazoE5vpCSBDL9uHOzoNvgEAVE9"};
    public final int A00;
    public final GK A01;

    @Nullable
    public final Object A02;
    public final C04819o[] A03;

    public GN(C04819o[] c04819oArr, GJ[] gjArr, @Nullable Object obj) {
        this.A03 = c04819oArr;
        this.A01 = new GK(gjArr);
        this.A02 = obj;
        this.A00 = c04819oArr.length;
    }

    public final boolean A00(int i10) {
        return this.A03[i10] != null;
    }

    public final boolean A01(GN gn) {
        if (gn == null || gn.A01.A01 != this.A01.A01) {
            return false;
        }
        for (int i10 = 0; i10 < this.A01.A01; i10++) {
            if (!A02(gn, i10)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A02(GN gn, int i10) {
        if (gn == null) {
            return false;
        }
        C04819o[] c04819oArr = this.A03;
        String[] strArr = A04;
        if (strArr[0].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[0] = "XY11p18RHVDFci";
        strArr2[3] = "x2";
        return C0671Hs.A0g(c04819oArr[i10], gn.A03[i10]) && C0671Hs.A0g(this.A01.A00(i10), gn.A01.A00(i10));
    }
}
