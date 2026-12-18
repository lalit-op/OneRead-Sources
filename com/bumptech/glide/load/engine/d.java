package com.bumptech.glide.load.engine;

import c7.j;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import g7.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5457a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5458b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.g f5459c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class<?> f5462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DecodeJob.e f5463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a7.e f5464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map<Class<?>, a7.h<?>> f5465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Class<Transcode> f5466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a7.b f5469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Priority f5470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c7.f f5471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5473r;

    public final ArrayList a() {
        boolean z10 = this.f5468m;
        ArrayList arrayList = this.f5458b;
        if (!z10) {
            this.f5468m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i10 = 0; i10 < size; i10++) {
                n.a aVar = (n.a) arrayListB.get(i10);
                if (!arrayList.contains(aVar.f11514a)) {
                    arrayList.add(aVar.f11514a);
                }
                int i11 = 0;
                while (true) {
                    List<a7.b> list = aVar.f11515b;
                    if (i11 < list.size()) {
                        if (!arrayList.contains(list.get(i11))) {
                            arrayList.add(list.get(i11));
                        }
                        i11++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z10 = this.f5467l;
        ArrayList arrayList = this.f5457a;
        if (!z10) {
            this.f5467l = true;
            arrayList.clear();
            List listG = this.f5459c.f5351b.g(this.d);
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                n.a aVarB = ((n) listG.get(i10)).b(this.d, this.f5460e, this.f5461f, this.f5464i);
                if (aVarB != null) {
                    arrayList.add(aVarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final <Data> j<Data, ?, Transcode> c(Class<Data> cls) {
        j<Data, ?, Transcode> jVar;
        Registry registry = this.f5459c.f5351b;
        Class<?> cls2 = this.f5462g;
        Class cls3 = this.f5466k;
        r7.b bVar = registry.f5338i;
        w7.i andSet = bVar.f15762b.getAndSet(null);
        if (andSet == null) {
            andSet = new w7.i();
        }
        andSet.f17573a = cls;
        andSet.f17574b = cls2;
        andSet.f17575c = cls3;
        synchronized (bVar.f15761a) {
            jVar = (j) bVar.f15761a.getOrDefault(andSet, null);
        }
        bVar.f15762b.set(andSet);
        registry.f5338i.getClass();
        if (r7.b.f15760c.equals(jVar)) {
            return null;
        }
        if (jVar != null) {
            return jVar;
        }
        ArrayList arrayListE = registry.e(cls, cls2, cls3);
        j<Data, ?, Transcode> jVar2 = arrayListE.isEmpty() ? null : new j<>(cls, cls2, cls3, arrayListE, registry.f5339j);
        registry.f5338i.a(cls, cls2, cls3, jVar2);
        return jVar2;
    }

    public final <X> a7.a<X> d(X x) {
        a7.a<X> aVar;
        r7.a aVar2 = this.f5459c.f5351b.f5332b;
        Class<?> cls = x.getClass();
        synchronized (aVar2) {
            for (r7.a.C0187a c0187a : aVar2.f15757a) {
                if (c0187a.f15758a.isAssignableFrom(cls)) {
                    aVar = (a7.a<X>) c0187a.f15759b;
                }
            }
            aVar = null;
        }
        if (aVar != null) {
            return aVar;
        }
        throw new Registry.NoSourceEncoderAvailableException(x.getClass());
    }

    public final <Z> a7.h<Z> e(Class<Z> cls) {
        a7.h<Z> hVar = (a7.h) this.f5465j.get(cls);
        if (hVar == null) {
            for (Map.Entry<Class<?>, a7.h<?>> entry : this.f5465j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    hVar = (a7.h) entry.getValue();
                    break;
                }
            }
        }
        if (hVar != null) {
            return hVar;
        }
        if (!this.f5465j.isEmpty() || !this.f5472q) {
            return i7.d.f12396b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
