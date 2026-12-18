package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class l1 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6245a = new a();

    public class a extends l1 {
        @Override // com.google.android.exoplayer2.l1
        public final int b(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.l1
        public final b f(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.l1
        public final int h() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.l1
        public final Object l(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.l1
        public final c n(int i10, c cVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.l1
        public final int o() {
            return 0;
        }
    }

    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f6246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f6247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6248c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f6249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f6250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public v9.a f6251g = v9.a.f17094g;

        static {
            new n4.m(8);
        }

        public static String g(int i10) {
            return Integer.toString(i10, 36);
        }

        public final long a(int i10, int i11) {
            v9.a.C0211a c0211aA = this.f6251g.a(i10);
            if (c0211aA.f17104b != -1) {
                return c0211aA.f17106e[i11];
            }
            return -9223372036854775807L;
        }

        public final int b(long j10) {
            int i10;
            v9.a aVar = this.f6251g;
            long j11 = this.d;
            aVar.getClass();
            if (j10 == Long.MIN_VALUE) {
                return -1;
            }
            if (j11 != -9223372036854775807L && j10 >= j11) {
                return -1;
            }
            int i11 = aVar.f17100e;
            while (true) {
                i10 = aVar.f17098b;
                if (i11 >= i10) {
                    break;
                }
                if (aVar.a(i11).f17103a == Long.MIN_VALUE || aVar.a(i11).f17103a > j10) {
                    v9.a.C0211a c0211aA = aVar.a(i11);
                    int i12 = c0211aA.f17104b;
                    if (i12 == -1 || c0211aA.a(-1) < i12) {
                        break;
                    }
                }
                i11++;
            }
            if (i11 < i10) {
                return i11;
            }
            return -1;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0030  */
        public final int c(long j10) {
            boolean z10;
            v9.a aVar = this.f6251g;
            long j11 = this.d;
            boolean z11 = true;
            int i10 = aVar.f17098b - 1;
            while (i10 >= 0) {
                if (j10 == Long.MIN_VALUE) {
                    z10 = false;
                } else {
                    long j12 = aVar.a(i10).f17103a;
                    if (j12 != Long.MIN_VALUE ? j10 >= j12 : j11 != -9223372036854775807L && j10 >= j11) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                if (!z10) {
                    break;
                }
                i10--;
            }
            if (i10 >= 0) {
                v9.a.C0211a c0211aA = aVar.a(i10);
                int i11 = c0211aA.f17104b;
                if (i11 != -1) {
                    for (int i12 = 0; i12 < i11; i12++) {
                        int i13 = c0211aA.d[i12];
                        if (i13 != 0 && i13 != 1) {
                        }
                    }
                    z11 = false;
                }
                if (z11) {
                    return i10;
                }
            }
            return -1;
        }

        public final int d(int i10, int i11) {
            v9.a.C0211a c0211aA = this.f6251g.a(i10);
            if (c0211aA.f17104b != -1) {
                return c0211aA.d[i11];
            }
            return 0;
        }

        public final int e(int i10) {
            return this.f6251g.a(i10).a(-1);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return ka.z.a(this.f6246a, bVar.f6246a) && ka.z.a(this.f6247b, bVar.f6247b) && this.f6248c == bVar.f6248c && this.d == bVar.d && this.f6249e == bVar.f6249e && this.f6250f == bVar.f6250f && ka.z.a(this.f6251g, bVar.f6251g);
        }

        public final boolean f(int i10) {
            return this.f6251g.a(i10).f17108g;
        }

        public final void h(Object obj, Object obj2, int i10, long j10, long j11, v9.a aVar, boolean z10) {
            this.f6246a = obj;
            this.f6247b = obj2;
            this.f6248c = i10;
            this.d = j10;
            this.f6249e = j11;
            this.f6251g = aVar;
            this.f6250f = z10;
        }

        public final int hashCode() {
            Object obj = this.f6246a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f6247b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f6248c) * 31;
            long j10 = this.d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f6249e;
            return this.f6251g.hashCode() + ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f6250f ? 1 : 0)) * 31);
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(g(0), this.f6248c);
            bundle.putLong(g(1), this.d);
            bundle.putLong(g(2), this.f6249e);
            bundle.putBoolean(g(3), this.f6250f);
            bundle.putBundle(g(4), this.f6251g.toBundle());
            return bundle;
        }
    }

    public static final class c implements h {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Object f6252r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final Object f6253s = new Object();
        public static final n0 t;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f6255b;
        public Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f6257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f6258f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f6259g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f6260h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f6261i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Deprecated
        public boolean f6262j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public n0.e f6263k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f6264l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f6265m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f6266n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6267o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f6268p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f6269q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f6254a = f6252r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n0 f6256c = t;

        static {
            n0.a aVar = new n0.a();
            aVar.f6349a = "com.google.android.exoplayer2.Timeline";
            aVar.f6350b = Uri.EMPTY;
            t = aVar.a();
            new a5.c(4);
        }

        public static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        public final boolean a() {
            ka.a.e(this.f6262j == (this.f6263k != null));
            return this.f6263k != null;
        }

        public final void c(Object obj, n0 n0Var, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, n0.e eVar, long j13, long j14, int i10, int i11, long j15) {
            n0.g gVar;
            this.f6254a = obj;
            this.f6256c = n0Var != null ? n0Var : t;
            this.f6255b = (n0Var == null || (gVar = n0Var.f6346b) == null) ? null : gVar.f6389g;
            this.d = obj2;
            this.f6257e = j10;
            this.f6258f = j11;
            this.f6259g = j12;
            this.f6260h = z10;
            this.f6261i = z11;
            this.f6262j = eVar != null;
            this.f6263k = eVar;
            this.f6265m = j13;
            this.f6266n = j14;
            this.f6267o = i10;
            this.f6268p = i11;
            this.f6269q = j15;
            this.f6264l = false;
        }

        public final Bundle d() {
            Bundle bundle = new Bundle();
            bundle.putBundle(b(1), this.f6256c.toBundle());
            bundle.putLong(b(2), this.f6257e);
            bundle.putLong(b(3), this.f6258f);
            bundle.putLong(b(4), this.f6259g);
            bundle.putBoolean(b(5), this.f6260h);
            bundle.putBoolean(b(6), this.f6261i);
            n0.e eVar = this.f6263k;
            if (eVar != null) {
                bundle.putBundle(b(7), eVar.toBundle());
            }
            bundle.putBoolean(b(8), this.f6264l);
            bundle.putLong(b(9), this.f6265m);
            bundle.putLong(b(10), this.f6266n);
            bundle.putInt(b(11), this.f6267o);
            bundle.putInt(b(12), this.f6268p);
            bundle.putLong(b(13), this.f6269q);
            return bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return ka.z.a(this.f6254a, cVar.f6254a) && ka.z.a(this.f6256c, cVar.f6256c) && ka.z.a(this.d, cVar.d) && ka.z.a(this.f6263k, cVar.f6263k) && this.f6257e == cVar.f6257e && this.f6258f == cVar.f6258f && this.f6259g == cVar.f6259g && this.f6260h == cVar.f6260h && this.f6261i == cVar.f6261i && this.f6264l == cVar.f6264l && this.f6265m == cVar.f6265m && this.f6266n == cVar.f6266n && this.f6267o == cVar.f6267o && this.f6268p == cVar.f6268p && this.f6269q == cVar.f6269q;
        }

        public final int hashCode() {
            int iHashCode = (this.f6256c.hashCode() + ((this.f6254a.hashCode() + 217) * 31)) * 31;
            Object obj = this.d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            n0.e eVar = this.f6263k;
            int iHashCode3 = (iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31;
            long j10 = this.f6257e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f6258f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f6259g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f6260h ? 1 : 0)) * 31) + (this.f6261i ? 1 : 0)) * 31) + (this.f6264l ? 1 : 0)) * 31;
            long j13 = this.f6265m;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f6266n;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f6267o) * 31) + this.f6268p) * 31;
            long j15 = this.f6269q;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            return d();
        }
    }

    public static String q(int i10) {
        return Integer.toString(i10, 36);
    }

    public int a(boolean z10) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z10) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i10, b bVar, c cVar, int i11, boolean z10) {
        int i12 = f(i10, bVar, false).f6248c;
        if (m(i12, cVar).f6268p != i10) {
            return i10 + 1;
        }
        int iE = e(i12, i11, z10);
        if (iE == -1) {
            return -1;
        }
        return m(iE, cVar).f6267o;
    }

    public int e(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == c(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == c(z10) ? a(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        if (l1Var.o() != o() || l1Var.h() != h()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i10 = 0; i10 < o(); i10++) {
            if (!m(i10, cVar).equals(l1Var.m(i10, cVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < h(); i11++) {
            if (!f(i11, bVar, true).equals(l1Var.f(i11, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public abstract b f(int i10, b bVar, boolean z10);

    public b g(Object obj, b bVar) {
        return f(b(obj), bVar, true);
    }

    public abstract int h();

    public final int hashCode() {
        int i10;
        c cVar = new c();
        b bVar = new b();
        int iO = o() + 217;
        int i11 = 0;
        while (true) {
            i10 = iO * 31;
            if (i11 >= o()) {
                break;
            }
            iO = i10 + m(i11, cVar).hashCode();
            i11++;
        }
        int iH = h() + i10;
        for (int i12 = 0; i12 < h(); i12++) {
            iH = (iH * 31) + f(i12, bVar, true).hashCode();
        }
        return iH;
    }

    public final Pair<Object, Long> i(c cVar, b bVar, int i10, long j10) {
        Pair<Object, Long> pairJ = j(cVar, bVar, i10, j10, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair<Object, Long> j(c cVar, b bVar, int i10, long j10, long j11) {
        ka.a.d(i10, o());
        n(i10, cVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = cVar.f6265m;
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = cVar.f6267o;
        f(i11, bVar, false);
        while (i11 < cVar.f6268p && bVar.f6249e != j10) {
            int i12 = i11 + 1;
            if (f(i12, bVar, false).f6249e > j10) {
                break;
            }
            i11 = i12;
        }
        f(i11, bVar, true);
        long jMin = j10 - bVar.f6249e;
        long j12 = bVar.d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = bVar.f6247b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == a(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == a(z10) ? c(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i10);

    public final c m(int i10, c cVar) {
        return n(i10, cVar, 0L);
    }

    public abstract c n(int i10, c cVar, long j10);

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int iO = o();
        c cVar = new c();
        for (int i10 = 0; i10 < iO; i10++) {
            arrayList.add(n(i10, cVar, 0L).d());
        }
        ArrayList arrayList2 = new ArrayList();
        int iH = h();
        b bVar = new b();
        for (int i11 = 0; i11 < iH; i11++) {
            arrayList2.add(f(i11, bVar, false).toBundle());
        }
        int[] iArr = new int[iO];
        if (iO > 0) {
            iArr[0] = a(true);
        }
        for (int i12 = 1; i12 < iO; i12++) {
            iArr[i12] = e(iArr[i12 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        a0.a.J(bundle, q(0), new g(arrayList));
        a0.a.J(bundle, q(1), new g(arrayList2));
        bundle.putIntArray(q(2), iArr);
        return bundle;
    }
}
