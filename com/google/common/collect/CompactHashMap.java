package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f8213g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    public transient Object f8214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f8215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f8216c;

    @CheckForNull
    public transient Set<K> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @CheckForNull
    public transient Set<Map.Entry<K, V>> f8217e;

    @CheckForNull
    transient int[] entries;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @CheckForNull
    public transient Collection<V> f8218f;

    @CheckForNull
    transient Object[] keys;

    @CheckForNull
    transient Object[] values;

    public class a extends CompactHashMap<K, V>.e<K> {
        public a() {
            super();
        }

        @Override // com.google.common.collect.CompactHashMap.e
        public final K a(int i10) {
            return (K) CompactHashMap.access$100(CompactHashMap.this, i10);
        }
    }

    public class b extends CompactHashMap<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // com.google.common.collect.CompactHashMap.e
        public final Object a(int i10) {
            return new g(i10);
        }
    }

    public class c extends CompactHashMap<K, V>.e<V> {
        public c() {
            super();
        }

        @Override // com.google.common.collect.CompactHashMap.e
        public final V a(int i10) {
            return (V) CompactHashMap.access$600(CompactHashMap.this, i10);
        }
    }

    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(@CheckForNull Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iB = compactHashMap.b(entry.getKey());
            return iB != -1 && com.google.common.base.e.a(CompactHashMap.access$600(compactHashMap, iB), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return CompactHashMap.this.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(@CheckForNull Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (compactHashMap.needsAllocArrays()) {
                return false;
            }
            int iA = compactHashMap.a();
            int iD = com.google.common.collect.g.d(entry.getKey(), entry.getValue(), iA, CompactHashMap.access$800(compactHashMap), compactHashMap.d(), compactHashMap.e(), compactHashMap.f());
            if (iD == -1) {
                return false;
            }
            compactHashMap.moveLastEntry(iD, iA);
            CompactHashMap.access$1210(compactHashMap);
            compactHashMap.incrementModCount();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8225c = -1;

        public e() {
            this.f8223a = CompactHashMap.this.f8215b;
            this.f8224b = CompactHashMap.this.firstEntryIndex();
        }

        public abstract T a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f8224b >= 0;
        }

        @Override // java.util.Iterator
        public final T next() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (compactHashMap.f8215b != this.f8223a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f8224b;
            this.f8225c = i10;
            T tA = a(i10);
            this.f8224b = compactHashMap.getSuccessor(this.f8224b);
            return tA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (compactHashMap.f8215b != this.f8223a) {
                throw new ConcurrentModificationException();
            }
            rb.a.k(this.f8225c >= 0);
            this.f8223a += 32;
            compactHashMap.remove(CompactHashMap.access$100(compactHashMap, this.f8225c));
            this.f8224b = compactHashMap.adjustAfterRemove(this.f8224b, this.f8225c);
            this.f8225c = -1;
        }
    }

    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(@CheckForNull Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return CompactHashMap.this.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(@CheckForNull Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.keySet().remove(obj);
            }
            return compactHashMap.c(obj) != CompactHashMap.f8213g;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public final class g extends com.google.common.collect.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f8227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8228b;

        public g(int i10) {
            this.f8227a = (K) CompactHashMap.access$100(CompactHashMap.this, i10);
            this.f8228b = i10;
        }

        public final void a() {
            int i10 = this.f8228b;
            K k10 = this.f8227a;
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (i10 == -1 || i10 >= compactHashMap.size() || !com.google.common.base.e.a(k10, CompactHashMap.access$100(compactHashMap, this.f8228b))) {
                this.f8228b = compactHashMap.b(k10);
            }
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final K getKey() {
            return this.f8227a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final V getValue() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.get(this.f8227a);
            }
            a();
            int i10 = this.f8228b;
            if (i10 == -1) {
                return null;
            }
            return (V) CompactHashMap.access$600(compactHashMap, i10);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public final V setValue(V v10) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            K k10 = this.f8227a;
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.put(k10, v10);
            }
            a();
            int i10 = this.f8228b;
            if (i10 == -1) {
                compactHashMap.put(k10, v10);
                return null;
            }
            V v11 = (V) CompactHashMap.access$600(compactHashMap, i10);
            CompactHashMap.access$1300(compactHashMap, this.f8228b, v10);
            return v11;
        }
    }

    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return CompactHashMap.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public CompactHashMap() {
        init(3);
    }

    public CompactHashMap(int i10) {
        init(i10);
    }

    public static Object access$100(CompactHashMap compactHashMap, int i10) {
        return compactHashMap.e()[i10];
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i10 = compactHashMap.f8216c;
        compactHashMap.f8216c = i10 - 1;
        return i10;
    }

    public static void access$1300(CompactHashMap compactHashMap, int i10, Object obj) {
        compactHashMap.f()[i10] = obj;
    }

    public static Object access$600(CompactHashMap compactHashMap, int i10) {
        return compactHashMap.f()[i10];
    }

    public static Object access$800(CompactHashMap compactHashMap) {
        Object obj = compactHashMap.f8214a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i10) {
        return new CompactHashMap<>(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(alldocumentreader.office.viewer.filereader.utils.d.a(25, "Invalid size: ", i10));
        }
        init(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public final int a() {
        return (1 << (this.f8215b & 31)) - 1;
    }

    public void accessEntry(int i10) {
    }

    public int adjustAfterRemove(int i10, int i11) {
        return i10 - 1;
    }

    public int allocArrays() {
        com.google.common.base.f.j("Arrays already allocated", needsAllocArrays());
        int i10 = this.f8215b;
        int iG = com.google.common.collect.g.g(i10);
        this.f8214a = com.google.common.collect.g.b(iG);
        this.f8215b = ((32 - Integer.numberOfLeadingZeros(iG - 1)) & 31) | (this.f8215b & (-32));
        this.entries = new int[i10];
        this.keys = new Object[i10];
        this.values = new Object[i10];
        return i10;
    }

    public final int b(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iB = l.b(obj);
        int iA = a();
        Object obj2 = this.f8214a;
        Objects.requireNonNull(obj2);
        int iE = com.google.common.collect.g.e(iB & iA, obj2);
        if (iE == 0) {
            return -1;
        }
        int i10 = ~iA;
        int i11 = iB & i10;
        do {
            int i12 = iE - 1;
            int i13 = d()[i12];
            if ((i13 & i10) == i11 && com.google.common.base.e.a(obj, e()[i12])) {
                return i12;
            }
            iE = i13 & iA;
        } while (iE != 0);
        return -1;
    }

    public final Object c(@CheckForNull Object obj) {
        boolean zNeedsAllocArrays = needsAllocArrays();
        Object obj2 = f8213g;
        if (zNeedsAllocArrays) {
            return obj2;
        }
        int iA = a();
        Object obj3 = this.f8214a;
        Objects.requireNonNull(obj3);
        int iD = com.google.common.collect.g.d(obj, null, iA, obj3, d(), e(), null);
        if (iD == -1) {
            return obj2;
        }
        Object obj4 = f()[iD];
        moveLastEntry(iD, iA);
        this.f8216c--;
        incrementModCount();
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.f8215b = Ints.I(size(), 3);
            mapDelegateOrNull.clear();
            this.f8214a = null;
        } else {
            Arrays.fill(e(), 0, this.f8216c, (Object) null);
            Arrays.fill(f(), 0, this.f8216c, (Object) null);
            Object obj = this.f8214a;
            Objects.requireNonNull(obj);
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            Arrays.fill(d(), 0, this.f8216c, 0);
        }
        this.f8216c = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return b(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f8216c; i10++) {
            if (com.google.common.base.e.a(obj, f()[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(a() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(e()[iFirstEntryIndex], f()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f8214a = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new d();
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    public Set<K> createKeySet() {
        return new f();
    }

    public Collection<V> createValues() {
        return new h();
    }

    public final int[] d() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @CheckForNull
    public Map<K, V> delegateOrNull() {
        Object obj = this.f8214a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final Object[] e() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f8217e;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.f8217e = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new b();
    }

    public final Object[] f() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public final int g(int i10, int i11, int i12, int i13) {
        Object objB = com.google.common.collect.g.b(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            com.google.common.collect.g.f(i12 & i14, i13 + 1, objB);
        }
        Object obj = this.f8214a;
        Objects.requireNonNull(obj);
        int[] iArrD = d();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iE = com.google.common.collect.g.e(i15, obj);
            while (iE != 0) {
                int i16 = iE - 1;
                int i17 = iArrD[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iE2 = com.google.common.collect.g.e(i19, objB);
                com.google.common.collect.g.f(i19, iE, objB);
                iArrD[i16] = ((~i14) & i18) | (iE2 & i14);
                iE = i17 & i10;
            }
        }
        this.f8214a = objB;
        this.f8215b = ((32 - Integer.numberOfLeadingZeros(i14)) & 31) | (this.f8215b & (-32));
        return i14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iB = b(obj);
        if (iB == -1) {
            return null;
        }
        accessEntry(iB);
        return (V) f()[iB];
    }

    public int getSuccessor(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f8216c) {
            return i11;
        }
        return -1;
    }

    public void incrementModCount() {
        this.f8215b += 32;
    }

    public void init(int i10) {
        com.google.common.base.f.c("Expected size must be >= 0", i10 >= 0);
        this.f8215b = Ints.I(i10, 1);
    }

    public void insertEntry(int i10, K k10, V v10, int i11, int i12) {
        d()[i10] = (i11 & (~i12)) | (i12 & 0);
        e()[i10] = k10;
        f()[i10] = v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.d;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.d = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new a();
    }

    public void moveLastEntry(int i10, int i11) {
        Object obj = this.f8214a;
        Objects.requireNonNull(obj);
        int[] iArrD = d();
        Object[] objArrE = e();
        Object[] objArrF = f();
        int size = size() - 1;
        if (i10 >= size) {
            objArrE[i10] = null;
            objArrF[i10] = null;
            iArrD[i10] = 0;
            return;
        }
        Object obj2 = objArrE[size];
        objArrE[i10] = obj2;
        objArrF[i10] = objArrF[size];
        objArrE[size] = null;
        objArrF[size] = null;
        iArrD[i10] = iArrD[size];
        iArrD[size] = 0;
        int iB = l.b(obj2) & i11;
        int iE = com.google.common.collect.g.e(iB, obj);
        int i12 = size + 1;
        if (iE == i12) {
            com.google.common.collect.g.f(iB, i10 + 1, obj);
            return;
        }
        while (true) {
            int i13 = iE - 1;
            int i14 = iArrD[i13];
            int i15 = i14 & i11;
            if (i15 == i12) {
                iArrD[i13] = ((i10 + 1) & i11) | (i14 & (~i11));
                return;
            }
            iE = i15;
        }
    }

    public boolean needsAllocArrays() {
        return this.f8214a == null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0042 A[EDGE_INSN: B:12:0x0042->B:30:0x008d BREAK  A[LOOP:0: B:15:0x0059->B:37:0x00bc]] */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V put(K k10, V v10) {
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k10, v10);
        }
        int[] iArrD = d();
        Object[] objArrE = e();
        Object[] objArrF = f();
        int i10 = this.f8216c;
        int i11 = i10 + 1;
        int iB = l.b(k10);
        int iA = a();
        int i12 = iB & iA;
        Object obj = this.f8214a;
        Objects.requireNonNull(obj);
        int iE = com.google.common.collect.g.e(i12, obj);
        int i13 = 1;
        if (iE != 0) {
            int i14 = ~iA;
            int i15 = iB & i14;
            int i16 = 0;
            while (true) {
                int i17 = iE - i13;
                int i18 = iArrD[i17];
                int i19 = i18 & i14;
                int i20 = i14;
                if (i19 == i15 && com.google.common.base.e.a(k10, objArrE[i17])) {
                    V v11 = (V) objArrF[i17];
                    objArrF[i17] = v10;
                    accessEntry(i17);
                    return v11;
                }
                int i21 = i18 & iA;
                i16++;
                if (i21 == 0) {
                    if (i16 < 9) {
                        if (i11 <= iA) {
                            iArrD[i17] = (i11 & iA) | i19;
                            break;
                        }
                        iA = g(iA, com.google.common.collect.g.c(iA), iB, i10);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(k10, v10);
                }
                iE = i21;
                i14 = i20;
                i13 = 1;
            }
        } else {
            if (i11 > iA) {
                iA = g(iA, com.google.common.collect.g.c(iA), iB, i10);
                break;
            }
            Object obj2 = this.f8214a;
            Objects.requireNonNull(obj2);
            com.google.common.collect.g.f(i12, i11, obj2);
        }
        int length = d().length;
        if (i11 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i10, k10, v10, iB, iA);
        this.f8216c = i11;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V remove(@CheckForNull Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v10 = (V) c(obj);
        if (v10 == f8213g) {
            return null;
        }
        return v10;
    }

    public void resizeEntries(int i10) {
        this.entries = Arrays.copyOf(d(), i10);
        this.keys = Arrays.copyOf(e(), i10);
        this.values = Arrays.copyOf(f(), i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.f8216c;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.f8214a = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i10 = this.f8216c;
        if (i10 < d().length) {
            resizeEntries(i10);
        }
        int iG = com.google.common.collect.g.g(i10);
        int iA = a();
        if (iG < iA) {
            g(iA, iG, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f8218f;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.f8218f = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new c();
    }
}
