package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements b0<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableSet<V> f8271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @RetainedWith
    @CheckForNull
    public transient ImmutableSetMultimap<V, K> f8272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @RetainedWith
    @CheckForNull
    public transient ImmutableSet<Map.Entry<K, V>> f8273h;

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Weak
        public final transient ImmutableSetMultimap<K, V> f8274c;

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.f8274c = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f8274c.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i0<Map.Entry<K, V>> iterator() {
            return this.f8274c.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f8274c.size();
        }
    }

    public static final class a<K, V> extends ImmutableMultimap.c<K, V> {
        @Override // com.google.common.collect.ImmutableMultimap.c
        public final Collection<V> a() {
            return CompactHashSet.create();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultimap.c
        public final ImmutableMultimap.c b(Object obj, Object obj2) {
            super.b(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public final void c(Map.Entry entry) {
            super.c(entry);
        }

        public final ImmutableSetMultimap<K, V> d() {
            return ImmutableSetMultimap.fromMapEntries(this.f8259a.entrySet(), null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e(Object obj, Object obj2) {
            super.b(obj, obj2);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a0.a<ImmutableSetMultimap> f8275a = a0.a(ImmutableSetMultimap.class, "emptySet");
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i10, @CheckForNull Comparator<? super V> comparator) {
        super(immutableMap, i10);
        this.f8271f = comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(s<? extends K, ? extends V> sVar) {
        sVar.getClass();
        if (sVar.isEmpty()) {
            return of();
        }
        if (sVar instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) sVar;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(sVar.asMap().entrySet(), null);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        Object[] objArrCopyOf = new Object[collection.size() * 2];
        int size = 0;
        int i10 = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            AbstractCollection abstractCollectionCopyOf = comparator == null ? ImmutableSet.copyOf((Collection) value) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) value);
            if (!abstractCollectionCopyOf.isEmpty()) {
                int i11 = (i10 + 1) * 2;
                if (i11 > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, ImmutableCollection.b.b(objArrCopyOf.length, i11));
                }
                rb.a.i(key, abstractCollectionCopyOf);
                objArrCopyOf[i10 * 2] = key;
                objArrCopyOf[(i10 * 2) + 1] = abstractCollectionCopyOf;
                i10++;
                size = abstractCollectionCopyOf.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(RegularImmutableMap.create(i10, objArrCopyOf), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        aVarBuilder.e(k12, v12);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        aVarBuilder.e(k12, v12);
        aVarBuilder.e(k13, v13);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        aVarBuilder.e(k12, v12);
        aVarBuilder.e(k13, v13);
        aVarBuilder.e(k14, v14);
        return aVarBuilder.d();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(alldocumentreader.office.viewer.filereader.utils.d.a(29, "Invalid key count ", i10));
        }
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = objectInputStream.readObject();
            int i13 = objectInputStream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException(alldocumentreader.office.viewer.filereader.utils.d.a(31, "Invalid value count ", i13));
            }
            ImmutableSet.a aVar = comparator == null ? new ImmutableSet.a() : new ImmutableSortedSet.a(comparator);
            for (int i14 = 0; i14 < i13; i14++) {
                aVar.a(objectInputStream.readObject());
            }
            ImmutableSet immutableSetH = aVar.h();
            if (immutableSetH.size() != i13) {
                String strValueOf = String.valueOf(object);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 40);
                sb2.append("Duplicate key-value pairs exist for key ");
                sb2.append(strValueOf);
                throw new InvalidObjectException(sb2.toString());
            }
            bVarBuilder.b(object, immutableSetH);
            i11 += i13;
        }
        try {
            ImmutableMap<K, V> immutableMapA = bVarBuilder.a();
            a0.a<ImmutableMultimap> aVar2 = ImmutableMultimap.d.f8260a;
            aVar2.getClass();
            try {
                aVar2.f8344a.set(this, immutableMapA);
                a0.a<ImmutableMultimap> aVar3 = ImmutableMultimap.d.f8261b;
                aVar3.getClass();
                try {
                    aVar3.f8344a.set(this, Integer.valueOf(i11));
                    a0.a<ImmutableSetMultimap> aVar4 = b.f8275a;
                    Object objOf = comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
                    aVar4.getClass();
                    try {
                        aVar4.f8344a.set(this, objOf);
                    } catch (IllegalAccessException e4) {
                        throw new AssertionError(e4);
                    }
                } catch (IllegalAccessException e10) {
                    throw new AssertionError(e10);
                }
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        } catch (IllegalArgumentException e12) {
            throw ((InvalidObjectException) new InvalidObjectException(e12.getMessage()).initCause(e12));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        a0.b(this, objectOutputStream);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.s
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.f8273h;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.f8273h = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.s
    public ImmutableSet<V> get(K k10) {
        return (ImmutableSet) com.google.common.base.d.a((ImmutableSet) this.map.get(k10), this.f8271f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.f8272g;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        a aVarBuilder = builder();
        i0 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.e(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapD = aVarBuilder.d();
        immutableSetMultimapD.f8272g = this;
        this.f8272g = immutableSetMultimapD;
        return immutableSetMultimapD;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.s
    @Deprecated
    public final ImmutableSet<V> removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c
    @Deprecated
    public final ImmutableSet<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @CheckForNull
    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.f8271f;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            aVar.c(it.next());
        }
        return aVar.d();
    }
}
