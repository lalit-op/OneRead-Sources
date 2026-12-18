package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements y<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    public transient ImmutableList<E> f8262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    public transient ImmutableSet<y.a<E>> f8263c;

    public final class EntrySet extends IndexedImmutableSet<y.a<E>> {
        private static final long serialVersionUID = 0;

        public EntrySet(a aVar) {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof y.a)) {
                return false;
            }
            y.a aVar = (y.a) obj;
            return aVar.getCount() > 0 && ImmutableMultiset.this.count(aVar.getElement()) == aVar.getCount();
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public y.a<E> get(int i10) {
            return ImmutableMultiset.this.getEntry(i10);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }
    }

    public static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    public class a extends i0<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        public E f8265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Iterator f8266c;

        public a(i0 i0Var) {
            this.f8266c = i0Var;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8264a > 0 || this.f8266c.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (this.f8264a <= 0) {
                y.a aVar = (y.a) this.f8266c.next();
                this.f8265b = (E) aVar.getElement();
                this.f8264a = aVar.getCount();
            }
            this.f8264a--;
            E e4 = this.f8265b;
            Objects.requireNonNull(e4);
            return e4;
        }
    }

    public static class b<E> extends ImmutableCollection.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        public z<E> f8267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8268b = false;

        public b(int i10) {
            this.f8267a = new z<>(i10);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b<E> a(E e4) {
            return e(1, e4);
        }

        public b<E> d(E... eArr) {
            for (E e4 : eArr) {
                a(e4);
            }
            return this;
        }

        public b e(int i10, Object obj) {
            Objects.requireNonNull(this.f8267a);
            if (i10 == 0) {
                return this;
            }
            if (this.f8268b) {
                this.f8267a = new z<>(this.f8267a);
            }
            this.f8268b = false;
            obj.getClass();
            z<E> zVar = this.f8267a;
            zVar.f(zVar.b(obj) + i10, obj);
            return this;
        }

        public ImmutableMultiset<E> f() {
            Objects.requireNonNull(this.f8267a);
            if (this.f8267a.f8379c == 0) {
                return ImmutableMultiset.of();
            }
            this.f8268b = true;
            return new RegularImmutableMultiset(this.f8267a);
        }
    }

    public static <E> ImmutableMultiset<E> a(E... eArr) {
        b bVar = new b(4);
        bVar.d(eArr);
        return bVar.f();
    }

    public static <E> b<E> builder() {
        return new b<>(4);
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends y.a<? extends E>> collection) {
        E element;
        int count;
        z zVar = new z(collection.size());
        Iterator<? extends y.a<? extends E>> it = collection.iterator();
        loop0: while (true) {
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                y.a<? extends E> next = it.next();
                element = next.getElement();
                count = next.getCount();
                Objects.requireNonNull(zVar);
            } while (count == 0);
            if (0 != 0) {
                zVar = new z(zVar);
            }
            element.getClass();
            zVar.f(zVar.b(element) + count, element);
        }
        Objects.requireNonNull(zVar);
        return zVar.f8379c == 0 ? of() : new RegularImmutableMultiset(zVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0070 -> B:23:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0045
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static <E> com.google.common.collect.ImmutableMultiset<E> copyOf(java.lang.Iterable<? extends E> r5) {
        /*
            boolean r0 = r5 instanceof com.google.common.collect.ImmutableMultiset
            if (r0 == 0) goto Le
            r0 = r5
            com.google.common.collect.ImmutableMultiset r0 = (com.google.common.collect.ImmutableMultiset) r0
            boolean r1 = r0.isPartialView()
            if (r1 != 0) goto Le
            return r0
        Le:
            com.google.common.collect.ImmutableMultiset$b r0 = new com.google.common.collect.ImmutableMultiset$b
            boolean r1 = r5 instanceof com.google.common.collect.y
            if (r1 == 0) goto L20
            r2 = r5
            com.google.common.collect.y r2 = (com.google.common.collect.y) r2
            java.util.Set r2 = r2.elementSet()
            int r2 = r2.size()
            goto L22
        L20:
            r2 = 11
        L22:
            r0.<init>(r2)
            com.google.common.collect.z<E> r2 = r0.f8267a
            java.util.Objects.requireNonNull(r2)
            if (r1 == 0) goto La6
            com.google.common.collect.y r5 = (com.google.common.collect.y) r5
            boolean r1 = r5 instanceof com.google.common.collect.RegularImmutableMultiset
            if (r1 == 0) goto L38
            r1 = r5
            com.google.common.collect.RegularImmutableMultiset r1 = (com.google.common.collect.RegularImmutableMultiset) r1
            com.google.common.collect.z<E> r1 = r1.contents
            goto L43
        L38:
            boolean r1 = r5 instanceof com.google.common.collect.AbstractMapBasedMultiset
            if (r1 == 0) goto L42
            r1 = r5
            com.google.common.collect.AbstractMapBasedMultiset r1 = (com.google.common.collect.AbstractMapBasedMultiset) r1
            com.google.common.collect.z<E> r1 = r1.backingMap
            goto L43
        L42:
            r1 = 0
        L43:
            if (r1 == 0) goto L73
            com.google.common.collect.z<E> r5 = r0.f8267a
            int r2 = r5.f8379c
            int r3 = r1.f8379c
            int r2 = java.lang.Math.max(r2, r3)
            r5.a(r2)
            int r5 = r1.f8379c
            r2 = -1
            if (r5 != 0) goto L59
        L57:
            r5 = -1
            goto L5a
        L59:
            r5 = 0
        L5a:
            if (r5 < 0) goto Lb8
            int r3 = r1.f8379c
            com.google.common.base.f.e(r5, r3)
            java.lang.Object[] r3 = r1.f8377a
            r3 = r3[r5]
            int r4 = r1.c(r5)
            r0.e(r4, r3)
            int r5 = r5 + 1
            int r3 = r1.f8379c
            if (r5 >= r3) goto L57
            goto L5a
        L73:
            java.util.Set r1 = r5.entrySet()
            com.google.common.collect.z<E> r2 = r0.f8267a
            int r3 = r2.f8379c
            int r1 = r1.size()
            int r1 = java.lang.Math.max(r3, r1)
            r2.a(r1)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L8e:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lb8
            java.lang.Object r1 = r5.next()
            com.google.common.collect.y$a r1 = (com.google.common.collect.y.a) r1
            java.lang.Object r2 = r1.getElement()
            int r1 = r1.getCount()
            r0.e(r1, r2)
            goto L8e
        La6:
            java.util.Iterator r5 = r5.iterator()
        Laa:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lb8
            java.lang.Object r1 = r5.next()
            r0.a(r1)
            goto Laa
        Lb8:
            com.google.common.collect.ImmutableMultiset r5 = r0.f()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.ImmutableMultiset.copyOf(java.lang.Iterable):com.google.common.collect.ImmutableMultiset");
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return a(eArr);
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public static <E> ImmutableMultiset<E> of(E e4) {
        return a(e4);
    }

    public static <E> ImmutableMultiset<E> of(E e4, E e10) {
        return a(e4, e10);
    }

    public static <E> ImmutableMultiset<E> of(E e4, E e10, E e11) {
        return a(e4, e10, e11);
    }

    public static <E> ImmutableMultiset<E> of(E e4, E e10, E e11, E e12) {
        return a(e4, e10, e11, e12);
    }

    public static <E> ImmutableMultiset<E> of(E e4, E e10, E e11, E e12, E e13) {
        return a(e4, e10, e11, e12, e13);
    }

    public static <E> ImmutableMultiset<E> of(E e4, E e10, E e11, E e12, E e13, E e14, E... eArr) {
        b bVar = new b(4);
        bVar.e(1, e4);
        return bVar.a(e10).a(e11).a(e12).a(e13).a(e14).d(eArr).f();
    }

    @Override // com.google.common.collect.y
    @Deprecated
    public final int add(E e4, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.f8262b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.f8262b = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i10) {
        i0<y.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            y.a<E> next = it.next();
            Arrays.fill(objArr, i10, next.getCount() + i10, next.getElement());
            i10 += next.getCount();
        }
        return i10;
    }

    public abstract /* synthetic */ int count(@CheckForNull Object obj);

    public abstract ImmutableSet<E> elementSet();

    @Override // com.google.common.collect.y
    public ImmutableSet<y.a<E>> entrySet() {
        ImmutableSet<y.a<E>> immutableSetOf = this.f8263c;
        if (immutableSetOf == null) {
            immutableSetOf = isEmpty() ? ImmutableSet.of() : new EntrySet(null);
            this.f8263c = immutableSetOf;
        }
        return immutableSetOf;
    }

    @Override // java.util.Collection
    public boolean equals(@CheckForNull Object obj) {
        return Multisets.a(this, obj);
    }

    public abstract y.a<E> getEntry(int i10);

    @Override // java.util.Collection
    public int hashCode() {
        return e0.c(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i0<E> iterator() {
        return new a(entrySet().iterator());
    }

    @Override // com.google.common.collect.y
    @Deprecated
    public final int remove(@CheckForNull Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.y
    @Deprecated
    public final int setCount(E e4, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.y
    @Deprecated
    public final boolean setCount(E e4, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        b bVar = new b(4);
        while (it.hasNext()) {
            bVar.a(it.next());
        }
        return bVar.f();
    }
}
