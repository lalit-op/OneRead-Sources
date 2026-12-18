package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C03584k {
    public static byte[] A07;
    public static String[] A08 = {"mhxsSpCIE", "HPHd8ajTElCt4xjey", "7Zb31Oi", "DD", "BNYok10xEf4gIs6uNCWHihSbJqoYG9kt", "IDmLc2m45tKSy5LkWISCl9o5476O0eoP", "nkkzGeiOD1wUj3jYejs7CProiVmlcOmv", "T15Acsoxou"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Interpolator A05;
    public boolean A06;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{111, 64, 6, Field.SHAPE, Field.TOA, Field.FORMDROPDOWN, 6, 86, Field.ADVANCE, Field.TOA, 80, Field.AUTOTEXT, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 6, Field.FORMCHECKBOX, Field.NOTEREF, 6, Field.AUTOTEXT, Field.NOTEREF, 82, Field.INCLUDEPICTURE, Field.ADVANCE, 86, Field.TOA, 74, Field.FORMCHECKBOX, 82, Field.TOA, Field.ADVANCE, 10, 6, Field.SHAPE, Field.TOA, Field.FORMDROPDOWN, 6, Field.MERGESEQ, Field.FORMDROPDOWN, Field.DOCPROPERTY, 82, 6, Field.DOCPROPERTY, Field.INCLUDEPICTURE, 82, 6, Field.FORMCHECKBOX, 6, 86, Field.TOA, Field.DOCPROPERTY, Field.AUTOTEXT, 82, Field.AUTOTEXT, 80, Field.INCLUDEPICTURE, 6, Field.SECTIONPAGES, Field.FORMDROPDOWN, Field.ADVANCE, Field.FORMCHECKBOX, 82, Field.AUTOTEXT, Field.TOA, Field.NOTEREF, 8, Field.BARCODE, Field.SYMBOL, Field.QUOTE, Field.SYMBOL, Field.AUTONUM, Field.BARCODE, Field.DATA, 12, Field.MACROBUTTON, Field.BARCODE, Field.DDE, 30, Field.DDEAUTO, Field.BARCODE, 34, 33, 33, 109, 41, 56, Field.BARCODE, 44, Field.SYMBOL, 36, 34, Field.QUOTE, 109, 32, 56, Field.USERADDRESS, Field.SYMBOL, 109, Field.GLOSSARY, Field.DATA, 109, 44, 109, 61, 34, Field.USERADDRESS, 36, Field.SYMBOL, 36, 59, Field.DATA, 109, Field.QUOTE, 56, 32, Field.GLOSSARY, Field.DATA, Field.BARCODE, 102, Field.HYPERLINK, Field.LISTNUM, Field.LISTNUM, Field.SECTION, Field.ADDRESSBLOCK, 21, 102, 86, Field.FORMCHECKBOX, Field.LISTNUM, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, 21, Field.ADVANCE, 86, Field.SECTION, Field.BIDIOUTLINE, Field.LISTNUM, Field.HTMLCONTROL, 21, Field.BIDIOUTLINE, Field.FORMTEXT, 21, Field.CONTROL, 80, Field.BIDIOUTLINE, Field.HTMLCONTROL, 82, 21, 64, Field.FILESIZE, Field.ADDIN, Field.ADVANCE, Field.SECTION, 80, Field.ADDIN, 21, Field.SECTION, Field.LISTNUM, Field.LISTNUM, 21, Field.FORMDROPDOWN, Field.FORMCHECKBOX, 80, Field.INCLUDETEXT, 64, 80, Field.HTMLCONTROL, Field.SECTION, Field.AUTOTEXTLIST, 76, Field.NUMWORDS, 21, 120, Field.ADVANCE, Field.GREETINGLINE, 80, 21, Field.FORMTEXT, 64, Field.FORMCHECKBOX, 80, 21, 76, Field.LISTNUM, 64, 21, Field.ADVANCE, Field.FORMCHECKBOX, 80, 21, Field.HTMLCONTROL, Field.LISTNUM, Field.SECTION, 21, 86, Field.ADDRESSBLOCK, Field.ADVANCE, Field.HTMLCONTROL, 82, Field.BIDIOUTLINE, Field.HTMLCONTROL, 82, 21, Field.BIDIOUTLINE, Field.SECTION, 21, 64, Field.HTMLCONTROL, Field.AUTOTEXTLIST, 80, Field.FORMTEXT, Field.FORMTEXT, 21, Field.HTMLCONTROL, 80, 86, 80, Field.FORMTEXT, Field.FORMTEXT, Field.ADVANCE, Field.FORMCHECKBOX, 76};
    }

    static {
        A02();
    }

    public C03584k(int i10, int i11) {
        this(i10, i11, Integer.MIN_VALUE, null);
    }

    public C03584k(int i10, int i11, int i12, Interpolator interpolator) {
        this.A04 = -1;
        this.A06 = false;
        this.A00 = 0;
        this.A02 = i10;
        this.A03 = i11;
        this.A01 = i12;
        this.A05 = interpolator;
    }

    private void A01() {
        if (this.A05 == null || this.A01 >= 1) {
            if (this.A01 >= 1) {
                return;
            } else {
                throw new IllegalStateException(A00(76, 41, 110));
            }
        }
        throw new IllegalStateException(A00(0, 64, 5));
    }

    public final void A03(int i10) {
        this.A04 = i10;
    }

    public final void A04(int i10, int i11, int i12, Interpolator interpolator) {
        this.A02 = i10;
        this.A03 = i11;
        this.A01 = i12;
        this.A05 = interpolator;
        this.A06 = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    public final void A05(E9 e10) {
        if (this.A04 >= 0) {
            int i10 = this.A04;
            this.A04 = -1;
            e10.A1T(i10);
            this.A06 = false;
            return;
        }
        boolean z10 = this.A06;
        String[] strArr = A08;
        if (strArr[0].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[2] = "212KLvw";
        strArr2[1] = "ScHRjLy9POjuhpXgs";
        if (z10) {
            A01();
            if (this.A05 == null) {
                int i11 = this.A01;
                if (A08[5].charAt(7) != 'm') {
                    String[] strArr3 = A08;
                    strArr3[6] = "zRXbG2Pg2WQl47tw6BDwFwXd2KU4dPOe";
                    strArr3[4] = "nOulwAzWUzM6mtcilc92MTdFBYoxfopf";
                    if (i11 == Integer.MIN_VALUE) {
                        e10.A08.A0A(this.A02, this.A03);
                    } else {
                        e10.A08.A0B(this.A02, this.A03, this.A01);
                    }
                } else {
                    String[] strArr4 = A08;
                    strArr4[0] = "ZgMLwAgsg";
                    strArr4[7] = "4bf8d9ADjt";
                    if (i11 == Integer.MIN_VALUE) {
                        e10.A08.A0A(this.A02, this.A03);
                    } else {
                        e10.A08.A0B(this.A02, this.A03, this.A01);
                    }
                }
            } else {
                e10.A08.A0C(this.A02, this.A03, this.A01, this.A05);
            }
            this.A00++;
            if (this.A00 > 10) {
                Log.e(A00(64, 12, ShapeTypes.CLOUD), A00(ShapeTypes.WEDGE_RECT_CALLOUT, 104, 22));
            }
            this.A06 = false;
            return;
        }
        this.A00 = 0;
    }

    public final boolean A06() {
        return this.A04 >= 0;
    }
}
