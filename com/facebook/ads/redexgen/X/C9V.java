package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9V {
    public static byte[] A0F;
    public long A00;
    public C9V A01;
    public C9W A02;
    public TrackGroupArray A03;
    public GN A04;
    public boolean A05;
    public boolean A06;
    public GN A07;
    public final VA A08;
    public final Object A09;
    public final InterfaceC0593Eo[] A0A;
    public final boolean[] A0B;
    public final ET A0C;
    public final GM A0D;
    public final InterfaceC04809n[] A0E;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 30);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0F = new byte[]{Field.AUTOTEXT, 103, 102, 107, 99, 82, 103, 112, 107, 109, 102, 74, 109, 110, 102, 103, 112, Field.ADDIN, 100, 115, 104, 110, 101, 33, 115, 100, 109, 100, 96, 114, 100, 33, 103, 96, 104, 109, 100, 101, Field.GLOSSARY};
    }

    public C9V(InterfaceC04809n[] interfaceC04809nArr, long j10, GM gm, GP gp, ET et, Object obj, C9W c9w) {
        this.A0E = interfaceC04809nArr;
        this.A00 = j10 - c9w.A03;
        this.A0D = gm;
        this.A0C = et;
        this.A09 = HD.A01(obj);
        this.A02 = c9w;
        this.A0A = new InterfaceC0593Eo[interfaceC04809nArr.length];
        this.A0B = new boolean[interfaceC04809nArr.length];
        VA vaA4T = et.A4T(c9w.A04, gp);
        this.A08 = c9w.A02 != Long.MIN_VALUE ? new BS(vaA4T, true, 0L, c9w.A02) : vaA4T;
    }

    private void A02(GN gn) {
        for (int i10 = 0; i10 < i; i10++) {
            boolean rendererEnabled = gn.A00(i10);
            GJ gjA00 = gn.A01.A00(i10);
            if (rendererEnabled && gjA00 != null) {
                gjA00.A5C();
            }
        }
    }

    private void A03(GN gn) {
        GN gn2 = this.A07;
        this.A07 = gn;
        GN gn3 = this.A07;
        if (gn3 != null) {
            A02(gn3);
        }
    }

    private void A04(InterfaceC0593Eo[] interfaceC0593EoArr) {
        int i10 = 0;
        while (true) {
            InterfaceC04809n[] interfaceC04809nArr = this.A0E;
            int i11 = interfaceC04809nArr.length;
            if (i10 < i11) {
                if (interfaceC04809nArr[i10].A7u() == 5 && this.A04.A00(i10)) {
                    interfaceC0593EoArr[i10] = new VF();
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private void A05(InterfaceC0593Eo[] interfaceC0593EoArr) {
        int i10 = 0;
        while (true) {
            InterfaceC04809n[] interfaceC04809nArr = this.A0E;
            int i11 = interfaceC04809nArr.length;
            if (i10 < i11) {
                if (interfaceC04809nArr[i10].A7u() == 5) {
                    interfaceC0593EoArr[i10] = null;
                }
                i10++;
            } else {
                return;
            }
        }
    }

    public final long A06() {
        if (this.A06) {
            return this.A08.A7B();
        }
        return 0L;
    }

    public final long A07() {
        return this.A00;
    }

    public final long A08(long j10) {
        return j10 - A07();
    }

    public final long A09(long j10) {
        return A07() + j10;
    }

    public final long A0A(long j10, boolean z10) {
        return A0B(j10, z10, new boolean[this.A0E.length]);
    }

    public final long A0B(long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            int i11 = this.A04.A00;
            boolean z11 = false;
            if (i10 >= i11) {
                break;
            }
            boolean[] zArr2 = this.A0B;
            if (!z10 && this.A04.A02(this.A07, i10)) {
                z11 = true;
            }
            zArr2[i10] = z11;
            i10++;
        }
        A05(this.A0A);
        A03(this.A04);
        GK gk = this.A04.A01;
        long jAEh = this.A08.AEh(gk.A01(), this.A0B, this.A0A, zArr, j10);
        A04(this.A0A);
        this.A05 = false;
        int i12 = 0;
        while (true) {
            InterfaceC0593Eo[] interfaceC0593EoArr = this.A0A;
            if (i12 < interfaceC0593EoArr.length) {
                if (interfaceC0593EoArr[i12] != null) {
                    HD.A04(this.A04.A00(i12));
                    int i13 = this.A0E[i12].A7u();
                    if (i13 != 5) {
                        this.A05 = true;
                    }
                } else {
                    HD.A04(gk.A00(i12) == null);
                }
                i12++;
            } else {
                return jAEh;
            }
        }
    }

    public final long A0C(boolean z10) {
        if (!this.A06) {
            return this.A02.A03;
        }
        long jA5w = this.A08.A5w();
        if (jA5w == Long.MIN_VALUE && z10) {
            return this.A02.A01;
        }
        return jA5w;
    }

    public final void A0D() {
        A03(null);
        try {
            if (this.A02.A02 != Long.MIN_VALUE) {
                this.A0C.AE9(((BS) this.A08).A05);
            } else {
                this.A0C.AE9(this.A08);
            }
        } catch (RuntimeException e4) {
            Log.e(A00(0, 17, 28), A00(17, 22, 31), e4);
        }
    }

    public final void A0E(float f10) throws C9F {
        this.A06 = true;
        this.A03 = this.A08.A7t();
        A0I(f10);
        long jA0A = A0A(this.A02.A03, false);
        long j10 = this.A00;
        long newStartPositionUs = this.A02.A03;
        this.A00 = j10 + (newStartPositionUs - jA0A);
        this.A02 = this.A02.A01(jA0A);
    }

    public final void A0F(long j10) {
        this.A08.A4D(A08(j10));
    }

    public final void A0G(long j10) {
        if (this.A06) {
            this.A08.AE0(A08(j10));
        }
    }

    public final boolean A0H() {
        return this.A06 && (!this.A05 || this.A08.A5w() == Long.MIN_VALUE);
    }

    public final boolean A0I(float f10) throws C9F {
        GN gnA0T = this.A0D.A0T(this.A0E, this.A03);
        GN selectorResult = this.A07;
        if (gnA0T.A01(selectorResult)) {
            return false;
        }
        this.A04 = gnA0T;
        GN selectorResult2 = this.A04;
        for (GJ gj : selectorResult2.A01.A01()) {
            if (gj != null) {
                gj.AC2(f10);
            }
        }
        return true;
    }
}
