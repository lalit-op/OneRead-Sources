package qd;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<r<?>> f15638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<r<?>> f15639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<r<?>> f15640c;
    public final Set<r<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f15641e;

    public static class a implements ke.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ke.c f15642a;

        public a(ke.c cVar) {
            this.f15642a = cVar;
        }
    }

    public s(c cVar, k kVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (m mVar : cVar.f15594c) {
            int i10 = mVar.f15624c;
            boolean z10 = i10 == 0;
            int i11 = mVar.f15623b;
            r<?> rVar = mVar.f15622a;
            if (z10) {
                if (i11 == 2) {
                    hashSet4.add(rVar);
                } else {
                    hashSet.add(rVar);
                }
            } else if (i10 == 2) {
                hashSet3.add(rVar);
            } else if (i11 == 2) {
                hashSet5.add(rVar);
            } else {
                hashSet2.add(rVar);
            }
        }
        if (!cVar.f15597g.isEmpty()) {
            hashSet.add(r.a(ke.c.class));
        }
        this.f15638a = Collections.unmodifiableSet(hashSet);
        this.f15639b = Collections.unmodifiableSet(hashSet2);
        this.f15640c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        Collections.unmodifiableSet(hashSet5);
        this.f15641e = kVar;
    }

    @Override // qd.d
    public final <T> T a(Class<T> cls) {
        if (!this.f15638a.contains(r.a(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.f15641e.a(cls);
        return !cls.equals(ke.c.class) ? t : (T) new a((ke.c) t);
    }

    @Override // qd.d
    public final <T> T b(r<T> rVar) {
        if (this.f15638a.contains(rVar)) {
            return (T) this.f15641e.b(rVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", rVar));
    }

    @Override // qd.d
    public final <T> me.a<T> c(r<T> rVar) {
        if (this.f15640c.contains(rVar)) {
            return this.f15641e.c(rVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", rVar));
    }

    @Override // qd.d
    public final <T> me.b<T> d(Class<T> cls) {
        return e(r.a(cls));
    }

    @Override // qd.d
    public final <T> me.b<T> e(r<T> rVar) {
        if (this.f15639b.contains(rVar)) {
            return this.f15641e.e(rVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", rVar));
    }

    @Override // qd.d
    public final <T> Set<T> f(r<T> rVar) {
        if (this.d.contains(rVar)) {
            return this.f15641e.f(rVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", rVar));
    }

    public final <T> me.a<T> g(Class<T> cls) {
        return c(r.a(cls));
    }

    public final Set h(Class cls) {
        return f(r.a(cls));
    }
}
