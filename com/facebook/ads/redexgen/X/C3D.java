package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3D {
    public static Field A00;
    public static boolean A01;
    public static Field A02;
    public static Field A03;
    public static boolean A04;
    public static boolean A05;
    public static byte[] A06;
    public static String[] A07 = {"L3s3T89NtFpuDxLEKy", "cPbOOnF1boG888iUsBU9Kxy6grpVf", "WRFzwzYh2MAqPiUxzG9bo2kJfp2KHcHO", "9vcbGLR2T7yxWMobTpRq8bB9U", "SibURF26AGynrFSfxWD5QUR4x22xGZFQ", "yTrIgm3menGhBZg1uO8L6V5Q1", "HbZuQ189OK2eO85oLGeDxMojN", "ndmjFhTTq"};

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{26, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTONUM, 20, 20, 18, 4, 4, 30, 21, 30, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.NUMWORDS, 30, 3, 14, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MACROBUTTON, 18, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.NUMWORDS, 18, 16, 22, 3, 18, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.ADDIN, 113, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.DOCPROPERTY, 82, 116, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.AUTOTEXTLIST, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.DOCPROPERTY, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.HTMLCONTROL, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.ADVANCE, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.NOTEREF, 107, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.MERGESEQ, 111, 104, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field.ADDIN, 111, 98, 114, 110, 14, 16, 23, 29, 22, 14};
    }

    static {
        A02();
        A01 = false;
    }

    private final long A00() {
        return ValueAnimator.getFrameDelay();
    }

    public int A03(View view) {
        return 0;
    }

    public int A04(View view) {
        return 0;
    }

    public int A05(View view) {
        if (!A04) {
            try {
                A02 = View.class.getDeclaredField(A01(22, 10, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
                A02.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            A04 = true;
        }
        Field field = A02;
        if (field != null) {
            try {
                return ((Integer) field.get(view)).intValue();
            } catch (Exception unused2) {
            }
        }
        String[] strArr = A07;
        if (strArr[6].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[6] = "NCc6Jqv2GO376CQKGw1IxKfvH";
        strArr2[5] = "YVXHACGvNzaMPxLwmScJLLvmY";
        return 0;
    }

    public int A06(View view) {
        if (!A05) {
            try {
                A03 = View.class.getDeclaredField(A01(32, 9, 78));
                A03.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            A05 = true;
        }
        Field field = A03;
        if (field != null) {
            try {
                return ((Integer) field.get(view)).intValue();
            } catch (Exception unused2) {
                return 0;
            }
        }
        return 0;
    }

    public Display A07(View view) {
        if (A0J(view)) {
            Context context = view.getContext();
            String[] strArr = A07;
            if (strArr[4].charAt(26) != strArr[2].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[6] = "4a3eiuhXeUDn5EQ45doxduLNA";
            strArr2[5] = "KtzDkVpoyjscLRsaaF8xyCPTY";
            WindowManager wm = (WindowManager) context.getSystemService(A01(41, 6, 49));
            return wm.getDefaultDisplay();
        }
        return null;
    }

    public C3V A08(View view, C3V c3v) {
        return c3v;
    }

    public C3V A09(View view, C3V c3v) {
        return c3v;
    }

    public void A0A(View view) {
        view.postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0B(View view) {
        if (view instanceof InterfaceC03192v) {
            ((InterfaceC03192v) view).stopNestedScroll();
        }
    }

    public void A0C(View view, int i10) {
    }

    public void A0D(View view, Drawable drawable) {
        view.setBackgroundDrawable(drawable);
    }

    public final void A0E(View view, @Nullable C03162s c03162s) {
        view.setAccessibilityDelegate(c03162s == null ? null : c03162s.A00());
    }

    public void A0F(View view, InterfaceC03222y interfaceC03222y) {
    }

    public void A0G(View view, Runnable runnable) {
        view.postDelayed(runnable, A00());
    }

    public void A0H(View view, Runnable runnable, long j10) {
        view.postDelayed(runnable, A00() + j10);
    }

    public boolean A0I(View view) {
        return false;
    }

    public boolean A0J(View view) {
        return view.getWindowToken() != null;
    }

    public final boolean A0K(View view) {
        if (A01) {
            return false;
        }
        if (A00 == null) {
            try {
                A00 = View.class.getDeclaredField(A01(0, 22, 63));
                A00.setAccessible(true);
            } catch (Throwable unused) {
                A01 = true;
                return false;
            }
        }
        try {
            return A00.get(view) != null;
        } catch (Throwable unused2) {
            A01 = true;
            return false;
        }
    }
}
