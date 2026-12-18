package rh;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<c<T>> f15886a;

    public a(h hVar) {
        this.f15886a = new AtomicReference<>(hVar);
    }

    @Override // rh.c
    public final Iterator<T> iterator() {
        c<T> andSet = this.f15886a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
