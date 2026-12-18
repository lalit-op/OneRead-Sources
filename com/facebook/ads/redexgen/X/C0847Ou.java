package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ou, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0847Ou {
    public static boolean A00;
    public static byte[] A01;
    public static String[] A02 = {"Y0rICHp14ARSNu9MlXOQlrQKpJ7V2hwf", "9bmfgm9m8nITbmWk0ICcMAG3MrS", "cwEc0HiI6y8ZhWJ4MUGuUSsWKgKIPOUb", "CeguwAwwe", "1UN8Pz5pD", "KG5kSs2s3o8nfvSCZiVMOrQyfdZTA2DP", "BO8EwxINC4bfwl9QwPIiUjcYWt5Jq71N", "VnsxrIf3KddrD6MinhDJfsdqz9CBs5tu"};

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[2].charAt(4) == 'h') {
                throw new RuntimeException();
            }
            A02[5] = "V4DWKv2CalsHghC0GoFw5ZQ5aRA0odCa";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 71);
            i13++;
        }
    }

    public static void A03() {
        A01 = new byte[]{-1, 36, Field.DDEAUTO, 43, Field.FILLIN, Field.NUMCHARS, Field.AUTONUMOUT, 8, 32, Field.GLOSSARY, Field.DDE, 36, 30, Field.DDEAUTO, -37, 36, Field.DDEAUTO, -37, 41, 48, Field.FILLIN, Field.FILLIN, -23, 9, Field.NUMCHARS, 42, Field.ASK, 44, 41, 26, Field.NUMCHARS, 42, -41, 32, 42, -41, Field.PAGEREF, 44, Field.QUOTE, Field.QUOTE, -27, -65, -54, -43, -46, -51, -54, -35, -46, -40, -41, -119, -49, -54, -46, -43, -50, -51, -105, -34, -32, -35};
    }

    static {
        A03();
        A00 = true;
    }

    @Nullable
    public static BitmapDrawable A00(C1059Xc c1059Xc, @Nullable String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(str, 0);
            Bitmap overlayBm = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (overlayBm != null && (!A00 || A05(c1059Xc, overlayBm))) {
                BitmapDrawable overlayRepeat = new BitmapDrawable(overlayBm);
                overlayRepeat.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
                Resources resources = c1059Xc.getResources();
                if (resources != null) {
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    if (displayMetrics != null) {
                        overlayRepeat.setTargetDensity(displayMetrics.densityDpi);
                    } else {
                        A04(c1059Xc, A02(0, 23, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
                    }
                } else {
                    A04(c1059Xc, A02(23, 18, ShapeTypes.BORDER_CALLOUT_2));
                }
                return overlayRepeat;
            }
            return null;
        } catch (Throwable th2) {
            c1059Xc.A07().A9C(A02(59, 3, 42), C04347s.A1t, new C04357t(th2));
            return null;
        }
    }

    @Nullable
    public static C0848Ov A01(C1059Xc c1059Xc, @Nullable String str) {
        BitmapDrawable bitmapDrawableA00;
        try {
            if (TextUtils.isEmpty(str) || (bitmapDrawableA00 = A00(c1059Xc, str)) == null) {
                return null;
            }
            C0848Ov overlayView = new C0848Ov(c1059Xc);
            if (Build.VERSION.SDK_INT >= 16) {
                overlayView.setBackground(bitmapDrawableA00);
            } else {
                overlayView.setBackgroundDrawable(bitmapDrawableA00);
            }
            overlayView.setClickable(false);
            overlayView.setFocusable(false);
            return overlayView;
        } catch (Throwable th2) {
            c1059Xc.A07().A9C(A02(59, 3, 42), C04347s.A1t, new C04357t(th2));
            return null;
        }
    }

    public static void A04(C1059Xc c1059Xc, String str) {
        c1059Xc.A07().A9C(A02(59, 3, 42), C04347s.A1t, new C04357t(str));
    }

    @VisibleForTesting
    public static boolean A05(C1059Xc c1059Xc, Bitmap bitmap) {
        int i10 = 0;
        while (true) {
            int width = bitmap.getWidth();
            if (A02[2].charAt(4) == 'h') {
                throw new RuntimeException();
            }
            A02[2] = "44dBdHmZhYYzc5DiIB6SXSnn6xfqMO61";
            if (i10 < width) {
                for (int pixel = 0; pixel < x; pixel++) {
                    int x = bitmap.getPixel(i10, pixel);
                    if (Color.alpha(x) / 255.0f > 0.03f) {
                        A04(c1059Xc, A02(41, 18, 34));
                        return false;
                    }
                }
                i10++;
            } else {
                return true;
            }
        }
    }
}
