package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0744Ku {
    public static byte[] A02;
    public long A00;
    public long A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{9, Field.DDEAUTO, Field.AUTONUM, 33, 44, 41, 36, 96, Field.DDEAUTO, Field.AUTONUMLGL, Field.DDE, 34, Field.PAGEREF, Field.GOTOBUTTON, 96, Field.GLOSSARY, Field.ASK, 96, Field.DDEAUTO, 33, Field.DDEAUTO, Field.GLOSSARY, Field.MACROBUTTON, Field.PAGEREF, Field.QUOTE, Field.GLOSSARY, Field.DDEAUTO, 36, Field.MACROBUTTON, 96, Field.ASK, Field.GLOSSARY, Field.GOTOBUTTON, 96, Field.AUTONUMOUT, Field.DATA, Field.PAGEREF, 96, Field.AUTONUMOUT, 41, Field.DDE, Field.PAGEREF, Field.GOTOBUTTON, 122, 96, 101, 36};
    }

    public C0744Ku(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, A00(0, 47, 24), Long.valueOf(j10)));
        }
        this.A01 = j10;
        this.A00 = System.nanoTime() + j10;
    }

    public final synchronized void A02() {
        this.A00 = System.nanoTime();
        notifyAll();
    }

    public final synchronized void A03() {
        this.A00 = System.nanoTime() + this.A01;
    }

    public final synchronized void A04() throws InterruptedException {
        while (!A05()) {
            long jMax = Math.max(this.A00 - System.nanoTime(), 1L);
            wait(jMax / 1000000, (int) (jMax % 1000000));
        }
    }

    public final synchronized boolean A05() {
        return System.nanoTime() >= this.A00;
    }
}
