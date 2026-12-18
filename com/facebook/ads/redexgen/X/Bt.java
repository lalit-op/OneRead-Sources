package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Bt {
    public static String[] A02 = {"ESBDEf5TGpIlPNlaK", "CFy8tTB", "6qe0qu0ibVEcKGfh7EvVwRhtqHBuEa1w", "V1Y5IBnxryXU9mIwJ4bJ5ToLD3C0Yk13", "4NTFTO6GqkeHPDwUARd0ySppWOd6l1dR", "CrEf7MIuMgaulYPqfRythdBqg4S56GJr", "vnXboZq45YJMaiP9ml0KXw1b9fE53h1M", "mdidS6i6KL2UNszMr3NEyBGV7VKvKKkC"};
    public int A00;
    public final C0655Hc A01 = new C0655Hc(8);

    private long A00(BW bw) throws InterruptedException, IOException {
        bw.ADP(this.A01.A00, 0, 1);
        int i10 = this.A01.A00[0] & 255;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int mask = 128;
        int length = 0;
        while (value == 0) {
            mask >>= 1;
            length++;
        }
        int value = mask ^ (-1);
        int i11 = i10 & value;
        bw.ADP(this.A01.A00, 1, length);
        for (int i12 = 0; i12 < length; i12++) {
            int value2 = i12 + 1;
            i11 = (i11 << 8) + (this.A01.A00[value2] & FunctionEval.FunctionID.EXTERNAL_FUNC);
        }
        int mask2 = this.A00;
        int value3 = length + 1;
        this.A00 = mask2 + value3;
        return i11;
    }

    public final boolean A01(BW bw) throws InterruptedException, IOException {
        long jA70 = bw.A70();
        long j10 = 1024;
        if (jA70 != -1 && jA70 <= 1024) {
            j10 = jA70;
        }
        int i10 = (int) j10;
        boolean z10 = false;
        bw.ADP(this.A01.A00, 0, 4);
        long jA0M = this.A01.A0M();
        this.A00 = 4;
        while (jA0M != 440786851) {
            int bytesToSearch = this.A00 + 1;
            this.A00 = bytesToSearch;
            String[] strArr = A02;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "l1PkIDTfiQThV6hLB2tjOKdQnzuVnbjV";
            strArr2[7] = "5y1xvAdDSVehJ56urXHmNFO2pNzfP9GT";
            if (bytesToSearch == i10) {
                return false;
            }
            bw.ADP(this.A01.A00, 0, 1);
            jA0M = ((jA0M << 8) & (-256)) | ((long) (this.A01.A00[0] & 255));
        }
        long jA00 = A00(bw);
        long j11 = this.A00;
        if (jA00 == Long.MIN_VALUE) {
            return false;
        }
        if (jA70 != -1 && j11 + jA00 >= jA70) {
            return false;
        }
        while (true) {
            int bytesToSearch2 = this.A00;
            if (bytesToSearch2 >= j11 + jA00) {
                return ((long) bytesToSearch2) == j11 + jA00;
            }
            long jA01 = A00(bw);
            if (A02[2].charAt(30) == 'F') {
                throw new RuntimeException();
            }
            A02[4] = "KE3nQOOCyGcxuS2VNFQSv9Xwlad9oCTx";
            if (jA01 == Long.MIN_VALUE) {
                return z10;
            }
            long jA02 = A00(bw);
            if (jA02 < 0) {
                return false;
            }
            if (A02[5].charAt(8) != 'M') {
                throw new RuntimeException();
            }
            A02[4] = "oAhGCMJduqwag2F3qzvWFprzvodLwUMc";
            if (jA02 > 2147483647L) {
                return false;
            }
            if (jA02 != 0) {
                int i11 = (int) jA02;
                String[] strArr3 = A02;
                if (strArr3[0].length() != strArr3[1].length()) {
                    String[] strArr4 = A02;
                    strArr4[3] = "DpgTASio69ZqWxB525eChTWXhoKF6GpR";
                    strArr4[7] = "IdVdUYmR5RRrY4br74pFew5qFgYpPWK6";
                    bw.A3L(i11);
                    this.A00 += i11;
                } else {
                    A02[4] = "dJss32nVjAcsiV2OBHnTjFQq6mdmK3qb";
                    bw.A3L(i11);
                    this.A00 += i11;
                }
            }
            z10 = false;
        }
    }
}
