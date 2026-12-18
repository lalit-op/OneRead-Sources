package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9X {
    public static String[] A0C = {"Lb1", "HAO", "yCHPPE9w0w81YCKuxFE6L9DmrxkJ2tU0", "DWgdxvM8Y7BV8jWWEqdgbbwmU3UKZQmt", "Bgm", "OOw1FrSehBTCipzYy8xUBx5", "Tcr4i3yvYCwS9F", "vvoyvovICPFY35FJOKkJE7b"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C9V A04;
    public C9V A05;
    public C9V A06;
    public AbstractC04869u A07;
    public Object A08;
    public boolean A09;
    public final C04849s A0A = new C04849s();
    public final C04859t A0B = new C04859t();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C9W A02(int i10, long j10, long j11) {
        ER er = new ER(i10, j11);
        this.A07.A09(er.A02, this.A0A);
        int iA04 = this.A0A.A04(j10);
        long jA09 = iA04 == -1 ? Long.MIN_VALUE : this.A0A.A09(iA04);
        boolean zA0A = A0A(er, jA09);
        return new C9W(er, j10, jA09, -9223372036854775807L, jA09 == Long.MIN_VALUE ? this.A0A.A07() : jA09, zA0A, A0B(er, zA0A));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0173  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Nullable
    private C9W A03(C9V c9v, long j10) {
        long jLongValue;
        C9W c9w = c9v.A02;
        if (c9w.A06) {
            int iA03 = this.A07.A03(c9w.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            if (iA03 == -1) {
                return null;
            }
            int i10 = this.A07.A0A(iA03, this.A0A, true).A00;
            Object obj = this.A0A.A03;
            long j11 = c9w.A04.A03;
            if (this.A07.A0B(i10, this.A0B).A00 == iA03) {
                Pair<Integer, Long> pairA08 = this.A07.A08(this.A0B, this.A0A, i10, -9223372036854775807L, Math.max(0L, (c9v.A07() + c9w.A01) - j10));
                if (pairA08 == null) {
                    return null;
                }
                iA03 = ((Integer) pairA08.first).intValue();
                jLongValue = ((Long) pairA08.second).longValue();
                if (c9v.A01 != null) {
                    boolean zEquals = c9v.A01.A09.equals(obj);
                    String[] strArr = A0C;
                    if (strArr[5].length() == strArr[7].length()) {
                        String[] strArr2 = A0C;
                        strArr2[4] = "1Mi";
                        strArr2[1] = "4wM";
                        if (zEquals) {
                            j11 = c9v.A01.A02.A04.A03;
                        } else {
                            j11 = this.A02;
                            this.A02 = j11 + 1;
                        }
                    }
                } else {
                    j11 = this.A02;
                    this.A02 = j11 + 1;
                }
            } else {
                jLongValue = 0;
            }
            return A06(A07(iA03, jLongValue, j11), jLongValue, jLongValue);
        }
        ER er = c9w.A04;
        this.A07.A09(er.A02, this.A0A);
        if (er.A01()) {
            int i11 = er.A00;
            int iA01 = this.A0A.A01(i11);
            if (iA01 == -1) {
                return null;
            }
            int iA04 = this.A0A.A03(i11, er.A01);
            if (iA04 >= iA01) {
                return A02(er.A02, c9w.A00, er.A03);
            }
            if (this.A0A.A0E(i11, iA04)) {
                return A01(er.A02, i11, iA04, c9w.A00, er.A03);
            }
            return null;
        }
        long j12 = c9w.A02;
        String[] strArr3 = A0C;
        if (strArr3[6].length() == strArr3[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0C;
        strArr4[4] = "Mkh";
        strArr4[1] = "LRN";
        if (j12 != Long.MIN_VALUE) {
            int iA05 = this.A0A.A05(c9w.A02);
            if (iA05 == -1) {
                return A02(er.A02, c9w.A02, er.A03);
            }
            int iA02 = this.A0A.A02(iA05);
            if (this.A0A.A0E(iA05, iA02)) {
                return A01(er.A02, iA05, iA02, c9w.A02, er.A03);
            }
            return null;
        }
        int iA00 = this.A0A.A00();
        if (iA00 == 0) {
            return null;
        }
        int i12 = iA00 - 1;
        if (this.A0A.A09(i12) == Long.MIN_VALUE) {
            C04849s c04849s = this.A0A;
            if (A0C[3].charAt(17) == 'q') {
                String[] strArr5 = A0C;
                strArr5[6] = "v4RqMCCMyohjhj";
                strArr5[0] = "VaJ";
                if (!c04849s.A0D(i12)) {
                    int iA06 = this.A0A.A02(i12);
                    if (!this.A0A.A0E(i12, iA06)) {
                        String[] strArr6 = A0C;
                        if (strArr6[6].length() == strArr6[0].length()) {
                            return null;
                        }
                        A0C[2] = "nHRVyYi6CwR1mKhXGjDN4SEBRB6Sc1lP";
                        return null;
                    }
                    long jA07 = this.A0A.A07();
                    int i13 = er.A02;
                    String[] strArr7 = A0C;
                    if (strArr7[5].length() != strArr7[7].length()) {
                        throw new RuntimeException();
                    }
                    A0C[2] = "rKR9SUNE0wWlvttO7fw3rD4zdQIUaCm2";
                    return A01(i13, i12, iA06, jA07, er.A03);
                }
            }
        }
        if (A0C[2].charAt(9) != 'w') {
            return null;
        }
        String[] strArr8 = A0C;
        strArr8[6] = "OaXxy4ZAPPYV9k";
        strArr8[0] = "tU4";
        return null;
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C9W A04(C9W c9w, ER er) {
        long jA07;
        long j10 = c9w.A03;
        long j11 = c9w.A02;
        boolean zA0A = A0A(er, j11);
        boolean zA0B = A0B(er, zA0A);
        this.A07.A09(er.A02, this.A0A);
        if (er.A01()) {
            jA07 = this.A0A.A0A(er.A00, er.A01);
        } else {
            jA07 = j11 == Long.MIN_VALUE ? this.A0A.A07() : j11;
        }
        return new C9W(er, j10, j11, c9w.A00, jA07, zA0A, zA0B);
    }

    private long A00(int i10) {
        int oldFrontPeriodIndex;
        Object obj = this.A07.A0A(i10, this.A0A, true).A03;
        int holderWindowIndex = this.A0A.A00;
        Object obj2 = this.A08;
        if (obj2 != null && (oldFrontPeriodIndex = this.A07.A04(obj2)) != -1 && this.A07.A09(oldFrontPeriodIndex, this.A0A).A00 == holderWindowIndex) {
            return this.A03;
        }
        for (C9V c9vA0E = A0E(); c9vA0E != null; c9vA0E = c9vA0E.A01) {
            Object periodUid = c9vA0E.A09;
            if (periodUid.equals(obj)) {
                return c9vA0E.A02.A04.A03;
            }
        }
        for (C9V c9vA0E2 = A0E(); c9vA0E2 != null; c9vA0E2 = c9vA0E2.A01) {
            AbstractC04869u abstractC04869u = this.A07;
            Object periodUid2 = c9vA0E2.A09;
            int iA04 = abstractC04869u.A04(periodUid2);
            if (iA04 != -1 && this.A07.A09(iA04, this.A0A).A00 == holderWindowIndex) {
                return c9vA0E2.A02.A04.A03;
            }
        }
        long j10 = this.A02;
        this.A02 = 1 + j10;
        return j10;
    }

    private C9W A01(int i10, int i11, int i12, long j10, long j11) {
        long jA06;
        ER er = new ER(i10, i11, i12, j11);
        boolean zA0A = A0A(er, Long.MIN_VALUE);
        boolean zA0B = A0B(er, zA0A);
        long jA0A = this.A07.A09(er.A02, this.A0A).A0A(er.A00, er.A01);
        if (i12 == this.A0A.A02(i11)) {
            jA06 = this.A0A.A06();
        } else {
            jA06 = 0;
        }
        return new C9W(er, jA06, Long.MIN_VALUE, j10, jA0A, zA0A, zA0B);
    }

    private C9W A05(C9Z c9z) {
        return A06(c9z.A04, c9z.A01, c9z.A02);
    }

    private C9W A06(ER er, long j10, long j11) {
        this.A07.A09(er.A02, this.A0A);
        if (er.A01()) {
            if (!this.A0A.A0E(er.A00, er.A01)) {
                return null;
            }
            return A01(er.A02, er.A00, er.A01, j10, er.A03);
        }
        return A02(er.A02, j11, er.A03);
    }

    private ER A07(int i10, long j10, long j11) {
        this.A07.A09(i10, this.A0A);
        int iA05 = this.A0A.A05(j10);
        if (iA05 == -1) {
            return new ER(i10, j11);
        }
        return new ER(i10, iA05, this.A0A.A02(iA05), j11);
    }

    private boolean A08() {
        C9V c9vA0E = A0E();
        if (c9vA0E == null) {
            return true;
        }
        while (true) {
            int iA03 = this.A07.A03(c9vA0E.A02.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            while (lastValidPeriodHolder != null && !c9vA0E.A02.A06) {
                c9vA0E = c9vA0E.A01;
            }
            if (iA03 == -1) {
                break;
            }
            C9V lastValidPeriodHolder = c9vA0E.A01;
            if (lastValidPeriodHolder == null) {
                break;
            }
            C9V lastValidPeriodHolder2 = c9vA0E.A01;
            int i10 = lastValidPeriodHolder2.A02.A04.A02;
            if (A0C[3].charAt(17) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[4] = "04e";
            strArr[1] = "fTm";
            if (i10 != iA03) {
                break;
            }
            c9vA0E = c9vA0E.A01;
        }
        boolean readingPeriodRemoved = A0S(c9vA0E);
        c9vA0E.A02 = A04(c9vA0E.A02, c9vA0E.A02.A04);
        return (readingPeriodRemoved && A0P()) ? false : true;
    }

    private boolean A09(C9V c9v, C9W c9w) {
        C9W c9w2 = c9v.A02;
        return c9w2.A03 == c9w.A03 && c9w2.A02 == c9w.A02 && c9w2.A04.equals(c9w.A04);
    }

    private boolean A0A(ER er, long j10) {
        int adGroupCount = this.A07.A09(er.A02, this.A0A).A00();
        if (adGroupCount == 0) {
            return true;
        }
        int i10 = adGroupCount - 1;
        boolean zA01 = er.A01();
        if (this.A0A.A09(i10) != Long.MIN_VALUE) {
            return !zA01 && j10 == Long.MIN_VALUE;
        }
        int postrollAdCount = this.A0A.A01(i10);
        if (A0C[3].charAt(17) != 'q') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "dZB";
        strArr[1] = "bbK";
        if (postrollAdCount == -1) {
            return false;
        }
        if (((zA01 && er.A00 == i10 && er.A01 == postrollAdCount + (-1)) ? 1 : 0) == 0) {
            return !zA01 && this.A0A.A02(i10) == postrollAdCount;
        }
        return true;
    }

    private boolean A0B(ER er, boolean z10) {
        return !this.A07.A0B(this.A07.A09(er.A02, this.A0A).A00, this.A0B).A08 && this.A07.A0F(er.A02, this.A0A, this.A0B, this.A01, this.A09) && z10;
    }

    public final C9V A0C() {
        C9V c9v = this.A05;
        if (c9v != null) {
            if (c9v == this.A06) {
                this.A06 = c9v.A01;
            }
            this.A05.A0D();
            this.A00--;
            if (this.A00 == 0) {
                this.A04 = null;
                this.A08 = this.A05.A09;
                this.A03 = this.A05.A02.A04.A03;
            }
            C9V c9v2 = this.A05.A01;
            if (A0C[3].charAt(17) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[5] = "umGBE5C5CuHWhY73AVgogVf";
            strArr[7] = "vM8t2ZsrAby17UFg4572Zd2";
            this.A05 = c9v2;
        } else {
            C9V c9v3 = this.A04;
            this.A05 = c9v3;
            this.A06 = c9v3;
        }
        return this.A05;
    }

    public final C9V A0D() {
        C9V c9v = this.A06;
        HD.A04((c9v == null || c9v.A01 == null) ? false : true);
        this.A06 = this.A06.A01;
        return this.A06;
    }

    public final C9V A0E() {
        return A0P() ? this.A05 : this.A04;
    }

    public final C9V A0F() {
        return this.A04;
    }

    public final C9V A0G() {
        return this.A05;
    }

    public final C9V A0H() {
        return this.A06;
    }

    @Nullable
    public final C9W A0I(long j10, C9Z c9z) {
        C9V c9v = this.A04;
        if (c9v == null) {
            return A05(c9z);
        }
        return A03(c9v, j10);
    }

    public final C9W A0J(C9W c9w, int i10) {
        return A04(c9w, c9w.A04.A00(i10));
    }

    public final VA A0K(InterfaceC04809n[] interfaceC04809nArr, GM gm, GP gp, ET et, Object obj, C9W c9w) {
        long jA07;
        C9V c9v = this.A04;
        if (c9v != null) {
            jA07 = c9v.A07() + this.A04.A02.A01;
            String[] strArr = A0C;
            if (strArr[6].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[5] = "XFCrwzIN7SxWEMf0fznSlHt";
            strArr2[7] = "zDOSpelqL3O1zvPqWZMR4dG";
        } else {
            jA07 = c9w.A03;
        }
        C9V c9v2 = new C9V(interfaceC04809nArr, jA07, gm, gp, et, obj, c9w);
        if (this.A04 != null) {
            HD.A04(A0P());
            this.A04.A01 = c9v2;
        }
        this.A08 = null;
        this.A04 = c9v2;
        this.A00++;
        return c9v2.A08;
    }

    public final ER A0L(int i10, long j10) {
        return A07(i10, j10, A00(i10));
    }

    public final void A0M(long j10) {
        C9V c9v = this.A04;
        if (c9v != null) {
            c9v.A0G(j10);
        }
    }

    public final void A0N(AbstractC04869u abstractC04869u) {
        this.A07 = abstractC04869u;
    }

    public final void A0O(boolean z10) {
        C9V c9vA0E = A0E();
        if (c9vA0E != null) {
            this.A08 = z10 ? c9vA0E.A09 : null;
            this.A03 = c9vA0E.A02.A04.A03;
            c9vA0E.A0D();
            A0S(c9vA0E);
        } else if (!z10) {
            this.A08 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0P() {
        return this.A05 != null;
    }

    public final boolean A0Q() {
        C9V c9v = this.A04;
        return c9v == null || (!c9v.A02.A05 && this.A04.A0H() && this.A04.A02.A01 != -9223372036854775807L && this.A00 < 100);
    }

    public final boolean A0R(int i10) {
        this.A01 = i10;
        return A08();
    }

    public final boolean A0S(C9V c9v) {
        HD.A04(c9v != null);
        boolean z10 = false;
        String[] strArr = A0C;
        if (strArr[4].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[4] = "VEc";
        strArr2[1] = "0t0";
        this.A04 = c9v;
        while (c9v.A01 != null) {
            c9v = c9v.A01;
            if (c9v == this.A06) {
                this.A06 = this.A05;
                z10 = true;
            }
            c9v.A0D();
            this.A00--;
        }
        this.A04.A01 = null;
        return z10;
    }

    public final boolean A0T(VA va2) {
        C9V c9v = this.A04;
        return c9v != null && c9v.A08 == va2;
    }

    public final boolean A0U(ER er, long j10) {
        int iA03 = er.A02;
        C9V c9v = null;
        for (C9V previousPeriodHolder = A0E(); previousPeriodHolder != null; previousPeriodHolder = previousPeriodHolder.A01) {
            if (c9v == null) {
                C9W periodInfo = previousPeriodHolder.A02;
                if (A0C[3].charAt(17) != 'q') {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[6] = "pn8srZEQfSJzxw";
                strArr[0] = "zNd";
                previousPeriodHolder.A02 = A0J(periodInfo, iA03);
            } else {
                if (iA03 == -1 || !previousPeriodHolder.A09.equals(this.A07.A0A(iA03, this.A0A, true).A03)) {
                    return true ^ A0S(c9v);
                }
                C9W c9wA03 = A03(c9v, j10);
                if (c9wA03 == null) {
                    return true ^ A0S(c9v);
                }
                previousPeriodHolder.A02 = A0J(previousPeriodHolder.A02, iA03);
                if (!A09(previousPeriodHolder, c9wA03)) {
                    boolean zA0S = A0S(c9v);
                    String[] strArr2 = A0C;
                    String str = strArr2[4];
                    String str2 = strArr2[1];
                    int length = str.length();
                    int periodIndex = str2.length();
                    if (length != periodIndex) {
                        return true ^ zA0S;
                    }
                    String[] strArr3 = A0C;
                    strArr3[5] = "009NTdXku0rfOoGLKxDbxOM";
                    strArr3[7] = "1WlPwvG5U3NzzyaZC20RJwC";
                    return true ^ zA0S;
                }
            }
            if (previousPeriodHolder.A02.A06) {
                iA03 = this.A07.A03(iA03, this.A0A, this.A0B, this.A01, this.A09);
            }
            c9v = previousPeriodHolder;
        }
        return true;
    }

    public final boolean A0V(boolean z10) {
        this.A09 = z10;
        return A08();
    }
}
