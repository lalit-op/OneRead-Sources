package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0792Mq {
    public static byte[] A08;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final String A07;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{5, 14, 12, Field.USERADDRESS, 2, 14, 15, 21, 4, 15, 21, Field.USERADDRESS, 13, 14, 0, 5, 4, 5, Field.USERADDRESS, 12, 18, 56, Field.EQ, Field.USERADDRESS, Field.AUTONUMOUT, 60, Field.AUTONUMLGL, 34, 15, 36, Field.SYMBOL, 61, Field.AUTONUMLGL, 15, 61, Field.QUOTE, 24, 31, 24, 5, 24, 16, 29, Field.DDEAUTO, 4, 3, 29, Field.FORMCHECKBOX, Field.INCLUDETEXT, 74, Field.AUTOTEXT, 116, 77, Field.SECTIONPAGES, Field.FILESIZE, Field.SECTIONPAGES, Field.HYPERLINK, Field.INCLUDEPICTURE, 116, Field.FORMTEXT, Field.HYPERLINK, 16, 19, 29, 24, Field.QUOTE, 15, 8, 29, 14, 8, Field.QUOTE, 17, 15, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.INCLUDEPICTURE, 64, Field.SHAPE, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.DOCPROPERTY, 111, Field.DOCPROPERTY, Field.GREETINGLINE, Field.ADVANCE, 111, Field.ADDRESSBLOCK, Field.INCLUDEPICTURE, 59, 43, 58, Field.FILLIN, 36, 36, 23, 58, Field.DDE, 41, 44, Field.EQ, 23, Field.PAGEREF, 59, Field.DATA, Field.USERADDRESS, Field.DATA, Field.DATA, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.AUTONUMLGL, 4, 61, Field.GOTOBUTTON, Field.AUTONUMLGL, Field.GOTOBUTTON, Field.DATA, Field.MACROBUTTON, 4, Field.AUTONUM, Field.DATA};
    }

    public C0792Mq(String str, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.A07 = str;
        this.A01 = j10;
        this.A03 = j11;
        this.A04 = j12;
        this.A00 = j13;
        this.A05 = j14;
        this.A02 = j15;
        this.A06 = j16;
    }

    public final Map<String, String> A02() {
        HashMap map = new HashMap(7);
        map.put(A00(36, 11, 96), this.A07);
        map.put(A00(21, 15, 65), String.valueOf(this.A01));
        map.put(A00(61, 13, 109), String.valueOf(this.A03));
        map.put(A00(74, 15, 33), String.valueOf(this.A04));
        map.put(A00(0, 21, ShapeTypes.BORDER_CALLOUT_2), String.valueOf(this.A00));
        map.put(A00(89, 15, 89), String.valueOf(this.A05));
        map.put(A00(47, 14, 58), String.valueOf(this.A02));
        map.put(A00(104, 17, 74), String.valueOf(this.A06));
        return map;
    }
}
