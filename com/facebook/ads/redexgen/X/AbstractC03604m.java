package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC03604m {
    public static byte[] A07;
    public static String[] A08 = {"ffTcX10Z9", "veDPHJ", "R", "iWatF5LLo", "0slLts", "p92m", "9", "eFvKPH9TFpfstHyCObyNN72zUjBGeH"};
    public View A01;
    public C4Z A02;
    public E9 A03;
    public boolean A04;
    public boolean A05;
    public int A00 = -1;
    public final C03584k A06 = new C03584k(0, 0);

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {78, 105, 113, 102, 107, 110, 99, Field.FILLIN, 115, 102, 117, 96, 98, 115, Field.FILLIN, 119, 104, 116, 110, 115, 110, 104, 105, 22, Field.FILLIN, Field.AUTONUMLGL, Field.AUTONUMLGL, Field.QUOTE, 34, 102, 41, 48, Field.QUOTE, Field.AUTONUMOUT, 102, Field.GOTOBUTTON, Field.FILLIN, Field.AUTONUMOUT, 33, Field.QUOTE, Field.GOTOBUTTON, 102, Field.AUTONUM, 41, Field.AUTONUMLGL, Field.GLOSSARY, Field.GOTOBUTTON, Field.GLOSSARY, 41, Field.DATA, 102, Field.EQ, Field.DDEAUTO, Field.GLOSSARY, 42, Field.QUOTE, 102, Field.AUTONUMLGL, 43, 41, 41, Field.GOTOBUTTON, Field.DDEAUTO, 102, Field.AUTONUMLGL, Field.PAGEREF, Field.AUTONUMOUT, 41, 42, 42, Field.GLOSSARY, Field.DATA, 33, 104, 78, 121, 127, 101, 127, 112, 121, 110, 74, 117, 121, 107};
        String[] strArr = A08;
        if (strArr[4].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A08[7] = "8BqCBekg5p6xdwXQXpIxknueaPhzjw";
        A07 = bArr;
    }

    public abstract void A0G();

    public abstract void A0H(int i10, int i11, C03624o c03624o, C03584k c03584k);

    public abstract void A0I(View view, C03624o c03624o, C03584k c03584k);

    static {
        A03();
    }

    private final int A00(View view) {
        return this.A03.A1B(view);
    }

    private final View A01(int i10) {
        return this.A03.A06.A1q(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i10, int i11) {
        E9 e10 = this.A03;
        if (!this.A05 || this.A00 == -1 || e10 == null) {
            A09();
        }
        this.A04 = false;
        View view = this.A01;
        if (view != null) {
            int iA00 = A00(view);
            int i12 = this.A00;
            String[] strArr = A08;
            if (strArr[4].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "1zDtC4ICw";
            strArr2[0] = "WYaFIbeKL";
            if (iA00 == i12) {
                A0I(this.A01, e10.A0s, this.A06);
                C03584k c03584k = this.A06;
                if (A08[5].length() != 9) {
                    String[] strArr3 = A08;
                    strArr3[6] = "M";
                    strArr3[2] = "Q";
                    c03584k.A05(e10);
                    A09();
                } else {
                    A08[5] = "sldJFA0K947j";
                    c03584k.A05(e10);
                    A09();
                }
            } else {
                Log.e(A02(74, 12, 0), A02(23, 51, 90));
                this.A01 = null;
            }
        }
        if (this.A05) {
            A0H(i10, i11, e10.A0s, this.A06);
            boolean hadJumpTarget = this.A06.A06();
            this.A06.A05(e10);
            if (hadJumpTarget) {
                if (this.A05) {
                    this.A04 = true;
                    e10.A08.A07();
                } else {
                    A09();
                }
            }
        }
    }

    public final int A06() {
        return this.A03.A06.A0W();
    }

    public final int A07() {
        return this.A00;
    }

    @Nullable
    public final C4Z A08() {
        return this.A02;
    }

    public final void A09() {
        if (!this.A05) {
            return;
        }
        A0G();
        this.A03.A0s.A0F = -1;
        this.A01 = null;
        this.A00 = -1;
        this.A04 = false;
        this.A05 = false;
        this.A02.A0M(this);
        this.A02 = null;
        this.A03 = null;
    }

    public final void A0A(int i10) {
        this.A00 = i10;
    }

    public final void A0B(PointF pointF) {
        float fSqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
        float magnitude = pointF.x;
        pointF.x = magnitude / fSqrt;
        float magnitude2 = pointF.y;
        pointF.y = magnitude2 / fSqrt;
    }

    public final void A0C(View view) {
        if (A00(view) == A07()) {
            this.A01 = view;
        }
    }

    public final void A0D(E9 e10, C4Z c4z) {
        this.A03 = e10;
        this.A02 = c4z;
        if (this.A00 != -1) {
            this.A03.A0s.A0F = this.A00;
            this.A05 = true;
            this.A04 = true;
            this.A01 = A01(A07());
            this.A03.A08.A07();
            return;
        }
        throw new IllegalArgumentException(A02(0, 23, 27));
    }

    public final boolean A0E() {
        return this.A04;
    }

    public final boolean A0F() {
        return this.A05;
    }
}
