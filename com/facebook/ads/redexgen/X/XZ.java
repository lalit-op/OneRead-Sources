package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XZ extends C7a {
    public static byte[] A00;
    public static final C7U A01;
    public static final C7U A02;
    public static final C7U[] A03;
    public static final String A04;
    public static final String A05;
    public static final String A06;
    public static final String A07;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{19, 14, 19, Field.HTMLCONTROL, Field.BARCODE, 44, Field.DDE, 36, Field.DDE, 60, Field.DDE, Field.NOTEREF, Field.DDEAUTO, 58, Field.FILLIN, Field.PAGEREF, Field.NOTEREF, Field.NUMCHARS, 7, 3, 13, 6, Field.NUMWORDS, Field.NOTEREF, Field.BARCODE, 32, Field.DDE, 58, Field.DDE, Field.NOTEREF, Field.ASK, Field.FILLIN, 60, Field.NOTEREF, Field.DDE, 48, 33, 59, 60, 59, Field.NOTEREF, 64, 59, Field.DDE, 36, Field.DDE, 43, 60, Field.NOTEREF, Field.AUTOTEXTLIST, Field.NOTEREF, Field.DDEAUTO, 58, Field.FILLIN, Field.PAGEREF, Field.NOTEREF, 13, 30, 13, 6, Field.NUMCHARS, Field.NUMWORDS, Field.NOTEREF, Field.BARCODE, 32, Field.DDE, 58, Field.DDE, Field.NOTEREF, Field.NUMCHARS, 7, 3, 13, 6, Field.NUMWORDS, Field.FORMTEXT, 8, Field.AUTONUMLGL, Field.DDEAUTO, Field.DATA, 61, Field.SYMBOL, 36, 34, Field.QUOTE, 109, 58, Field.PAGEREF, Field.DATA, Field.QUOTE, 109, Field.SYMBOL, Field.BARCODE, Field.AUTONUMOUT, 36, Field.QUOTE, 42, 109, Field.SYMBOL, 34, 109, 41, Field.DATA, 33, Field.DATA, Field.SYMBOL, Field.DATA, 109, Field.DDEAUTO, Field.PAGEREF, 36, 33, 41, 33, Field.DATA, Field.USERADDRESS, Field.USERADDRESS, 109, Field.SYMBOL, 34, Field.ASK, Field.DATA, Field.QUOTE, Field.USERADDRESS, 99, 22, Field.EQ, 41, Field.USERADDRESS, Field.MACROBUTTON, Field.AUTONUM, 59, 127, 43, 48, Field.AUTONUMOUT, 58, Field.EQ, 113, Field.BIDIOUTLINE, 77, 80, Field.BIDIOUTLINE, 74, Field.HTMLCONTROL, Field.FORMTEXT, 74, Field.USERADDRESS, 78, 76, Field.CONTROL, Field.FORMDROPDOWN, Field.SHAPE, 76, Field.FORMCHECKBOX, Field.USERADDRESS, Field.DOCPROPERTY, Field.HTMLCONTROL, Field.FORMCHECKBOX, 36, Field.IMPORT, 36, Field.GLOSSARY, Field.AUTONUMLGL, Field.GOTOBUTTON, 2, 25, 29, 19, 24, 25, 2, 6, 8, 3, Field.GOTOBUTTON, 4, 9, 80, Field.MERGESEQ, Field.AUTOTEXT, Field.SECTION, 74, Field.CONTROL};
    }

    static {
        A04();
        A02 = new C7U(0, A00(ShapeTypes.ACTION_BUTTON_DOCUMENT, 8, 73), A00(ShapeTypes.FLOW_CHART_CONNECTOR, 16, 58));
        A01 = new C7U(1, A00(ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, 5, 82), A00(ShapeTypes.FLOW_CHART_TERMINATOR, 4, 44));
        A03 = new C7U[]{A02, A01};
        A07 = XZ.class.getSimpleName();
        C7U[] c7uArr = A03;
        String strA00 = A00(ShapeTypes.MATH_MULTIPLY, 6, 0);
        A05 = C7a.A02(strA00, c7uArr);
        A06 = C7a.A03(strA00, A03, A01);
        A04 = A00(5, 71, 76) + A02.A01 + A00(0, 3, 23) + A00(ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS, 6, 101) + A00(4, 1, 53) + C1057Xa.A09.A01 + A00(3, 1, 86);
    }

    public XZ(C7W c7w) {
        super(c7w);
    }

    @Override // com.facebook.ads.redexgen.X.C7a
    public final String A06() {
        return A00(ShapeTypes.MATH_MULTIPLY, 6, 0);
    }

    @Override // com.facebook.ads.redexgen.X.C7a
    public final C7U[] A0A() {
        return A03;
    }

    public final Cursor A0B() {
        return A05().rawQuery(A05, null);
    }

    public final String A0C(String str) throws SQLiteException, IllegalArgumentException {
        if (!TextUtils.isEmpty(str)) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = A05().rawQuery(A06, new String[]{str});
                String string = cursorRawQuery.moveToNext() ? cursorRawQuery.getString(A02.A00) : null;
                if (!TextUtils.isEmpty(string)) {
                    cursorRawQuery.close();
                    return string;
                }
                String string2 = UUID.randomUUID().toString();
                ContentValues contentValues = new ContentValues(2);
                contentValues.put(A02.A01, string2);
                contentValues.put(A01.A01, str);
                A05().insertOrThrow(A00(ShapeTypes.MATH_MULTIPLY, 6, 0), null, contentValues);
                cursorRawQuery.close();
                return string2;
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th2;
            }
        }
        throw new IllegalArgumentException(A00(ShapeTypes.ELLIPSE_RIBBON_2, 14, ShapeTypes.RIBBON_2));
    }

    public final void A0D(C1058Xb c1058Xb) {
        try {
            A05().execSQL(A04);
        } catch (SQLException e4) {
            if (c1058Xb.A04().A8f()) {
                Log.e(A07, A00(76, 49, 105), e4);
            }
        }
    }
}
