package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class RegularImmutableList<E> extends ImmutableList<E> {
    static final ImmutableList<Object> EMPTY = new RegularImmutableList(new Object[0], 0);
    final transient Object[] array;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f8329c;

    public RegularImmutableList(Object[] objArr, int i10) {
        this.array = objArr;
        this.f8329c = i10;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i10) {
        Object[] objArr2 = this.array;
        int i11 = this.f8329c;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // java.util.List
    public E get(int i10) {
        com.google.common.base.f.e(i10, this.f8329c);
        E e4 = (E) this.array[i10];
        Objects.requireNonNull(e4);
        return e4;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.array;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.f8329c;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8329c;
    }
}
