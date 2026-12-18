package com.facebook.ads.redexgen.X;

import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Gf implements InterfaceC0890Ql {

    @VisibleForTesting
    public static boolean A04;
    public static byte[] A05;
    public static final InterfaceC0888Qj A06;
    public static final String A07;
    public long A00 = 0;

    @VisibleForTesting
    public final InterfaceC0892Qn A01;
    public final InterfaceC0889Qk A02;
    public final InterfaceC0895Qq A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{127, -88, -85, -100, -94, -89, -96, Field.AUTOTEXTLIST, -89, -98, -79, -83, Field.AUTOTEXTLIST, -84, -78, -89, -100, Field.AUTOTEXTLIST, -102, -83, Field.AUTOTEXTLIST, -77, -57, -40, -47, -122, -57, -39, -122, -44, -43, -122, -39, -33, -44, -55, -50, -40, -43, -44, -49, -32, -57, -38, -49, -43, -44, -122, -39, -55, -50, -53, -54, -37, -46, -53, -54, -108, -122, -78, -57, -39, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -122, -76, -53, -34, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -51, -26, -33, -33, -22, -102, -32, -23, -20, -102, -97, -34, -102, -25, -29, -26, -26, -29, -19, -88, -14, -15, -43, -8, -15, -55, -20, -15, -20, -10, -21, -24, -25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0890Ql
    public final synchronized void A5U(int i10) {
        long jA4i = this.A03.A4i() + (((long) i10) * 1000000 * ((long) (A04 ? 1 : 1000)));
        if (this.A00 == 0 || this.A00 > jA4i) {
            this.A00 = jA4i;
            notifyAll();
        }
    }

    static {
        A02();
        A07 = Gf.class.getSimpleName();
        A06 = new C0633Gg();
        A04 = false;
    }

    public Gf(InterfaceC0889Qk interfaceC0889Qk, InterfaceC0895Qq interfaceC0895Qq) {
        this.A02 = interfaceC0889Qk;
        this.A03 = interfaceC0895Qq;
        Thread scheduler = new Thread(new RunnableC0891Qm(this));
        scheduler.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        while (true) {
            synchronized (this) {
                if (this.A00 == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    long jA4i = this.A03.A4i();
                    if (jA4i < this.A00) {
                        int millisToSleep = (int) ((this.A00 - jA4i) / 1000000);
                        if (millisToSleep >= 1) {
                            String.format(Locale.US, A00(92, 20, 69), Integer.valueOf(millisToSleep));
                            try {
                                long current = millisToSleep;
                                this.A03.AFK(this, current);
                            } catch (InterruptedException unused2) {
                            }
                        }
                    }
                    this.A00 = 0L;
                    this.A02.AEV();
                    long jA4i2 = this.A03.A4i();
                    if (this.A01 != null) {
                        throw new NullPointerException(A00(ShapeTypes.BORDER_CALLOUT_2, 13, 78));
                    }
                    synchronized (this) {
                        if (this.A00 < jA4i2) {
                            Locale locale = Locale.US;
                            String strA00 = A00(21, 71, 49);
                            long current2 = this.A00;
                            String.format(locale, strA00, Long.valueOf(jA4i2), Long.valueOf(current2));
                            this.A00 = 0L;
                        }
                    }
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0890Ql
    public final synchronized void A5V() {
        this.A00 = this.A03.A4i();
        String str = A00(0, 21, 4) + this.A00;
        notifyAll();
    }
}
