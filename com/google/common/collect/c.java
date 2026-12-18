package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c<K, V> implements s<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    public transient Collection<Map.Entry<K, V>> f8345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    public transient Set<K> f8346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    public transient y<K> f8347c;

    @CheckForNull
    public transient Collection<V> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @CheckForNull
    public transient Map<K, Collection<V>> f8348e;

    public class a extends v<K, V> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return c.this.entryIterator();
        }
    }

    public class b extends c<K, V>.a implements Set<Map.Entry<K, V>> {
        public b(c cVar) {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean equals(@CheckForNull Object obj) {
            return e0.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            return e0.c(this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.c$c, reason: collision with other inner class name */
    public class C0088c extends AbstractCollection<V> {
        public C0088c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(@CheckForNull Object obj) {
            return c.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return c.this.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return c.this.size();
        }
    }

    @Override // com.google.common.collect.s
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.f8348e;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapCreateAsMap = createAsMap();
        this.f8348e = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.s
    public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<V> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean containsValue(@CheckForNull Object obj) {
        Iterator<Collection<V>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map<K, Collection<V>> createAsMap();

    public abstract Collection<Map.Entry<K, V>> createEntries();

    public abstract Set<K> createKeySet();

    public abstract y<K> createKeys();

    public abstract Collection<V> createValues();

    @Override // com.google.common.collect.s
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.f8345a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionCreateEntries = createEntries();
        this.f8345a = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public abstract Iterator<Map.Entry<K, V>> entryIterator();

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            return asMap().equals(((s) obj).asMap());
        }
        return false;
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.s
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.s
    public Set<K> keySet() {
        Set<K> set = this.f8346b;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.f8346b = setCreateKeySet;
        return setCreateKeySet;
    }

    public y<K> keys() {
        y<K> yVar = this.f8347c;
        if (yVar != null) {
            return yVar;
        }
        y<K> yVarCreateKeys = createKeys();
        this.f8347c = yVarCreateKeys;
        return yVarCreateKeys;
    }

    @Override // com.google.common.collect.s
    public boolean put(K k10, V v10) {
        return get(k10).add(v10);
    }

    public boolean putAll(s<? extends K, ? extends V> sVar) {
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : sVar.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    public boolean putAll(K k10, Iterable<? extends V> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection<? extends V> collection = (Collection) iterable;
            return !collection.isEmpty() && get(k10).addAll(collection);
        }
        Iterator<? extends V> it = iterable.iterator();
        return it.hasNext() && Iterators.a(get(k10), it);
    }

    @Override // com.google.common.collect.s
    public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<V> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public Collection<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        iterable.getClass();
        Collection<V> collectionRemoveAll = removeAll(k10);
        putAll(k10, iterable);
        return collectionRemoveAll;
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<V> valueIterator() {
        return new r(entries().iterator());
    }

    @Override // com.google.common.collect.s
    public Collection<V> values() {
        Collection<V> collection = this.d;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.d = collectionCreateValues;
        return collectionCreateValues;
    }
}
