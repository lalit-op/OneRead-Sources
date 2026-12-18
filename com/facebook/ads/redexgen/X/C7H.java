package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum C7H {
    A04,
    A05,
    A0J,
    A0C,
    A0E,
    A06,
    A0B,
    A08,
    A0M,
    A0F,
    A0G,
    A03,
    A07,
    A09,
    A0K,
    A0N,
    A0I,
    A0A,
    A0H,
    A0L,
    A0D;

    public static byte[] A00;
    public static String[] A01 = {"SXlbL1CY1HnlFue4Epuvc3q4430g41ka", "Q7EHaqXEYxiQEOiIyqjopxzkHRhZVKtw", "xNF", "uYQgnyI7xn5N5GOR4jmA1ry4yxIflSMQ", "rwtSlkdLuH5KaJR0oY6wYi8G8Rc4X5Yb", "KhrHqa8env5LHobs7dTfjp4HGZPf1i5f", "07o3NElFbIdfTqORF47AUY47", "YWtiaLPvBkX5SyS9ALyLBNGqlxgBLMMn"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[1].charAt(11) == strArr[7].charAt(11)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "W4gBMubxKiZM5LLivtLPs396PBqN8ReM";
            strArr2[0] = "lPif8zo0BCGymIa9nsJJXRn9Vdfcrwfz";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 99);
            i13++;
        }
    }

    public static void A01() {
        byte[] bArr = {103, 116, 116, 103, 127, 20, 25, 25, 26, 19, 23, 24, 64, Field.HTMLCONTROL, 86, Field.FORMCHECKBOX, 122, 113, 120, 107, Field.ADVANCE, Field.DOCPROPERTY, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.ADDIN, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.ADVANCE, 48, 59, 33, Field.AUTONUM, 56, Field.EQ, 21, 2, 2, 31, 2, 15, 18, 15, 9, 31, 30, 11, 8, 6, 15, Field.TOA, Field.INCLUDEPICTURE, 64, 78, Field.HTMLCONTROL, 11, 12, 22, 100, 99, 121, 104, 127, 126, 104, 110, 121, 100, 98, 99, 102, 101, 100, 109, 78, Field.AUTOTEXT, 78, Field.FILESIZE, Field.ADVANCE, Field.AUTOTEXT, 86, 86, Field.SHAPE, Field.INCLUDETEXT, Field.HYPERLINK, Field.DOCPROPERTY, Field.SECTIONPAGES, Field.NUMCHARS, 13, 15, 7, 13, 11, 9, Field.IMPORT, 44, 43, Field.AUTONUM, 48, 20, 25, 16, 5, 22, 1, 18, 97, 122, 125, 123, 122, 64, Field.AUTOTEXTLIST, Field.SHAPE, 82, Field.LISTNUM, Field.INCLUDETEXT, Field.SECTION, Field.TOA, 78, 76, Field.SHAPE, Field.TOA};
        String[] strArr = A01;
        if (strArr[4].charAt(5) == strArr[0].charAt(5)) {
            throw new RuntimeException();
        }
        A01[6] = "Uq";
        A00 = bArr;
    }

    static {
        A01();
    }
}
