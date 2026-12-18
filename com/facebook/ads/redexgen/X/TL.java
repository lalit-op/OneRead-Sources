package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.EditText;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TL implements InterfaceC0750La {
    public static byte[] A04;
    public static String[] A05 = {"ZQ30B3g1EnWzQxn3crjjGmBLF8czgnrz", "nRJ0geoMgiM0DOpSqitarteTb49iW4bu", "zkGhqanHWGORl0FJV2wFc9MBhnbxSqBt", "Ydk0P72aTQrHa0LOhdAcfW", "R4envBHR3aj", "p22B9bEQtnR9xLSz", "XdKDLLdRQiXAjT4HFpZKaT6yuzMG741E", "BfaY"};
    public C1058Xb A00;
    public C8A A01;
    public QG A02;
    public final Executor A03;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.VERTICAL_SCROLL);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A04 = new byte[]{107, 110, 110, 104, 109, 96, 104, 106, 111, 107, 106, 105, 110, 104, 107, 64, Field.MERGESEQ, Field.FILESIZE, Field.SECTIONPAGES, Field.SECTION, Field.FORMCHECKBOX, Field.FORMTEXT, 64, Field.SECTIONPAGES, 74, 74, Field.FORMCHECKBOX, Field.FORMTEXT, Field.SECTION, Field.FORMTEXT, 64, Field.AUTOTEXT, Field.FILESIZE, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.FILESIZE, Field.AUTOTEXT, Field.SECTIONPAGES, Field.FORMTEXT, Field.AUTOTEXT, Field.AUTOTEXT, Field.SECTION, Field.AUTOTEXT, Field.FORMTEXT, Field.FORMCHECKBOX, 10, Field.AUTOTEXT, 20, 16, Field.INCLUDETEXT, Field.AUTOTEXT, 23, Field.FORMCHECKBOX, 16, Field.INCLUDETEXT, Field.SECTION, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.SECTION, Field.SECTIONPAGES, 64, 23, 64, 21, 64, Field.FORMTEXT, 18, Field.SECTION, Field.FORMTEXT, Field.SECTION, 16, Field.INCLUDEPICTURE, 20, 21, Field.INCLUDETEXT, Field.FILESIZE, 21, Field.INCLUDETEXT, 116, 86, Field.AUTOTEXTLIST, Field.ADVANCE, 82, Field.HTMLCONTROL, 30, Field.GOTOBUTTON, 42, 115, 60, Field.FILLIN, 59, Field.AUTONUM, 33, 32, 115, Field.BARCODE, 60, Field.AUTONUMOUT, 58, 61, 115, Field.GOTOBUTTON, 32, 115, 42, 60, Field.ASK, 115, Field.FILLIN, 60, 115, Field.IMPORT, Field.AUTONUM, Field.EQ, Field.ASK, Field.AUTONUMOUT, 108, 115, Field.NUMWORDS, 60, 36, 115, Field.IMPORT, 60, 115, 42, 60, Field.ASK, 115, 33, Field.AUTONUM, Field.QUOTE, 33, 60, Field.IMPORT, Field.ASK, 48, Field.AUTONUM, 115, Field.FILLIN, 59, Field.AUTONUM, 115, 58, 32, 32, Field.ASK, Field.AUTONUM, 108, Field.FORMDROPDOWN, 101, 110, 100, 32, 82, 101, 112, 111, 114, 116, Field.AUTONUMOUT, 11, 2, 23, Field.INCLUDEPICTURE, 43, 2, 19, 19, 6, 13, 6, 7, Field.BIDIOUTLINE, Field.NUMWORDS, 25, 25, 31, 9, 9, Field.PAGEREF, 14, 21, 17, 31, 20, 14, 12, 25, 8, 10, 2, 31, 20, Field.GOTOBUTTON, 4, 9, 42, Field.PAGEREF, 32, 44, Field.FILLIN, 61, 22, 61, 32, 36, 44, Field.LISTNUM, Field.DOCPROPERTY, 80, Field.BIDIOUTLINE, Field.CONTROL, 77, 102, 77, 86, 82, Field.BIDIOUTLINE, Field.CONTROL, 108, 96, 97, 105, 102, 104, 80, 102, 107, 32, 33, Field.IMPORT, Field.FILLIN, Field.AUTONUM, Field.DDE, Field.AUTONUMOUT, 48, Field.DDE, 43, 42, 61, Field.AUTONUMLGL, 36, Field.EQ, Field.AUTONUMOUT, Field.EQ, 36, Field.EQ, 116, 112, 106, 122, Field.FORMTEXT, 112, 119, 127, 118, 106, 108, 122, 109, 64, 118, 123, 122, 113, 107, 118, 121, 118, 122, 109};
    }

    static {
        A06();
    }

    public TL(Executor executor, C8A c8a, C1059Xc c1059Xc) {
        this.A00 = c1059Xc.A01();
        this.A02 = QY.A01(this.A00);
        this.A03 = executor;
        this.A01 = c8a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A04(String str) {
        QU qu = new QU();
        QU qu2 = new QU();
        QU qu3 = new QU();
        qu.put(A02(257, 15, 96), C03985y.A00().A03());
        qu.put(A02(220, 9, ShapeTypes.BORDER_CALLOUT_2), A02(15, 15, 13));
        qu.put(A02(ShapeTypes.CHART_STAR, 11, 18), A02(0, 15, 38));
        qu.put(A02(ShapeTypes.GEAR_9, 12, 5), A02(30, 48, 9));
        qu.put(A02(197, 11, 54), (System.currentTimeMillis() / 1000) + A02(0, 0, ShapeTypes.ELLIPSE_RIBBON_2));
        String strA07 = this.A01.A07();
        if (strA07 != null) {
            qu3.put(A02(208, 12, 70), strA07);
        }
        if (A05[2].charAt(28) != 'S') {
            throw new RuntimeException();
        }
        A05[1] = "6c1y5rO2F72616lTK87Vm3xCzjJjlGKf";
        qu2.put(A02(229, 11, 59), str);
        String clientToken = C0740Kq.A01(qu3);
        qu2.put(A02(248, 9, 102), clientToken);
        String clientToken2 = C0740Kq.A01(qu2);
        qu.A04(A02(240, 8, 47), clientToken2);
        return qu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(C8A c8a) {
        this.A01 = c8a;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0750La
    public final void ACY() {
        Activity activityA00 = ActivityUtils.A00();
        if (activityA00 == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activityA00);
        builder.setTitle(A02(160, 14, 28));
        EditText editText = new EditText(activityA00);
        editText.setSingleLine(false);
        editText.setImeOptions(1073741824);
        editText.setHint(A02(84, 65, 44));
        editText.setMaxLines(2);
        editText.setMinLines(2);
        builder.setView(editText);
        builder.setNegativeButton(A02(78, 6, 72), new LX(this));
        builder.setPositiveButton(A02(ShapeTypes.FLOW_CHART_SORT, 11, ShapeTypes.VERTICAL_SCROLL), new LY(this, editText));
        builder.create().show();
    }
}
