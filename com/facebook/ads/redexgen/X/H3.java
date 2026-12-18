package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H3 {
    public static String[] A00 = {"QVkvGuTrNYCOXAoNAePTggpZ9p9y8rjH", "Ru98bprrD7b3UUfLrlKs", "", "dJgVNsDePsDRNqW", "8CeCwhAARX5BeZctdCHITAez339E1kKv", "TdcchyCe9I3Btqth6iKX4VQ7acLjRTHE", "dxVA2OdEqxN0v6bZFx4Cf7LzvY6ZoBAr", "aJerxmZYtdmBHI5cIDnwKt2ezc6XXR2j"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009e: INVOKE (r3 I:com.facebook.ads.redexgen.X.GX) STATIC call: com.facebook.ads.redexgen.X.Hs.A0W(com.facebook.ads.redexgen.X.GX):void A[MD:(com.facebook.ads.redexgen.X.GX):void (m)], block:B:37:0x009e */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00ae: INVOKE (r3 I:com.facebook.ads.redexgen.X.GX) STATIC call: com.facebook.ads.redexgen.X.Hs.A0W(com.facebook.ads.redexgen.X.GX):void A[MD:(com.facebook.ads.redexgen.X.GX):void (m)], block:B:43:0x00ae */
    public static long A00(C0630Gb c0630Gb, long j10, long j11, GX gx, byte[] bArr, @Nullable C0659Hg c0659Hg, int i10, H2 h10) throws InterruptedException, IOException {
        GX gxA0W;
        GX gxA0W2;
        while (true) {
            if (c0659Hg != null) {
                c0659Hg.A01(i10);
            }
            try {
                break;
            } catch (C0658Hf unused) {
                C0671Hs.A0W(gxA0W2);
            } catch (Throwable th2) {
                C0671Hs.A0W(gxA0W);
                throw th2;
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        C0630Gb c0630Gb2 = new C0630Gb(c0630Gb.A04, c0630Gb.A06, j10, (c0630Gb.A03 + j10) - c0630Gb.A01, -1L, c0630Gb.A05, c0630Gb.A00 | 2);
        long jADF = gx.ADF(c0630Gb2);
        if (h10.A01 == -1 && jADF != -1) {
            h10.A01 = c0630Gb2.A01 + jADF;
        }
        long j12 = 0;
        while (j12 != j11) {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int i11 = gx.read(bArr, 0, j11 != -1 ? (int) Math.min(bArr.length, j11 - j12) : bArr.length);
            if (A00[3].length() != 15) {
                throw new RuntimeException();
            }
            A00[1] = "Mr4dmhY4u";
            if (i11 == -1) {
                if (h10.A01 != -1) {
                    break;
                }
                h10.A01 = c0630Gb2.A01 + j12;
                break;
            }
            j12 += (long) i11;
            h10.A02 += (long) i11;
        }
        C0671Hs.A0W(gx);
        return j12;
    }

    public static String A01(Uri uri) {
        return uri.toString();
    }

    public static String A02(C0630Gb c0630Gb) {
        if (c0630Gb.A05 != null) {
            return c0630Gb.A05;
        }
        Uri uri = c0630Gb.A04;
        if (A00[0].charAt(11) != 'O') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[5] = "cu8QQJDviMrw4mI2sOy5Vu7yKrvbPHoQ";
        strArr[7] = "0ihZqD29ZbZOvC3sCo5KdBScvHoXIGQ7";
        return A01(uri);
    }

    public static void A03(C0630Gb c0630Gb, InterfaceC0650Gx interfaceC0650Gx, UU uu, byte[] bArr, @Nullable C0659Hg c0659Hg, int i10, @Nullable H2 h10, @Nullable AtomicBoolean atomicBoolean, boolean z10) throws InterruptedException, IOException {
        long start;
        H2 h11 = h10;
        HD.A01(uu);
        HD.A01(bArr);
        if (h11 != null) {
            A04(c0630Gb, interfaceC0650Gx, h11);
        } else {
            h11 = new H2();
        }
        String strA02 = A02(c0630Gb);
        long j10 = c0630Gb.A01;
        long start2 = c0630Gb.A02;
        if (start2 != -1) {
            start = c0630Gb.A02;
        } else {
            start = interfaceC0650Gx.A6E(strA02);
        }
        while (true) {
            long j11 = 0;
            if (start != 0) {
                if (atomicBoolean == null || !atomicBoolean.get()) {
                    long jA5z = interfaceC0650Gx.A5z(strA02, j10, start != -1 ? start : Long.MAX_VALUE);
                    if (jA5z <= 0) {
                        long j12 = -jA5z;
                        jA5z = j12;
                        if (A00(c0630Gb, j10, j12, uu, bArr, c0659Hg, i10, h11) < jA5z) {
                            if (!z10 || start == -1) {
                                return;
                            } else {
                                throw new EOFException();
                            }
                        }
                    }
                    j10 += jA5z;
                    if (start != -1) {
                        j11 = jA5z;
                    }
                    start -= j11;
                } else {
                    throw new InterruptedException();
                }
            } else {
                return;
            }
        }
    }

    public static void A04(C0630Gb c0630Gb, InterfaceC0650Gx interfaceC0650Gx, H2 h10) {
        long left;
        String strA02 = A02(c0630Gb);
        long j10 = c0630Gb.A01;
        if (c0630Gb.A02 != -1) {
            left = c0630Gb.A02;
        } else {
            left = interfaceC0650Gx.A6E(strA02);
        }
        h10.A01 = left;
        h10.A00 = 0L;
        h10.A02 = 0L;
        while (left != 0) {
            long jA5z = interfaceC0650Gx.A5z(strA02, j10, left != -1 ? left : Long.MAX_VALUE);
            if (jA5z > 0) {
                h10.A00 += jA5z;
            } else {
                jA5z = -jA5z;
                if (jA5z == Long.MAX_VALUE) {
                    return;
                }
            }
            j10 += jA5z;
            if (left == -1) {
                jA5z = 0;
            }
            left -= jA5z;
        }
    }

    public static void A05(InterfaceC0650Gx interfaceC0650Gx, String str) {
        Iterator<H1> it = interfaceC0650Gx.A60(str).iterator();
        while (it.hasNext()) {
            try {
                interfaceC0650Gx.AEF(it.next());
            } catch (C0648Gv unused) {
            }
        }
    }
}
