package o3;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<K, V> f14954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f14955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f14956c = new WeakHashMap<>();
    public int d = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // o3.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.d;
        }

        @Override // o3.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f14959c;
        }
    }

    /* JADX INFO: renamed from: o3.b$b, reason: collision with other inner class name */
    public static class C0172b<K, V> extends e<K, V> {
        public C0172b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // o3.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f14959c;
        }

        @Override // o3.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.d;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f14957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f14958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f14959c;
        public c<K, V> d;

        public c(K k10, V v10) {
            this.f14957a = k10;
            this.f14958b = v10;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f14957a.equals(cVar.f14957a) && this.f14958b.equals(cVar.f14958b);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f14957a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f14958b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f14957a.hashCode() ^ this.f14958b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f14957a + "=" + this.f14958b;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f14960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14961b = true;

        public d() {
        }

        @Override // o3.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f14960a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.d;
                this.f14960a = cVar3;
                this.f14961b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f14961b) {
                return b.this.f14954a != null;
            }
            c<K, V> cVar = this.f14960a;
            return (cVar == null || cVar.f14959c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar;
            if (this.f14961b) {
                this.f14961b = false;
                cVar = b.this.f14954a;
            } else {
                c<K, V> cVar2 = this.f14960a;
                cVar = cVar2 != null ? cVar2.f14959c : null;
            }
            this.f14960a = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f14963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f14964b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f14963a = cVar2;
            this.f14964b = cVar;
        }

        @Override // o3.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVarC = null;
            if (this.f14963a == cVar && cVar == this.f14964b) {
                this.f14964b = null;
                this.f14963a = null;
            }
            c<K, V> cVar2 = this.f14963a;
            if (cVar2 == cVar) {
                this.f14963a = b(cVar2);
            }
            c<K, V> cVar3 = this.f14964b;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f14963a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarC = c(cVar3);
                }
                this.f14964b = cVarC;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f14964b != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f14964b;
            c<K, V> cVar2 = this.f14963a;
            this.f14964b = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k10) {
        c<K, V> cVar = this.f14954a;
        while (cVar != null && !cVar.f14957a.equals(k10)) {
            cVar = cVar.f14959c;
        }
        return cVar;
    }

    public V b(K k10) {
        c<K, V> cVarA = a(k10);
        if (cVarA == null) {
            return null;
        }
        this.d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f14956c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarA);
            }
        }
        c<K, V> cVar = cVarA.d;
        c<K, V> cVar2 = cVarA.f14959c;
        if (cVar != null) {
            cVar.f14959c = cVar2;
        } else {
            this.f14954a = cVar2;
        }
        c<K, V> cVar3 = cVarA.f14959c;
        if (cVar3 != null) {
            cVar3.d = cVar;
        } else {
            this.f14955b = cVar;
        }
        cVarA.f14959c = null;
        cVarA.d = null;
        return cVarA.f14958b;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.d != bVar.d) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f14954a, this.f14955b);
        this.f14956c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}
