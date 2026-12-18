package u9;

import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.n0;
import java.util.HashMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class j extends d<Void> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f16585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f16586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l1.c f16587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l1.b f16588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f16589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i f16590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16593s;

    public static final class a extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Object f16594e = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f16595c;
        public final Object d;

        public a(l1 l1Var, Object obj, Object obj2) {
            super(l1Var);
            this.f16595c = obj;
            this.d = obj2;
        }

        @Override // u9.f, com.google.android.exoplayer2.l1
        public final int b(Object obj) {
            Object obj2;
            if (f16594e.equals(obj) && (obj2 = this.d) != null) {
                obj = obj2;
            }
            return this.f16570b.b(obj);
        }

        @Override // com.google.android.exoplayer2.l1
        public final l1.b f(int i10, l1.b bVar, boolean z10) {
            this.f16570b.f(i10, bVar, z10);
            if (ka.z.a(bVar.f6247b, this.d) && z10) {
                bVar.f6247b = f16594e;
            }
            return bVar;
        }

        @Override // u9.f, com.google.android.exoplayer2.l1
        public final Object l(int i10) {
            Object objL = this.f16570b.l(i10);
            return ka.z.a(objL, this.d) ? f16594e : objL;
        }

        @Override // com.google.android.exoplayer2.l1
        public final l1.c n(int i10, l1.c cVar, long j10) {
            this.f16570b.n(i10, cVar, j10);
            if (ka.z.a(cVar.f6254a, this.f16595c)) {
                cVar.f6254a = l1.c.f6252r;
            }
            return cVar;
        }
    }

    public static final class b extends l1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n0 f16596b;

        public b(n0 n0Var) {
            this.f16596b = n0Var;
        }

        @Override // com.google.android.exoplayer2.l1
        public final int b(Object obj) {
            return obj == a.f16594e ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.l1
        public final l1.b f(int i10, l1.b bVar, boolean z10) {
            bVar.h(z10 ? 0 : null, z10 ? a.f16594e : null, 0, -9223372036854775807L, 0L, v9.a.f17094g, true);
            return bVar;
        }

        @Override // com.google.android.exoplayer2.l1
        public final int h() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.l1
        public final Object l(int i10) {
            return a.f16594e;
        }

        @Override // com.google.android.exoplayer2.l1
        public final l1.c n(int i10, l1.c cVar, long j10) {
            cVar.c(l1.c.f6252r, this.f16596b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f6264l = true;
            return cVar;
        }

        @Override // com.google.android.exoplayer2.l1
        public final int o() {
            return 1;
        }
    }

    public j(n nVar, boolean z10) {
        boolean z11;
        this.f16585k = nVar;
        if (z10) {
            nVar.h();
            z11 = true;
        } else {
            z11 = false;
        }
        this.f16586l = z11;
        this.f16587m = new l1.c();
        this.f16588n = new l1.b();
        nVar.j();
        this.f16589o = new a(new b(nVar.c()), l1.c.f6252r, a.f16594e);
    }

    @Override // u9.n
    public final n0 c() {
        return this.f16585k.c();
    }

    @Override // u9.n
    public final void f(l lVar) {
        i iVar = (i) lVar;
        if (iVar.f16582e != null) {
            n nVar = iVar.d;
            nVar.getClass();
            nVar.f(iVar.f16582e);
        }
        if (lVar == this.f16590p) {
            this.f16590p = null;
        }
    }

    @Override // u9.n
    public final void g() {
    }

    @Override // u9.a
    public final void q(ja.x xVar) {
        this.f16556j = xVar;
        this.f16555i = ka.z.k(null);
        if (this.f16586l) {
            return;
        }
        this.f16591q = true;
        t(this.f16585k);
    }

    @Override // u9.a
    public final void s() {
        this.f16592r = false;
        this.f16591q = false;
        HashMap<T, d.b<T>> map = this.f16554h;
        for (d.b bVar : map.values()) {
            bVar.f16560a.l(bVar.f16561b);
            n nVar = bVar.f16560a;
            d<T>.a aVar = bVar.f16562c;
            nVar.i(aVar);
            nVar.e(aVar);
        }
        map.clear();
    }

    @Override // u9.n
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final i k(n.b bVar, ja.b bVar2, long j10) {
        i iVar = new i(bVar, bVar2, j10);
        ka.a.e(iVar.d == null);
        n nVar = this.f16585k;
        iVar.d = nVar;
        if (this.f16592r) {
            Object obj = this.f16589o.d;
            Object obj2 = bVar.f16603a;
            if (obj != null && obj2.equals(a.f16594e)) {
                obj2 = this.f16589o.d;
            }
            iVar.f(bVar.b(obj2));
        } else {
            this.f16590p = iVar;
            if (!this.f16591q) {
                this.f16591q = true;
                t(nVar);
            }
        }
        return iVar;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    public final void v(long j10) {
        i iVar = this.f16590p;
        int iB = this.f16589o.b(iVar.f16579a.f16603a);
        if (iB == -1) {
            return;
        }
        a aVar = this.f16589o;
        l1.b bVar = this.f16588n;
        aVar.f(iB, bVar, false);
        long j11 = bVar.d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        iVar.f16584g = j10;
    }
}
