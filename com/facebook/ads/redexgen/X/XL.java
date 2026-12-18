package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XL implements K7 {
    public static byte[] A01;
    public final /* synthetic */ C1058Xb A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.INCLUDETEXT, 64, Field.INCLUDEPICTURE, 119, 102, 107, 103, 108, 97, 103, 76, 103, 118, 117, 109, 112, 105, 15, Field.AUTONUMOUT, Field.BARCODE, 34, 42, Field.BARCODE, Field.SYMBOL, Field.DDEAUTO, Field.BARCODE, Field.USERADDRESS, 122, Field.BARCODE, Field.DATA, Field.DATA, Field.AUTONUMLGL, Field.DATA, 116, 121, 104, 123, 105, 114, Field.FILESIZE, 105, 114, 115, 127, 118, 126};
    }

    public XL(C1058Xb c1058Xb) {
        this.A00 = c1058Xb;
    }

    @Override // com.facebook.ads.redexgen.X.K7
    public final void A94(int i10, Throwable th2) {
        Log.e(A00(0, 17, 13), A00(17, 17, 85), th2);
        this.A00.A07().A9C(A00(34, 12, 21), i10, new C04357t(th2));
    }
}
