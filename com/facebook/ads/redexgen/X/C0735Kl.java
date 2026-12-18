package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0735Kl {
    public static byte[] A00;
    public static final String A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{108, 78, Field.SECTION, 8, Field.HTMLCONTROL, 15, Field.MERGESEQ, 74, Field.HTMLCONTROL, 74, Field.ADDRESSBLOCK, Field.SECTIONPAGES, Field.FORMTEXT, Field.SECTION, 74, 15, Field.FORMTEXT, Field.TOA, 15, 78, Field.SHAPE, Field.SHAPE, 15, Field.FORMTEXT, Field.BIDIOUTLINE, 15, 122, Field.SECTION, Field.FORMTEXT, Field.HTMLCONTROL, 86, 1, 24, 34, 113, 4, Field.BARCODE, 56, Field.PAGEREF, Field.DATA, 113, 48, 33, 33, 107, 113, 118, 122, 120, 59, 115, 116, 118, 112, 119, 122, 122, 126, 59, 103, 112, 116, 118, 97, 59, Field.FORMCHECKBOX, 112, 116, 118, 97, Field.ADVANCE, 118, 97, 124, 99, 124, 97, 108, 4, 8, 10, Field.TOA, 18, 9, 14, 19, 30, Field.ADVANCE, 3, Field.TOA, 23, 11, 6, 30, 2, 21, Field.TOA, Field.GOTOBUTTON, 9, 14, 19, 30, Field.IMPORT, 11, 6, 30, 2, 21, Field.ASK, 4, 19, 14, 17, 14, 19, 30};
    }

    static {
        A01();
        A01 = C0735Kl.class.getSimpleName();
    }

    @SuppressLint({"CatchGeneralException"})
    public static boolean A02() {
        try {
            Class.forName(A00(46, 32, 76));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean A03() {
        try {
            Class.forName(A00(78, 38, 62));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean A04(int i10, int i11) {
        return i10 >= 640 && i11 >= 640;
    }

    public static boolean A05(C7N c7n) {
        boolean z10 = false;
        try {
            PackageManager packageManager = c7n.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            boolean isUnity = true;
            ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(c7n.getPackageName(), 1).activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    boolean activityDeclared = A00(78, 38, 62).equals(activityInfo.name);
                    if (activityDeclared) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (!z10) {
                boolean activityDeclared2 = A03();
                if (!activityDeclared2) {
                    isUnity = false;
                }
            }
            boolean activityDeclared3 = c7n.A04().A8f();
            if (activityDeclared3) {
                String str = A00(32, 14, 8) + isUnity;
            }
            return isUnity;
        } catch (Throwable th2) {
            if (c7n.A04().A8f()) {
                Log.e(A01, A00(0, 32, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), th2);
            }
            return false;
        }
    }
}
