package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2G {
    public static byte[] A03;
    public static String[] A04 = {"WaajtisyqSdmr5n0MmqvTq", "fdIaRasDBQ3mzQVC7YD5nGkHzZAmQvnJ", "WAxtNKI8ST0O8UsrAPtnvhIOfFZAxPRo", "iXpFblfpqQgQYwoemHyqPvk55iTf4XTw", "RtKJcmIp3WHhRmLDIsvrFFxbXoefOAJz", "sGysMZG", "ia7vWYD1O3n4XjJSJMs69oivtzC", "7HN0WjvVbr0DvNKb02v1a"};

    @Nullable
    public C0685Ii A00;
    public final List<String> A02 = new ArrayList();
    public final List<String> A01 = new ArrayList();

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{106, 120, Field.SECTIONPAGES, Field.TOA, Field.INCLUDEPICTURE, 29, 17, 30, 17, 23, 21, Field.GLOSSARY, 17, 20, Field.GLOSSARY, 0, 2, 21, 22, 21, 2, 21, 30, 19, 21, 3, 60, Field.QUOTE, Field.FILLIN, 58, 60, 61, 32, 12, 32, Field.AUTONUM, Field.BARCODE, Field.AUTONUM, 48, Field.FILLIN, Field.AUTONUM, Field.IMPORT, Field.AUTONUMOUT, Field.MACROBUTTON, Field.ASK, Field.AUTONUMLGL, Field.MACROBUTTON, 100, 98, 116, 99, 78, 123, 126, 100, 99, 127, 116, 104, Field.FORMTEXT, Field.AUTOTEXTLIST, Field.NOTEREF, 110, 80, Field.BIDIOUTLINE, 110, Field.HYPERLINK, 110, Field.SECTIONPAGES, Field.ADVANCE, Field.ADVANCE, Field.HYPERLINK, Field.SHAPE, 86, 110, Field.FILESIZE, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.SECTIONPAGES};
    }

    static {
        A01();
    }

    public C2G() {
    }

    public C2G(C0685Ii c0685Ii) {
        this.A00 = c0685Ii;
    }

    public final Map<String, String> A02() {
        HashMap map = new HashMap();
        map.put(A00(47, 12, 86), new JSONArray((Collection) this.A02).toString());
        map.put(A00(26, 16, 20), new JSONArray((Collection) this.A01).toString());
        return map;
    }

    public final void A03() {
        this.A02.clear();
        this.A01.clear();
    }

    public final void A04() {
        this.A02.add(A00(5, 21, 55));
        C0685Ii c0685Ii = this.A00;
        if (c0685Ii != null) {
            c0685Ii.A04(EnumC0684Ih.A0B, null);
        }
    }

    public final void A05() {
        this.A02.add(A00(42, 5, 0));
    }

    public final void A06() {
        this.A02.add(A00(59, 20, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT));
        C0685Ii c0685Ii = this.A00;
        if (c0685Ii != null) {
            c0685Ii.A04(EnumC0684Ih.A0C, null);
        }
    }

    public final void A07(int i10) {
        this.A01.add(String.valueOf(i10));
    }

    public final void A08(C2F c2f) {
        this.A02.add(c2f.A02() + A00(1, 4, 96));
        C0685Ii c0685Ii = this.A00;
        if (c0685Ii != null) {
            c0685Ii.A04(EnumC0684Ih.A09, null);
        }
    }

    public final void A09(C2F c2f, int i10) {
        this.A02.add(c2f.A02() + A00(0, 1, ShapeTypes.ACCENT_BORDER_CALLOUT_1) + i10);
    }

    public final boolean A0A() {
        if (this.A02.isEmpty()) {
            List<String> list = this.A01;
            if (A04[0].length() != 22) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[3] = "1yk3ZSNQ1BStxV76R0ws43k7I6sqjrng";
            strArr[1] = "j3RusJXAZ4GZuuXU7mrgX9kSNDex5H9F";
            if (list.isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
