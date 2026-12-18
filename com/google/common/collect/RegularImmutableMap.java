package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    final transient Object[] alternatingKeysAndValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @CheckForNull
    public final transient Object f8330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f8331f;

    public static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient ImmutableMap<K, V> f8332c;
        public final transient Object[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f8333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final transient int f8334f;

        public EntrySet(ImmutableMap<K, V> immutableMap, Object[] objArr, int i10, int i11) {
            this.f8332c = immutableMap;
            this.d = objArr;
            this.f8333e = i10;
            this.f8334f = i11;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f8332c.get(key));
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i10) {
            return asList().copyIntoArray(objArr, i10);
        }

        @Override // com.google.common.collect.ImmutableSet
        public ImmutableList<Map.Entry<K, V>> createAsList() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // java.util.List
                public Map.Entry<K, V> get(int i10) {
                    com.google.common.base.f.e(i10, EntrySet.this.f8334f);
                    int i11 = i10 * 2;
                    Object obj = EntrySet.this.d[EntrySet.this.f8333e + i11];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.d[i11 + (EntrySet.this.f8333e ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }

                @Override // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.f8334f;
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i0<Map.Entry<K, V>> iterator() {
            return asList().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f8334f;
        }
    }

    public static final class KeySet<K> extends ImmutableSet<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient ImmutableMap<K, ?> f8335c;
        public final transient ImmutableList<K> d;

        public KeySet(ImmutableMap<K, ?> immutableMap, ImmutableList<K> immutableList) {
            this.f8335c = immutableMap;
            this.d = immutableList;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList<K> asList() {
            return this.d;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@CheckForNull Object obj) {
            return this.f8335c.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i10) {
            return asList().copyIntoArray(objArr, i10);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i0<K> iterator() {
            return asList().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f8335c.size();
        }
    }

    public static final class KeysOrValuesAsList extends ImmutableList<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient Object[] f8336c;
        public final transient int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f8337e;

        public KeysOrValuesAsList(Object[] objArr, int i10, int i11) {
            this.f8336c = objArr;
            this.d = i10;
            this.f8337e = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.f.e(i10, this.f8337e);
            Object obj = this.f8336c[(i10 * 2) + this.d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f8337e;
        }
    }

    public RegularImmutableMap(@CheckForNull Object obj, Object[] objArr, int i10) {
        this.f8330e = obj;
        this.alternatingKeysAndValues = objArr;
        this.f8331f = i10;
    }

    public static IllegalArgumentException a(Object obj, Object obj2, Object[] objArr, int i10) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i10]);
        String strValueOf4 = String.valueOf(objArr[i10 ^ 1]);
        StringBuilder sbF = a.a.f(strValueOf4.length() + strValueOf3.length() + strValueOf2.length() + strValueOf.length() + 39, "Multiple entries with same key: ", strValueOf, "=", strValueOf2);
        sbF.append(" and ");
        sbF.append(strValueOf3);
        sbF.append("=");
        sbF.append(strValueOf4);
        return new IllegalArgumentException(sbF.toString());
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i10, Object[] objArr) {
        if (i10 == 0) {
            return (RegularImmutableMap) EMPTY;
        }
        if (i10 != 1) {
            com.google.common.base.f.g(i10, objArr.length >> 1);
            return new RegularImmutableMap<>(createHashTable(objArr, i10, ImmutableSet.chooseTableSize(i10), 0), objArr, i10);
        }
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        return new RegularImmutableMap<>(null, objArr, 1);
    }

    @CheckForNull
    public static Object createHashTable(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        if (i10 == 1) {
            Objects.requireNonNull(objArr[i12]);
            Objects.requireNonNull(objArr[i12 ^ 1]);
            return null;
        }
        int i16 = i11 - 1;
        int i17 = 0;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            while (i17 < i10) {
                int i18 = (i17 * 2) + i12;
                Object obj = objArr[i18];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj2);
                int iA = l.a(obj.hashCode());
                while (true) {
                    i15 = iA & i16;
                    int i19 = bArr[i15] & 255;
                    if (i19 == 255) {
                        break;
                    }
                    if (obj.equals(objArr[i19])) {
                        throw a(obj, obj2, objArr, i19);
                    }
                    iA = i15 + 1;
                }
                bArr[i15] = (byte) i18;
                i17++;
            }
            return bArr;
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            while (i17 < i10) {
                int i20 = (i17 * 2) + i12;
                Object obj3 = objArr[i20];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i20 ^ 1];
                Objects.requireNonNull(obj4);
                int iA2 = l.a(obj3.hashCode());
                while (true) {
                    i14 = iA2 & i16;
                    int i21 = sArr[i14] & 65535;
                    if (i21 == 65535) {
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        throw a(obj3, obj4, objArr, i21);
                    }
                    iA2 = i14 + 1;
                }
                sArr[i14] = (short) i20;
                i17++;
            }
            return sArr;
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        while (i17 < i10) {
            int i22 = (i17 * 2) + i12;
            Object obj5 = objArr[i22];
            Objects.requireNonNull(obj5);
            Object obj6 = objArr[i22 ^ 1];
            Objects.requireNonNull(obj6);
            int iA3 = l.a(obj5.hashCode());
            while (true) {
                i13 = iA3 & i16;
                int i23 = iArr[i13];
                if (i23 == -1) {
                    break;
                }
                if (obj5.equals(objArr[i23])) {
                    throw a(obj5, obj6, objArr, i23);
                }
                iA3 = i13 + 1;
            }
            iArr[i13] = i22;
            i17++;
        }
        return iArr;
    }

    @CheckForNull
    public static Object get(@CheckForNull Object obj, Object[] objArr, int i10, int i11, @CheckForNull Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iA = l.a(obj2.hashCode());
            while (true) {
                int i12 = iA & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iA = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iA2 = l.a(obj2.hashCode());
            while (true) {
                int i14 = iA2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iA2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iA3 = l.a(obj2.hashCode());
            while (true) {
                int i16 = iA3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iA3 = i16 + 1;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.f8331f);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<K> createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.f8331f));
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableCollection<V> createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.f8331f);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object obj) {
        V v10 = (V) get(this.f8330e, this.alternatingKeysAndValues, this.f8331f, 0, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f8331f;
    }
}
