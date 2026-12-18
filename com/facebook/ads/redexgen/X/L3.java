package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class L3 {
    public static byte[] A00;
    public static final Pattern A01;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ELLIPSE_RIBBON);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{Field.AUTOTEXTLIST, Field.DDE, 2, Field.LISTNUM, 16, 5, Field.DDE, 2, Field.LISTNUM, 42, 16, Field.BIDIOUTLINE, 11, Field.SHAPE, 44, Field.LISTNUM, Field.HYPERLINK, 42, 48, Field.BIDIOUTLINE, 43, 44, Field.SHAPE, Field.HTMLCONTROL, 120, 78, Field.TOA, Field.TOA, Field.GREETINGLINE, Field.DOCPROPERTY, Field.AUTOTEXT, Field.NUMWORDS, Field.NOTEREF, Field.AUTOTEXT, Field.LISTNUM, Field.HYPERLINK, 80, Field.NUMWORDS, Field.AUTOTEXT, Field.TOA, Field.LISTNUM, Field.HYPERLINK, Field.GREETINGLINE, 33, Field.DDE, Field.GLOSSARY, 108, 36, Field.QUOTE, 33, Field.FILLIN, 32, Field.DDE, Field.DDE, 41, 108, Field.QUOTE, Field.ASK, Field.EQ};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int i10) {
        if (i10 <= 0) {
            return null;
        }
        float rate = new Random().nextFloat();
        if (rate >= 1.0f / i10) {
            return null;
        }
        return A00();
    }

    public static String A03(Context context, @Nullable Throwable th2) {
        int iA0H = IK.A0H(context);
        int maxStacktraceLines = IK.A02(context);
        return A06(th2, iA0H, maxStacktraceLines, IK.A1A(context));
    }

    public static String A04(String str) {
        Matcher matcher = A01.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    public static String A06(@Nullable Throwable th2, int i10, int i11, boolean z10) {
        String strA02 = A02(0, 0, ShapeTypes.RIBBON);
        if (th2 == null) {
            return strA02;
        }
        try {
            TU tu = new TU();
            L1 tt = tu;
            if (i11 >= 0) {
                tt = new TS(tt, i11);
            }
            if (i10 >= 0) {
                tt = new TR(tt, i10, i10);
            }
            if (z10) {
                tt = new TT(tt);
            }
            L1 input = new TV(tu, 1, tt);
            th2.printStackTrace(new PrintWriter(new L2(input)));
            input.flush();
            return tu.toString();
        } catch (Exception unused) {
            return strA02;
        }
    }

    public static boolean A08(L0 l10) {
        String middle = l10.A02();
        if (middle == null) {
            return false;
        }
        if (A0A(middle)) {
            return true;
        }
        Iterator<String> it = l10.A01().iterator();
        while (it.hasNext()) {
            if (A0A(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = l10.A00().iterator();
        while (it2.hasNext()) {
            if (A0A(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(String str) {
        return str.contains(A02(43, 16, 62));
    }
}
