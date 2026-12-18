package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8.x f6832a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f6835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u9.t.a f6836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.c.a f6837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<c, b> f6838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f6839i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ja.x f6842l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u9.b0 f6840j = new u9.b0.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap<u9.l, c> f6834c = new IdentityHashMap<>();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6833b = new ArrayList();

    public final class a implements u9.t, com.google.android.exoplayer2.drm.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f6843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u9.t.a f6844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.google.android.exoplayer2.drm.c.a f6845c;

        public a(c cVar) {
            this.f6844b = v0.this.f6836f;
            this.f6845c = v0.this.f6837g;
            this.f6843a = cVar;
        }

        @Override // u9.t
        public final void A(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar) {
            if (r(i10, bVar)) {
                this.f6844b.f(hVar, kVar);
            }
        }

        @Override // u9.t
        public final void B(int i10, u9.n.b bVar, u9.k kVar) {
            if (r(i10, bVar)) {
                this.f6844b.l(kVar);
            }
        }

        @Override // u9.t
        public final void C(int i10, u9.n.b bVar, u9.k kVar) {
            if (r(i10, bVar)) {
                this.f6844b.b(kVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void D(int i10, u9.n.b bVar, Exception exc) {
            if (r(i10, bVar)) {
                this.f6845c.e(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void E(int i10, u9.n.b bVar) {
            if (r(i10, bVar)) {
                this.f6845c.a();
            }
        }

        @Override // u9.t
        public final void G(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar, IOException iOException, boolean z10) {
            if (r(i10, bVar)) {
                this.f6844b.i(hVar, kVar, iOException, z10);
            }
        }

        @Override // u9.t
        public final void H(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar) {
            if (r(i10, bVar)) {
                this.f6844b.d(hVar, kVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void I(int i10, u9.n.b bVar, int i11) {
            if (r(i10, bVar)) {
                this.f6845c.d(i11);
            }
        }

        @Override // u9.t
        public final void q(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar) {
            if (r(i10, bVar)) {
                this.f6844b.k(hVar, kVar);
            }
        }

        public final boolean r(int i10, u9.n.b bVar) {
            c cVar = this.f6843a;
            u9.n.b bVarB = null;
            if (bVar != null) {
                for (int i11 = 0; i11 < cVar.f6851c.size(); i11++) {
                    if (((u9.n.b) cVar.f6851c.get(i11)).d == bVar.d) {
                        Object obj = cVar.f6850b;
                        int i12 = com.google.android.exoplayer2.a.f5791e;
                        bVarB = bVar.b(Pair.create(obj, bVar.f16603a));
                        break;
                    }
                }
                if (bVarB == null) {
                    return false;
                }
            }
            int i13 = i10 + cVar.d;
            u9.t.a aVar = this.f6844b;
            int i14 = aVar.f16625a;
            v0 v0Var = v0.this;
            if (i14 != i13 || !ka.z.a(aVar.f16626b, bVarB)) {
                this.f6844b = new u9.t.a(v0Var.f6836f.f16627c, i13, bVarB);
            }
            com.google.android.exoplayer2.drm.c.a aVar2 = this.f6845c;
            if (aVar2.f6062a == i13 && ka.z.a(aVar2.f6063b, bVarB)) {
                return true;
            }
            this.f6845c = new com.google.android.exoplayer2.drm.c.a(v0Var.f6837g.f6064c, i13, bVarB);
            return true;
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final /* synthetic */ void u() {
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void w(int i10, u9.n.b bVar) {
            if (r(i10, bVar)) {
                this.f6845c.b();
            }
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void x(int i10, u9.n.b bVar) {
            if (r(i10, bVar)) {
                this.f6845c.f();
            }
        }

        @Override // com.google.android.exoplayer2.drm.c
        public final void z(int i10, u9.n.b bVar) {
            if (r(i10, bVar)) {
                this.f6845c.c();
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u9.n f6846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u9.n.c f6847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f6848c;

        public b(u9.j jVar, u0 u0Var, a aVar) {
            this.f6846a = jVar;
            this.f6847b = u0Var;
            this.f6848c = aVar;
        }
    }

    public static final class c implements t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u9.j f6849a;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f6852e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f6851c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f6850b = new Object();

        public c(u9.n nVar, boolean z10) {
            this.f6849a = new u9.j(nVar, z10);
        }

        @Override // com.google.android.exoplayer2.t0
        public final Object a() {
            return this.f6850b;
        }

        @Override // com.google.android.exoplayer2.t0
        public final l1 b() {
            return this.f6849a.f16589o;
        }
    }

    public interface d {
    }

    public v0(d dVar, u8.a aVar, Handler handler, u8.x xVar) {
        this.f6832a = xVar;
        this.f6835e = dVar;
        u9.t.a aVar2 = new u9.t.a();
        this.f6836f = aVar2;
        com.google.android.exoplayer2.drm.c.a aVar3 = new com.google.android.exoplayer2.drm.c.a();
        this.f6837g = aVar3;
        this.f6838h = new HashMap<>();
        this.f6839i = new HashSet();
        aVar.getClass();
        aVar2.f16627c.add(new u9.t.a.C0204a(handler, aVar));
        aVar3.f6064c.add(new com.google.android.exoplayer2.drm.c.a.C0059a(handler, aVar));
    }

    public final l1 a(int i10, List<c> list, u9.b0 b0Var) {
        if (!list.isEmpty()) {
            this.f6840j = b0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                ArrayList arrayList = this.f6833b;
                if (i11 > 0) {
                    c cVar2 = (c) arrayList.get(i11 - 1);
                    cVar.d = cVar2.f6849a.f16589o.o() + cVar2.d;
                } else {
                    cVar.d = 0;
                }
                cVar.f6852e = false;
                cVar.f6851c.clear();
                int iO = cVar.f6849a.f16589o.o();
                for (int i12 = i11; i12 < arrayList.size(); i12++) {
                    ((c) arrayList.get(i12)).d += iO;
                }
                arrayList.add(i11, cVar);
                this.d.put(cVar.f6850b, cVar);
                if (this.f6841k) {
                    e(cVar);
                    if (this.f6834c.isEmpty()) {
                        this.f6839i.add(cVar);
                    } else {
                        b bVar = this.f6838h.get(cVar);
                        if (bVar != null) {
                            bVar.f6846a.m(bVar.f6847b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final l1 b() {
        ArrayList arrayList = this.f6833b;
        if (arrayList.isEmpty()) {
            return l1.f6245a;
        }
        int iO = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c cVar = (c) arrayList.get(i10);
            cVar.d = iO;
            iO += cVar.f6849a.f16589o.o();
        }
        return new b1(arrayList, this.f6840j);
    }

    public final void c() {
        Iterator it = this.f6839i.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f6851c.isEmpty()) {
                b bVar = this.f6838h.get(cVar);
                if (bVar != null) {
                    bVar.f6846a.m(bVar.f6847b);
                }
                it.remove();
            }
        }
    }

    public final void d(c cVar) {
        if (cVar.f6852e && cVar.f6851c.isEmpty()) {
            b bVarRemove = this.f6838h.remove(cVar);
            bVarRemove.getClass();
            u9.n.c cVar2 = bVarRemove.f6847b;
            u9.n nVar = bVarRemove.f6846a;
            nVar.l(cVar2);
            a aVar = bVarRemove.f6848c;
            nVar.i(aVar);
            nVar.e(aVar);
            this.f6839i.remove(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.exoplayer2.u0, u9.n$c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(c cVar) {
        u9.j jVar = cVar.f6849a;
        ?? r3 = new u9.n.c() { // from class: com.google.android.exoplayer2.u0
            @Override // u9.n.c
            public final void a(l1 l1Var) {
                ((h0) this.f6764a.f6835e).f6114h.i(22);
            }
        };
        a aVar = new a(cVar);
        this.f6838h.put(cVar, new b(jVar, r3, aVar));
        int i10 = ka.z.f13456a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        jVar.b(new Handler(looperMyLooper, null), aVar);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        jVar.d(new Handler(looperMyLooper2, null), aVar);
        jVar.n(r3, this.f6842l, this.f6832a);
    }

    public final void f(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            ArrayList arrayList = this.f6833b;
            c cVar = (c) arrayList.remove(i12);
            this.d.remove(cVar.f6850b);
            int i13 = -cVar.f6849a.f16589o.o();
            for (int i14 = i12; i14 < arrayList.size(); i14++) {
                ((c) arrayList.get(i14)).d += i13;
            }
            cVar.f6852e = true;
            if (this.f6841k) {
                d(cVar);
            }
        }
    }
}
