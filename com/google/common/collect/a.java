package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<E> extends j0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8343b;

    public a(int i10, int i11) {
        com.google.common.base.f.g(i11, i10);
        this.f8342a = i10;
        this.f8343b = i11;
    }

    public abstract E a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f8343b < this.f8342a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f8343b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f8343b;
        this.f8343b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f8343b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f8343b - 1;
        this.f8343b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f8343b - 1;
    }
}
