package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d<E> extends AbstractCollection<E> implements y<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    public transient Set<E> f8352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    public transient Set<y.a<E>> f8353b;

    public class a extends Multisets.b<E> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<E> iterator() {
            return d.this.elementIterator();
        }
    }

    public class b extends Multisets.c<E> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<y.a<E>> iterator() {
            return d.this.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return d.this.distinctElements();
        }
    }

    public int add(E e4, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e4) {
        add(e4, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        if (!(collection instanceof y)) {
            if (collection.isEmpty()) {
                return false;
            }
            return Iterators.a(this, collection.iterator());
        }
        y yVar = (y) collection;
        if (yVar instanceof AbstractMapBasedMultiset) {
            AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) yVar;
            if (abstractMapBasedMultiset.isEmpty()) {
                return false;
            }
            abstractMapBasedMultiset.addTo(this);
        } else {
            if (yVar.isEmpty()) {
                return false;
            }
            for (y.a<E> aVar : yVar.entrySet()) {
                add(aVar.getElement(), aVar.getCount());
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    public Set<E> createElementSet() {
        return new a();
    }

    public Set<y.a<E>> createEntrySet() {
        return new b();
    }

    public abstract int distinctElements();

    abstract Iterator<E> elementIterator();

    @Override // com.google.common.collect.y
    public Set<E> elementSet() {
        Set<E> set = this.f8352a;
        if (set != null) {
            return set;
        }
        Set<E> setCreateElementSet = createElementSet();
        this.f8352a = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator<y.a<E>> entryIterator();

    @Override // com.google.common.collect.y
    public Set<y.a<E>> entrySet() {
        Set<y.a<E>> set = this.f8353b;
        if (set != null) {
            return set;
        }
        Set<y.a<E>> setCreateEntrySet = createEntrySet();
        this.f8353b = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection
    public final boolean equals(@CheckForNull Object obj) {
        return Multisets.a(this, obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    public int remove(@CheckForNull Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y
    public final boolean remove(@CheckForNull Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof y) {
            collection = ((y) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof y) {
            collection = ((y) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public int setCount(E e4, int i10) {
        rb.a.j(i10, "count");
        int iCount = count(e4);
        int i11 = i10 - iCount;
        if (i11 > 0) {
            add(e4, i11);
        } else if (i11 < 0) {
            remove(e4, -i11);
        }
        return iCount;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public boolean setCount(E e4, int i10, int i11) {
        rb.a.j(i10, "oldCount");
        rb.a.j(i11, "newCount");
        if (count(e4) != i10) {
            return false;
        }
        setCount(e4, i11);
        return true;
    }
}
