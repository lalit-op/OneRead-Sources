package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY = new RegularImmutableMultiset<>(new z());
    final transient z<E> contents;
    public final transient int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @CheckForNull
    public transient ImmutableSet<E> f8338e;

    public final class ElementSet extends IndexedImmutableSet<E> {
        public ElementSet(a aVar) {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public E get(int i10) {
            z<E> zVar = RegularImmutableMultiset.this.contents;
            com.google.common.base.f.e(i10, zVar.f8379c);
            return (E) zVar.f8377a[i10];
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.contents.f8379c;
        }
    }

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(y<? extends Object> yVar) {
            int size = yVar.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i10 = 0;
            for (y.a<? extends Object> aVar : yVar.entrySet()) {
                this.elements[i10] = aVar.getElement();
                this.counts[i10] = aVar.getCount();
                i10++;
            }
        }

        public Object readResolve() {
            z zVar = new z(this.elements.length);
            int i10 = 0;
            boolean z10 = false;
            while (true) {
                Object[] objArr = this.elements;
                if (i10 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i10];
                int i11 = this.counts[i10];
                Objects.requireNonNull(zVar);
                if (i11 != 0) {
                    if (z10) {
                        zVar = new z(zVar);
                    }
                    obj.getClass();
                    zVar.f(zVar.b(obj) + i11, obj);
                    z10 = false;
                }
                i10++;
            }
            Objects.requireNonNull(zVar);
            return zVar.f8379c == 0 ? ImmutableMultiset.of() : new RegularImmutableMultiset(zVar);
        }
    }

    public RegularImmutableMultiset(z<E> zVar) {
        this.contents = zVar;
        long jC = 0;
        for (int i10 = 0; i10 < zVar.f8379c; i10++) {
            jC += (long) zVar.c(i10);
        }
        this.d = Ints.J(jC);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.y
    public int count(@CheckForNull Object obj) {
        return this.contents.b(obj);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.y
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.f8338e;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet(null);
        this.f8338e = elementSet;
        return elementSet;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public y.a<E> getEntry(int i10) {
        z<E> zVar = this.contents;
        com.google.common.base.f.e(i10, zVar.f8379c);
        return new z.a(i10);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y
    public int size() {
        return this.d;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}
