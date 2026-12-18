package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class BN extends AbstractC1035We<BK, BJ, FS> implements V6 {
    public static byte[] A01;
    public final String A00;

    static {
        A0J();
    }

    public static String A0I(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A01 = new byte[]{-68, -43, -52, -33, -41, -52, -54, -37, -52, -53, -121, -53, -52, -54, -42, -53, -52, -121, -52, -39, -39, -42, -39};
    }

    public abstract FR A0b(byte[] bArr, int i10, boolean z10) throws FS;

    public BN(String str) {
        super(new BK[2], new BJ[2]);
        this.A00 = str;
        A0Y(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC1035We
    /* JADX INFO: renamed from: A0E, reason: merged with bridge method [inline-methods] */
    public final FS A0W(BK bk, BJ bj, boolean z10) {
        try {
            ByteBuffer inputData = bk.A01;
            bj.A09(((C1037Wg) bk).A00, A0b(inputData.array(), inputData.limit(), z10), bk.A00);
            bj.A01(Integer.MIN_VALUE);
            return null;
        } catch (FS e4) {
            return e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC1035We
    /* JADX INFO: renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final FS A0X(Throwable th2) {
        return new FS(A0I(0, 23, 36), th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC1035We
    /* JADX INFO: renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final BK A0T() {
        return new BK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC1035We
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final BJ A0V() {
        return new BJ(this) { // from class: com.facebook.ads.redexgen.X.3A
            public final BN A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.ads.redexgen.X.BJ
            public final void A08() {
                this.A00.A0a(this);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1035We
    /* JADX INFO: renamed from: A0c, reason: merged with bridge method [inline-methods] */
    public final void A0a(BJ bj) {
        super.A0a(bj);
    }

    @Override // com.facebook.ads.redexgen.X.V6
    public final void AF5(long j10) {
    }
}
