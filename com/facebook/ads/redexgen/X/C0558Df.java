package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0558Df implements Handler.Callback, VB, GL, ES, C9C, InterfaceC04769j {
    public static byte[] A0V;
    public static String[] A0W = {"TSIQGmaqgvrUxo0yYDewkVNDuuioOpPV", "LhstooR1wZsH8RVMZSyyF7FJZ5wrHutR", "WZmkRBn8iXpnqDBIN644YOqcruHieEQJ", "OBm1ApV8rqkCiyt7FxArHXpNA0", "RSLtmQKc5IgtmDXEpea3qKBmF", "cT5hSyxhu4oYAFMn61C1ja3cHbuAf9wl", "QQz6Qig88n9IGtqyO", "pBG4ezF2k8D44jdvacVEPM0q7VNUtk0G"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C9O A04;
    public C9Z A05;
    public ET A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public InterfaceC1051Wu[] A0C;
    public final long A0D;
    public final Handler A0E;
    public final HandlerThread A0F;
    public final C1054Wx A0G;
    public final InterfaceC1052Wv A0H;
    public final C9U A0J;
    public final C04849s A0L;
    public final C04859t A0M;
    public final GM A0N;
    public final GN A0O;
    public final HG A0P;
    public final HQ A0Q;
    public final ArrayList<C9M> A0R;
    public final boolean A0S;
    public final InterfaceC1051Wu[] A0T;
    public final InterfaceC04809n[] A0U;
    public final C9X A0K = new C9X();
    public C04839q A06 = C04839q.A03;
    public final C9N A0I = new C9N();

    public static String A06(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0V, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A07() throws IOException, C9F {
        long jAFm = this.A0P.AFm();
        A0I();
        if (!this.A0K.A0P()) {
            A0B();
            A0R(jAFm, 10L);
            return;
        }
        C9V c9vA0G = this.A0K.A0G();
        C0668Hp.A02(A06(ShapeTypes.FLOW_CHART_EXTRACT, 10, 20));
        A0J();
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c9vA0G.A08.A4s(this.A05.A0A - this.A0D, this.A0S);
        boolean z10 = true;
        boolean z11 = true;
        for (InterfaceC1051Wu interfaceC1051Wu : this.A0C) {
            interfaceC1051Wu.AEH(this.A03, jElapsedRealtime);
            boolean z12 = true;
            z10 = z10 && interfaceC1051Wu.A8h();
            boolean z13 = interfaceC1051Wu.A8r() || interfaceC1051Wu.A8h() || A0s(interfaceC1051Wu);
            if (!z13) {
                interfaceC1051Wu.A9m();
            }
            if (!z11 || !z13) {
                z12 = false;
            }
            z11 = z12;
        }
        if (!z11) {
            A0B();
        }
        long j10 = c9vA0G.A02.A01;
        if (z10 && ((j10 == -9223372036854775807L || j10 <= this.A05.A0A) && c9vA0G.A02.A05)) {
            A0N(4);
            A0H();
        } else if (this.A05.A00 == 2 && A0u(z11)) {
            A0N(3);
            if (this.A08) {
                A0G();
            }
        } else if (this.A05.A00 == 3) {
            int length = this.A0C.length;
            String[] strArr = A0W;
            if (strArr[4].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[4] = "Eggx5Ft4Lgnx6HVrotcHBkscR";
            strArr2[3] = "Urp4oA4mdP1paz0o5Y10JqXrCe";
            if (length != 0 ? !z11 : !A0q()) {
                this.A09 = this.A08;
                A0N(2);
                A0H();
            }
        }
        if (this.A05.A00 == 2) {
            for (InterfaceC1051Wu interfaceC1051Wu2 : this.A0C) {
                interfaceC1051Wu2.A9m();
            }
        }
        boolean z14 = this.A08;
        if (A0W[7].charAt(9) != '8') {
            throw new RuntimeException();
        }
        A0W[5] = "rTELFOhgZqImPwKgVJI0nXuoysvpkaxO";
        if ((z14 && this.A05.A00 == 3) || this.A05.A00 == 2) {
            A0R(jAFm, 10L);
        } else if (this.A0C.length == 0 || this.A05.A00 == 4) {
            this.A0Q.AEE(2);
        } else {
            A0R(jAFm, 1000L);
        }
        C0668Hp.A00();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:76:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0E() throws C9F {
        C9V c9vA0G;
        boolean[] zArr;
        long jA0B;
        int i10;
        boolean[] zArr2;
        int i11;
        InterfaceC1051Wu[] interfaceC1051WuArr;
        InterfaceC1051Wu interfaceC1051Wu;
        boolean z10;
        InterfaceC0593Eo interfaceC0593Eo;
        long j10;
        if (this.A0K.A0P()) {
            float f10 = this.A0G.A7O().A01;
            C9V c9vA0H = this.A0K.A0H();
            if (A0W[6].length() == 17) {
                String[] strArr = A0W;
                strArr[1] = "D9etX6yGBrwjRzOUEpEFU5ER5XUfrbIh";
                strArr[0] = "v3YP09X53VrDeZJkDNiGeietvmwAimn0";
                boolean z11 = true;
                for (C9V c9vA0G2 = this.A0K.A0G(); c9vA0G2 != null && c9vA0G2.A06; c9vA0G2 = c9vA0G2.A01) {
                    if (c9vA0G2.A0I(f10)) {
                        if (A0W[2].charAt(12) != 'N') {
                            A0W[2] = "qdzsaLeT6GVLLZLLIHWPE1kBVsafqqMr";
                            if (z11) {
                                c9vA0G = this.A0K.A0G();
                                boolean zA0S = this.A0K.A0S(c9vA0G);
                                zArr = new boolean[this.A0T.length];
                                jA0B = c9vA0G.A0B(this.A05.A0A, zA0S, zArr);
                                A0i(c9vA0G.A03, c9vA0G.A04);
                                if (this.A05.A00 != 4 && jA0B != this.A05.A0A) {
                                    C9Z c9z = this.A05;
                                    this.A05 = c9z.A04(c9z.A04, jA0B, this.A05.A01);
                                    this.A0I.A04(4);
                                    A0P(jA0B);
                                }
                                i10 = 0;
                                if (A0W[2].charAt(12) != 'N') {
                                    String[] strArr2 = A0W;
                                    strArr2[1] = "v6rigB8My08mC5ZvZtTcxONYTtnHkhiY";
                                    strArr2[0] = "jJJ7EyTzSHhVUQBMBNjuu6IlWzfsi9o6";
                                    zArr2 = new boolean[this.A0T.length];
                                    i11 = 0;
                                } else {
                                    A0W[7] = "5RhHFxqKf8KludlSzI9zDK8m295dvAFV";
                                    zArr2 = new boolean[this.A0T.length];
                                    i11 = 0;
                                }
                                while (true) {
                                    interfaceC1051WuArr = this.A0T;
                                    if (i11 < interfaceC1051WuArr.length) {
                                        this.A05 = this.A05.A05(c9vA0G.A03, c9vA0G.A04);
                                        A0p(zArr2, i10);
                                        break;
                                    }
                                    interfaceC1051Wu = interfaceC1051WuArr[i11];
                                    if (interfaceC1051Wu.A7i() != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    zArr2[i11] = z10;
                                    interfaceC0593Eo = c9vA0G.A0A[i11];
                                    if (interfaceC0593Eo != null) {
                                        i10++;
                                    }
                                    if (!zArr2[i11]) {
                                        if (interfaceC0593Eo != interfaceC1051Wu.A7n()) {
                                            A0b(interfaceC1051Wu);
                                        } else if (zArr[i11]) {
                                            j10 = this.A03;
                                            if (A0W[5].charAt(1) != 'w') {
                                                throw new RuntimeException();
                                            }
                                            A0W[7] = "kUW5tsmcM8CZIAjkj84TOGdyZAx2gWc6";
                                            interfaceC1051Wu.AET(j10);
                                        } else {
                                            continue;
                                        }
                                    }
                                    i11++;
                                }
                            } else {
                                this.A0K.A0S(c9vA0G2);
                                if (c9vA0G2.A06) {
                                    c9vA0G2.A0A(Math.max(c9vA0G2.A02.A03, c9vA0G2.A08(this.A03)), false);
                                    A0i(c9vA0G2.A03, c9vA0G2.A04);
                                }
                            }
                        } else {
                            A0W[5] = "7WrBcNkU6uNk4nx5t1RXmqyIgKSjjx3l";
                            if (z11) {
                                c9vA0G = this.A0K.A0G();
                                boolean zA0S2 = this.A0K.A0S(c9vA0G);
                                zArr = new boolean[this.A0T.length];
                                jA0B = c9vA0G.A0B(this.A05.A0A, zA0S2, zArr);
                                A0i(c9vA0G.A03, c9vA0G.A04);
                                if (this.A05.A00 != 4) {
                                    C9Z c9z2 = this.A05;
                                    this.A05 = c9z2.A04(c9z2.A04, jA0B, this.A05.A01);
                                    this.A0I.A04(4);
                                    A0P(jA0B);
                                }
                                i10 = 0;
                                if (A0W[2].charAt(12) != 'N') {
                                    String[] strArr3 = A0W;
                                    strArr3[1] = "v6rigB8My08mC5ZvZtTcxONYTtnHkhiY";
                                    strArr3[0] = "jJJ7EyTzSHhVUQBMBNjuu6IlWzfsi9o6";
                                    zArr2 = new boolean[this.A0T.length];
                                    i11 = 0;
                                } else {
                                    A0W[7] = "5RhHFxqKf8KludlSzI9zDK8m295dvAFV";
                                    zArr2 = new boolean[this.A0T.length];
                                    i11 = 0;
                                }
                                while (true) {
                                    interfaceC1051WuArr = this.A0T;
                                    if (i11 < interfaceC1051WuArr.length) {
                                        this.A05 = this.A05.A05(c9vA0G.A03, c9vA0G.A04);
                                        A0p(zArr2, i10);
                                        break;
                                    }
                                    interfaceC1051Wu = interfaceC1051WuArr[i11];
                                    if (interfaceC1051Wu.A7i() != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    zArr2[i11] = z10;
                                    interfaceC0593Eo = c9vA0G.A0A[i11];
                                    if (interfaceC0593Eo != null) {
                                        i10++;
                                    }
                                    if (!zArr2[i11]) {
                                        if (interfaceC0593Eo != interfaceC1051Wu.A7n()) {
                                            A0b(interfaceC1051Wu);
                                        } else if (zArr[i11]) {
                                            j10 = this.A03;
                                            if (A0W[5].charAt(1) != 'w') {
                                                throw new RuntimeException();
                                            }
                                            A0W[7] = "kUW5tsmcM8CZIAjkj84TOGdyZAx2gWc6";
                                            interfaceC1051Wu.AET(j10);
                                        } else {
                                            continue;
                                        }
                                    }
                                    i11++;
                                }
                            } else {
                                this.A0K.A0S(c9vA0G2);
                                if (c9vA0G2.A06) {
                                    c9vA0G2.A0A(Math.max(c9vA0G2.A02.A03, c9vA0G2.A08(this.A03)), false);
                                    A0i(c9vA0G2.A03, c9vA0G2.A04);
                                }
                            }
                        }
                        int i12 = this.A05.A00;
                        if (A0W[6].length() == 17) {
                            String[] strArr4 = A0W;
                            strArr4[4] = "GCKjwcvTJfMpQgG8NpKVbaI1H";
                            strArr4[3] = "kOcbaoLdOMGBVdRezVYeBIh2yM";
                            if (i12 == 4) {
                                return;
                            }
                            A09();
                            A0J();
                            HQ hq = this.A0Q;
                            if (A0W[6].length() == 17) {
                                A0W[5] = "0v8QL5oJXgBRdj6LoWxDDzyaCLbuPlQC";
                                hq.AEi(2);
                                return;
                            }
                        }
                    } else {
                        if (c9vA0G2 == c9vA0H) {
                            z11 = false;
                        }
                    }
                }
                return;
            }
            throw new RuntimeException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0I() throws IOException, C9F {
        int i10;
        C0558Df c0558Df = this;
        ET et = c0558Df.A07;
        if (et == null) {
            return;
        }
        if (c0558Df.A01 > 0) {
            et.A9l();
            return;
        }
        A0C();
        C9V c9vA0F = c0558Df.A0K.A0F();
        if (c9vA0F == null || c9vA0F.A0H()) {
            c0558Df.A0k(false);
        } else if (!c0558Df.A05.A08) {
            A09();
        }
        if (!c0558Df.A0K.A0P()) {
            return;
        }
        C9V c9vA0G = c0558Df.A0K.A0G();
        C9V c9vA0H = c0558Df.A0K.A0H();
        boolean z10 = false;
        while (true) {
            boolean z11 = c0558Df.A08;
            if (A0W[6].length() != 17) {
                throw new RuntimeException();
            }
            String[] strArr = A0W;
            strArr[4] = "7VXwhx8w334qXwwhe6EPuoxrs";
            strArr[3] = "i8G0S3EG91lb4Tbi5TJ2bFfoM2";
            if (z11 && c9vA0G != c9vA0H && c0558Df.A03 >= c9vA0G.A01.A00) {
                if (z10) {
                    A0A();
                }
                boolean z12 = c9vA0G.A02.A06;
                String[] strArr2 = A0W;
                if (strArr2[1].charAt(10) != strArr2[0].charAt(10)) {
                    A0W[7] = "JHuaS3X828K0z1yeMtavkm7JkVnfol1Z";
                    if (z12) {
                        i10 = 0;
                    } else {
                        i10 = 3;
                    }
                } else {
                    A0W[5] = "wtrsjVL1JaCAi24uhunV07R35PJNTCvI";
                    if (z12) {
                        i10 = 0;
                    } else {
                        i10 = 3;
                    }
                }
                C9V c9v = c9vA0G;
                c9vA0G = c0558Df.A0K.A0C();
                c0558Df.A0V(c9v);
                c0558Df.A05 = c0558Df.A05.A04(c9vA0G.A02.A04, c9vA0G.A02.A03, c9vA0G.A02.A00);
                c0558Df.A0I.A04(i10);
                A0J();
                z10 = true;
            } else if (c9vA0H.A02.A05) {
                int i11 = 0;
                while (true) {
                    InterfaceC1051Wu[] interfaceC1051WuArr = c0558Df.A0T;
                    if (i11 >= interfaceC1051WuArr.length) {
                        return;
                    }
                    InterfaceC1051Wu interfaceC1051Wu = interfaceC1051WuArr[i11];
                    InterfaceC0593Eo interfaceC0593Eo = c9vA0H.A0A[i11];
                    if (interfaceC0593Eo != null && interfaceC1051Wu.A7n() == interfaceC0593Eo && interfaceC1051Wu.A8H()) {
                        interfaceC1051Wu.AEt();
                    }
                    i11++;
                }
            } else {
                if (c9vA0H.A01 == null || !c9vA0H.A01.A06) {
                    return;
                }
                int i12 = 0;
                while (true) {
                    InterfaceC1051Wu[] interfaceC1051WuArr2 = c0558Df.A0T;
                    if (i12 < interfaceC1051WuArr2.length) {
                        InterfaceC1051Wu interfaceC1051Wu2 = interfaceC1051WuArr2[i12];
                        InterfaceC0593Eo interfaceC0593Eo2 = c9vA0H.A0A[i12];
                        InterfaceC0593Eo interfaceC0593EoA7n = interfaceC1051Wu2.A7n();
                        String[] strArr3 = A0W;
                        if (strArr3[1].charAt(10) != strArr3[0].charAt(10)) {
                            A0W[2] = "GzZd6F7lJVp08TeGQitpN19OrvCnG4PK";
                            if (interfaceC0593EoA7n != interfaceC0593Eo2) {
                                return;
                            }
                        } else {
                            A0W[5] = "G5Kl7lcZBM87T4fNUwO1IYVdGnNcsgpo";
                            if (interfaceC0593EoA7n != interfaceC0593Eo2) {
                                return;
                            }
                        }
                        if (interfaceC0593Eo2 != null && !interfaceC1051Wu2.A8H()) {
                            return;
                        } else {
                            i12++;
                        }
                    } else {
                        GN gn = c9vA0H.A04;
                        C9V c9vA0D = c0558Df.A0K.A0D();
                        GN gn2 = c9vA0D.A04;
                        boolean z13 = c9vA0D.A08.ADt() != -9223372036854775807L;
                        int i13 = 0;
                        while (true) {
                            InterfaceC1051Wu[] interfaceC1051WuArr3 = c0558Df.A0T;
                            String[] strArr4 = A0W;
                            if (strArr4[1].charAt(10) != strArr4[0].charAt(10)) {
                                A0W[5] = "zgqvIFw9hHXttypZtkJx3efsgqUZ32NO";
                                if (i13 >= interfaceC1051WuArr3.length) {
                                    return;
                                }
                            } else if (i13 >= interfaceC1051WuArr3.length) {
                                return;
                            }
                            InterfaceC1051Wu interfaceC1051Wu3 = interfaceC1051WuArr3[i13];
                            if (gn.A00(i13)) {
                                if (z13) {
                                    interfaceC1051Wu3.AEt();
                                } else if (!interfaceC1051Wu3.A8e()) {
                                    GJ gjA00 = gn2.A01.A00(i13);
                                    boolean zA00 = gn2.A00(i13);
                                    boolean z14 = c0558Df.A0U[i13].A7u() == 5;
                                    C04819o c04819o = gn.A03[i13];
                                    C04819o c04819o2 = gn2.A03[i13];
                                    if (zA00 && c04819o2.equals(c04819o) && !z14) {
                                        interfaceC1051Wu3.AEJ(A0v(gjA00), c9vA0D.A0A[i13], c9vA0D.A07());
                                    } else {
                                        interfaceC1051Wu3.AEt();
                                    }
                                }
                            }
                            i13++;
                            c0558Df = this;
                        }
                    }
                }
            }
        }
    }

    public static void A0K() {
        byte[] bArr = {Field.INCLUDETEXT, 121, 110, Field.ADDIN, 109, 96, 120, 100, 115, Field.NOTEREF, 108, 113, 109, Field.NOTEREF, 111, 117, 100, 115, 111, 96, 109, 111, 82, Field.FILESIZE, 122, Field.FORMTEXT, Field.MERGESEQ, Field.FORMDROPDOWN, Field.AUTOTEXT, Field.HYPERLINK, 99, Field.FORMCHECKBOX, Field.LISTNUM, Field.FORMTEXT, 99, Field.INCLUDETEXT, Field.GREETINGLINE, Field.AUTOTEXT, Field.HYPERLINK, Field.INCLUDETEXT, Field.MERGESEQ, Field.FORMTEXT, 16, 98, Field.MERGESEQ, Field.INCLUDETEXT, 78, Field.FORMTEXT, Field.AUTOTEXT, Field.HYPERLINK, Field.SECTIONPAGES, 108, 101, 100, 121, 98, 101, 108, 43, 102, 110, 120, 120, 106, 108, 110, 120, 43, 120, 110, 101, 127, 43, 106, 109, 127, 110, 121, 43, 121, 110, 103, 110, 106, 120, 110, Field.PAGEREF, Field.FILESIZE, 98, 120, 105, 126, 98, 109, 96, 44, 126, 121, 98, 120, 101, 97, 105, 44, 105, 126, 126, 99, 126, 34, 24, 36, 41, Field.EQ, 42, 41, 43, Field.QUOTE, 104, Field.DDE, 58, 58, Field.FILLIN, 58, 102, 74, 118, 108, 107, 122, 124, Field.SYMBOL, 124, 107, 107, 118, 107, Field.IMPORT, Field.NOTEREF, 111, 116, 107, 59, 125, 122, 114, 119, 126, 127, Field.AUTONUMLGL, Field.LISTNUM, Field.ADDIN, 109, Field.ADDIN, Field.FORMDROPDOWN, Field.HTMLCONTROL, 105, Field.ADDIN, 76, Field.DOCPROPERTY};
        String[] strArr = A0W;
        if (strArr[1].charAt(10) == strArr[0].charAt(10)) {
            throw new RuntimeException();
        }
        A0W[7] = "OuUcfGxYs8HKuxzYIQS3N8YCcqwYwO9D";
        A0V = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0S(C9L c9l) throws C9F {
        if (c9l.A01 != this.A07) {
            return;
        }
        AbstractC04869u abstractC04869u = this.A05.A03;
        AbstractC04869u abstractC04869u2 = c9l.A00;
        Object obj = c9l.A02;
        this.A0K.A0N(abstractC04869u2);
        this.A05 = this.A05.A03(abstractC04869u2, obj);
        A0F();
        int i10 = this.A01;
        if (i10 > 0) {
            this.A0I.A03(i10);
            this.A01 = 0;
            C9O c9o = this.A04;
            if (c9o != null) {
                Pair<Integer, Long> pairA04 = A04(c9o, true);
                this.A04 = null;
                if (pairA04 == null) {
                    A08();
                    return;
                }
                int iIntValue = ((Integer) pairA04.first).intValue();
                long jLongValue = ((Long) pairA04.second).longValue();
                ER erA0L = this.A0K.A0L(iIntValue, jLongValue);
                this.A05 = this.A05.A04(erA0L, erA0L.A01() ? 0L : jLongValue, jLongValue);
                return;
            }
            if (this.A05.A02 == -9223372036854775807L) {
                if (abstractC04869u2.A0E()) {
                    A08();
                    return;
                }
                Pair<Integer, Long> pairA05 = A05(abstractC04869u2, abstractC04869u2.A05(this.A0B), -9223372036854775807L);
                int iIntValue2 = ((Integer) pairA05.first).intValue();
                long jLongValue2 = ((Long) pairA05.second).longValue();
                ER erA0L2 = this.A0K.A0L(iIntValue2, jLongValue2);
                this.A05 = this.A05.A04(erA0L2, erA0L2.A01() ? 0L : jLongValue2, jLongValue2);
                return;
            }
            return;
        }
        int i11 = this.A05.A04.A02;
        long j10 = this.A05.A01;
        if (abstractC04869u.A0E()) {
            if (abstractC04869u2.A0E()) {
                return;
            }
            ER erA0L3 = this.A0K.A0L(i11, j10);
            this.A05 = this.A05.A04(erA0L3, erA0L3.A01() ? 0L : j10, j10);
            return;
        }
        C9V c9vA0E = this.A0K.A0E();
        int iA04 = abstractC04869u2.A04(c9vA0E == null ? abstractC04869u.A0A(i11, this.A0L, true).A03 : c9vA0E.A09);
        if (iA04 != -1) {
            if (iA04 != i11) {
                this.A05 = this.A05.A01(iA04);
            }
            ER er = this.A05.A04;
            if (er.A01()) {
                ER erA0L4 = this.A0K.A0L(iA04, j10);
                if (!erA0L4.equals(er)) {
                    this.A05 = this.A05.A04(erA0L4, A02(erA0L4, erA0L4.A01() ? 0L : j10), j10);
                    return;
                }
            }
            if (this.A0K.A0U(er, this.A03)) {
                return;
            }
            A0j(false);
            return;
        }
        int iA01 = A01(i11, abstractC04869u, abstractC04869u2);
        if (A0W[2].charAt(12) == 'N') {
            throw new RuntimeException();
        }
        String[] strArr = A0W;
        strArr[4] = "W6zkXP9eIZkyJx4uPbHf9NTX6";
        strArr[3] = "m3yrwIeXeqUIkhQgLJp1WNCsrl";
        if (iA01 == -1) {
            A08();
            return;
        }
        Pair<Integer, Long> pairA06 = A05(abstractC04869u2, abstractC04869u2.A09(iA01, this.A0L).A00, -9223372036854775807L);
        int iIntValue3 = ((Integer) pairA06.first).intValue();
        long jLongValue3 = ((Long) pairA06.second).longValue();
        ER erA0L5 = this.A0K.A0L(iIntValue3, jLongValue3);
        abstractC04869u2.A0A(iIntValue3, this.A0L, true);
        if (c9vA0E != null) {
            Object obj2 = this.A0L.A03;
            c9vA0E.A02 = c9vA0E.A02.A00(-1);
            while (c9vA0E.A01 != null) {
                c9vA0E = c9vA0E.A01;
                if (c9vA0E.A09.equals(obj2)) {
                    C9X c9x = this.A0K;
                    C9W c9w = c9vA0E.A02;
                    if (A0W[2].charAt(12) == 'N') {
                        throw new RuntimeException();
                    }
                    A0W[5] = "ODoCru5Men7rnsumvsVlRJsOWyiHNrdt";
                    c9vA0E.A02 = c9x.A0J(c9w, iIntValue3);
                } else {
                    c9vA0E.A02 = c9vA0E.A02.A00(-1);
                }
            }
        }
        boolean zA01 = erA0L5.A01();
        if (A0W[6].length() != 17) {
            throw new RuntimeException();
        }
        A0W[7] = "hRbRvIJE18IQkSZp4h0fxN12mLMfZDhd";
        this.A05 = this.A05.A04(erA0L5, A02(erA0L5, zA01 ? 0L : jLongValue3), jLongValue3);
    }

    static {
        A0K();
    }

    public C0558Df(InterfaceC1051Wu[] interfaceC1051WuArr, GM gm, GN gn, C9U c9u, boolean z10, int i10, boolean z11, Handler handler, InterfaceC1052Wv interfaceC1052Wv, HG hg2) {
        this.A0T = interfaceC1051WuArr;
        this.A0N = gm;
        this.A0O = gn;
        this.A0J = c9u;
        this.A08 = z10;
        this.A02 = i10;
        this.A0B = z11;
        this.A0E = handler;
        this.A0H = interfaceC1052Wv;
        this.A0P = hg2;
        this.A0D = c9u.A5o();
        this.A0S = c9u.AEU();
        this.A05 = new C9Z(AbstractC04869u.A01, -9223372036854775807L, TrackGroupArray.A04, gn);
        this.A0U = new InterfaceC04809n[interfaceC1051WuArr.length];
        for (int i11 = 0; i11 < interfaceC1051WuArr.length; i11++) {
            interfaceC1051WuArr[i11].AEw(i11);
            this.A0U[i11] = interfaceC1051WuArr[i11].A61();
        }
        this.A0G = new C1054Wx(this, hg2);
        this.A0R = new ArrayList<>();
        this.A0C = new InterfaceC1051Wu[0];
        this.A0M = new C04859t();
        this.A0L = new C04849s();
        gm.A00(this);
        this.A0F = new HandlerThread(A06(21, 29, 0), -16);
        this.A0F.start();
        this.A0Q = hg2.A4M(this.A0F.getLooper(), this);
    }

    private int A00() {
        AbstractC04869u abstractC04869u = this.A05.A03;
        if (abstractC04869u.A0E()) {
            return 0;
        }
        return abstractC04869u.A0B(abstractC04869u.A05(this.A0B), this.A0M).A00;
    }

    private int A01(int i10, AbstractC04869u abstractC04869u, AbstractC04869u abstractC04869u2) {
        int iA03 = i10;
        int maxIterations = -1;
        int iA00 = abstractC04869u.A00();
        for (int i11 = 0; i11 < iA00 && maxIterations == -1; i11++) {
            iA03 = abstractC04869u.A03(iA03, this.A0L, this.A0M, this.A02, this.A0B);
            if (iA03 == -1) {
                break;
            }
            maxIterations = abstractC04869u2.A04(abstractC04869u.A0A(iA03, this.A0L, true).A03);
        }
        return maxIterations;
    }

    private long A02(ER er, long j10) throws C9F {
        return A03(er, j10, this.A0K.A0G() != this.A0K.A0H());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    private long A03(ER er, long j10, boolean z10) throws C9F {
        VA va2;
        long j11;
        boolean z11;
        A0H();
        this.A09 = false;
        A0N(2);
        C9V c9vA0G = this.A0K.A0G();
        C9V newPlayingPeriodHolder = c9vA0G;
        while (newPlayingPeriodHolder != null) {
            boolean zA0t = A0t(er, j10, newPlayingPeriodHolder);
            String[] strArr = A0W;
            if (strArr[1].charAt(10) != strArr[0].charAt(10)) {
                A0W[7] = "3g90ZjAQy8gphAPE4L2ghHg16cmQ019E";
                if (zA0t) {
                    this.A0K.A0S(newPlayingPeriodHolder);
                    break;
                }
                newPlayingPeriodHolder = this.A0K.A0C();
            }
            throw new RuntimeException();
        }
        if (c9vA0G != newPlayingPeriodHolder || z10) {
            for (InterfaceC1051Wu interfaceC1051Wu : this.A0C) {
                A0b(interfaceC1051Wu);
            }
            this.A0C = new InterfaceC1051Wu[0];
            c9vA0G = null;
        }
        if (newPlayingPeriodHolder != null) {
            A0V(c9vA0G);
            String[] strArr2 = A0W;
            if (strArr2[1].charAt(10) != strArr2[0].charAt(10)) {
                String[] strArr3 = A0W;
                strArr3[4] = "JYav744H3005gGdd3wHQ67gij";
                strArr3[3] = "FVGbgJ3f5rxs8oy2Mt1O3WpPvx";
                if (newPlayingPeriodHolder.A05) {
                    j10 = newPlayingPeriodHolder.A08.AEg(j10);
                    va2 = newPlayingPeriodHolder.A08;
                    j11 = j10 - this.A0D;
                    z11 = this.A0S;
                    if (A0W[7].charAt(9) == '8') {
                        A0W[7] = "LvYFslBjN8wEk55S4mS5Jlrj4VNptxmz";
                        va2.A4s(j11, z11);
                    }
                    throw new RuntimeException();
                }
            } else if (newPlayingPeriodHolder.A05) {
                j10 = newPlayingPeriodHolder.A08.AEg(j10);
                va2 = newPlayingPeriodHolder.A08;
                j11 = j10 - this.A0D;
                z11 = this.A0S;
                if (A0W[7].charAt(9) == '8') {
                    A0W[7] = "LvYFslBjN8wEk55S4mS5Jlrj4VNptxmz";
                    va2.A4s(j11, z11);
                }
                throw new RuntimeException();
            }
            A0P(j10);
            A09();
        } else {
            this.A0K.A0O(true);
            A0P(j10);
        }
        this.A0Q.AEi(2);
        if (A0W[2].charAt(12) != 'N') {
            A0W[2] = "qbdkiXSPlbFYutVyIKxCWSr3uDHCS3n2";
            return j10;
        }
        throw new RuntimeException();
    }

    private Pair<Integer, Long> A04(C9O c9o, boolean z10) {
        int iA01;
        AbstractC04869u abstractC04869u = this.A05.A03;
        AbstractC04869u abstractC04869u2 = c9o.A02;
        if (abstractC04869u.A0E()) {
            return null;
        }
        if (abstractC04869u2.A0E()) {
            abstractC04869u2 = abstractC04869u;
        }
        try {
            Pair<Integer, Long> pairA07 = abstractC04869u2.A07(this.A0M, this.A0L, c9o.A00, c9o.A01);
            if (abstractC04869u == abstractC04869u2) {
                return pairA07;
            }
            int iA04 = abstractC04869u.A04(abstractC04869u2.A0A(((Integer) pairA07.first).intValue(), this.A0L, true).A03);
            if (iA04 != -1) {
                return Pair.create(Integer.valueOf(iA04), (Long) pairA07.second);
            }
            if (!z10 || (iA01 = A01(((Integer) pairA07.first).intValue(), abstractC04869u2, abstractC04869u)) == -1) {
                return null;
            }
            Pair<Integer, Long> pairA05 = A05(abstractC04869u, abstractC04869u.A09(iA01, this.A0L).A00, -9223372036854775807L);
            String[] strArr = A0W;
            if (strArr[4].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[1] = "LZRu6qU1d7MAJxELkyp6D6bqJ9pCtQWv";
            strArr2[0] = "5OOlDtGsHYXmvjCA2lYHypc4I8JTMes9";
            return pairA05;
        } catch (IndexOutOfBoundsException unused) {
            throw new C9T(abstractC04869u, c9o.A00, c9o.A01);
        }
    }

    private Pair<Integer, Long> A05(AbstractC04869u abstractC04869u, int i10, long j10) {
        return abstractC04869u.A07(this.A0M, this.A0L, i10, j10);
    }

    private void A08() {
        A0N(4);
        A0o(false, true, false);
    }

    private void A09() {
        C9V c9vA0F = this.A0K.A0F();
        long nextLoadPositionUs = c9vA0F.A06();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            A0k(false);
            return;
        }
        boolean zAFC = this.A0J.AFC(nextLoadPositionUs - c9vA0F.A08(this.A03), this.A0G.A7O().A01);
        A0k(zAFC);
        if (zAFC) {
            c9vA0F.A0F(this.A03);
        }
    }

    private void A0A() {
        int i10;
        if (this.A0I.A06(this.A05)) {
            Handler handler = this.A0E;
            int i11 = this.A0I.A01;
            if (this.A0I.A03) {
                i10 = this.A0I.A00;
            } else {
                i10 = -1;
            }
            handler.obtainMessage(0, i11, i10, this.A05).sendToTarget();
            this.A0I.A05(this.A05);
        }
    }

    private void A0B() throws IOException {
        C9V c9vA0F = this.A0K.A0F();
        C9V readingPeriodHolder = this.A0K.A0H();
        if (c9vA0F != null && !c9vA0F.A06) {
            if (readingPeriodHolder != null) {
                C9V loadingPeriodHolder = readingPeriodHolder.A01;
                if (loadingPeriodHolder != c9vA0F) {
                    return;
                }
            }
            InterfaceC1051Wu[] interfaceC1051WuArr = this.A0C;
            if (A0W[2].charAt(12) == 'N') {
                throw new RuntimeException();
            }
            String[] strArr = A0W;
            strArr[4] = "M2PhxJTgTMxoek0nGdRGZ8ED7";
            strArr[3] = "JhH24KrsERDOvzAX41swXn1Uhz";
            for (InterfaceC1051Wu interfaceC1051Wu : interfaceC1051WuArr) {
                if (!interfaceC1051Wu.A8H()) {
                    return;
                }
            }
            c9vA0F.A08.A9k();
        }
    }

    private void A0C() throws IOException {
        this.A0K.A0M(this.A03);
        if (this.A0K.A0Q()) {
            C9W c9wA0I = this.A0K.A0I(this.A03, this.A05);
            if (c9wA0I == null) {
                this.A07.A9l();
                return;
            }
            VA mediaPeriod = this.A0K.A0K(this.A0U, this.A0N, this.A0J.A5j(), this.A07, this.A05.A03.A0A(c9wA0I.A04.A02, this.A0L, true).A03, c9wA0I);
            mediaPeriod.ADY(this, c9wA0I.A03);
            A0k(true);
        }
    }

    private void A0D() {
        A0o(true, true, true);
        this.A0J.ACJ();
        A0N(1);
        this.A0F.quit();
        synchronized (this) {
            this.A0A = true;
            notifyAll();
        }
    }

    private void A0F() {
        for (int size = this.A0R.size() - 1; size >= 0; size--) {
            if (!A0r(this.A0R.get(size))) {
                this.A0R.get(size).A03.A0A(false);
                this.A0R.remove(size);
            }
        }
        Collections.sort(this.A0R);
    }

    private void A0G() throws C9F {
        this.A09 = false;
        this.A0G.A05();
        for (InterfaceC1051Wu interfaceC1051Wu : this.A0C) {
            interfaceC1051Wu.start();
        }
    }

    private void A0H() throws C9F {
        this.A0G.A06();
        for (InterfaceC1051Wu interfaceC1051Wu : this.A0C) {
            A0c(interfaceC1051Wu);
        }
    }

    private void A0J() throws C9F {
        long jA0C;
        if (!this.A0K.A0P()) {
            return;
        }
        C9V c9vA0G = this.A0K.A0G();
        VA va2 = c9vA0G.A08;
        if (A0W[6].length() != 17) {
            throw new RuntimeException();
        }
        A0W[7] = "e9etinPRA8BQH2CZknXr4yAbSJ3blA39";
        long jADt = va2.ADt();
        if (jADt != -9223372036854775807L) {
            A0P(jADt);
            if (jADt != this.A05.A0A) {
                C9Z c9z = this.A05;
                ER er = c9z.A04;
                long periodPositionUs = this.A05.A01;
                this.A05 = c9z.A04(er, jADt, periodPositionUs);
                this.A0I.A04(4);
            }
        } else {
            this.A03 = this.A0G.A04();
            long jA08 = c9vA0G.A08(this.A03);
            A0Q(this.A05.A0A, jA08);
            this.A05.A0A = jA08;
        }
        C9Z c9z2 = this.A05;
        if (this.A0C.length == 0) {
            jA0C = c9vA0G.A02.A01;
        } else {
            jA0C = c9vA0G.A0C(true);
        }
        c9z2.A09 = jA0C;
    }

    private void A0L(float f10) {
        for (C9V c9vA0E = this.A0K.A0E(); c9vA0E != null; c9vA0E = c9vA0E.A01) {
            GN gn = c9vA0E.A04;
            if (A0W[7].charAt(9) != '8') {
                throw new RuntimeException();
            }
            A0W[5] = "TmHCYSIZuHNmxK6kBnR58JopztOBcNrn";
            if (gn != null) {
                for (GJ gj : c9vA0E.A04.A01.A01()) {
                    if (gj != null) {
                        gj.AC2(f10);
                    }
                }
            }
        }
    }

    private void A0M(int i10) throws C9F {
        this.A02 = i10;
        if (!this.A0K.A0R(i10)) {
            A0j(true);
        }
    }

    private void A0N(int i10) {
        if (this.A05.A00 != i10) {
            C9Z c9zA02 = this.A05.A02(i10);
            if (A0W[7].charAt(9) != '8') {
                throw new RuntimeException();
            }
            A0W[2] = "kM2qExU4ybhQ7HWfawBquzR2zjX0F4jA";
            this.A05 = c9zA02;
        }
    }

    private void A0O(int i10, boolean playing, int i11) throws C9F {
        C9V c9vA0G = this.A0K.A0G();
        InterfaceC1051Wu interfaceC1051Wu = this.A0T[i10];
        this.A0C[i11] = interfaceC1051Wu;
        if (interfaceC1051Wu.A7i() == 0) {
            C04819o c04819o = c9vA0G.A04.A03[i10];
            String[] strArr = A0W;
            if (strArr[1].charAt(10) == strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            A0W[2] = "NYdCxyfB4qBB5fQElsuicf6C6huVudSr";
            Format[] formatArrA0v = A0v(c9vA0G.A04.A01.A00(i10));
            boolean z10 = this.A08 && this.A05.A00 == 3;
            interfaceC1051Wu.A5D(c04819o, formatArrA0v, c9vA0G.A0A[i10], this.A03, !playing && z10, c9vA0G.A07());
            this.A0G.A09(interfaceC1051Wu);
            if (z10) {
                interfaceC1051Wu.start();
            }
        }
    }

    private void A0P(long j10) throws C9F {
        if (this.A0K.A0P()) {
            j10 = this.A0K.A0G().A09(j10);
        }
        this.A03 = j10;
        this.A0G.A07(this.A03);
        for (InterfaceC1051Wu interfaceC1051Wu : this.A0C) {
            interfaceC1051Wu.AET(this.A03);
        }
    }

    private void A0Q(long j10, long j11) throws C9F {
        C9M c9m;
        if (this.A0R.isEmpty() || this.A05.A04.A01()) {
            return;
        }
        if (this.A05.A02 == j10) {
            j10--;
        }
        C9Z c9z = this.A05;
        if (A0W[2].charAt(12) == 'N') {
            throw new RuntimeException();
        }
        A0W[2] = "iI9novLuZIFAEfCO4qiE3Y1J9OFTcxg5";
        int i10 = c9z.A04.A02;
        int currentPeriodIndex = this.A00;
        C9M c9m2 = currentPeriodIndex > 0 ? this.A0R.get(currentPeriodIndex - 1) : null;
        while (c9m2 != null) {
            if (c9m2.A00 <= i10) {
                int i11 = c9m2.A00;
                if (A0W[7].charAt(9) == '8') {
                    A0W[2] = "hDlIvL5rLgyE5VG4VUIth4YrdDyvlxxs";
                    if (i11 != i10 || c9m2.A01 <= j10) {
                        break;
                    }
                } else {
                    throw new RuntimeException();
                }
            }
            this.A00--;
            int currentPeriodIndex2 = this.A00;
            c9m2 = currentPeriodIndex2 > 0 ? this.A0R.get(currentPeriodIndex2 - 1) : null;
        }
        if (this.A00 < this.A0R.size()) {
            c9m = this.A0R.get(this.A00);
        } else {
            c9m = null;
        }
        while (c9m != null && c9m.A02 != null && (c9m.A00 < i10 || (c9m.A00 == i10 && c9m.A01 <= j10))) {
            this.A00++;
            if (this.A00 < this.A0R.size()) {
                c9m = this.A0R.get(this.A00);
            } else {
                c9m = null;
            }
        }
        while (c9m != null && c9m.A02 != null && c9m.A00 == i10 && c9m.A01 > j10 && c9m.A01 <= j11) {
            A0Z(c9m.A03);
            if (c9m.A03.A0B() || c9m.A03.A0D()) {
                this.A0R.remove(this.A00);
            } else {
                this.A00++;
            }
            if (this.A00 < this.A0R.size()) {
                ArrayList<C9M> arrayList = this.A0R;
                int i12 = this.A00;
                if (A0W[5].charAt(1) == 'w') {
                    throw new RuntimeException();
                }
                A0W[6] = "2inRqgHKNmW90mXz8";
                c9m = arrayList.get(i12);
            } else {
                c9m = null;
            }
        }
    }

    private void A0R(long j10, long j11) {
        this.A0Q.AEE(2);
        this.A0Q.AEj(2, j10 + j11);
    }

    private void A0T(C9O c9o) throws Throwable {
        long jLongValue;
        ER erA0L;
        long jLongValue2;
        boolean seekPositionAdjusted;
        this.A0I.A03(1);
        Pair<Integer, Long> resolvedSeekPosition = A04(c9o, true);
        if (resolvedSeekPosition == null) {
            erA0L = new ER(A00());
            jLongValue2 = -9223372036854775807L;
            jLongValue = -9223372036854775807L;
            seekPositionAdjusted = true;
        } else {
            int iIntValue = ((Integer) resolvedSeekPosition.first).intValue();
            jLongValue = ((Long) resolvedSeekPosition.second).longValue();
            erA0L = this.A0K.A0L(iIntValue, jLongValue);
            if (erA0L.A01()) {
                jLongValue2 = 0;
                seekPositionAdjusted = true;
            } else {
                jLongValue2 = ((Long) resolvedSeekPosition.second).longValue();
                seekPositionAdjusted = c9o.A01 == -9223372036854775807L;
            }
        }
        try {
            try {
                if (this.A07 != null && this.A01 <= 0) {
                    if (A0W[5].charAt(1) != 'w') {
                        A0W[5] = "YfoxJXVxtggAgJ3C0qUN5WGXkfVCteCk";
                        try {
                            if (jLongValue2 == -9223372036854775807L) {
                                A0N(4);
                                A0o(false, true, false);
                            } else {
                                long jA5g = jLongValue2;
                                if (erA0L.equals(this.A05.A04)) {
                                    C9V c9vA0G = this.A0K.A0G();
                                    if (c9vA0G != null && jA5g != 0) {
                                        jA5g = c9vA0G.A08.A5g(jA5g, this.A06);
                                    }
                                    long contentPositionUs = AnonymousClass99.A01(jA5g);
                                    if (contentPositionUs == AnonymousClass99.A01(this.A05.A0A)) {
                                        this.A05 = this.A05.A04(erA0L, this.A05.A0A, jLongValue);
                                        if (seekPositionAdjusted) {
                                            this.A0I.A04(2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                long jA02 = A02(erA0L, jA5g);
                                seekPositionAdjusted |= jLongValue2 != jA02;
                                if (A0W[6].length() == 17) {
                                    A0W[7] = "LtwUHLpv08wEzos7LWvR75PA6MqqEvuh";
                                    jLongValue2 = jA02;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            this.A05 = this.A05.A04(erA0L, jLongValue2, jLongValue);
                            if (seekPositionAdjusted) {
                                this.A0I.A04(2);
                            }
                            throw th;
                        }
                    }
                    throw new RuntimeException();
                }
                this.A04 = c9o;
                this.A05 = this.A05.A04(erA0L, jLongValue2, jLongValue);
                if (seekPositionAdjusted) {
                    C9N c9n = this.A0I;
                    String[] strArr = A0W;
                    if (strArr[4].length() != strArr[3].length()) {
                        A0W[6] = "NnvGpWmx2ly54VvtA";
                        c9n.A04(2);
                    } else {
                        c9n.A04(2);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private void A0V(@Nullable C9V c9v) throws C9F {
        C9V c9vA0G = this.A0K.A0G();
        if (c9vA0G == null || c9v == c9vA0G) {
            return;
        }
        int i10 = 0;
        boolean[] zArr = new boolean[this.A0T.length];
        int i11 = 0;
        while (true) {
            InterfaceC1051Wu[] interfaceC1051WuArr = this.A0T;
            if (i11 < interfaceC1051WuArr.length) {
                InterfaceC1051Wu interfaceC1051Wu = interfaceC1051WuArr[i11];
                zArr[i11] = interfaceC1051Wu.A7i() != 0;
                if (c9vA0G.A04.A00(i11)) {
                    i10++;
                }
                if (zArr[i11] && (!c9vA0G.A04.A00(i11) || (interfaceC1051Wu.A8e() && interfaceC1051Wu.A7n() == c9v.A0A[i11]))) {
                    A0b(interfaceC1051Wu);
                }
                i11++;
            } else {
                this.A05 = this.A05.A05(c9vA0G.A03, c9vA0G.A04);
                A0p(zArr, i10);
                return;
            }
        }
    }

    private void A0W(C04679a c04679a) {
        this.A0G.AF4(c04679a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0X(C04789l c04789l) throws C9F {
        if (c04789l.A0D()) {
            return;
        }
        try {
            c04789l.A04().A8C(c04789l.A00(), c04789l.A09());
            c04789l.A0A(true);
            String[] strArr = A0W;
            if (strArr[1].charAt(10) == strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[4] = "j7cBoz179DrNpy3qD7RptXNd9";
            strArr2[3] = "0iwSWX3dM4PAnuiRq1LulMUFPW";
        } catch (Throwable th2) {
            c04789l.A0A(true);
            throw th2;
        }
    }

    private void A0Y(C04789l c04789l) throws C9F {
        if (c04789l.A02() == -9223372036854775807L) {
            A0Z(c04789l);
            return;
        }
        if (this.A07 == null || this.A01 > 0) {
            this.A0R.add(new C9M(c04789l));
            return;
        }
        C9M c9m = new C9M(c04789l);
        if (A0r(c9m)) {
            this.A0R.add(c9m);
            Collections.sort(this.A0R);
        } else {
            c04789l.A0A(false);
        }
    }

    private void A0Z(C04789l c04789l) throws C9F {
        if (c04789l.A03().getLooper() == this.A0Q.A72()) {
            A0X(c04789l);
            C9Z c9z = this.A05;
            if (A0W[6].length() != 17) {
                throw new RuntimeException();
            }
            A0W[5] = "cBEQE15IFXZqMCE104UHZMDgeC8qTiqN";
            if (c9z.A00 == 3 || this.A05.A00 == 2) {
                this.A0Q.AEi(2);
                return;
            }
            return;
        }
        this.A0Q.A9y(15, c04789l).sendToTarget();
    }

    private void A0a(final C04789l c04789l) {
        c04789l.A03().post(new Runnable() { // from class: com.facebook.ads.redexgen.X.9K
            public static byte[] A02;

            static {
                A01();
            }

            public static String A00(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 14);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A02 = new byte[]{-60, -9, -18, -49, -21, -32, -8, -28, -15, -56, -20, -17, -21, -56, -19, -13, -28, -15, -19, -32, -21, -52, -27, -36, -17, -25, -36, -38, -21, -36, -37, -105, -36, -23, -23, -26, -23, -105, -37, -36, -29, -32, -19, -36, -23, -32, -27, -34, -105, -28, -36, -22, -22, -40, -34, -36, -105, -26, -27, -105, -36, -17, -21, -36, -23, -27, -40, -29, -105, -21, -33, -23, -36, -40, -37, -91};
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (C0720Jt.A02(this)) {
                    return;
                }
                try {
                    try {
                        this.A00.A0X(c04789l);
                    } catch (C9F e4) {
                        Log.e(A00(0, 21, ShapeTypes.BORDER_CALLOUT_3), A00(21, 55, 105), e4);
                        throw new RuntimeException(e4);
                    }
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                }
            }
        });
    }

    private void A0b(InterfaceC1051Wu interfaceC1051Wu) throws C9F {
        this.A0G.A08(interfaceC1051Wu);
        A0c(interfaceC1051Wu);
        interfaceC1051Wu.A4q();
    }

    private void A0c(InterfaceC1051Wu interfaceC1051Wu) throws C9F {
        if (interfaceC1051Wu.A7i() == 2) {
            interfaceC1051Wu.stop();
        }
    }

    private void A0d(C04839q c04839q) {
        this.A06 = c04839q;
    }

    private void A0e(VA va2) {
        if (!this.A0K.A0T(va2)) {
            return;
        }
        this.A0K.A0M(this.A03);
        A09();
    }

    private void A0f(VA va2) throws C9F {
        if (!this.A0K.A0T(va2)) {
            return;
        }
        C9V c9vA0F = this.A0K.A0F();
        c9vA0F.A0E(this.A0G.A7O().A01);
        A0i(c9vA0F.A03, c9vA0F.A04);
        if (!this.A0K.A0P()) {
            C9V loadingPeriodHolder = this.A0K.A0C();
            A0P(loadingPeriodHolder.A02.A03);
            A0V(null);
        }
        A09();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0594Ep
    /* JADX INFO: renamed from: A0g, reason: merged with bridge method [inline-methods] */
    public final void AAc(VA va2) {
        this.A0Q.A9y(10, va2).sendToTarget();
    }

    private void A0h(ET et, boolean z10, boolean z11) {
        this.A01++;
        A0o(true, z10, z11);
        this.A0J.onPrepared();
        this.A07 = et;
        A0N(2);
        et.ADb(this.A0H, true, this);
        this.A0Q.AEi(2);
    }

    private void A0i(TrackGroupArray trackGroupArray, GN gn) {
        this.A0J.ACo(this.A0T, trackGroupArray, gn.A01);
    }

    private void A0j(boolean z10) throws C9F {
        ER er = this.A0K.A0G().A02.A04;
        long jA03 = A03(er, this.A05.A0A, true);
        if (jA03 != this.A05.A0A) {
            C9Z c9z = this.A05;
            this.A05 = c9z.A04(er, jA03, c9z.A01);
            if (z10) {
                this.A0I.A04(4);
            }
        }
    }

    private void A0k(boolean z10) {
        if (this.A05.A08 != z10) {
            this.A05 = this.A05.A06(z10);
        }
    }

    private void A0l(boolean z10) throws C9F {
        this.A09 = false;
        this.A08 = z10;
        if (!z10) {
            A0H();
            A0J();
        } else if (this.A05.A00 == 3) {
            A0G();
            this.A0Q.AEi(2);
        } else {
            if (this.A05.A00 != 2) {
                return;
            }
            this.A0Q.AEi(2);
        }
    }

    private void A0m(boolean z10) throws C9F {
        this.A0B = z10;
        if (!this.A0K.A0V(z10)) {
            A0j(true);
        }
    }

    private void A0n(boolean z10, boolean z11) {
        A0o(true, z10, z10);
        this.A0I.A03(this.A01 + (z11 ? 1 : 0));
        this.A01 = 0;
        this.A0J.ACg();
        A0N(1);
    }

    private void A0o(boolean z10, boolean z11, boolean z12) {
        Object obj;
        long j10;
        GN gn;
        ET et;
        this.A0Q.AEE(2);
        this.A09 = false;
        this.A0G.A06();
        this.A03 = 0L;
        for (InterfaceC1051Wu interfaceC1051Wu : this.A0C) {
            try {
                A0b(interfaceC1051Wu);
            } catch (C9F | RuntimeException e4) {
                Log.e(A06(0, 21, 43), A06(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 12, 49), e4);
            }
        }
        this.A0C = new InterfaceC1051Wu[0];
        this.A0K.A0O(!z11);
        A0k(false);
        if (z11) {
            this.A04 = null;
        }
        if (z12) {
            this.A0K.A0N(AbstractC04869u.A01);
            Iterator<C9M> it = this.A0R.iterator();
            while (it.hasNext()) {
                it.next().A03.A0A(false);
            }
            this.A0R.clear();
            this.A00 = 0;
        }
        AbstractC04869u abstractC04869u = z12 ? AbstractC04869u.A01 : this.A05.A03;
        if (z12) {
            obj = null;
        } else {
            obj = this.A05.A07;
        }
        ER er = z11 ? new ER(A00()) : this.A05.A04;
        long j11 = -9223372036854775807L;
        if (z11) {
            j10 = -9223372036854775807L;
        } else {
            j10 = this.A05.A0A;
        }
        if (!z11) {
            j11 = this.A05.A01;
        }
        int i10 = this.A05.A00;
        TrackGroupArray trackGroupArray = z12 ? TrackGroupArray.A04 : this.A05.A05;
        if (z12) {
            gn = this.A0O;
        } else {
            gn = this.A05.A06;
        }
        this.A05 = new C9Z(abstractC04869u, obj, er, j10, j11, i10, false, trackGroupArray, gn);
        if (z10 && (et = this.A07) != null) {
            et.AEB(this);
            this.A07 = null;
        }
    }

    private void A0p(boolean[] zArr, int i10) throws C9F {
        this.A0C = new InterfaceC1051Wu[i10];
        int enabledRendererCount = 0;
        C9V c9vA0G = this.A0K.A0G();
        for (int i11 = 0; i11 < enabledRendererCount; i11++) {
            if (c9vA0G.A04.A00(i11)) {
                A0O(i11, zArr[i11], enabledRendererCount);
                enabledRendererCount++;
            }
        }
    }

    private boolean A0q() {
        C9V c9vA0G = this.A0K.A0G();
        long j10 = c9vA0G.A02.A01;
        if (j10 != -9223372036854775807L) {
            long playingPeriodDurationUs = this.A05.A0A;
            if (playingPeriodDurationUs >= j10) {
                C9V c9v = c9vA0G.A01;
                if (A0W[7].charAt(9) != '8') {
                    throw new RuntimeException();
                }
                String[] strArr = A0W;
                strArr[1] = "YaIhV2LltIG4HuclCS5WOO9hjwkCXeMt";
                strArr[0] = "X0pypN8zwLPsNLuJVHuHfetSc0yM8k9B";
                if (c9v != null) {
                    C9V playingPeriodHolder = c9vA0G.A01;
                    if (!playingPeriodHolder.A06) {
                        C9V playingPeriodHolder2 = c9vA0G.A01;
                        if (playingPeriodHolder2.A02.A04.A01()) {
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean A0r(C9M c9m) {
        if (c9m.A02 == null) {
            Pair<Integer, Long> pairA04 = A04(new C9O(c9m.A03.A08(), c9m.A03.A01(), AnonymousClass99.A00(c9m.A03.A02())), false);
            if (pairA04 == null) {
                return false;
            }
            int iIntValue = ((Integer) pairA04.first).intValue();
            long jLongValue = ((Long) pairA04.second).longValue();
            AbstractC04869u abstractC04869u = this.A05.A03;
            Integer num = (Integer) pairA04.first;
            String[] strArr = A0W;
            String str = strArr[1];
            String str2 = strArr[0];
            int iCharAt = str.charAt(10);
            int index = str2.charAt(10);
            if (iCharAt == index) {
                throw new RuntimeException();
            }
            A0W[6] = "Qe4SjxIsSBa3x6HAW";
            c9m.A01(iIntValue, jLongValue, abstractC04869u.A0A(num.intValue(), this.A0L, true).A03);
        } else {
            int iA04 = this.A05.A03.A04(c9m.A02);
            if (iA04 == -1) {
                return false;
            }
            c9m.A00 = iA04;
        }
        return true;
    }

    private boolean A0s(InterfaceC1051Wu interfaceC1051Wu) {
        C9V c9vA0H = this.A0K.A0H();
        C9V readingPeriodHolder = c9vA0H.A01;
        if (readingPeriodHolder != null) {
            C9V readingPeriodHolder2 = c9vA0H.A01;
            if (readingPeriodHolder2.A06 && interfaceC1051Wu.A8H()) {
                return true;
            }
        }
        return false;
    }

    private boolean A0t(ER er, long j10, C9V c9v) {
        if (er.equals(c9v.A02.A04) && c9v.A06) {
            this.A05.A03.A09(c9v.A02.A04.A02, this.A0L);
            int iA04 = this.A0L.A04(j10);
            if (iA04 == -1 || this.A0L.A09(iA04) == c9v.A02.A02) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean A0u(boolean z10) {
        if (this.A0C.length == 0) {
            return A0q();
        }
        if (!z10) {
            return false;
        }
        if (!this.A05.A08) {
            return true;
        }
        C9V c9vA0F = this.A0K.A0F();
        long jA0C = c9vA0F.A0C(!c9vA0F.A02.A05);
        return jA0C == Long.MIN_VALUE || this.A0J.AFF(jA0C - c9vA0F.A08(this.A03), this.A0G.A7O().A01, this.A09);
    }

    @NonNull
    public static Format[] A0v(GJ gj) {
        int length = gj != null ? gj.length() : 0;
        Format[] formatArr = new Format[length];
        String[] strArr = A0W;
        String str = strArr[1];
        String str2 = strArr[0];
        int iCharAt = str.charAt(10);
        int length2 = str2.charAt(10);
        if (iCharAt == length2) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0W;
        strArr2[4] = "X04sVE4WijYjotgv6w3bASzS6";
        strArr2[3] = "U1jCIvxI6fY8JZE6Ili1DHAvIg";
        for (int i10 = 0; i10 < length; i10++) {
            formatArr[i10] = gj.A6o(i10);
        }
        return formatArr;
    }

    public final Looper A0w() {
        return this.A0F.getLooper();
    }

    public final synchronized void A0x() {
        if (this.A0A) {
            return;
        }
        this.A0Q.AEi(7);
        boolean z10 = false;
        while (!wasInterrupted) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final void A0y(AbstractC04869u abstractC04869u, int i10, long j10) {
        this.A0Q.A9y(3, new C9O(abstractC04869u, i10, j10)).sendToTarget();
    }

    public final void A0z(ET et, boolean z10, boolean z11) {
        this.A0Q.A9x(0, z10 ? 1 : 0, z11 ? 1 : 0, et).sendToTarget();
    }

    public final void A10(boolean z10) {
        this.A0Q.A9w(1, z10 ? 1 : 0, 0).sendToTarget();
    }

    public final void A11(boolean z10) {
        this.A0Q.A9w(6, z10 ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.C9C
    public final void AC1(C04679a c04679a) {
        this.A0E.obtainMessage(1, c04679a).sendToTarget();
        A0L(c04679a.A01);
    }

    @Override // com.facebook.ads.redexgen.X.VB
    public final void AC9(VA va2) {
        this.A0Q.A9y(9, va2).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.ES
    public final void ACb(ET et, AbstractC04869u abstractC04869u, Object obj) {
        this.A0Q.A9y(8, new C9L(et, abstractC04869u, obj)).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04769j
    public final synchronized void AEk(C04789l c04789l) {
        if (this.A0A) {
            Log.w(A06(0, 21, 43), A06(50, 37, 33));
            c04789l.A0A(false);
        } else {
            this.A0Q.A9y(14, c04789l).sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        String strA06 = A06(0, 21, 43);
        try {
            switch (message.what) {
                case 0:
                    A0h((ET) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    A0l(message.arg1 != 0);
                    break;
                case 2:
                    A07();
                    break;
                case 3:
                    A0T((C9O) message.obj);
                    break;
                case 4:
                    A0W((C04679a) message.obj);
                    break;
                case 5:
                    A0d((C04839q) message.obj);
                    break;
                case 6:
                    A0n(message.arg1 != 0, true);
                    break;
                case 7:
                    A0D();
                    return true;
                case 8:
                    A0S((C9L) message.obj);
                    break;
                case 9:
                    A0f((VA) message.obj);
                    break;
                case 10:
                    A0e((VA) message.obj);
                    break;
                case 11:
                    A0E();
                    break;
                case 12:
                    A0M(message.arg1);
                    break;
                case 13:
                    A0m(message.arg1 != 0);
                    break;
                case 14:
                    A0Y((C04789l) message.obj);
                    break;
                case 15:
                    A0a((C04789l) message.obj);
                    break;
                default:
                    return false;
            }
            A0A();
        } catch (C9F e4) {
            Log.e(strA06, A06(110, 15, 98), e4);
            A0n(false, false);
            this.A0E.obtainMessage(2, e4).sendToTarget();
            A0A();
        } catch (IOException e10) {
            Log.e(strA06, A06(ShapeTypes.ELLIPSE_RIBBON_2, 13, 51), e10);
            A0n(false, false);
            this.A0E.obtainMessage(2, C9F.A00(e10)).sendToTarget();
            A0A();
        } catch (RuntimeException e11) {
            Log.e(strA06, A06(87, 23, 38), e11);
            A0n(false, false);
            this.A0E.obtainMessage(2, C9F.A02(e11)).sendToTarget();
            A0A();
        }
        return true;
    }
}
