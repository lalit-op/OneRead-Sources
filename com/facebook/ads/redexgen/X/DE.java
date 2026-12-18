package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DE implements WG {
    public static byte[] A03;
    public static String[] A04 = {"xRROEGdAUCAudeqcJX0caVC", "RDpao2hkrR6ziaViz3g3BPe5hbb4l2e8", "Ed7dYiwxF6JAh1fdxaorqpYaLnkoS8WW", "Xbh7mQj6Yl76z6fGuBw3MVdSfIRc8xO0", "JfNfbo", "kPoVrOTPOM", "yNEpniBOJkiFBdNkOj3ydJ5", "nAMwe50fIcxJ3aJSfb4K9HE8NaHgqVAu"};
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{Field.FORMCHECKBOX, Field.MERGESEQ, 29, 9, 25, 2, 107, Field.GLOSSARY, 42, Field.BARCODE, 42, 107, 56, 34, Field.EQ, Field.DDEAUTO, 107, Field.ASK, 34, 56, Field.ASK, 42, Field.BARCODE, Field.DATA, Field.QUOTE, 113, 107, 0, Field.AUTONUMOUT, 36, Field.BARCODE, 5, Field.MACROBUTTON, Field.MACROBUTTON, 61, Field.MACROBUTTON, 36};
    }

    static {
        A02();
    }

    public DE(long[] jArr, long[] jArr2, long j10) {
        this.A02 = jArr;
        this.A01 = jArr2;
        this.A00 = j10;
    }

    public static DE A00(long durationUs, long j10, Bb bb2, C0655Hc c0655Hc) {
        int iA0E;
        long position = j10;
        c0655Hc.A0Z(10);
        int numFrames = c0655Hc.A08();
        if (numFrames <= 0) {
            return null;
        }
        int sampleRate = bb2.A03;
        long jA0F = C0671Hs.A0F(numFrames, 1000000 * ((long) (sampleRate >= 32000 ? 1152 : 576)), sampleRate);
        int iA0I = c0655Hc.A0I();
        int sampleRate2 = c0655Hc.A0I();
        int index = c0655Hc.A0I();
        c0655Hc.A0Z(2);
        long j11 = position + ((long) bb2.A02);
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        for (int scale = 0; scale < iA0I; scale++) {
            jArr[scale] = (((long) scale) * jA0F) / ((long) iA0I);
            jArr2[scale] = Math.max(position, j11);
            if (index == 1) {
                iA0E = c0655Hc.A0E();
            } else if (index == 2) {
                iA0E = c0655Hc.A0I();
            } else if (index == 3) {
                iA0E = c0655Hc.A0G();
            } else {
                if (index != 4) {
                    String[] strArr = A04;
                    if (strArr[6].length() != strArr[0].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A04;
                    strArr2[3] = "shzBCu6iNjpu9oAeJ3X3cqRaPh16FJGu";
                    strArr2[1] = "4tLpe6sFHaeg4HGZmZj3jIz6GaNzZHiC";
                    return null;
                }
                iA0E = c0655Hc.A0H();
            }
            position += (long) (iA0E * sampleRate2);
        }
        if (durationUs != -1 && durationUs != position) {
            Log.w(A01(27, 10, 87), A01(2, 25, 74) + durationUs + A01(0, 2, 106) + position);
        }
        return new DE(jArr, jArr2, jA0F);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final long A6Y() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final C0519Bd A7a(long j10) {
        int iA0B = C0671Hs.A0B(this.A02, j10, true, true);
        C0521Bf c0521Bf = new C0521Bf(this.A02[iA0B], this.A01[iA0B]);
        if (c0521Bf.A01 < j10) {
            long[] jArr = this.A02;
            int tableIndex = jArr.length;
            if (iA0B != tableIndex - 1) {
                int tableIndex2 = iA0B + 1;
                long j11 = jArr[tableIndex2];
                int tableIndex3 = iA0B + 1;
                C0521Bf nextSeekPoint = new C0521Bf(j11, this.A01[tableIndex3]);
                return new C0519Bd(c0521Bf, nextSeekPoint);
            }
        }
        return new C0519Bd(c0521Bf);
    }

    @Override // com.facebook.ads.redexgen.X.WG
    public final long A7q(long j10) {
        return this.A02[C0671Hs.A0B(this.A01, j10, true, true)];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final boolean A8v() {
        return true;
    }
}
