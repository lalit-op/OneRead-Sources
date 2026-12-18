package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EN {
    public static byte[] A03;
    public static String[] A04 = {"UShKNNFg87kJKFq9zZ4MXrM1TZqBqByP", "bNbNgwYs44UALuoZhh", "UOZFjFwmfZ6Uk9K0z0C", "pvrkJysKsIVU", "ICsDSmeasSqv6BvMkmxncpzNQ0k3b5KN", "yTEFvUo2j", "amPx4bchTjSSxZ8pJApIWlQt7YwmxhXF", "zL4iYMzloDmr1aHfk19k2KMtR5ocnLoy"};
    public BV A00;
    public final BX A01;
    public final BV[] A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 47);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        String[] strArr = A04;
        if (strArr[6].charAt(23) != strArr[7].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[2] = "BFR1v4rNBeEaqGbowcf";
        strArr2[5] = "QYASgTnFJ";
        A03 = new byte[]{-52, -61, 6, 18, 24, 15, 7, -61, 21, 8, 4, 7, -61, 23, 11, 8, -61, 22, 23, 21, 8, 4, 16, -47, -17, 16, 15, 6, -63, 16, 7, -63, 21, 9, 6, -63, 2, 23, 2, 10, 13, 2, 3, 13, 6, -63, 6, 25, 21, 19, 2, 4, 21, 16, 19, 20, -63, -55};
    }

    static {
        A01();
    }

    public EN(BV[] bvArr, BX bx) {
        this.A02 = bvArr;
        this.A01 = bx;
    }

    public final BV A02(BW bw, Uri uri) throws InterruptedException, IOException {
        BV bv = this.A00;
        if (bv != null) {
            return bv;
        }
        for (BV bv2 : this.A02) {
            try {
                if (bv2.AFL(bw)) {
                    this.A00 = bv2;
                    bw.AES();
                    break;
                }
                continue;
            } catch (EOFException unused) {
            } catch (Throwable th2) {
                bw.AES();
                throw th2;
            }
            bw.AES();
        }
        BV bv3 = this.A00;
        if (bv3 != null) {
            bv3.A8V(this.A01);
            return this.A00;
        }
        throw new V7(A00(24, 34, ShapeTypes.ACCENT_BORDER_CALLOUT_1) + C0671Hs.A0S(this.A02) + A00(0, 24, ShapeTypes.ACCENT_BORDER_CALLOUT_3), uri);
    }

    public final void A03() {
        if (this.A00 != null) {
            this.A00 = null;
        }
    }
}
