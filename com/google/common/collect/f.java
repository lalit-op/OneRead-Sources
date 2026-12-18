package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class f<E> extends AbstractCollection<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection<E> f8358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.base.g<? super E> f8359b;

    public f(Collection<E> collection, com.google.common.base.g<? super E> gVar) {
        this.f8358a = collection;
        this.f8359b = gVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e4) {
        com.google.common.base.f.d(this.f8359b.apply(e4));
        return this.f8358a.add(e4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            com.google.common.base.f.d(this.f8359b.apply(it.next()));
        }
        return this.f8358a.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        Collection<E> collection = this.f8358a;
        boolean z10 = collection instanceof RandomAccess;
        com.google.common.base.g<? super E> gVar = this.f8359b;
        if (!z10 || !(collection instanceof List)) {
            Iterator<T> it = collection.iterator();
            gVar.getClass();
            while (it.hasNext()) {
                if (gVar.apply((Object) it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) collection;
        gVar.getClass();
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            defpackage.a aVar = (Object) list.get(i10);
            if (!gVar.apply(aVar)) {
                if (i10 > i11) {
                    try {
                        list.set(i11, aVar);
                    } catch (IllegalArgumentException | UnsupportedOperationException unused) {
                        int size = list.size();
                        while (true) {
                            size--;
                            if (size <= i10) {
                                break;
                            } else if (gVar.apply((Object) list.get(size))) {
                                list.remove(size);
                            }
                        }
                        while (true) {
                            i10--;
                            if (i10 < i11) {
                                return;
                            } else {
                                list.remove(i10);
                            }
                        }
                    }
                }
                i11++;
            }
            i10++;
        }
        list.subList(i11, list.size()).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        boolean zContains;
        Collection<E> collection = this.f8358a;
        collection.getClass();
        try {
            zContains = collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            zContains = false;
        }
        if (zContains) {
            return this.f8359b.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        Iterator<T> it = this.f8358a.iterator();
        com.google.common.base.g<? super E> gVar = this.f8359b;
        com.google.common.base.f.f(gVar, "predicate");
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (gVar.apply((Object) it.next())) {
                break;
            }
            i10++;
        }
        return true ^ (i10 != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it = this.f8358a.iterator();
        it.getClass();
        com.google.common.base.g<? super E> gVar = this.f8359b;
        gVar.getClass();
        return new n(it, gVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object obj) {
        return contains(obj) && this.f8358a.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        Iterator<E> it = this.f8358a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.f8359b.apply(next) && collection.contains(next)) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        Iterator<E> it = this.f8358a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.f8359b.apply(next) && !collection.contains(next)) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator<E> it = this.f8358a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f8359b.apply(it.next())) {
                i10++;
            }
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        Iterators.a(arrayList, it);
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        Iterators.a(arrayList, it);
        return (T[]) arrayList.toArray(tArr);
    }
}
