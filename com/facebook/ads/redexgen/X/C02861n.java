package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02861n {
    public static byte[] A00;
    public static String[] A01 = {"kdNZsDbIr2FjUgQ6", "G4tbE8YXKkBHtbRzjHgF1iVs8BhQX3ki", "rgsd1nh14jUfY0oEDkCzVbJlkUwrdBXO", "6d8i19T6TQ9xRiUYh6SOmARBfT83lkdi", "2FsjHYpAfMpiihTdUse", "xtyrzkpFCSmXtl0pVvZtRxgukiiALNOU", "PnjWz3Ubzat8tEiN6RTB47L4MZQANY1H", "IONaBzwOxfylvpW8Ch"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[6].charAt(12) != strArr[5].charAt(12)) {
                break;
            }
            A01[2] = "wyIfRhN1EoOdsBbK5VRzuRP5Lc7uqmgb";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            byte b10 = (byte) ((bArrCopyOfRange[i13] - i12) - 100);
            if (A01[0].length() == 15) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[3] = "fUzr4JaNgjTtoWHz8k6HkVts9HpSP1Qi";
            strArr2[1] = "zuQx1GaumRIGoFj6MrcQJkCLkICnzrhi";
            bArrCopyOfRange[i13] = b10;
            i13++;
        }
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-88, -30, -18, -25, -26};
    }

    static {
        A01();
    }

    public static void A02(C1059Xc c1059Xc, AbstractC1124Zs abstractC1124Zs, boolean z10, InterfaceC02841l interfaceC02841l) {
        if (!IK.A1a(c1059Xc)) {
            C6M c6m = new C6M(c1059Xc);
            C1X c1xA06 = abstractC1124Zs.A0h().A0D().A06();
            c6m.A0d(new C0685Ii(abstractC1124Zs.A0m(), c1059Xc.A09()));
            if (c1xA06 == null) {
                interfaceC02841l.ABz(AdError.CACHE_ERROR);
                return;
            }
            if (c1xA06.A0J()) {
                interfaceC02841l.AC0();
                if (A01[2].charAt(7) != '1') {
                    throw new RuntimeException();
                }
                A01[0] = "84TqyqDRqUmJCVM8";
                return;
            }
            C6I c6i = new C6I(c1xA06.A0E(), abstractC1124Zs.A0L(), abstractC1124Zs.A0K());
            c6i.A04 = true;
            if (IK.A1T(c1059Xc)) {
                c6i.A03 = A00(0, 5, 22);
            }
            int i10 = C02831k.A00[c1xA06.A09().ordinal()];
            if (i10 == 1 || i10 == 2) {
                c6m.A0X(c6i);
            }
            c6m.A0b(new C6K(abstractC1124Zs.A0k().A01(), -1, -1, abstractC1124Zs.A0L(), abstractC1124Zs.A0K()));
            c6m.A0b(new C6K(c1xA06.A0D(), -1, -1, abstractC1124Zs.A0L(), abstractC1124Zs.A0K()));
            c6m.A0W(new C1112Zg(c1059Xc, interfaceC02841l, c6m, c1xA06, z10), new C6F(abstractC1124Zs.A0L(), abstractC1124Zs.A0K()));
            return;
        }
        interfaceC02841l.AC0();
    }
}
