package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1086Yd extends AbstractC03604m {
    public static byte[] A06;
    public static String[] A07 = {"vpHxNEEeQqkPH9sKp8BAFlo", "ddQd8aXmX57TCv5syYSnMf6Vla22KopM", "0YXj", "UC9R5IJXbgu82zo5LhenPlKKwn23Fltm", "uFeOec4n0AGL9Kfrmk6ECW0KKbKvD", "RgZAHFrUyN4TqtmKiyvyL8Y", "g7LT7F9fn5p79lPzLzvRECTowfucfQY3", "UaBPk1errz52kF5dIu80Mei9ciV9Nkpb"};
    public PointF A02;
    public final float A03;
    public final LinearInterpolator A05 = new LinearInterpolator();
    public final DecelerateInterpolator A04 = new DecelerateInterpolator();
    public int A00 = 0;
    public int A01 = 0;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final int A03(View view, int i10) {
        C4Z c4zA08 = A08();
        if (c4zA08 == null || !c4zA08.A25()) {
            return 0;
        }
        C03494a c03494a = (C03494a) view.getLayoutParams();
        return A0N(c4zA08.A0o(view) - c03494a.topMargin, c4zA08.A0j(view) + c03494a.bottomMargin, c4zA08.A0g(), c4zA08.A0X() - c4zA08.A0d(), i10);
    }

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A06 = new byte[]{41, 12, 11, 0, 4, 23, Field.AUTONUM, 8, 10, 10, 17, 13, Field.AUTONUM, 6, 23, 10, 9, 9, 0, 23, 21, Field.QUOTE, Field.SYMBOL, 108, Field.BARCODE, 36, Field.QUOTE, Field.SYMBOL, 32, Field.DATA, 108, Field.QUOTE, 58, 41, Field.USERADDRESS, Field.USERADDRESS, Field.PAGEREF, Field.DATA, 41, 108, Field.GLOSSARY, Field.QUOTE, 33, 60, Field.SYMBOL, 56, 41, 31, Field.GLOSSARY, Field.USERADDRESS, Field.QUOTE, 32, 32, 26, 41, Field.GLOSSARY, 56, Field.QUOTE, Field.USERADDRESS, 10, Field.QUOTE, Field.USERADDRESS, Field.NUMCHARS, Field.QUOTE, Field.BARCODE, Field.PAGEREF, 56, Field.PAGEREF, Field.QUOTE, 34, 108, 59, 36, 41, 34, 108, 56, 36, 41, 108, 0, Field.DDE, Field.AUTONUMLGL, Field.QUOTE, Field.SYMBOL, 56, 1, Field.DDE, 34, Field.DDE, 43, 41, Field.USERADDRESS, 108, Field.DATA, Field.QUOTE, 41, Field.BARCODE, 108, 34, Field.QUOTE, 56, 108, Field.PAGEREF, 33, 60, 32, 41, 33, 41, 34, 56, 108, 42, Field.IMPORT, 56, 41, 121, 41, 43, 60, Field.BARCODE, 60, 43, 60, Field.IMPORT, 58, 60, 121, 42, Field.EQ, Field.AUTONUM, 44, Field.AUTONUMLGL, 61, 121, 59, 60, 121, Field.AUTONUM, Field.IMPORT, 60, 121, Field.AUTONUM, Field.BARCODE, 121, Field.DDE, Field.EQ, 60, 121, 58, Field.AUTONUM, Field.IMPORT, 42, Field.DDE, 56, Field.IMPORT, Field.DDE, 42, 121, 61, 60, Field.BARCODE, 48, Field.IMPORT, 60, 61, 121, 48, Field.IMPORT, 121, 10, Field.AUTONUMOUT, Field.AUTONUM, Field.AUTONUM, Field.DDE, Field.EQ, 10, 58, 43, Field.AUTONUM, Field.AUTONUMLGL, Field.AUTONUMLGL, 60, 43, 117, 121, 42, Field.DDE, 56, 43, Field.DDE, 48, Field.IMPORT, Field.USERADDRESS, 121, Field.DDEAUTO, 48, Field.DDE, Field.EQ, 121, 10, 23, 24, 9, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public int A0O(View view, int i10) {
        C4Z c4zA08 = A08();
        if (c4zA08 == null || !c4zA08.A24()) {
            return 0;
        }
        C03494a c03494a = (C03494a) view.getLayoutParams();
        return A0N(c4zA08.A0k(view) - c03494a.leftMargin, c4zA08.A0n(view) + c03494a.rightMargin, c4zA08.A0e(), c4zA08.A0h() - c4zA08.A0f(), i10);
    }

    static {
        A06();
    }

    public C1086Yd(Context context) {
        this.A03 = A0J(context.getResources().getDisplayMetrics());
    }

    private final int A00() {
        PointF pointF = this.A02;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.A02.y > 0.0f ? 1 : -1;
    }

    private int A01(int i10, int i11) {
        int before = i10 - i11;
        if (i10 * before <= 0) {
            return 0;
        }
        return before;
    }

    private final void A07(C03584k c03584k) {
        PointF pointFA0P = A0P(A07());
        if (pointFA0P == null || (pointFA0P.x == 0.0f && pointFA0P.y == 0.0f)) {
            c03584k.A03(A07());
            A09();
            return;
        }
        A0B(pointFA0P);
        this.A02 = pointFA0P;
        this.A00 = (int) (pointFA0P.x * 10000.0f);
        this.A01 = (int) (pointFA0P.y * 10000.0f);
        int time = (int) (A0L(Constants.CP_MAC_ROMAN) * 1.2f);
        c03584k.A04((int) (this.A00 * 1.2f), (int) (this.A01 * 1.2f), time, this.A05);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03604m
    public final void A0G() {
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03604m
    public final void A0H(int i10, int i11, C03624o c03624o, C03584k c03584k) {
        if (A06() == 0) {
            A09();
            return;
        }
        this.A00 = A01(this.A00, i10);
        this.A01 = A01(this.A01, i11);
        if (this.A00 == 0 && this.A01 == 0) {
            A07(c03584k);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03604m
    public void A0I(View view, C03624o c03624o, C03584k c03584k) {
        int iA0O = A0O(view, A0K());
        int dx = A00();
        int iA03 = A03(view, dx);
        int dy = iA0O * iA0O;
        int dx2 = iA03 * iA03;
        int time = A0M((int) Math.sqrt(dy + dx2));
        if (time > 0) {
            int distance = -iA0O;
            int dy2 = -iA03;
            c03584k.A04(distance, dy2, time, this.A04);
        }
    }

    public float A0J(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int A0K() {
        PointF pointF = this.A02;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.A02.x > 0.0f ? 1 : -1;
    }

    public int A0L(int i10) {
        return (int) Math.ceil(Math.abs(i10) * this.A03);
    }

    public final int A0M(int i10) {
        return (int) Math.ceil(((double) A0L(i10)) / 0.3356d);
    }

    public final int A0N(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException(A04(ShapeTypes.BORDER_CALLOUT_3, 93, ShapeTypes.RIBBON));
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        String[] strArr = A07;
        if (strArr[3].charAt(24) != strArr[6].charAt(24)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "99CH8cQKDxQi0SdQwcjuhFHBueIBqbiA";
        strArr2[4] = "Y2Wuw9nWVBLC0K9LHKlenTQ1gtNyD";
        return 0;
    }

    @Nullable
    public PointF A0P(int i10) {
        Object objA08 = A08();
        if (objA08 instanceof InterfaceC03594l) {
            return ((InterfaceC03594l) objA08).A48(i10);
        }
        Log.w(A04(0, 20, 70), A04(20, 93, 111) + InterfaceC03594l.class.getCanonicalName());
        return null;
    }
}
