package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"CatchGeneralException"})
public abstract class K1 implements Runnable {
    public static byte[] A01;
    public static final AtomicBoolean A02;
    public static final AtomicBoolean A03;
    public static final AtomicReference<InterfaceC0718Jr> A04;

    @Nullable
    public final C0716Jp A00;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{124, Field.HTMLCONTROL, 64, 64, Field.AUTOTEXT, 76, Field.SECTIONPAGES, Field.MERGESEQ, 14, 77, Field.BIDIOUTLINE, Field.MERGESEQ, Field.AUTOTEXT, Field.LISTNUM, Field.MERGESEQ, 74, 0, 14, 122, Field.FORMTEXT, Field.BIDIOUTLINE, Field.MERGESEQ, Field.AUTOTEXT, 74, 20, 14};
    }

    public abstract void A06();

    static {
        A02();
        A02 = new AtomicBoolean();
        A03 = new AtomicBoolean(false);
        A04 = new AtomicReference<>();
    }

    public K1() {
        if (A03.get()) {
            this.A00 = K6.A01(new K5(A01(0, 26, 90) + Thread.currentThread().getName()));
            return;
        }
        this.A00 = null;
    }

    public static void A03(boolean z10) {
        A03.set(z10);
    }

    public static void A04(boolean z10, InterfaceC0718Jr interfaceC0718Jr) {
        A02.set(z10);
        A04.set(interfaceC0718Jr);
    }

    @Nullable
    public final C0716Jp A05() {
        return this.A00;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (A03.get()) {
                K6.A03(this);
            }
            try {
                A06();
            } catch (Throwable th2) {
                if (A02.get()) {
                    K8.A00().A94(3301, th2);
                    InterfaceC0718Jr interfaceC0718Jr = A04.get();
                    if (interfaceC0718Jr != null) {
                        interfaceC0718Jr.AEI(th2, this);
                    }
                } else {
                    throw th2;
                }
            }
            if (A03.get()) {
                K6.A04(this);
            }
        } catch (Throwable th3) {
            C0720Jt.A00(th3, this);
        }
    }
}
