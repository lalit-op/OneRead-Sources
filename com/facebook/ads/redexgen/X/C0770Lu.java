package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0770Lu {
    public static byte[] A00;
    public static String[] A01 = {"Ja1bzDC4XO6MJovALms6", "IsGiV6tW8eEZvxsgDHoXbhWPQfEYRFJe", "F2wXUvOdg1ErZ5Wo6Cgjufn4T4zC8kyY", "0BOYk9mrV7ZAWg7WZWP8YYSS1bLPwSw8", "ohe2pYr3qvUc9pGZYOoHj0caDSEXBlEt", "i3VOTigCB6pNI1", "51BdPbZeK1jUSv1wKhHS", "aZfUmaE3Xil8RoSsFIMTsgdGf"};

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[1].charAt(18) != strArr[4].charAt(18)) {
                throw new RuntimeException();
            }
            A01[3] = "NODd4hgwoPsa2k2MnOsaUDtymSUydbAu";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.WEDGE_ROUND_RECT_CALLOUT);
            i13++;
        }
    }

    public static void A02() {
        A00 = new byte[]{61, Field.SYMBOL, 58, 14, 31, 18, 30, 21, 24, 30, Field.AUTONUMLGL, 30, 15, 12, 20, 9, 16, 9, Field.DDEAUTO, Field.ASK, Field.QUOTE, 111, 59, 32, 111, 61, 42, 33, 43, 42, 61, 111, 1, Field.DDEAUTO, 59, Field.ASK, Field.SYMBOL, 42, 111, 59, 42, 34, Field.BARCODE, Field.QUOTE, Field.DDEAUTO, 59, 42, 97, 111, 10, 34, Field.BARCODE, 59, Field.AUTONUM, 111, 14, 33, 43, 61, 32, Field.ASK, 43, 111, 25, Field.ASK, 42, 56, 111, 56, Field.ASK, Field.QUOTE, Field.QUOTE, 111, Field.DDE, 42, 111, 61, 42, 59, 58, 61, 33, 42, 43, 97, Field.AUTONUMOUT, 59, Field.DDEAUTO, Field.MACROBUTTON, 44, Field.BARCODE, 5, Field.DDEAUTO, Field.BARCODE, Field.IMPORT, 42, Field.AUTONUM, 59, Field.DDEAUTO, Field.BARCODE};
    }

    static {
        A02();
    }

    public static View A00(C1059Xc c1059Xc, Throwable th2) {
        A03(c1059Xc, th2);
        return new View(c1059Xc);
    }

    public static void A03(C1059Xc c1059Xc, Throwable th2) {
        c1059Xc.A07().A9C(A01(85, 15, 44), C04347s.A1v, new C04357t(th2));
        Log.e(A01(0, 17, 13), A01(17, 68, 57), th2);
    }
}
