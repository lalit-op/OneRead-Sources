package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    static final int MAX_TABLE_SIZE = 1073741824;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RetainedWith
    @CheckForNull
    public transient ImmutableList<E> f8269b;

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }
    }

    public static class a<E> extends ImmutableCollection.a<E> {

        @CheckForNull
        public Object[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f8270e;

        public a() {
            super(4);
        }

        public a(int i10) {
            super(i10);
            this.d = new Object[ImmutableSet.chooseTableSize(i10)];
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e4) {
            e4.getClass();
            if (this.d != null) {
                int iChooseTableSize = ImmutableSet.chooseTableSize(this.f8239b);
                Object[] objArr = this.d;
                if (iChooseTableSize <= objArr.length) {
                    int length = objArr.length - 1;
                    int iHashCode = e4.hashCode();
                    int iA = l.a(iHashCode);
                    while (true) {
                        int i10 = iA & length;
                        Object[] objArr2 = this.d;
                        Object obj = objArr2[i10];
                        if (obj == null) {
                            objArr2[i10] = e4;
                            this.f8270e += iHashCode;
                            c(e4);
                            break;
                        }
                        if (obj.equals(e4)) {
                            break;
                        }
                        iA = i10 + 1;
                    }
                    return this;
                }
            }
            this.d = null;
            c(e4);
            return this;
        }

        public a<E> g(Iterator<? extends E> it) {
            it.getClass();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public ImmutableSet<E> h() {
            ImmutableSet<E> immutableSetA;
            int i10 = this.f8239b;
            if (i10 == 0) {
                return ImmutableSet.of();
            }
            if (i10 == 1) {
                Object obj = this.f8238a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.of(obj);
            }
            if (this.d == null || ImmutableSet.chooseTableSize(i10) != this.d.length) {
                immutableSetA = ImmutableSet.a(this.f8239b, this.f8238a);
                this.f8239b = immutableSetA.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.access$000(this.f8239b, this.f8238a.length) ? Arrays.copyOf(this.f8238a, this.f8239b) : this.f8238a;
                int i11 = this.f8270e;
                Object[] objArr = this.d;
                immutableSetA = new RegularImmutableSet<>(objArrCopyOf, i11, objArr, objArr.length - 1, this.f8239b);
            }
            this.f8240c = true;
            this.d = null;
            return immutableSetA;
        }
    }

    public static <E> ImmutableSet<E> a(int i10, Object... objArr) {
        if (i10 == 0) {
            return of();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(i10);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i11 = iChooseTableSize - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(alldocumentreader.office.viewer.filereader.utils.d.a(20, "at index ", i14));
            }
            int iHashCode = obj2.hashCode();
            int iA = l.a(iHashCode);
            while (true) {
                int i15 = iA & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new SingletonImmutableSet(obj4);
        }
        if (chooseTableSize(i13) < iChooseTableSize / 2) {
            return a(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new RegularImmutableSet(objArr, i12, objArr2, i11, i13);
    }

    public static boolean access$000(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    public static <E> a<E> builder() {
        return new a<>();
    }

    public static <E> a<E> builderWithExpectedSize(int i10) {
        rb.a.j(i10, "expectedSize");
        return new a<>(i10);
    }

    public static int chooseTableSize(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            com.google.common.base.f.c("collection too large", iMax < MAX_TABLE_SIZE);
            return MAX_TABLE_SIZE;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? copyOf((Collection) iterable) : copyOf(iterable.iterator());
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return a(array.length, array);
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        a aVar = new a();
        aVar.a(next);
        aVar.g(it);
        return aVar.h();
    }

    public static <E> ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? a(eArr.length, (Object[]) eArr.clone()) : of((Object) eArr[0]);
        }
        return of();
    }

    public static <E> ImmutableSet<E> of() {
        return RegularImmutableSet.EMPTY;
    }

    public static <E> ImmutableSet<E> of(E e4) {
        return new SingletonImmutableSet(e4);
    }

    public static <E> ImmutableSet<E> of(E e4, E e10) {
        return a(2, e4, e10);
    }

    public static <E> ImmutableSet<E> of(E e4, E e10, E e11) {
        return a(3, e4, e10, e11);
    }

    public static <E> ImmutableSet<E> of(E e4, E e10, E e11, E e12) {
        return a(4, e4, e10, e11, e12);
    }

    public static <E> ImmutableSet<E> of(E e4, E e10, E e11, E e12, E e13) {
        return a(5, e4, e10, e11, e12, e13);
    }

    @SafeVarargs
    public static <E> ImmutableSet<E> of(E e4, E e10, E e11, E e12, E e13, E e14, E... eArr) {
        com.google.common.base.f.c("the total number of elements must fit in an int", eArr.length <= 2147483641);
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e4;
        objArr[1] = e10;
        objArr[2] = e11;
        objArr[3] = e12;
        objArr[4] = e13;
        objArr[5] = e14;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return a(length, objArr);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.f8269b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListCreateAsList = createAsList();
        this.f8269b = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    public ImmutableList<E> createAsList() {
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && isHashCodeFast() && ((ImmutableSet) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return e0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return e0.c(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract i0<E> iterator();

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }
}
