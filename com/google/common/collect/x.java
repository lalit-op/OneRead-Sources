package com.google.common.collect;

import com.google.j2objc.annotations.Weak;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class x<K, V> extends d<K> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Weak
    public final s<K, V> f8376c;

    public class a extends h0<Map.Entry<K, Collection<V>>, y.a<K>> {
        public a(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.h0
        public final Object a(Object obj) {
            return new w((Map.Entry) obj);
        }
    }

    public x(s<K, V> sVar) {
        this.f8376c = sVar;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f8376c.clear();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y
    public final boolean contains(@CheckForNull Object obj) {
        return this.f8376c.containsKey(obj);
    }

    @Override // com.google.common.collect.y
    public final int count(@CheckForNull Object obj) {
        Collection collection = (Collection) Maps.b(obj, this.f8376c.asMap());
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.d
    public final int distinctElements() {
        return this.f8376c.asMap().size();
    }

    @Override // com.google.common.collect.d
    public final Iterator<K> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.d, com.google.common.collect.y
    public final Set<K> elementSet() {
        return this.f8376c.keySet();
    }

    @Override // com.google.common.collect.d
    public final Iterator<y.a<K>> entryIterator() {
        return new a(this.f8376c.asMap().entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<K> iterator() {
        return new q(this.f8376c.entries().iterator());
    }

    @Override // com.google.common.collect.d, com.google.common.collect.y
    public final int remove(@CheckForNull Object obj, int i10) {
        rb.a.j(i10, "occurrences");
        if (i10 == 0) {
            return count(obj);
        }
        Collection collection = (Collection) Maps.b(obj, this.f8376c.asMap());
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i10 >= size) {
            collection.clear();
        } else {
            Iterator it = collection.iterator();
            for (int i11 = 0; i11 < i10; i11++) {
                it.next();
                it.remove();
            }
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y
    public final int size() {
        return this.f8376c.size();
    }
}
