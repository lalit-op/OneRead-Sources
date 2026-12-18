package u9;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.l1;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> extends u9.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<T, b<T>> f16554h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f16555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ja.x f16556j;

    public final class a implements t, com.google.android.exoplayer2.drm.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f16557a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public t.a f16558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.google.android.exoplayer2.drm.c.a f16559c;

        public a() {
            this.f16558b = new t.a(d.this.f16524c.f16627c, 0, null);
            this.f16559c = new com.google.android.exoplayer2.drm.c.a(d.this.d.f6064c, 0, null);
        }

        @Override // u9.t
        public final void A(int i10, n.b bVar, h hVar, k kVar) {
            r(i10, bVar);
            this.f16558b.f(hVar, J(kVar));
        }

        @Override // u9.t
        public final void B(int i10, n.b bVar, k kVar) {
            r(i10, bVar);
            this.f16558b.l(J(kVar));
        }

        @Override // u9.t
        public final void C(int i10, n.b bVar, k kVar) {
            r(i10, bVar);
            this.f16558b.b(J(kVar));
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void D(int i10, n.b bVar, Exception exc) {
            r(i10, bVar);
            this.f16559c.e(exc);
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void E(int i10, n.b bVar) {
            r(i10, bVar);
            this.f16559c.a();
        }

        @Override // u9.t
        public final void G(int i10, n.b bVar, h hVar, k kVar, IOException iOException, boolean z10) {
            r(i10, bVar);
            this.f16558b.i(hVar, J(kVar), iOException, z10);
        }

        @Override // u9.t
        public final void H(int i10, n.b bVar, h hVar, k kVar) {
            r(i10, bVar);
            this.f16558b.d(hVar, J(kVar));
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void I(int i10, n.b bVar, int i11) {
            r(i10, bVar);
            this.f16559c.d(i11);
        }

        public final k J(k kVar) {
            long j10 = kVar.f16601f;
            d dVar = d.this;
            dVar.getClass();
            long j11 = kVar.f16602g;
            dVar.getClass();
            return (j10 == kVar.f16601f && j11 == kVar.f16602g) ? kVar : new k(kVar.f16597a, kVar.f16598b, kVar.f16599c, kVar.d, kVar.f16600e, j10, j11);
        }

        @Override // u9.t
        public final void q(int i10, n.b bVar, h hVar, k kVar) {
            r(i10, bVar);
            this.f16558b.k(hVar, J(kVar));
        }

        public final boolean r(int i10, n.b bVar) {
            n.b bVarB;
            d dVar = d.this;
            if (bVar != null) {
                j jVar = (j) dVar;
                jVar.getClass();
                Object obj = jVar.f16589o.d;
                Object obj2 = bVar.f16603a;
                if (obj != null && obj.equals(obj2)) {
                    obj2 = j.a.f16594e;
                }
                bVarB = bVar.b(obj2);
            } else {
                bVarB = null;
            }
            dVar.getClass();
            t.a aVar = this.f16558b;
            if (aVar.f16625a != i10 || !ka.z.a(aVar.f16626b, bVarB)) {
                this.f16558b = new t.a(dVar.f16524c.f16627c, i10, bVarB);
            }
            com.google.android.exoplayer2.drm.c.a aVar2 = this.f16559c;
            if (aVar2.f6062a == i10 && ka.z.a(aVar2.f6063b, bVarB)) {
                return true;
            }
            this.f16559c = new com.google.android.exoplayer2.drm.c.a(dVar.d.f6064c, i10, bVarB);
            return true;
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final /* synthetic */ void u() {
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void w(int i10, n.b bVar) {
            r(i10, bVar);
            this.f16559c.b();
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void x(int i10, n.b bVar) {
            r(i10, bVar);
            this.f16559c.f();
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void z(int i10, n.b bVar) {
            r(i10, bVar);
            this.f16559c.c();
        }
    }

    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f16560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n.c f16561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d<T>.a f16562c;

        public b(n nVar, c cVar, a aVar) {
            this.f16560a = nVar;
            this.f16561b = cVar;
            this.f16562c = aVar;
        }
    }

    @Override // u9.a
    public final void o() {
        for (b<T> bVar : this.f16554h.values()) {
            bVar.f16560a.m(bVar.f16561b);
        }
    }

    @Override // u9.a
    public final void p() {
        for (b<T> bVar : this.f16554h.values()) {
            bVar.f16560a.a(bVar.f16561b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [u9.c, u9.n$c] */
    public final void t(n nVar) {
        HashMap<T, b<T>> map = this.f16554h;
        ka.a.c(!map.containsKey(null));
        ?? r3 = new n.c() { // from class: u9.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Object f16540b = null;

            /* JADX WARN: Code duplicated, block: B:19:0x0078  */
            /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
            /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
            @Override // u9.n.c
            public final void a(l1 l1Var) {
                long j10;
                j.a aVar;
                n.b bVarB;
                j.a aVar2;
                d dVar = this.f16539a;
                dVar.getClass();
                j jVar = (j) dVar;
                if (jVar.f16592r) {
                    j.a aVar3 = jVar.f16589o;
                    jVar.f16589o = new j.a(l1Var, aVar3.f16595c, aVar3.d);
                    i iVar = jVar.f16590p;
                    if (iVar != null) {
                        jVar.v(iVar.f16584g);
                    }
                } else {
                    if (!l1Var.p()) {
                        l1.c cVar = jVar.f16587m;
                        l1Var.m(0, cVar);
                        long j11 = cVar.f6265m;
                        Object obj = cVar.f6254a;
                        i iVar2 = jVar.f16590p;
                        if (iVar2 != null) {
                            j.a aVar4 = jVar.f16589o;
                            Object obj2 = iVar2.f16579a.f16603a;
                            l1.b bVar = jVar.f16588n;
                            aVar4.g(obj2, bVar);
                            long j12 = bVar.f6249e + iVar2.f16580b;
                            if (j12 != jVar.f16589o.m(0, cVar).f6265m) {
                                j10 = j12;
                            } else {
                                j10 = j11;
                            }
                        } else {
                            j10 = j11;
                        }
                        Pair<Object, Long> pairI = l1Var.i(jVar.f16587m, jVar.f16588n, 0, j10);
                        Object obj3 = pairI.first;
                        long jLongValue = ((Long) pairI.second).longValue();
                        if (jVar.f16593s) {
                            j.a aVar5 = jVar.f16589o;
                            aVar = new j.a(l1Var, aVar5.f16595c, aVar5.d);
                        } else {
                            aVar = new j.a(l1Var, obj, obj3);
                        }
                        jVar.f16589o = aVar;
                        i iVar3 = jVar.f16590p;
                        if (iVar3 != null) {
                            jVar.v(jLongValue);
                            n.b bVar2 = iVar3.f16579a;
                            Object obj4 = bVar2.f16603a;
                            if (jVar.f16589o.d != null && obj4.equals(j.a.f16594e)) {
                                obj4 = jVar.f16589o.d;
                            }
                            bVarB = bVar2.b(obj4);
                        }
                        jVar.f16593s = true;
                        jVar.f16592r = true;
                        jVar.r(jVar.f16589o);
                        if (bVarB != null) {
                            i iVar4 = jVar.f16590p;
                            iVar4.getClass();
                            iVar4.f(bVarB);
                        }
                    }
                    if (jVar.f16593s) {
                        j.a aVar6 = jVar.f16589o;
                        aVar2 = new j.a(l1Var, aVar6.f16595c, aVar6.d);
                    } else {
                        aVar2 = new j.a(l1Var, l1.c.f6252r, j.a.f16594e);
                    }
                    jVar.f16589o = aVar2;
                }
                bVarB = null;
                jVar.f16593s = true;
                jVar.f16592r = true;
                jVar.r(jVar.f16589o);
                if (bVarB != null) {
                    i iVar5 = jVar.f16590p;
                    iVar5.getClass();
                    iVar5.f(bVarB);
                }
            }
        };
        a aVar = new a();
        map.put(null, new b<>(nVar, r3, aVar));
        Handler handler = this.f16555i;
        handler.getClass();
        nVar.b(handler, aVar);
        Handler handler2 = this.f16555i;
        handler2.getClass();
        nVar.d(handler2, aVar);
        ja.x xVar = this.f16556j;
        u8.x xVar2 = this.f16527g;
        ka.a.f(xVar2);
        nVar.n(r3, xVar, xVar2);
        if (!this.f16523b.isEmpty()) {
            return;
        }
        nVar.m(r3);
    }
}
