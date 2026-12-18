package g7;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f11529e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f11530f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f11532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f11533c;
    public final m4.d<List<Throwable>> d;

    public static class a implements n<Object, Object> {
        @Override // g7.n
        public final boolean a(Object obj) {
            return false;
        }

        @Override // g7.n
        public final n.a<Object> b(Object obj, int i10, int i11, a7.e eVar) {
            return null;
        }
    }

    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Model> f11534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<Data> f11535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final o<? extends Model, ? extends Data> f11536c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.f11534a = cls;
            this.f11535b = cls2;
            this.f11536c = oVar;
        }
    }

    public static class c {
    }

    public r(x7.a.c cVar) {
        c cVar2 = f11529e;
        this.f11531a = new ArrayList();
        this.f11533c = new HashSet();
        this.d = cVar;
        this.f11532b = cVar2;
    }

    public final synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        b bVar = new b(cls, cls2, oVar);
        ArrayList arrayList = this.f11531a;
        arrayList.add(arrayList.size(), bVar);
    }

    public final <Model, Data> n<Model, Data> b(b<?, ?> bVar) {
        n<Model, Data> nVar = (n<Model, Data>) bVar.f11536c.b(this);
        a.m.q(nVar);
        return nVar;
    }

    public final synchronized <Model, Data> n<Model, Data> c(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f11531a.iterator();
            boolean z10 = false;
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                b<?, ?> bVar = (b) it.next();
                if (this.f11533c.contains(bVar)) {
                    z10 = true;
                } else {
                    if (!bVar.f11534a.isAssignableFrom(cls) || !bVar.f11535b.isAssignableFrom(cls2)) {
                        z11 = false;
                    }
                    if (z11) {
                        this.f11533c.add(bVar);
                        arrayList.add(b(bVar));
                        this.f11533c.remove(bVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f11532b;
                m4.d<List<Throwable>> dVar = this.d;
                cVar.getClass();
                return new q(arrayList, dVar);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f11530f;
        } catch (Throwable th2) {
            this.f11533c.clear();
            throw th2;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f11531a) {
                if (!this.f11533c.contains(bVar) && bVar.f11534a.isAssignableFrom((Class<?>) cls)) {
                    this.f11533c.add(bVar);
                    n nVarB = bVar.f11536c.b(this);
                    a.m.q(nVarB);
                    arrayList.add(nVarB);
                    this.f11533c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.f11533c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList e(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f11531a) {
            if (!arrayList.contains(bVar.f11535b) && bVar.f11534a.isAssignableFrom((Class<?>) cls)) {
                arrayList.add(bVar.f11535b);
            }
        }
        return arrayList;
    }
}
