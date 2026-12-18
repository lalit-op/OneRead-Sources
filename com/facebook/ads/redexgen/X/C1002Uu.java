package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1002Uu implements FR {
    public static byte[] A04;
    public final int A00;
    public final List<C1003Uv> A01;
    public final long[] A02;
    public final long[] A03;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{19};
    }

    public C1002Uu(List<C1003Uv> list) {
        this.A01 = list;
        this.A00 = list.size();
        this.A02 = new long[this.A00 * 2];
        for (int i10 = 0; i10 < cueIndex; i10++) {
            C1003Uv c1003Uv = list.get(i10);
            int i11 = i10 * 2;
            this.A02[i11] = c1003Uv.A01;
            int arrayIndex = i11 + 1;
            this.A02[arrayIndex] = c1003Uv.A00;
        }
        long[] jArr = this.A02;
        this.A03 = Arrays.copyOf(jArr, jArr.length);
        Arrays.sort(this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final List<FQ> A6H(long j10) {
        ArrayList arrayList = null;
        C1003Uv c1003Uv = null;
        SpannableStringBuilder normalCueTextBuilder = null;
        for (int i10 = 0; i10 < this.A00; i10++) {
            long[] jArr = this.A02;
            if (jArr[i10 * 2] <= j10 && j10 < jArr[(i10 * 2) + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C1003Uv c1003Uv2 = this.A01.get(i10);
                if (c1003Uv2.A00()) {
                    if (c1003Uv == null) {
                        c1003Uv = c1003Uv2;
                    } else {
                        String strA00 = A00(0, 1, 53);
                        if (normalCueTextBuilder == null) {
                            normalCueTextBuilder = new SpannableStringBuilder();
                            normalCueTextBuilder.append(c1003Uv.A0C).append((CharSequence) strA00).append(c1003Uv2.A0C);
                        } else {
                            normalCueTextBuilder.append((CharSequence) strA00).append(c1003Uv2.A0C);
                        }
                    }
                } else {
                    arrayList.add(c1003Uv2);
                }
            }
        }
        if (normalCueTextBuilder != null) {
            arrayList.add(new C1003Uv(normalCueTextBuilder));
        } else if (c1003Uv != null) {
            arrayList.add(c1003Uv);
        }
        if (arrayList != null) {
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final long A6i(int i10) {
        boolean z10 = true;
        HD.A03(i10 >= 0);
        if (i10 >= this.A03.length) {
            z10 = false;
        }
        HD.A03(z10);
        return this.A03[i10];
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A6j() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A7A(long j10) {
        int iA0A = C0671Hs.A0A(this.A03, j10, false, false);
        int index = this.A03.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
