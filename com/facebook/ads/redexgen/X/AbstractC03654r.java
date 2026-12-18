package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC03654r {
    public static byte[] A0I;
    public static String[] A0J = {"RjjM", "koSvj4DxhDjUOCe4EMKks9dnOG3CuiGu", "aGHSBrQSfGZtxcbyILmCKrnGyIhpjEzu", "3xCBACovNHKuv2JvT7we0utPzpikn", "cVLYlYPRz01pIgpGABaAmbt5GOW22sRw", "rNQ6SroUNOr34Wm88sisB9VlrwVLSnji", "gjKr", "5vAD1AgEgb1ZXBUPAvYh"};
    public static final List<Object> A0K;
    public E9 A08;
    public WeakReference<E9> A09;
    public int A0C;
    public final View A0H;
    public int A03 = -1;
    public int A01 = -1;
    public long A05 = -1;
    public int A00 = -1;
    public int A04 = -1;
    public AbstractC03654r A06 = null;
    public AbstractC03654r A07 = null;
    public List<Object> A0A = null;
    public List<Object> A0B = null;
    public int A0D = 0;
    public C03554h A0F = null;
    public boolean A0G = false;
    public int A0E = 0;

    @VisibleForTesting
    public int A02 = -1;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0I = new byte[]{120, Field.EQ, 60, 101, Field.AUTOTEXTLIST, 16, 30, 23, 22, 11, Field.NUMCHARS, 29, 107, 34, Field.PAGEREF, 61, 42, Field.FILLIN, 34, Field.GLOSSARY, 9, Field.FORMCHECKBOX, Field.FORMTEXT, 9, Field.AUTOTEXTLIST, Field.NOTEREF, Field.HTMLCONTROL, 76, Field.FORMCHECKBOX, Field.ADDRESSBLOCK, 20, Field.LISTNUM, Field.HTMLCONTROL, 64, 20, Field.FORMTEXT, Field.ADDIN, Field.CONTROL, 77, Field.CONTROL, Field.HYPERLINK, Field.DOCPROPERTY, 86, Field.HYPERLINK, Field.ADDIN, Field.NUMCHARS, 123, 43, Field.AUTONUMOUT, Field.DATA, Field.GOTOBUTTON, Field.GLOSSARY, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.AUTONUMLGL, 102, 114, 32, Field.IMPORT, Field.BARCODE, 61, 36, Field.IMPORT, Field.AUTONUM, 18, Field.SECTION, Field.ADDIN, 64, Field.FORMDROPDOWN, Field.SECTIONPAGES, 18, 25, 77, Field.ADVANCE, Field.TOA, 125, Field.BIDIOUTLINE, 77, Field.HYPERLINK, Field.LISTNUM, Field.ADDIN, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 58, 111, 116, 120, 117, 111, 116, 126, 100, Field.EQ, 42, 32, 33, 34, Field.DDE, 42, 33, 32, 100, Field.PAGEREF, 32, Field.PAGEREF, Field.AUTONUMOUT, 48, 33, Field.AUTONUM, 100, Field.AUTONUMOUT, 43, Field.IMPORT, Field.DDE, 48, Field.DDE, 43, 42, 41, 124, 121, 109, 104, 125, 108, Field.ADDIN, 22, 26, Field.DOCPROPERTY, 86, Field.GREETINGLINE, 106, Field.DOCPROPERTY, Field.TOA, 7, 76, 64, 16, 44, 16, 15, 19, Field.LISTNUM, 96, Field.SHAPE, Field.FORMDROPDOWN, Field.SECTION, Field.FILESIZE, 122, 118, 100, Field.HTMLCONTROL, 124, 127, 119, 118, 97, 104, 118, 76, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, 76, 78, Field.FILESIZE, Field.NOTEREF, Field.TOA, 126, 78, Field.SHAPE, 76, Field.ADDRESSBLOCK, 112, Field.SHAPE, 103, 108, 101, 106, 99, 97, Field.CONTROL, 103, 118, 101, 116, Field.AUTOTEXTLIST, 48, 42, 11, 60, 58, 32, 58, Field.AUTONUMLGL, 56, 59, Field.AUTONUMLGL, 60, 121, 61, 60, 58, 43, 60, Field.AUTONUMOUT, 60, Field.IMPORT, Field.DDE, 60, 61, 121, 59, 60, Field.AUTONUMLGL, Field.AUTONUM, Field.DDEAUTO, 121, 105, 99, 121, 44, Field.IMPORT, Field.AUTONUMOUT, 56, Field.DDE, 58, Field.EQ, 60, 61, 121, 41, 56, 48, 43, 121, Field.AUTONUM, Field.BARCODE, 121, 42, 60, Field.DDE, 16, 42, 11, 60, 58, 32, 56, 59, Field.AUTONUMLGL, 60, 113, 112, 121, 58, 56, Field.AUTONUMLGL, Field.AUTONUMLGL, 42, 121, Field.BARCODE, Field.AUTONUM, 43, 121, 31, 2, 19, Field.NUMWORDS, 32, 31, 19, 1, 86, Field.NUMWORDS, 23, 15, 86, 24, 25, 2, 86, 20, 19, 86, 24, 3, 26, 26, 19};
        String[] strArr = A0J;
        if (strArr[5].charAt(21) != strArr[1].charAt(21)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0J;
        strArr2[5] = "ATZarWDBMn8zDwozKxOA19Yjdj8cqMYP";
        strArr2[1] = "9Y2h7opSRjFz5DGljetO79QOLWaAi3pM";
    }

    static {
        A04();
        A0K = Collections.EMPTY_LIST;
    }

    public AbstractC03654r(View view) {
        if (view != null) {
            this.A0H = view;
            return;
        }
        throw new IllegalArgumentException(A02(264, 24, 92));
    }

    private void A03() {
        if (this.A0A == null) {
            this.A0A = new ArrayList();
            this.A0B = Collections.unmodifiableList(this.A0A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(E9 e10) {
        this.A0E = C3E.A00(this.A0H);
        e10.A22(this, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(E9 e10) {
        e10.A22(this, this.A0E);
        this.A0E = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A09() {
        return (this.A0C & 16) == 0 && C3E.A0G(this.A0H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0A() {
        return (this.A0C & 16) != 0;
    }

    private final boolean A0B() {
        return (this.A0C & 512) != 0 || A0b();
    }

    public final int A0G() {
        E9 e10 = this.A08;
        if (e10 == null) {
            return -1;
        }
        return e10.A1C(this);
    }

    public final int A0H() {
        return this.A00;
    }

    public final int A0I() {
        int i10 = this.A04;
        return i10 == -1 ? this.A03 : i10;
    }

    public final int A0J() {
        return this.A01;
    }

    public final long A0K() {
        return this.A05;
    }

    public final List<Object> A0L() {
        if ((this.A0C & 1024) == 0) {
            List<Object> list = this.A0A;
            if (list != null) {
                int size = list.size();
                if (A0J[2].charAt(8) == 'd') {
                    throw new RuntimeException();
                }
                String[] strArr = A0J;
                strArr[5] = "2DcmVbWbN7IXAuYZB7QLz9ixHDr4nD2H";
                strArr[1] = "B34awafHihlIJm5KsMjOG9HfWfhHTq0p";
                if (size != 0) {
                    return this.A0B;
                }
            }
            return A0K;
        }
        return A0K;
    }

    public final void A0M() {
        this.A01 = -1;
        this.A04 = -1;
    }

    public final void A0N() {
        List<Object> list = this.A0A;
        if (list != null) {
            list.clear();
        }
        this.A0C &= -1025;
    }

    public final void A0O() {
        this.A0C &= -33;
    }

    public final void A0P() {
        this.A0C &= -257;
    }

    public final void A0Q() {
        this.A0C = 0;
        this.A03 = -1;
        this.A01 = -1;
        this.A05 = -1L;
        this.A04 = -1;
        this.A0D = 0;
        this.A06 = null;
        this.A07 = null;
        A0N();
        this.A0E = 0;
        this.A02 = -1;
        E9.A0s(this);
    }

    public final void A0R() {
        if (this.A01 == -1) {
            this.A01 = this.A03;
        }
    }

    public final void A0S() {
        this.A0F.A0c(this);
    }

    public final void A0T(int i10) {
        this.A0C |= i10;
    }

    public final void A0U(int i10, int i11) {
        this.A0C = (this.A0C & (i11 ^ (-1))) | (i10 & i11);
    }

    public final void A0V(int i10, int i11, boolean z10) {
        A0T(8);
        A0W(i11, z10);
        this.A03 = i10;
    }

    public final void A0W(int i10, boolean z10) {
        if (this.A01 == -1) {
            this.A01 = this.A03;
        }
        if (this.A04 == -1) {
            this.A04 = this.A03;
        }
        if (z10) {
            this.A04 += i10;
        }
        this.A03 += i10;
        if (this.A0H.getLayoutParams() != null) {
            ((C03494a) this.A0H.getLayoutParams()).A01 = true;
        }
    }

    public final void A0X(C03554h c03554h, boolean z10) {
        this.A0F = c03554h;
        this.A0G = z10;
    }

    public final void A0Y(Object obj) {
        if (obj != null) {
            if ((1024 & this.A0C) != 0) {
                return;
            }
            A03();
            this.A0A.add(obj);
            return;
        }
        A0T(1024);
    }

    public final void A0Z(boolean z10) {
        int i10 = this.A0D;
        this.A0D = z10 ? i10 - 1 : i10 + 1;
        if (A0J[4].charAt(7) != 'R') {
            throw new RuntimeException();
        }
        A0J[7] = "l8mjsSEKM";
        int i11 = this.A0D;
        if (i11 < 0) {
            this.A0D = 0;
            Log.e(A02(ShapeTypes.FLOW_CHART_CONNECTOR, 4, 28), A02(ShapeTypes.CHART_STAR, 78, ShapeTypes.ACCENT_BORDER_CALLOUT_2) + this);
            return;
        }
        if (!z10 && i11 == 1) {
            int i12 = this.A0C | 16;
            String[] strArr = A0J;
            if (strArr[5].charAt(21) != strArr[1].charAt(21)) {
                throw new RuntimeException();
            }
            A0J[2] = "drml3nLoX5pQWQBc32bzozsnTExNEnJK";
            this.A0C = i12;
            return;
        }
        if (!z10 || this.A0D != 0) {
            return;
        }
        this.A0C &= -17;
    }

    public final boolean A0a() {
        return (this.A0C & 1) != 0;
    }

    public final boolean A0b() {
        return (this.A0C & 4) != 0;
    }

    public final boolean A0c() {
        return (this.A0C & 8) != 0;
    }

    public final boolean A0d() {
        return this.A0F != null;
    }

    public final boolean A0e() {
        return (this.A0C & 256) != 0;
    }

    public final boolean A0f() {
        return (this.A0C & 2) != 0;
    }

    public final boolean A0g() {
        return (this.A0C & 2) != 0;
    }

    public final boolean A0h() {
        return (this.A0C & 128) != 0;
    }

    public final boolean A0i() {
        return (this.A0C & 32) != 0;
    }

    public final boolean A0j() {
        return (this.A0C & 16) == 0 && !C3E.A0G(this.A0H);
    }

    public final boolean A0k(int i10) {
        return (this.A0C & i10) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01a7  */
    public final String toString() {
        String strA02;
        StringBuilder sb2 = new StringBuilder(A02(ShapeTypes.FLOW_CHART_OR, 11, 57) + Integer.toHexString(hashCode()) + A02(46, 10, ShapeTypes.BORDER_CALLOUT_3) + this.A03 + A02(0, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_1) + this.A05 + A02(ShapeTypes.LEFT_RIGHT_RIBBON, 9, 16) + this.A01 + A02(ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 8, 74) + this.A04);
        if (A0d()) {
            sb2.append(A02(64, 7, 24));
            if (this.A0G) {
                String[] strArr = A0J;
                if (strArr[0].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                A0J[4] = "j0Vj1oVRIqCq1XZaWhj1lvw8KAw9tpFK";
                strA02 = A02(ShapeTypes.GEAR_6, 13, 46);
            } else {
                strA02 = A02(ShapeTypes.FLOW_CHART_DELAY, 15, 7);
            }
            sb2.append(strA02);
        }
        if (A0b()) {
            sb2.append(A02(12, 8, 97));
        }
        if (!A0a()) {
            sb2.append(A02(83, 8, 48));
        }
        if (A0g()) {
            if (A0J[4].charAt(7) != 'R') {
                throw new RuntimeException();
            }
            A0J[3] = "foGMuj5MEatDallcaM1f2EXlxkDRS";
            sb2.append(A02(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 7, 35));
        }
        if (A0c()) {
            sb2.append(A02(56, 8, ShapeTypes.CLOUD_CALLOUT));
        }
        if (A0h()) {
            sb2.append(A02(4, 8, 83));
        }
        if (A0e()) {
            sb2.append(A02(71, 12, 19));
        }
        if (!A0j()) {
            sb2.append(A02(30, 16, 30) + this.A0D + A02(ShapeTypes.ELLIPSE_RIBBON_2, 1, 82));
        }
        if (A0B()) {
            sb2.append(A02(91, 27, 110));
        }
        View view = this.A0H;
        String[] strArr2 = A0J;
        if (strArr2[0].length() != strArr2[6].length()) {
            A0J[3] = "v49slmZH3G5n79cGGvxOHO9vt1V64";
            if (view.getParent() == null) {
                sb2.append(A02(20, 10, 3));
            }
        } else {
            String[] strArr3 = A0J;
            strArr3[5] = "W0NVeHZD2y4aXmdfyR2eL940vqkefCMI";
            strArr3[1] = "YJ6uhs8dg1u1qe09RVpCk9ETEVw4FjVT";
            if (view.getParent() == null) {
                sb2.append(A02(20, 10, 3));
            }
        }
        sb2.append(A02(288, 1, 68));
        return sb2.toString();
    }
}
