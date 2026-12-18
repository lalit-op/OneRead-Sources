package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.google.ads.ADRequestList;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0559Dg implements InterfaceC1052Wv {
    public static byte[] A0M;
    public static String[] A0N = {"m3Tqgcaf5Zwh2KVI4lshI8Y9OWjAyKiW", "grdEJ2UvF2rVdGgR2IFX1R9SZI3Oow9U", "adSXB2DteQqbyu8FZt3lmhGSn0N0giaq", "NRdDTd6ed3Jg0yXdfuAl28VADrUF9IBW", "O75rLRuL5gqpexSF7Nk4cqg8fxEEp65Y", "atjqzip57QIi0KmRPtssGorCsXfOnHh4", "4ftStqMBHRnBf64I9Tdbb6", "F7xqVaNkoKYb3tQw5W1HE7EtQtFRVx9Y"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;

    @Nullable
    public C9F A05;
    public C9Z A06;
    public C04679a A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Handler A0C;
    public final Handler A0D;
    public final C0558Df A0E;
    public final C04849s A0F;
    public final C04859t A0G;
    public final GM A0H;
    public final GN A0I;
    public final ArrayDeque<C9J> A0J;
    public final CopyOnWriteArraySet<InterfaceC04709d> A0K;
    public final InterfaceC1051Wu[] A0L;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0M, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 6);
            if (A0N[6].length() == 15) {
                throw new RuntimeException();
            }
            String[] strArr = A0N;
            strArr[0] = "Q2Fud838jOFv6puDYoQ5JAWfmkdvAH2h";
            strArr[3] = "Px66e0ytNEnQno4fNGUkfPLcZSToOlLf";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0M = new byte[]{121, -76, -93, -42, -51, -82, -54, -65, -41, -61, -48, -89, -53, -50, -54, 116, -89, -98, 127, -101, -112, -88, -108, -95, 123, -104, -111, Field.GREETINGLINE, 97, Field.ADDRESSBLOCK, 103, Field.ADDRESSBLOCK, 99, -125, -88, -93, -82, Field.LISTNUM, -107, -88, -81, -88, -92, -74, -88, 99, -97, -101, Field.GREETINGLINE, -103, -14, -28, -28, -22, -45, -18, -97, -24, -26, -19, -18, -15, -28, -29, -97, -31, -28, -30, -32, -12, -14, -28, -97, -32, -19, -97, -32, -29, -97, -24, -14, -97, -17, -21, -32, -8, -24, -19, -26};
    }

    static {
        A03();
    }

    @SuppressLint({"HandlerLeak"})
    public C0559Dg(InterfaceC1051Wu[] interfaceC1051WuArr, GM gm, C9U c9u, HG hg2) {
        Log.i(A02(2, 13, 88), A02(33, 5, 52) + Integer.toHexString(System.identityHashCode(this)) + A02(0, 2, 83) + A02(15, 18, 41) + A02(47, 3, 56) + C0671Hs.A04 + A02(46, 1, 60));
        HD.A04(interfaceC1051WuArr.length > 0);
        this.A0L = (InterfaceC1051Wu[]) HD.A01(interfaceC1051WuArr);
        this.A0H = (GM) HD.A01(gm);
        this.A0A = false;
        this.A03 = 0;
        this.A0B = false;
        this.A0K = new CopyOnWriteArraySet<>();
        this.A0I = new GN(new C04819o[interfaceC1051WuArr.length], new GJ[interfaceC1051WuArr.length], null);
        this.A0G = new C04859t();
        this.A0F = new C04849s();
        this.A07 = C04679a.A04;
        final Looper looperMyLooper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
        this.A0C = new Handler(looperMyLooper) { // from class: com.facebook.ads.redexgen.X.9I
            public static String[] A01 = {"n8jOK4TugbxocxEe6zYdC2apb8QBw5B2", "exJ9q2BbStmAElE6QlD9JR4gSu8htBEk", "BGOnc", "fVxwFvnWrEIXSQGXaFTt487unfsGWTNS", "M8AH3IesIZMXIj5TZDcC18mK6a9vd0E5", "EIDq0z1OpkYiciQBrU8tJkkKsNLFcNAn", "GYYw65loVBDf2akXR1DT72AGTz3TCOWc", "b13Ux"};

            @Override // android.os.Handler
            public final void handleMessage(Message message) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return;
                }
                try {
                    this.A00.A0A(message);
                } catch (Throwable th2) {
                    if (A01[3].charAt(19) != 't') {
                        throw new RuntimeException();
                    }
                    A01[6] = "ke6EFi0zu2eoeRmOo8SEy2Wv36xrwBWP";
                    C0720Jt.A00(th2, this);
                }
            }
        };
        this.A06 = new C9Z(AbstractC04869u.A01, 0L, TrackGroupArray.A04, this.A0I);
        this.A0J = new ArrayDeque<>();
        this.A0E = new C0558Df(interfaceC1051WuArr, gm, this.A0I, c9u, this.A0A, this.A03, this.A0B, this.A0C, this, hg2);
        this.A0D = new Handler(this.A0E.A0w());
    }

    private long A00(long j10) {
        long jA01 = AnonymousClass99.A01(j10);
        if (!this.A06.A04.A01()) {
            this.A06.A03.A09(this.A06.A04.A02, this.A0F);
            long positionMs = this.A0F.A08();
            return jA01 + positionMs;
        }
        return jA01;
    }

    private C9Z A01(boolean z10, boolean z11, int i10) {
        GN gn;
        if (z10) {
            this.A01 = 0;
            this.A00 = 0;
            this.A04 = 0L;
        } else {
            this.A01 = A6O();
            this.A00 = A07();
            this.A04 = A6L();
        }
        AbstractC04869u abstractC04869u = z11 ? AbstractC04869u.A01 : this.A06.A03;
        if (A0N[1].charAt(17) == 'a') {
            throw new RuntimeException();
        }
        String[] strArr = A0N;
        strArr[0] = "HCeOoliCNtIhqJVVEoV7ODJTUFyfMCgc";
        strArr[3] = "jOBrxCepwz9IOjYxDZZOtd2HpuVunHZu";
        Object obj = z11 ? null : this.A06.A07;
        ER er = this.A06.A04;
        long j10 = this.A06.A02;
        long j11 = this.A06.A01;
        TrackGroupArray trackGroupArray = z11 ? TrackGroupArray.A04 : this.A06.A05;
        if (z11) {
            gn = this.A0I;
        } else {
            gn = this.A06.A06;
        }
        return new C9Z(abstractC04869u, obj, er, j10, j11, i10, false, trackGroupArray, gn);
    }

    private void A04(C9Z c9z, int i10, boolean z10, int i11) {
        int i12;
        C9Z c9zA04 = c9z;
        this.A02 -= i10;
        if (this.A02 == 0) {
            if (c9zA04.A02 == -9223372036854775807L) {
                c9zA04 = c9zA04.A04(c9zA04.A04, 0L, c9zA04.A01);
            }
            if ((!this.A06.A03.A0E() || this.A08) && c9zA04.A03.A0E()) {
                this.A00 = 0;
                this.A01 = 0;
                this.A04 = 0L;
            }
            if (this.A08) {
                i12 = 0;
            } else {
                i12 = 2;
            }
            boolean z11 = this.A09;
            this.A08 = false;
            this.A09 = false;
            A05(c9zA04, z10, i11, i12, z11, false);
        }
    }

    private void A05(final C9Z c9z, final boolean z10, final int i10, final int i11, final boolean z11, final boolean z12) {
        boolean z13 = !this.A0J.isEmpty();
        ArrayDeque<C9J> arrayDeque = this.A0J;
        final C9Z c9z2 = this.A06;
        final CopyOnWriteArraySet<InterfaceC04709d> copyOnWriteArraySet = this.A0K;
        final GM gm = this.A0H;
        final boolean z14 = this.A0A;
        arrayDeque.addLast((C9J) new Object(c9z, c9z2, copyOnWriteArraySet, gm, z10, i10, i11, z11, z14, z12) { // from class: com.facebook.ads.redexgen.X.9J
            public static String[] A0C = {"ngVoBp5pr", "xJziJS8oS", "0Acs5KUpAntiIN9SBf", "RdvtHMhhQhD1iGhGKfpT4jwIcRZugl7b", "SwdEOGzegqYmuuXtqS3DnPJA1PQs60Y1", "mjJqNiV5uYYXT5JIaz2mCpImvyi2YwVT", "z", "dC4jFhBSvokHiCeDasSLAsgetwgdiZCj"};
            public final int A00;
            public final int A01;
            public final C9Z A02;
            public final GM A03;
            public final Set<InterfaceC04709d> A04;
            public final boolean A05;
            public final boolean A06;
            public final boolean A07;
            public final boolean A08;
            public final boolean A09;
            public final boolean A0A;
            public final boolean A0B;

            {
                this.A02 = c9z;
                this.A04 = copyOnWriteArraySet;
                this.A03 = gm;
                this.A08 = z10;
                this.A00 = i10;
                this.A01 = i11;
                this.A09 = z11;
                this.A06 = z14;
                this.A07 = z12 || c9z2.A00 != c9z.A00;
                this.A0A = (c9z2.A03 == c9z.A03 && c9z2.A07 == c9z.A07) ? false : true;
                this.A05 = c9z2.A08 != c9z.A08;
                this.A0B = c9z2.A06 != c9z.A06;
            }

            public final void A00() {
                Iterator<InterfaceC04709d> it;
                if (this.A0A || this.A01 == 0) {
                    Iterator<InterfaceC04709d> it2 = this.A04.iterator();
                    while (it2.hasNext()) {
                        it2.next().ACl(this.A02.A03, this.A02.A07, this.A01);
                    }
                }
                if (this.A08) {
                    for (InterfaceC04709d listener : this.A04) {
                        listener.AC7(this.A00);
                    }
                }
                boolean z15 = this.A0B;
                String[] strArr = A0C;
                if (strArr[6].length() != strArr[2].length()) {
                    A0C[4] = "kVA7KUftqEYsKKgit7KobnVmlfmelHtP";
                    if (z15) {
                        this.A03.A0U(this.A02.A06.A02);
                        for (InterfaceC04709d interfaceC04709d : this.A04) {
                            C9Z c9z3 = this.A02;
                            String[] strArr2 = A0C;
                            if (strArr2[0].length() == strArr2[1].length()) {
                                String[] strArr3 = A0C;
                                strArr3[6] = ADRequestList.ORDER_M;
                                strArr3[2] = "KqMQ2zUn9wEBuYOIrT";
                                interfaceC04709d.ACn(c9z3.A05, this.A02.A06.A01);
                            }
                        }
                    }
                    boolean z16 = this.A05;
                    if (A0C[5].charAt(4) == 'F') {
                        throw new RuntimeException();
                    }
                    A0C[5] = "SUKzwd9m16qKT5RYTkUj9PT0NEqmu9kE";
                    if (z16) {
                        Iterator<InterfaceC04709d> it3 = this.A04.iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            if (A0C[4].charAt(10) == 'Y') {
                                String[] strArr4 = A0C;
                                strArr4[6] = "I";
                                strArr4[2] = "zdEQR0QEwobMnnP3YQ";
                                if (!zHasNext) {
                                    break;
                                }
                                InterfaceC04709d listener2 = it3.next();
                                listener2.ABa(this.A02.A08);
                            } else {
                                String[] strArr5 = A0C;
                                strArr5[0] = "7SswXZjoc";
                                strArr5[1] = "LaiVjvUVk";
                                if (!zHasNext) {
                                    break;
                                }
                                InterfaceC04709d listener3 = it3.next();
                                listener3.ABa(this.A02.A08);
                            }
                        }
                    }
                    if (this.A07) {
                        Set<InterfaceC04709d> set = this.A04;
                        String[] strArr6 = A0C;
                        if (strArr6[6].length() != strArr6[2].length()) {
                            A0C[5] = "xdr5mmXrWjbqVTrxDMPiLI1UYtBVMgU7";
                            it = set.iterator();
                        } else {
                            A0C[5] = "vgNSEPQsIWHaSH2OFiWclNn1gpDCsXwE";
                            it = set.iterator();
                        }
                        while (it.hasNext()) {
                            it.next().AC5(this.A06, this.A02.A00);
                        }
                    }
                    if (this.A09) {
                        Iterator<InterfaceC04709d> it4 = this.A04.iterator();
                        while (it4.hasNext()) {
                            it4.next().ACW();
                        }
                        return;
                    }
                    return;
                }
                throw new RuntimeException();
            }
        });
        this.A06 = c9z;
        if (z13) {
            return;
        }
        while (!this.A0J.isEmpty()) {
            this.A0J.peekFirst().A00();
            this.A0J.removeFirst();
        }
    }

    private boolean A06() {
        return this.A06.A03.A0E() || this.A02 > 0;
    }

    public final int A07() {
        if (A06()) {
            return this.A00;
        }
        return this.A06.A04.A02;
    }

    public final void A08(int i10) {
        A09(i10, -9223372036854775807L);
    }

    public final void A09(int i10, long j10) {
        long jA00;
        AbstractC04869u abstractC04869u = this.A06.A03;
        if (i10 < 0 || (!abstractC04869u.A0E() && i10 >= abstractC04869u.A01())) {
            throw new C9T(abstractC04869u, i10, j10);
        }
        this.A09 = true;
        this.A02++;
        boolean zA0B = A0B();
        String[] strArr = A0N;
        if (strArr[7].charAt(11) == strArr[2].charAt(11)) {
            String[] strArr2 = A0N;
            strArr2[0] = "5JrPhprFhX8le0yHjhtYDABd6qn7MJv2";
            strArr2[3] = "AcgEDj7anvk4CRi6YuD76A9KphiljDlH";
            if (zA0B) {
                Log.w(A02(2, 13, 88), A02(50, 39, ShapeTypes.CLOUD));
                this.A0C.obtainMessage(0, 1, -1, this.A06).sendToTarget();
                return;
            }
            this.A01 = i10;
            if (abstractC04869u.A0E()) {
                this.A04 = j10 == -9223372036854775807L ? 0L : j10;
                this.A00 = 0;
            } else {
                if (j10 == -9223372036854775807L) {
                    C04859t c04859t = this.A0G;
                    String[] strArr3 = A0N;
                    if (strArr3[0].charAt(24) != strArr3[3].charAt(24)) {
                        A0N[5] = "nEFnc7B5wfhj7ivnhhzsBLpbkebEETny";
                        jA00 = abstractC04869u.A0B(i10, c04859t).A01();
                    }
                } else {
                    jA00 = AnonymousClass99.A00(j10);
                    if (A0N[5].charAt(0) == 'S') {
                        throw new RuntimeException();
                    }
                    String[] strArr4 = A0N;
                    strArr4[0] = "wxFThwrlUUeaJzWEA8zt6g3O6WvT4NEY";
                    strArr4[3] = "Cn8KVFPYAIX7JaaKfRlHGvTkFrF10J5Z";
                }
                Pair<Integer, Long> pairA07 = abstractC04869u.A07(this.A0G, this.A0F, i10, jA00);
                this.A04 = AnonymousClass99.A01(jA00);
                this.A00 = ((Integer) pairA07.first).intValue();
            }
            this.A0E.A0y(abstractC04869u, i10, AnonymousClass99.A00(j10));
            Iterator<InterfaceC04709d> it = this.A0K.iterator();
            while (it.hasNext()) {
                it.next().AC7(1);
            }
            return;
        }
        throw new RuntimeException();
    }

    public final void A0A(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            A04((C9Z) message.obj, message.arg1, message.arg2 != -1, message.arg2);
            return;
        }
        if (i10 == 1) {
            C04679a c04679a = (C04679a) message.obj;
            C04679a playbackParameters = this.A07;
            if (!playbackParameters.equals(c04679a)) {
                this.A07 = c04679a;
                for (InterfaceC04709d interfaceC04709d : this.A0K) {
                    if (A0N[5].charAt(0) != 'S') {
                        A0N[6] = "dJbHrg";
                        interfaceC04709d.AC1(c04679a);
                    }
                }
                return;
            }
            return;
        }
        String[] strArr = A0N;
        if (strArr[0].charAt(24) != strArr[3].charAt(24)) {
            A0N[6] = "4yvjfA5Kw";
            if (i10 == 2) {
                Object obj = message.obj;
                if (A0N[6].length() == 15) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0N;
                strArr2[0] = "M6bFWga7XOh4Nv4psw4qaL9KmcGoAikz";
                strArr2[3] = "g5TiVjLanBSgFn2xszzFJfFzrFRrWctq";
                C9F c9f = (C9F) obj;
                this.A05 = c9f;
                Iterator<InterfaceC04709d> it = this.A0K.iterator();
                while (it.hasNext()) {
                    it.next().AC3(c9f);
                }
                return;
            }
            throw new IllegalStateException();
        }
        throw new RuntimeException();
    }

    public final boolean A0B() {
        return !A06() && this.A06.A04.A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final void A3F(InterfaceC04709d interfaceC04709d) {
        this.A0K.add(interfaceC04709d);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1052Wv
    public final C04789l A4O(InterfaceC04779k interfaceC04779k) {
        return new C04789l(this.A0E, interfaceC04779k, this.A06.A03, A6O(), this.A0D);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final int A5u() {
        long jA5v = A5v();
        long jA6X = A6X();
        if (jA5v == -9223372036854775807L || jA6X == -9223372036854775807L) {
            return 0;
        }
        if (jA6X == 0) {
            return 100;
        }
        return C0671Hs.A06((int) ((100 * jA5v) / jA6X), 0, 100);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final long A5v() {
        if (A06()) {
            return this.A04;
        }
        return A00(this.A06.A09);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final long A6G() {
        if (A0B()) {
            this.A06.A03.A09(this.A06.A04.A02, this.A0F);
            C04849s c04849s = this.A0F;
            if (A0N[4].charAt(19) == 'z') {
                throw new RuntimeException();
            }
            A0N[4] = "eLr0wKhVkEyrTiyBT4e5CdZ3SmFaaZ0Y";
            return c04849s.A08() + AnonymousClass99.A01(this.A06.A01);
        }
        return A6L();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final int A6I() {
        if (A0B()) {
            return this.A06.A04.A00;
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final int A6J() {
        if (A0B()) {
            return this.A06.A04.A01;
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final long A6L() {
        if (A06()) {
            return this.A04;
        }
        return A00(this.A06.A0A);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final AbstractC04869u A6N() {
        return this.A06.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final int A6O() {
        if (A06()) {
            int i10 = this.A01;
            if (A0N[4].charAt(19) == 'z') {
                throw new RuntimeException();
            }
            A0N[6] = "IPV6VHeKuNfhgMSHvhaXB";
            return i10;
        }
        return this.A06.A03.A09(this.A06.A04.A02, this.A0F).A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final long A6X() {
        AbstractC04869u abstractC04869u = this.A06.A03;
        if (abstractC04869u.A0E()) {
            return -9223372036854775807L;
        }
        if (A0B()) {
            ER er = this.A06.A04;
            abstractC04869u.A09(er.A02, this.A0F);
            return AnonymousClass99.A01(this.A0F.A0A(er.A00, er.A01));
        }
        return abstractC04869u.A0B(A6O(), this.A0G).A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final boolean A7N() {
        return this.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1052Wv
    public final void ADZ(ET et, boolean z10, boolean z11) {
        this.A05 = null;
        C9Z c9zA01 = A01(z10, z11, 2);
        this.A08 = true;
        this.A02++;
        this.A0E.A0z(et, z10, z11);
        A05(c9zA01, false, 4, 1, false, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final void AE4() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A02(38, 8, 61));
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(A02(0, 2, 83));
        sb2.append(A02(15, 18, 41));
        String strA02 = A02(47, 3, 56);
        sb2.append(strA02);
        sb2.append(C0671Hs.A04);
        sb2.append(strA02);
        sb2.append(C9P.A00());
        sb2.append(A02(46, 1, 60));
        Log.i(A02(2, 13, 88), sb2.toString());
        this.A0E.A0x();
        this.A0C.removeCallbacksAndMessages(null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final void AEe(long j10) {
        A09(A6O(), j10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final void AEf() {
        A08(A6O());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final void AF3(boolean z10) {
        if (this.A0A != z10) {
            this.A0A = z10;
            this.A0E.A10(z10);
            A05(this.A06, false, 4, 1, false, true);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04759i
    public final void AFU(boolean z10) {
        if (z10) {
            this.A05 = null;
        }
        C9Z c9zA01 = A01(z10, z10, 1);
        this.A02++;
        this.A0E.A11(z10);
        A05(c9zA01, false, 4, 1, false, false);
    }
}
