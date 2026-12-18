package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class QY {

    @Nullable
    public static QE A00;
    public static byte[] A01;
    public static String[] A02 = {"b", "jWWIi2TrnHAAyoG5itvaKpzBpE6rwsKb", "4piz2zd6PBPCOA5LKuru6huyc0Gk9hmI", "ThWxRwfxtMClt6xxWNEGrvPqHoOGiBgN", "VC0ltrZe3ujZ5yBmE9F34w5pTHRf8GMT", "g0Z7XyqsbnnTrD4DkPgr08gcmreNHhpx", "VVYGWntGozQ2sTcwE1XxLnyTeGzWkyyX", "XVqTwdXEkxL4UUDwn3dakWK60VTsxJd5"};
    public static final Set<String> A03;
    public static final Set<String> A04;
    public static final AtomicBoolean A05;

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A01 = new byte[]{36, 101, 110, 8, Field.DOCPROPERTY, Field.INCLUDETEXT, 11, 77, 77, 2, 127, 10, 123, 99, Field.TOA, 104, 8, Field.DOCPROPERTY, 98, 15, 86, Field.ADVANCE, Field.GREETINGLINE, Field.ADDIN, 8, 82, 77, 74, 8, 111, Field.DOCPROPERTY, Field.TOA, Field.ADDIN, 7, 48, 127, 32, 7, 58, Field.ASK, 2, Field.BARCODE, 42, 33, Field.USERADDRESS, 34, 103, Field.NUMWORDS, 33, 42, 8, 36, 58, Field.USERADDRESS, 126, Field.PAGEREF, 26, 36, 99, Field.AUTONUMLGL, 30, Field.BARCODE, 113, Field.FORMTEXT, 13, 127, 119, 30, 59, 10, 123, Field.AUTONUM, 3, 12, 43, Field.QUOTE, Field.ASK, 123, 61, Field.BARCODE, 59, Field.AUTONUM, Field.USERADDRESS, 14, 10, 44, Field.AUTONUMLGL, 23, 0, 42, 14, 114, Field.FILESIZE, 107, 64, Field.ADDIN, 82, 74, Field.CONTROL, 78, 76, Field.MERGESEQ, Field.SECTIONPAGES, 5, Field.FORMCHECKBOX, 64, Field.INCLUDEPICTURE, 74, Field.CONTROL, 64, 5, 76, Field.MERGESEQ, 76, Field.ADDIN, 4, 113, 115, 113, 96, 31, Field.NOTEREF, Field.FORMCHECKBOX, 115, Field.MERGESEQ, 77, 98, Field.AUTOTEXT, 2, Field.ADDRESSBLOCK, Field.NOTEREF, 124, 123, 77, Field.FORMCHECKBOX, 80, 124, 97, Field.NUMCHARS, 64, Field.AUTOTEXTLIST, 78, 100, 20, Field.QUOTE, Field.AUTONUM, Field.USERADDRESS, Field.PAGEREF, Field.FILLIN, 59, Field.AUTONUM, Field.SYMBOL, Field.GOTOBUTTON, 8, 58, 56, Field.MACROBUTTON, Field.GOTOBUTTON, 8, 56, Field.SYMBOL, 7, 12, 29, 30, 6, Field.NUMWORDS, 2, 19, 8, 61, Field.DOCPROPERTY, 32, Field.AUTONUMLGL, 9, Field.AUTONUMLGL, 13, 36, Field.GREETINGLINE, Field.IMPORT, 82, Field.EQ, Field.EQ, Field.GOTOBUTTON, 3, 36, 23, Field.DATA, 21, 33, Field.GLOSSARY, Field.SHAPE, 11, 1, Field.AUTONUM, Field.LISTNUM, 109};
    }

    static {
        A07();
        A03 = new HashSet();
        A04 = new HashSet();
        A03.add(A05(6, 29, 2));
        A04.add(A05(ShapeTypes.ACTION_BUTTON_BEGINNING, 29, 95));
        A04.add(A05(35, 29, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        A04.add(A05(64, 29, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        A04.add(A05(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 29, 17));
        A05 = new AtomicBoolean();
    }

    public static QG A00(C7N c7n) {
        return A03(true, c7n);
    }

    public static QG A01(C7N c7n) {
        return A02(true, c7n);
    }

    public static QG A02(boolean z10, C7N c7n) {
        QK qk = new QK();
        QN qnA04 = A04(c7n);
        if (!A0B(c7n)) {
            qk.A02(A04);
            qk.A01(A03);
        }
        if (KV.A04()) {
            Map<String, String> mapA02 = KV.A02();
            String[] strArr = A02;
            if (strArr[2].charAt(7) == strArr[1].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "6CjO7LbqJIONUadrRHmx0RuGBypxStir";
            strArr2[3] = "VKsjD9ddp6JrHwn0FL0Df9QGs7RhJ4JT";
            qnA04.A08(mapA02);
        }
        QI qiA00 = QI.A00();
        QK networkModuleConfigurationBuilder = qk.A00(qnA04.A09());
        return qiA00.A01(networkModuleConfigurationBuilder.A03(z10).A04(c7n.A04().A8f()).A05(), c7n.A07(), LQ.A01());
    }

    public static QG A03(boolean z10, C7N c7n) {
        return QI.A00().A01(new QK().A03(z10).A00(A04(c7n).A09()).A04(c7n.A04().A8f()).A05(), c7n.A07(), LQ.A01());
    }

    public static QN A04(C7N c7n) {
        A08(c7n);
        QN qn = new QN();
        if (A0B(c7n) || KV.A04()) {
            qn.A02(360000).A04(120000);
        } else {
            qn.A02(IK.A08(c7n)).A04(IK.A0A(c7n));
        }
        qn.A03(IK.A09(c7n)).A05(IK.A0B(c7n)).A06(IK.A0C(c7n));
        synchronized (QY.class) {
            if (A00 != null && (A00 instanceof QE)) {
                qn.A07(A00);
            }
        }
        return qn;
    }

    public static void A06() {
        A05.set(true);
    }

    public static void A08(C7N c7n) {
        if (!A05.get()) {
            c7n.A07().A9C(A05(ShapeTypes.ACTION_BUTTON_BLANK, 7, 81), C04347s.A20, new C04357t(A05(93, 23, 29)));
        }
    }

    public static synchronized void A09(QE qe2) {
        A00 = qe2;
    }

    public static boolean A0A(C7N c7n) {
        int i10 = Build.VERSION.SDK_INT;
        String strA05 = A05(ShapeTypes.FLOW_CHART_PUNCHED_TAPE, 16, 111);
        if (i10 < 17) {
            return Settings.System.getInt(c7n.getContentResolver(), strA05, 0) != 0;
        }
        int i11 = Settings.Global.getInt(c7n.getContentResolver(), strA05, 0);
        if (A02[0].length() != 1) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[2] = "6SlcDzdssqL5L6jmaJN4q0YtRJ9ZiIN0";
        strArr[1] = "IhCDgNyX5tEXKuNPsF1SGphg5lyX1n5g";
        return i11 != 0;
    }

    public static boolean A0B(C7N c7n) {
        String strA7x = c7n.A04().A7x();
        if (!TextUtils.isEmpty(strA7x)) {
            String urlPrefix = A05(3, 3, 30);
            if (!strA7x.endsWith(urlPrefix)) {
                String urlPrefix2 = A05(0, 3, 50);
                if (strA7x.endsWith(urlPrefix2)) {
                }
            }
            return true;
        }
        return false;
    }
}
