package com.facebook.ads.redexgen.X;

import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C04257i implements Thread.UncaughtExceptionHandler {
    public static byte[] A04;
    public final C1058Xb A00;
    public final InterfaceC04317p A01;
    public final Thread.UncaughtExceptionHandler A02;
    public final Map<String, String> A03;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{42, Field.NUMCHARS, Field.GREETINGLINE, 122, 96, 96, 122, 125, 116, Field.MACROBUTTON, 80, 124, 125, 103, 118, 107, 103, 11, 7, 5, Field.FORMTEXT, 14, 9, 11, 13, 10, 7, 7, 3, Field.FORMTEXT, 9, 12, Field.NUMWORDS, Field.FORMCHECKBOX, 86, Field.FILESIZE, Field.CONTROL, 76, 20, 18, 5, 19, 30, 23, 2, 80, 86, Field.SECTION, Field.CONTROL, Field.LISTNUM, Field.FORMDROPDOWN, Field.FORMTEXT, 124, 64, 76, Field.FORMCHECKBOX, Field.FORMTEXT};
    }

    public C04257i(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C1058Xb c1058Xb, InterfaceC04247h interfaceC04247h) {
        this(uncaughtExceptionHandler, c1058Xb, interfaceC04247h, C04327q.A00());
    }

    public C04257i(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C1058Xb c1058Xb, InterfaceC04247h interfaceC04247h, InterfaceC04317p interfaceC04317p) {
        this.A02 = uncaughtExceptionHandler;
        if (c1058Xb != null) {
            this.A00 = c1058Xb;
            this.A03 = interfaceC04247h.A7g(c1058Xb);
            this.A01 = interfaceC04317p;
            return;
        }
        throw new IllegalArgumentException(A00(2, 15, 82));
    }

    public static void A02() {
        try {
            Process.killProcess(Process.myPid());
        } catch (Throwable unused) {
        }
        try {
            System.exit(10);
        } catch (Throwable unused2) {
        }
    }

    private void A03(Thread thread, Throwable th2) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A02;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        } else {
            A02();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        try {
            String strA03 = L3.A03(this.A00, th2);
            if (!TextUtils.isEmpty(strA03)) {
                String stackTraceString = A00(17, 16, 41);
                if (strA03.contains(stackTraceString)) {
                    Map<String, String> mapA02 = new C04237g(strA03, this.A03).A02();
                    String strA00 = A00(38, 7, 38);
                    String stackTraceString2 = A00(33, 5, 101);
                    mapA02.put(strA00, stackTraceString2);
                    Throwable thA00 = AbstractRunnableC0715Jo.A00();
                    String strA01 = A00(45, 12, 98);
                    if (thA00 != th2) {
                        String stackTraceString3 = A00(0, 1, 91);
                        mapA02.put(strA01, stackTraceString3);
                    } else {
                        String stackTraceString4 = A00(1, 1, 108);
                        mapA02.put(strA01, stackTraceString4);
                    }
                    this.A01.AG9(new C04387w(this.A00.A08().A01(), this.A00.A08().A02(), mapA02), this.A00);
                    if (IK.A1Z(this.A00)) {
                        IK.A0c(this.A00);
                    }
                }
            }
        } catch (Exception unused) {
        }
        A03(thread, th2);
    }
}
