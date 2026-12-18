package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3U {
    public static byte[] A00;
    public static final C3T A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{115, 114, 82, 121, 111, 104, 121, 120, 76, 110, 121, Field.AUTOTEXT, 127, 110, 115, 112, 112, 6, 7, Field.FILLIN, 12, 26, 29, 12, 13, 58, 10, Field.NUMWORDS, 6, 5, 5, 119, 118, 86, 125, 107, 108, 125, 124, Field.MERGESEQ, 123, 106, 119, 116, 116, Field.AUTOTEXTLIST, 123, 123, 125, 104, 108, 125, 124, 126, 127, Field.SECTIONPAGES, 101, 126, 97, Field.SHAPE, 116, 98, 101, 116, 117, Field.SECTIONPAGES, 114, 99, 126, 125, 125};
    }

    static {
        A01();
        if (Build.VERSION.SDK_INT >= 21) {
            A01 = new EH();
        } else if (Build.VERSION.SDK_INT >= 19) {
            A01 = new C1096Yn();
        } else {
            A01 = new C3T();
        }
    }

    public static void A02(ViewParent viewParent, View view, int i10) {
        if (viewParent instanceof InterfaceC1100Ys) {
            throw new NullPointerException(A00(53, 18, 81));
        }
        if (i10 == 0) {
            A01.A03(viewParent, view);
        }
    }

    public static void A03(ViewParent viewParent, View view, int i10, int i11, int i12, int i13, int i14) {
        if (viewParent instanceof InterfaceC1100Ys) {
            throw new NullPointerException(A00(17, 14, 41));
        }
        if (i14 == 0) {
            A01.A04(viewParent, view, i10, i11, i12, i13);
        }
    }

    public static void A04(ViewParent viewParent, View view, int i10, int i11, int[] iArr, int i12) {
        if (viewParent instanceof InterfaceC1100Ys) {
            throw new NullPointerException(A00(0, 17, 92));
        }
        if (i12 == 0) {
            A01.A05(viewParent, view, i10, i11, iArr);
        }
    }

    public static void A05(ViewParent viewParent, View view, View view2, int i10, int i11) {
        if (viewParent instanceof InterfaceC1100Ys) {
            throw new NullPointerException(A00(31, 22, 88));
        }
        if (i11 == 0) {
            A01.A06(viewParent, view, view2, i10);
        }
    }

    public static boolean A06(ViewParent viewParent, View view, float f10, float f11) {
        return A01.A07(viewParent, view, f10, f11);
    }

    public static boolean A07(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
        return A01.A08(viewParent, view, f10, f11, z10);
    }

    public static boolean A08(ViewParent viewParent, View view, View view2, int i10, int i11) {
        if (viewParent instanceof InterfaceC1100Ys) {
            return ((InterfaceC1100Ys) viewParent).onStartNestedScroll(view, view2, i10, i11);
        }
        if (i11 == 0) {
            return A01.A09(viewParent, view, view2, i10);
        }
        return false;
    }
}
