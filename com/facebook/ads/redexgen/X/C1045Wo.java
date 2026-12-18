package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1045Wo implements AV {
    public static byte[] A01;
    public static String[] A02 = {"uFnK", "23brwyJGPu3ZknDoMNdw3hVXVLFEULQy", "FtMR8ROvDO4Zz8SuhvbrIDHAZ1hbcqSx", "4tDbtxEkY45WyXaQwFKWRvOHK17MthWz", "P3L0", "jQPyzSgXTRUrKPul", "L4bq6z2eevSU7Qg95t0o6YCr4fHdh5", "Io3idew6HPzrUVEIzO8xEfp6xkmYSMtW"};
    public final /* synthetic */ C1044Wn A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[5].length() == 27) {
                throw new RuntimeException();
            }
            A02[5] = "3SKjhf7gYf6c2NzhB";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 109);
            i13++;
        }
    }

    public static void A01() {
        A01 = new byte[]{109, 97, Field.BIDIOUTLINE, 104, 121, 116, 114, Field.TOA, 111, 124, 126, 118, 18, 60, Field.AUTONUMLGL, Field.AUTONUMOUT, 41, Field.GOTOBUTTON, Field.AUTONUMLGL, 60, 123, Field.GOTOBUTTON, Field.AUTONUM, 43, Field.AUTONUMOUT, Field.DATA, Field.DATA, Field.GOTOBUTTON, Field.SYMBOL, Field.IMPORT, 34, 123, Field.IMPORT, 58, 41, 60, Field.USERADDRESS, 123, 58, Field.DDEAUTO, Field.BARCODE, Field.GOTOBUTTON, Field.AUTONUMOUT, 123, Field.IMPORT, 58, Field.GLOSSARY, Field.USERADDRESS, Field.AUTONUMLGL, 56, 34, 97, 123, Field.QUOTE, 0, 5, 2, 25, 31, 5, 3, 80, 17, 5, 20, 25, 31, 80, 4, 25, 29, 21, 3, 4, 17, 29, 0, 80, Field.HYPERLINK, 22, 2, 17, 29, 21, 80, 0, 31, 3, 25, 4, 25, 31, 30, 80, 29, 25, 3, 29, 17, 4, 19, 24, Field.AUTOTEXTLIST, 74, 80, Field.AUTOTEXT, 108, 105, 110, 117, 115, 105, 111, 60, 125, 105, 120, 117, 115, 60, 104, 117, 113, 121, 111, 104, 125, 113, 108, 60, Field.AUTONUMOUT, 111, 101, 111, 104, 121, 113, 60, 127, 112, 115, 127, 119, 60, 113, 117, 111, 113, 125, 104, 127, 116, Field.AUTONUMLGL, Field.ASK, 60};
    }

    static {
        A01();
    }

    public C1045Wo(C1044Wn c1044Wn) {
        this.A00 = c1044Wn;
    }

    public /* synthetic */ C1045Wo(C1044Wn c1044Wn, AY ay) {
        this(c1044Wn);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void ABO(long j10) {
        Log.w(A00(2, 10, ShapeTypes.BORDER_CALLOUT_2), A00(12, 41, 54) + j10);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void AC8(long j10, long j11, long j12, long j13) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A00(53, 52, 29));
        sb2.append(j10);
        String strA00 = A00(0, 2, 44);
        sb2.append(strA00);
        sb2.append(j11);
        sb2.append(strA00);
        sb2.append(j12);
        sb2.append(strA00);
        sb2.append(j13);
        sb2.append(strA00);
        sb2.append(this.A00.A03());
        sb2.append(strA00);
        sb2.append(this.A00.A04());
        String string = sb2.toString();
        if (!C1044Wn.A0q) {
            String message = A00(2, 10, ShapeTypes.BORDER_CALLOUT_2);
            Log.w(message, string);
            return;
        }
        throw new C0493Ab(string, null);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void ACj(long j10, long j11, long j12, long j13) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A00(105, 50, ShapeTypes.BORDER_CALLOUT_3));
        sb2.append(j10);
        String strA00 = A00(0, 2, 44);
        sb2.append(strA00);
        sb2.append(j11);
        sb2.append(strA00);
        sb2.append(j12);
        sb2.append(strA00);
        sb2.append(j13);
        sb2.append(strA00);
        sb2.append(this.A00.A03());
        sb2.append(strA00);
        sb2.append(this.A00.A04());
        String string = sb2.toString();
        if (C1044Wn.A0q) {
            throw new C0493Ab(string, null);
        }
        String[] strArr = A02;
        String str = strArr[4];
        String message = strArr[0];
        if (str.length() != message.length()) {
            throw new RuntimeException();
        }
        A02[3] = "q4b4TTgkvPPQBYTsQFxk23ASltXkXf65";
        String message2 = A00(2, 10, ShapeTypes.BORDER_CALLOUT_2);
        Log.w(message2, string);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void ACr(int i10, long j10) {
        if (this.A00.A0R != null) {
            this.A00.A0R.ACs(i10, j10, SystemClock.elapsedRealtime() - this.A00.A0E);
        }
    }
}
