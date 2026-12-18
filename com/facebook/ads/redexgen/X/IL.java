package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IL {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.WEDGE_ROUND_RECT_CALLOUT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{123, 126, 116, 109, Field.FILESIZE, 123, 116, 126, 104, 117, 115, 126, Field.FILESIZE, 123, 118, 118, 117, 109, Field.FILESIZE, 115, 123, 120, Field.FILESIZE, 121, 117, 116, 110, 127, 98, 110, Field.FILESIZE, 109, 104, 123, 106, 106, 127, 104, Field.FILESIZE, 121, 104, 127, 123, 110, 115, 117, 116, 100, 97, 107, 114, Field.LISTNUM, 100, 107, 97, 119, 106, 108, 97, Field.LISTNUM, 96, 107, 100, 103, 105, 96, Field.LISTNUM, 108, 107, Field.LISTNUM, 100, 117, 117, Field.LISTNUM, 103, 119, 106, 114, 118, 96, 119, Field.LISTNUM, 99, 108, 105, 96, Field.LISTNUM, 102, 109, 106, 106, 118, 96, 119, 119, 114, 120, 97, Field.TOA, 119, 120, 114, 100, 121, 127, 114, Field.TOA, 115, 120, 119, 116, 122, 115, Field.TOA, 127, 120, Field.TOA, 119, 102, 102, Field.TOA, 116, 100, 121, 97, 101, 115, 100, Field.TOA, 120, 119, 96, 127, 113, 119, 98, 127, 121, 120, 101, 96, 106, 115, Field.HTMLCONTROL, 101, 106, 96, 118, 107, 109, 96, Field.HTMLCONTROL, 109, 101, 102, Field.HTMLCONTROL, 109, 105, 116, 118, 107, 114, 97, Field.HTMLCONTROL, 102, 118, 107, 115, 119, 109, 106, 99, Field.HTMLCONTROL, 103, 101, 116, 101, 102, 109, 104, 109, 112, 109, 97, 119, 76, Field.TOA, Field.INCLUDEPICTURE, Field.LISTNUM, 114, Field.NOTEREF, Field.INCLUDEPICTURE, 76, Field.AUTOTEXT, Field.SECTION, Field.NOTEREF, 114, Field.INCLUDETEXT, 76, Field.AUTOTEXT};
    }

    public static boolean A02(Context context) {
        return IK.A0P(context).A2N(A00(0, 47, 108), true);
    }

    public static boolean A03(Context context) {
        return IK.A0P(context).A2N(A00(47, 47, ShapeTypes.ACCENT_BORDER_CALLOUT_2), false);
    }

    public static boolean A04(Context context) {
        return IK.A0P(context).A2N(A00(ShapeTypes.FLOW_CHART_TERMINATOR, 46, ShapeTypes.ACCENT_BORDER_CALLOUT_1), false);
    }

    public static boolean A05(Context context) {
        return Build.VERSION.SDK_INT >= 19 && IK.A0P(context).A2N(A00(ShapeTypes.CHART_X, 15, 91), false);
    }

    public static boolean A06(Context context) {
        return IK.A0P(context).A2N(A00(94, 45, 96), false);
    }
}
