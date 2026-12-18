package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
@TargetApi(21)
public final class A7 {
    public static byte[] A02;
    public static final A7 A03;
    public final int A00;
    public final int[] A01;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{Field.SHAPE, Field.FORMDROPDOWN, -90, -88, -93, -93, -94, -91, -89, -104, -105, 120, -95, -106, -94, -105, -100, -95, -102, -90, 112, 110, -94, -111, -106, -100, 112, -114, -99, -114, -113, -106, -103, -106, -95, -106, -110, -96, -120, -102, -114, -91, 112, -107, -114, -101, -101, -110, -103, 112, -100, -94, -101, -95, 106, -122, -116, -103, -113, -99, -102, -108, -113, Field.AUTOTEXTLIST, -104, -112, -113, -108, -116, Field.AUTOTEXTLIST, -116, -114, -97, -108, -102, -103, Field.AUTOTEXTLIST, 115, 111, 120, 116, -118, 108, -128, 111, 116, 122, -118, 123, 119, -128, 114, -93, -80, -90, -76, -79, -85, -90, 112, -81, -89, -90, -85, -93, 112, -89, -70, -74, -76, -93, 112, -125, -105, -122, -117, -111, -95, -110, -114, -105, -119, -95, -107, -106, -125, -106, -121, 126, -117, -127, -113, -116, -122, -127, Field.MERGESEQ, -118, -126, -127, -122, 126, Field.MERGESEQ, -126, -107, -111, -113, 126, Field.MERGESEQ, 98, 107, 96, 108, 97, 102, 107, 100, 112, 127, -116, -126, -112, -115, -121, -126, 76, -117, -125, -126, -121, 127, 76, -125, -106, -110, -112, 127, 76, 107, Field.SHAPE, 118, 125, 97, 102, Field.SHAPE, 108, 108, 99, 106, 125, 97, 109, 115, 108, 114};
    }

    static {
        A03();
        A03 = new A7(new int[]{2}, 2);
    }

    public A7(int[] iArr, int i10) {
        if (iArr != null) {
            this.A01 = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.A01);
        } else {
            this.A01 = new int[0];
        }
        this.A00 = i10;
    }

    public static A7 A00(Context context) {
        return A01(context.registerReceiver(null, new IntentFilter(A02(56, 36, 42))));
    }

    @SuppressLint({"InlinedApi"})
    public static A7 A01(Intent intent) {
        if (intent == null || intent.getIntExtra(A02(92, 36, 65), 0) == 0) {
            return A03;
        }
        return new A7(intent.getIntArrayExtra(A02(128, 29, 28)), intent.getIntExtra(A02(ShapeTypes.FLOW_CHART_DISPLAY, 37, 29), 0));
    }

    public final boolean A04(int i10) {
        return Arrays.binarySearch(this.A01, i10) >= 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A7)) {
            return false;
        }
        A7 a10 = (A7) obj;
        return Arrays.equals(this.A01, a10.A01) && this.A00 == a10.A00;
    }

    public final int hashCode() {
        return this.A00 + (Arrays.hashCode(this.A01) * 31);
    }

    public final String toString() {
        return A02(21, 34, 44) + this.A00 + A02(0, 21, 50) + Arrays.toString(this.A01) + A02(55, 1, 40);
    }
}
