package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h0<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator<? extends F> f8367a;

    public h0(Iterator<? extends F> it) {
        it.getClass();
        this.f8367a = it;
    }

    public abstract T a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8367a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f8367a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f8367a.remove();
    }
}
