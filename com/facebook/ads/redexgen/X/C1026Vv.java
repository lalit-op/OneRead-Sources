package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1026Vv implements BV {
    public static byte[] A04;
    public static String[] A05 = {"89ZAS4gKAvfsCOhGFLRndaPlzH5Jylu0", "WDj0w8iYShPhw5JkNLQVjMzFidij1YMB", "SZD8V9ebG6DMCxkEToUDQHseHkwYH45y", "flB69VC8Ebs69L5nDVZVAs6kLxLMfW9p", "Dc9Giep11FBAOEJK", "fiVRhSZcsaoyqUlEeIiHO4czNXpaN55t", "HHz5E2PDkz6p7na9zQig", "GASwop9kiLfFsL9tAHZWlbr16muWtU3x"};
    public static final BY A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final C1025Vu A02;
    public final C0655Hc A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-8, -13, -30};
        if (A05[3].charAt(6) != 'C') {
            throw new RuntimeException();
        }
        A05[6] = "Dcf";
    }

    static {
        A01();
        A06 = new C1027Vw();
        A07 = C0671Hs.A08(A00(0, 3, 105));
    }

    public C1026Vv() {
        this(0L);
    }

    public C1026Vv(long j10) {
        this.A01 = j10;
        this.A02 = new C1025Vu();
        this.A03 = new C0655Hc(2786);
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A02.A4Y(bx, new C0547Cp(0, 1));
        bx.A5G();
        bx.AEd(new WU(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        int i10 = bw.read(this.A03.A00, 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(i10);
        if (!this.A00) {
            this.A02.ADN(this.A01, true);
            this.A00 = true;
        }
        this.A02.A4B(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A00 = false;
        this.A02.AEb();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        C0655Hc c0655Hc = new C0655Hc(10);
        int startPosition = 0;
        while (true) {
            bw.ADP(c0655Hc.A00, 0, 10);
            c0655Hc.A0Y(0);
            if (c0655Hc.A0G() != A07) {
                break;
            }
            c0655Hc.A0Z(3);
            int iA0D = c0655Hc.A0D();
            startPosition += iA0D + 10;
            bw.A3L(iA0D);
        }
        bw.AES();
        bw.A3L(startPosition);
        int syncBytes = startPosition;
        int i10 = 0;
        while (true) {
            bw.ADP(c0655Hc.A00, 0, 5);
            c0655Hc.A0Y(0);
            int headerPosition = c0655Hc.A0I();
            if (headerPosition != 2935) {
                i10 = 0;
                bw.AES();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                bw.A3L(syncBytes);
            } else {
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                int headerPosition3 = A3.A05(c0655Hc.A00);
                if (headerPosition3 == -1) {
                    return false;
                }
                bw.A3L(headerPosition3 - 5);
            }
        }
    }
}
