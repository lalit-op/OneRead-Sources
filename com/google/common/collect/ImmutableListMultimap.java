package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements p<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @RetainedWith
    @CheckForNull
    public transient ImmutableListMultimap<V, K> f8244f;

    public static final class a<K, V> extends ImmutableMultimap.c<K, V> {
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

        public final ImmutableListMultimap<K, V> d() {
            return ImmutableListMultimap.fromMapEntries(this.f8259a.entrySet(), null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e(Object obj, Object obj2) {
            super.b(obj, obj2);
        }
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i10) {
        super(immutableMap, i10);
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(s<? extends K, ? extends V> sVar) {
        if (sVar.isEmpty()) {
            return of();
        }
        if (sVar instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) sVar;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(sVar.asMap().entrySet(), null);
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            aVar.c(it.next());
        }
        return aVar.d();
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        Object[] objArrCopyOf = new Object[collection.size() * 2];
        int size = 0;
        int i10 = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            ImmutableList immutableListCopyOf = comparator == null ? ImmutableList.copyOf((Collection) value) : ImmutableList.sortedCopyOf(comparator, value);
            if (!immutableListCopyOf.isEmpty()) {
                int i11 = (i10 + 1) * 2;
                if (i11 > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, ImmutableCollection.b.b(objArrCopyOf.length, i11));
                }
                rb.a.i(key, immutableListCopyOf);
                objArrCopyOf[i10 * 2] = key;
                objArrCopyOf[(i10 * 2) + 1] = immutableListCopyOf;
                i10++;
                size = immutableListCopyOf.size() + size;
            }
        }
        return new ImmutableListMultimap<>(RegularImmutableMap.create(i10, objArrCopyOf), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k10, V v10) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k10, V v10, K k11, V v11) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        aVarBuilder.e(k12, v12);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        a aVarBuilder = builder();
        aVarBuilder.e(k10, v10);
        aVarBuilder.e(k11, v11);
        aVarBuilder.e(k12, v12);
        aVarBuilder.e(k13, v13);
        return aVarBuilder.d();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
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
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i14 = 0; i14 < i13; i14++) {
                aVarBuilder.c(objectInputStream.readObject());
            }
            bVarBuilder.b(object, aVarBuilder.f());
            i11 += i13;
        }
        try {
            ImmutableMap<K, V> immutableMapA = bVarBuilder.a();
            a0.a<ImmutableMultimap> aVar = ImmutableMultimap.d.f8260a;
            aVar.getClass();
            try {
                aVar.f8344a.set(this, immutableMapA);
                a0.a<ImmutableMultimap> aVar2 = ImmutableMultimap.d.f8261b;
                aVar2.getClass();
                try {
                    aVar2.f8344a.set(this, Integer.valueOf(i11));
                } catch (IllegalAccessException e4) {
                    throw new AssertionError(e4);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        a0.b(this, objectOutputStream);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.s
    public ImmutableList<V> get(K k10) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k10);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.f8244f;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        a aVarBuilder = builder();
        i0 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.e(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapD = aVarBuilder.d();
        immutableListMultimapD.f8244f = this;
        this.f8244f = immutableListMultimapD;
        return immutableListMultimapD;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.s
    @Deprecated
    public final ImmutableList<V> removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c
    @Deprecated
    public final ImmutableList<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }
}
