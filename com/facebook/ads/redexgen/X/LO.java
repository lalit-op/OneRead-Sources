package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LO implements ThreadFactory {
    public static byte[] A02;
    public final AtomicLong A01 = new AtomicLong();
    public int A00 = Thread.currentThread().getPriority();

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Field.GREETINGLINE, 82, 80, 19, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.GREETINGLINE, Field.HYPERLINK, Field.SHAPE, 82, 82, 86, 19, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 78, 29, Field.TOA, Field.DOCPROPERTY, Field.AUTOTEXT, Field.HYPERLINK, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 16, 24, Field.AUTOTEXTLIST, 29, 24, Field.TOA, 123, 29, 24, 1, Field.TOA, 105};
    }

    private final String A00() {
        return String.format(Locale.US, A01(0, 35, 90), Long.valueOf(this.A01.incrementAndGet()), Long.valueOf(System.currentTimeMillis()));
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(null, runnable, A00(), 0L);
        thread.setPriority(this.A00);
        return thread;
    }
}
