package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Deprecated
public final class C3F {
    public static Method A00;
    public static byte[] A01;
    public static String[] A02 = {"AQLjxK2FjJRwwoaJIN65VrZWNOsgzmXU", "Ge4igKMki", "nbNH2vhK9", "Sw9TLHolawUN9KVNZQEO3EMAiDKtc0hD", "dGfRjiYjSJpbyPiyGtO7b0cAlrZw4Mrv", "qM6uisHAC1V1e", "EjRY7zjKRQHhcQeKklTfg54KjcLoHLDU", "3qjUfSEuwtGBq6iLvq5s4uOmi"};

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = bArrCopyOfRange[i13];
            if (A02[7].length() != 25) {
                throw new RuntimeException();
            }
            A02[5] = "REfXy77BkkgR1";
            bArrCopyOfRange[i13] = (byte) ((b10 ^ i12) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{125, Field.ADDIN, Field.MERGESEQ, 82, Field.LISTNUM, 30, 80, Field.ADDIN, 74, 30, Field.HYPERLINK, Field.CONTROL, 80, Field.LISTNUM, 30, Field.FORMDROPDOWN, Field.HTMLCONTROL, 74, 86, Field.ADDIN, Field.LISTNUM, 30, Field.AUTOTEXTLIST, Field.HTMLCONTROL, 74, 109, Field.ADDRESSBLOCK, Field.SHAPE, 82, Field.HTMLCONTROL, Field.LISTNUM, 109, Field.ADDRESSBLOCK, 76, Field.ADDIN, 82, 82, 120, Field.SHAPE, Field.ADDRESSBLOCK, 74, Field.ADDIN, 76, 22, 23, 30, Field.ADDIN, 80, 30, 104, Field.CONTROL, Field.HTMLCONTROL, Field.TOA, 125, Field.ADDIN, 80, Field.HYPERLINK, Field.CONTROL, Field.AUTOTEXTLIST, Field.MERGESEQ, 76, Field.SHAPE, 74, Field.CONTROL, Field.ADDIN, 80, 97, Field.GREETINGLINE, 82, 64, 116, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.ADDIN, Field.GREETINGLINE, 80, 116, Field.HYPERLINK, Field.LISTNUM, Field.FORMCHECKBOX, 86, Field.INCLUDEPICTURE, 124, 126, 111, Field.NOTEREF, 120, 122, 119, 126, 127, Field.NOTEREF, 120, 105, 116, 119, 119, Field.ADDRESSBLOCK, 122, 120, 111, 116, 105};
    }

    static {
        A04();
        if (Build.VERSION.SDK_INT == 25) {
            try {
                A00 = ViewConfiguration.class.getDeclaredMethod(A03(82, 21, 45), new Class[0]);
            } catch (Exception unused) {
                Log.i(A03(66, 16, 1), A03(0, 66, 8));
            }
        }
    }

    public static float A00(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }
        return A02(viewConfiguration, context);
    }

    public static float A01(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
        return A02(viewConfiguration, context);
    }

    public static float A02(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = A00) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, new Object[0])).intValue();
            } catch (Exception unused) {
                Log.i(A03(66, 16, 1), A03(0, 66, 8));
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }
}
