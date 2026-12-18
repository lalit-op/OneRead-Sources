package yd;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class c0<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<E> f19443a;

    public c0(List<E> list) {
        this.f19443a = Collections.unmodifiableList(list);
    }

    @Override // java.util.List
    public final void add(int i10, E e4) {
        this.f19443a.add(i10, e4);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(E e4) {
        return this.f19443a.add(e4);
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        return this.f19443a.addAll(i10, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        return this.f19443a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f19443a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19443a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return this.f19443a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        return this.f19443a.equals(obj);
    }

    @Override // java.util.List
    public final E get(int i10) {
        return this.f19443a.get(i10);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.f19443a.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f19443a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f19443a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return this.f19443a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.f19443a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator() {
        return this.f19443a.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<E> listIterator(int i10) {
        return this.f19443a.listIterator(i10);
    }

    @Override // java.util.List
    public final E remove(int i10) {
        return this.f19443a.remove(i10);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f19443a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return this.f19443a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return this.f19443a.retainAll(collection);
    }

    @Override // java.util.List
    public final E set(int i10, E e4) {
        return this.f19443a.set(i10, e4);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f19443a.size();
    }

    @Override // java.util.List
    public final List<E> subList(int i10, int i11) {
        return this.f19443a.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.f19443a.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) this.f19443a.toArray(tArr);
    }
}
