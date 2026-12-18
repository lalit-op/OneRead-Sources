package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WX implements BY {
    public static byte[] A06;
    public static final Constructor<? extends BV> A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05 = 1;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{Field.ASK, Field.FORMDROPDOWN, Field.FORMDROPDOWN, 80, Field.FORMDROPDOWN, 1, 74, Field.AUTOTEXT, Field.ADVANCE, Field.DOCPROPERTY, Field.SECTIONPAGES, Field.AUTOTEXT, Field.DOCPROPERTY, 74, Field.SECTIONPAGES, Field.DOCPROPERTY, 74, Field.AUTOTEXT, Field.NOTEREF, 1, Field.FILLIN, Field.DDE, 34, 36, 1, Field.FORMTEXT, Field.AUTOTEXTLIST, Field.DOCPROPERTY, Field.FORMTEXT, Field.AUTOTEXT, Field.ADVANCE, 74, 80, Field.AUTOTEXT, 42, Field.INCLUDEPICTURE, 58, 77, Field.FILESIZE, 58, 56, Field.TOA, 58, Field.SYMBOL, -11, 58, Field.FORMCHECKBOX, Field.FORMCHECKBOX, Field.INCLUDETEXT, Field.FORMCHECKBOX, -11, 56, Field.FORMCHECKBOX, 58, Field.AUTONUM, Field.TOA, Field.USERADDRESS, Field.INCLUDEPICTURE, 60, -11, Field.NUMWORDS, 33, 22, 24, -11, 58, 77, Field.TOA, Field.FORMCHECKBOX, Field.AUTONUM, 56, Field.TOA, Field.INCLUDETEXT, Field.FORMCHECKBOX, 24, 36, 34, -29, Field.NUMWORDS, 22, 24, 26, 23, 36, 36, 32, -29, 22, 25, Field.DATA, -29, 30, Field.QUOTE, 41, 26, Field.FILLIN, Field.QUOTE, 22, 33, -29, 26, Field.DDE, 36, Field.PAGEREF, 33, 22, Field.DDEAUTO, 26, Field.FILLIN, -25, -29, 26, Field.DDE, 41, -29, Field.NUMWORDS, 33, 22, 24, -29, -5, 33, 22, 24, -6, Field.DDE, 41, Field.FILLIN, 22, 24, 41, 36, Field.FILLIN};
    }

    static {
        A01();
        Constructor<? extends BV> constructor = null;
        try {
            constructor = Class.forName(A00(74, 59, 61)).asSubclass(BV.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e4) {
            throw new RuntimeException(A00(0, 34, 105), e4);
        }
        A07 = constructor;
    }

    @Override // com.facebook.ads.redexgen.X.BY
    public final synchronized BV[] A4L() {
        BV[] bvArr;
        bvArr = new BV[A07 == null ? 12 : 13];
        bvArr[0] = new WI(this.A01);
        bvArr[1] = new W8(this.A00);
        bvArr[2] = new W6(this.A03);
        bvArr[3] = new WF(this.A02);
        bvArr[4] = new C1023Vs();
        bvArr[5] = new C1026Vv();
        bvArr[6] = new VZ(this.A05, this.A04);
        bvArr[7] = new WP();
        bvArr[8] = new W0();
        bvArr[9] = new C1013Vf();
        bvArr[10] = new VX();
        bvArr[11] = new WS();
        if (A07 != null) {
            try {
                bvArr[12] = A07.newInstance(new Object[0]);
            } catch (Exception e4) {
                throw new IllegalStateException(A00(34, 40, 93), e4);
            }
        }
        return bvArr;
    }
}
