package qd;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class p<T> implements me.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set<T> f15632b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set<me.b<T>> f15631a = Collections.newSetFromMap(new ConcurrentHashMap());

    public p(Collection<me.b<T>> collection) {
        this.f15631a.addAll(collection);
    }

    public final synchronized void a() {
        Iterator<me.b<T>> it = this.f15631a.iterator();
        while (it.hasNext()) {
            this.f15632b.add(it.next().get());
        }
        this.f15631a = null;
    }

    @Override // me.b
    public final Object get() {
        if (this.f15632b == null) {
            synchronized (this) {
                if (this.f15632b == null) {
                    this.f15632b = Collections.newSetFromMap(new ConcurrentHashMap());
                    a();
                }
            }
        }
        return Collections.unmodifiableSet(this.f15632b);
    }
}
