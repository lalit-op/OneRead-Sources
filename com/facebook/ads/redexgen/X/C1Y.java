package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1Y {
    public static byte[] A01;
    public static final /* synthetic */ C1Y[] A02;
    public static final C1Y A03;
    public static final C1Y A04;
    public static final C1Y A05;
    public final String A00;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{24, 23, 18, Field.NUMWORDS, 1, 14, 12, Field.NUMWORDS, 29, 31, 29, 22, Field.NUMWORDS, 3, 1, Field.NUMCHARS, 11, 10, 12, 3, 1, 22, 16, 18, 16, Field.NUMWORDS, 22, 119, 101, 98, 118, 105, 101, 119, 127, 112, 114, 101, 99, 97, 99, 104, 101};
    }

    static {
        A02();
        String strA01 = A01(27, 16, 0);
        A05 = new C1Y(strA01, 0, strA01);
        String strA02 = A01(13, 14, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        A04 = new C1Y(strA02, 1, strA02);
        String strA03 = A01(0, 13, ShapeTypes.LEFT_RIGHT_RIBBON);
        A03 = new C1Y(strA03, 2, strA03);
        A02 = new C1Y[]{A05, A04, A03};
    }

    public C1Y(String str, int i10, String str2) {
        super(str, i10);
        this.A00 = str2;
    }

    public static C1Y A00(String str) {
        for (C1Y c1y : values()) {
            if (c1y.A00.equalsIgnoreCase(str)) {
                return c1y;
            }
        }
        return A03;
    }

    public static C1Y valueOf(String str) {
        return (C1Y) Enum.valueOf(C1Y.class, str);
    }

    public static C1Y[] values() {
        return (C1Y[]) A02.clone();
    }
}
