package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02871o {
    public static byte[] A00;
    public static String[] A01 = {"SZD1gnuwYC0ZDT5XCpN5wGg04vpvlXtv", "38Pkme0hctlwOycqXgIFmSt4EwGMsPu", "PZ5YSJhnqoOlFoXIJ", "MKZOkal4amZt32sY0duMnYWyMVrdvNv7", "PmMqC", "MtvBWYcgrX5nN2Ecp9gb0xGXALHF8kJ8", "836OSMulKGxVhnpon", "Ud77gBKi5ZcurXFgX0oEk2YfAMQgAhDP"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{25, Field.SHAPE, Field.INCLUDEPICTURE, Field.LISTNUM, Field.HTMLCONTROL, 103, 96, 122, 107, 124, 125, 122, 103, 122, 103, 111, 98, 3, 20, 6, 16, 3, 21, 20, 21, Field.DDEAUTO, 7, 24, 21, 20, 30};
    }

    static {
        A01();
    }

    public static void A02(C1059Xc c1059Xc, C6M c6m, C0599Eu c0599Eu) {
        c6m.A0c(new C6K(c0599Eu.A0k().A01(), C0839Om.A04, C0839Om.A04, c0599Eu.A0L(), A00(17, 14, 99)));
        boolean zA0a = c0599Eu.A0a();
        if (zA0a) {
            C6I c6i = new C6I(c0599Eu.A0H(), c0599Eu.A0L(), A00(17, 14, 99));
            c6i.A04 = true;
            c6i.A03 = A00(0, 5, 37);
            c6m.A0X(c6i);
        }
        boolean isDSL = C0873Pu.A03();
        boolean zA2G = IK.A2G(c1059Xc, isDSL);
        C6I c6i2 = new C6I(c0599Eu.A0h().A0D().A08(), c0599Eu.A0L(), A00(17, 14, 99), c0599Eu.A0h().A0D().A05());
        if (zA0a && !zA2G) {
            c6m.A0X(c6i2);
        } else {
            c6m.A0a(c6i2);
        }
        c6m.A0c(new C6K(c0599Eu.A0h().A0D().A07(), C02821j.A00(c0599Eu.A0h().A0D()), C02821j.A01(c0599Eu.A0h().A0D()), c0599Eu.A0L(), A00(17, 14, 99)));
        Iterator<String> it = c0599Eu.A0h().A0G().A01().iterator();
        while (isDSL) {
            String url = it.next();
            c6m.A0c(new C6K(url, -1, -1, c0599Eu.A0L(), A00(17, 14, 99)));
        }
    }

    public static void A03(C1059Xc c1059Xc, C6M c6m, C0599Eu c0599Eu) {
        int i10 = 0;
        for (C1C c1c : c0599Eu.A0o()) {
            C6K c6k = new C6K(c1c.A0D().A07(), C02821j.A00(c1c.A0D()), C02821j.A01(c1c.A0D()), c0599Eu.A0L(), A00(5, 12, 28));
            if (i10 == 0) {
                c6m.A0b(c6k);
            } else {
                c6m.A0c(c6k);
            }
            Iterator<String> it = c1c.A0G().A01().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                String[] strArr = A01;
                if (strArr[2].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[0] = "d4OGgqInyGax2uUwuJ6rocUy9OK0g6RJ";
                strArr2[7] = "8ZRzgNChvbJeQD0ONiajCC1PQNrhJWUQ";
                if (zHasNext) {
                    c6m.A0c(new C6K(it.next(), -1, -1, c0599Eu.A0L(), A00(5, 12, 28)));
                }
            }
            if (!TextUtils.isEmpty(c1c.A0D().A08())) {
                new C6I(c1c.A0D().A08(), c0599Eu.A0L(), A00(5, 12, 28), c1c.A0D().A05()).A04 = false;
            }
            i10++;
        }
    }
}
