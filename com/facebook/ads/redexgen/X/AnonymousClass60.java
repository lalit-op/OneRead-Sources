package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.database.Cursor;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.60, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass60 {
    public static byte[] A00;
    public static String[] A01 = {"BBXCQ1c8lWMx5iTCFSjBAsNmZ8", "uWpSMDe8Dl1QwAjraNXmi3HjN39WCwvV", "Nl77HN8SOPKSqciG8lmOC8DFY50qabgT", "qKAuPB5zte0w", "tHnAlNrx5zeOSNOAYBdYTMmeA", "muO01a58leOoeMmtxXp9cvgd3", "skgH0VF5dzwRL9wPv5", "Mbe4svBdXamA1BIwkYK5rcxDOVieSFVl"};

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[2].charAt(14) != 'i') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "5u7aTW8yax3G";
            strArr[6] = "UvSwr6xgQWJsIweShl";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 109);
            i13++;
        }
    }

    public static void A02() {
        A00 = new byte[]{118, 126, 115, 115, 124, 118, 96, 125, 123, 118, 123, 118, Field.DATA, 36, Field.PAGEREF, Field.BARCODE, Field.DDEAUTO, Field.PAGEREF, Field.BARCODE, 113, 100, 100, Field.DATA, 36, Field.ASK, 101, Field.DDE, 42, Field.DATA, Field.DDEAUTO, 41, 36, 36, 32, 101, 32, 42, Field.BARCODE, 42, Field.PAGEREF, 42, 101, 59, Field.SYMBOL, 36, 61, 34, Field.GLOSSARY, Field.DDEAUTO, Field.SYMBOL, 101, 10, Field.BARCODE, Field.BARCODE, Field.SYMBOL, 34, 41, Field.USERADDRESS, Field.BARCODE, 34, 36, Field.PAGEREF, 2, Field.GLOSSARY, Field.NUMWORDS, Field.SYMBOL, 36, 61, 34, Field.GLOSSARY, Field.DDEAUTO, Field.SYMBOL, Field.PAGEREF, 32, 36, 32, 61, 22, 61, 59, Field.DATA, 42, 34, 32, Field.FILLIN, Field.DDEAUTO};
    }

    static {
        A02();
    }

    public static C03995z A00(ContentResolver contentResolver) {
        String strA01 = A01(72, 14, 36);
        String strA02 = A01(3, 9, ShapeTypes.VERTICAL_SCROLL);
        String strA03 = A01(0, 3, ShapeTypes.RIBBON);
        Cursor cursor = null;
        try {
            Cursor cursorQuery = contentResolver.query(KT.A00(A01(12, 60, 38)), new String[]{strA03, strA02, strA01}, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                C03995z c03995z = new C03995z(null, null, false);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return c03995z;
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndex(strA03));
            String attributionId = cursorQuery.getString(cursorQuery.getColumnIndex(strA02));
            C03995z c03995z2 = new C03995z(string, attributionId, Boolean.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex(strA01))).booleanValue());
            cursorQuery.close();
            return c03995z2;
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }
}
