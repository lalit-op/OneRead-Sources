package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1054Wx implements HT {
    public static byte[] A04;
    public static String[] A05 = {"Xobc5aSRFsnlTfq950Hm2L3uP2yqTx5R", "l", "qpzLH3olNTSgnmEJfqgMoILAygrv9Gvu", "rA2kHVtwjUdxF3LXQtoL786BdYvsVYLD", "0rBDFyThd5IBv1Jp4I3rS", "drj1vvUtkoX3RGiyI02l8il3i3aSfPCy", "cZlTLMFk7RrLemAAhuy1ARzIYrj9DMLk", "NSM"};

    @Nullable
    public InterfaceC1051Wu A00;

    @Nullable
    public HT A01;
    public final C9C A02;
    public final UO A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-84, -44, -53, -45, -56, -49, -53, -60, 127, -47, -60, -51, -61, -60, -47, -60, -47, 127, -52, -60, -61, -56, -64, 127, -62, -53, -50, -62, -54, -46, 127, -60, -51, -64, -63, -53, -60, -61, -115};
    }

    static {
        A02();
    }

    public C1054Wx(C9C c9c, HG hg2) {
        this.A02 = c9c;
        this.A03 = new UO(hg2);
    }

    private void A01() {
        this.A03.A02(this.A01.A7R());
        C04679a c04679aA7O = this.A01.A7O();
        if (!c04679aA7O.equals(this.A03.A7O())) {
            this.A03.AF4(c04679aA7O);
            this.A02.AC1(c04679aA7O);
        }
    }

    private boolean A03() {
        InterfaceC1051Wu interfaceC1051Wu = this.A00;
        if (interfaceC1051Wu != null && !interfaceC1051Wu.A8h()) {
            boolean zA8r = this.A00.A8r();
            if (A05[1].length() == 23) {
                throw new RuntimeException();
            }
            A05[1] = "Da4vHoBMew1xMnwVwhw0NxQudcM";
            if (zA8r || !this.A00.A8H()) {
                return true;
            }
        }
        return false;
    }

    public final long A04() {
        if (A03()) {
            A01();
            long jA7R = this.A01.A7R();
            if (A05[7].length() == 18) {
                throw new RuntimeException();
            }
            A05[7] = "L098bBK7xK";
            return jA7R;
        }
        return this.A03.A7R();
    }

    public final void A05() {
        this.A03.A00();
    }

    public final void A06() {
        this.A03.A01();
    }

    public final void A07(long j10) {
        this.A03.A02(j10);
    }

    public final void A08(InterfaceC1051Wu interfaceC1051Wu) {
        if (interfaceC1051Wu == this.A00) {
            this.A01 = null;
            this.A00 = null;
        }
    }

    public final void A09(InterfaceC1051Wu interfaceC1051Wu) throws C9F {
        HT htA74 = interfaceC1051Wu.A74();
        if (htA74 != null) {
            HT ht = this.A01;
            if (A05[0].charAt(12) != 'T') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[6] = "G6KpX7Ur5Z0x6RCw4xSrHpY3l6NonZ5O";
            strArr[3] = "DkiI2Rz4cuYvxyrSRslfvXTI6PdAzLXl";
            if (htA74 != ht) {
                if (ht == null) {
                    this.A01 = htA74;
                    this.A00 = interfaceC1051Wu;
                    HT ht2 = this.A01;
                    HT rendererMediaClock = this.A03;
                    ht2.AF4(rendererMediaClock.A7O());
                    A01();
                    return;
                }
                throw C9F.A02(new IllegalStateException(A00(0, 39, 31)));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final C04679a A7O() {
        HT ht = this.A01;
        if (ht != null) {
            return ht.A7O();
        }
        return this.A03.A7O();
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final long A7R() {
        if (A03()) {
            return this.A01.A7R();
        }
        return this.A03.A7R();
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final C04679a AF4(C04679a c04679a) {
        HT ht = this.A01;
        if (ht != null) {
            c04679a = ht.AF4(c04679a);
        }
        this.A03.AF4(c04679a);
        this.A02.AC1(c04679a);
        return c04679a;
    }
}
