package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.util.Log;
import android.view.Window;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0753Ld {
    public static byte[] A00;
    public static String[] A01 = {"75", "", "84T1cPcVhFaG3gZ5iFCuz5VGfvW435Ys", "hmgtvPST3LKdfFpjmmFZYvFoyIGtsiKE", "1o0hQSlG2MREJWQYXtVsar2Zo68mKpVL", "LjPyS32kIH6YipP2gsYrsbvo7R8K", "pRhgJcRZc8j2ATnbWVmWTgInp0JNCNsL", "EpPf5pm3Rz1UtI6LaI9QQC8GFK2ymH0S"};
    public static final String A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Field.MERGESEQ, 44, 126, Field.INCLUDEPICTURE, Field.HYPERLINK, Field.GREETINGLINE, Field.MERGESEQ, Field.AUTOTEXT, 82, Field.ADVANCE, Field.DOCPROPERTY, Field.NUMWORDS, 82, Field.DOCPROPERTY, Field.NUMWORDS, 76, 82, Field.DOCPROPERTY, Field.SHAPE, Field.ADVANCE, 76, Field.NUMWORDS, 82, Field.DOCPROPERTY, Field.ADDRESSBLOCK, Field.ADVANCE, Field.NUMWORDS, Field.HYPERLINK, Field.FORMDROPDOWN, Field.GREETINGLINE, Field.HYPERLINK, 80, Field.NUMCHARS, 18, 14, 16, 2, 22, 5, 19, 119, 123, 110, 115, 104, 114, 106, 120, 10, Field.NUMWORDS, 25, 22, 26, 22, 7, 18, 22, 13, Field.LISTNUM, Field.AUTOTEXTLIST};
    }

    static {
        A02();
        A02 = C0753Ld.class.getSimpleName();
    }

    public static Map<String, String> A01(C1059Xc c1059Xc) {
        Window window;
        HashMap map = new HashMap();
        if (c1059Xc == null) {
            return map;
        }
        try {
            map.put(A00(40, 3, 111), String.valueOf(A04(c1059Xc)));
            Activity activityA0D = c1059Xc.A0D();
            if (activityA0D != null && (window = activityA0D.getWindow()) != null) {
                int i10 = window.getAttributes().flags;
                int flags = window.getAttributes().type;
                map.put(A00(58, 2, 94), Integer.toString(flags));
                int flags2 = 4194304 & i10;
                String strA00 = A00(1, 1, 110);
                String strA01 = A00(0, 1, 8);
                map.put(A00(48, 5, 14), flags2 > 0 ? strA00 : strA01);
                if (A01[1].length() == 23) {
                    throw new RuntimeException();
                }
                A01[7] = "fwmMHJhcrVWyeAGw8Re8ymmckApbJBDL";
                int flags3 = 524288 & i10;
                if (flags3 <= 0) {
                    strA00 = strA01;
                }
                map.put(A00(53, 5, 18), strA00);
            }
        } catch (Exception e4) {
            Log.e(A02, A00(2, 30, 72), e4);
            InterfaceC04337r interfaceC04337rA07 = c1059Xc.A07();
            int type = C04347s.A2S;
            interfaceC04337rA07.A9C(A00(43, 5, ShapeTypes.ACCENT_BORDER_CALLOUT_1), type, new C04357t(e4));
        }
        return map;
    }

    public static boolean A03(C1059Xc c1059Xc) {
        return !LM.A04(A01(c1059Xc));
    }

    public static boolean A04(C1059Xc c1059Xc) {
        KeyguardManager keyguardManager = (KeyguardManager) c1059Xc.getSystemService(A00(32, 8, 4));
        return keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode();
    }
}
