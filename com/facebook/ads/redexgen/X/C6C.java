package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6C {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Field.DDE, 59, 16, 42, Field.IMPORT, 59, 61, Field.DDEAUTO, 60, 43, Field.FILLIN, Field.PAGEREF, 102, Field.DDEAUTO, 41, 43, Field.DDE, 42, Field.FILLIN, Field.FILLIN, Field.QUOTE, 102, 41, 44, 59, 102, 33, Field.ASK, 60, Field.DDE, 58, Field.ASK, 41, 36, 102, 42, 60, Field.DDE, 48, 60, 58, 41, 59};
    }

    public static SharedPreferences A00(C7N c7n) {
        return c7n.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(9, 34, 105), c7n), 0);
    }

    @Nullable
    public final String A03(C7N c7n) {
        return A00(c7n).getString(A01(0, 9, 110), null);
    }

    public final void A04(C7N c7n, String str) {
        SharedPreferences btSP = A00(c7n);
        btSP.edit().putString(A01(0, 9, 110), str).apply();
    }
}
