package t3;

import a.m;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h<K, V> {
    public static Object[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f16207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Object[] f16208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f16209g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f16210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f16211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16212c;

    public h() {
        this.f16210a = m.A;
        this.f16211b = m.C;
        this.f16212c = 0;
    }

    public h(int i10) {
        if (i10 == 0) {
            this.f16210a = m.A;
            this.f16211b = m.C;
        } else {
            a(i10);
        }
        this.f16212c = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(h<K, V> hVar) {
        this();
        if (hVar != 0) {
            i(hVar);
        }
    }

    private void a(int i10) {
        if (i10 == 8) {
            synchronized (h.class) {
                Object[] objArr = f16208f;
                if (objArr != null) {
                    this.f16211b = objArr;
                    f16208f = (Object[]) objArr[0];
                    this.f16210a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f16209g--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (h.class) {
                Object[] objArr2 = d;
                if (objArr2 != null) {
                    this.f16211b = objArr2;
                    d = (Object[]) objArr2[0];
                    this.f16210a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f16207e--;
                    return;
                }
            }
        }
        this.f16210a = new int[i10];
        this.f16211b = new Object[i10 << 1];
    }

    public static void c(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                if (f16209g < 10) {
                    objArr[0] = f16208f;
                    objArr[1] = iArr;
                    for (int i11 = (i10 << 1) - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f16208f = objArr;
                    f16209g++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                if (f16207e < 10) {
                    objArr[0] = d;
                    objArr[1] = iArr;
                    for (int i12 = (i10 << 1) - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    d = objArr;
                    f16207e++;
                }
            }
        }
    }

    public final void b(int i10) {
        int i11 = this.f16212c;
        int[] iArr = this.f16210a;
        if (iArr.length < i10) {
            Object[] objArr = this.f16211b;
            a(i10);
            if (this.f16212c > 0) {
                System.arraycopy(iArr, 0, this.f16210a, 0, i11);
                System.arraycopy(objArr, 0, this.f16211b, 0, i11 << 1);
            }
            c(iArr, objArr, i11);
        }
        if (this.f16212c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i10 = this.f16212c;
        if (i10 > 0) {
            int[] iArr = this.f16210a;
            Object[] objArr = this.f16211b;
            this.f16210a = m.A;
            this.f16211b = m.C;
            this.f16212c = 0;
            c(iArr, objArr, i10);
        }
        if (this.f16212c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int d(int i10, Object obj) {
        int i11 = this.f16212c;
        if (i11 == 0) {
            return -1;
        }
        try {
            int iM = m.m(i11, i10, this.f16210a);
            if (iM < 0 || obj.equals(this.f16211b[iM << 1])) {
                return iM;
            }
            int i12 = iM + 1;
            while (i12 < i11 && this.f16210a[i12] == i10) {
                if (obj.equals(this.f16211b[i12 << 1])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = iM - 1; i13 >= 0 && this.f16210a[i13] == i10; i13--) {
                if (obj.equals(this.f16211b[i13 << 1])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f16212c != hVar.f16212c) {
                return false;
            }
            for (int i10 = 0; i10 < this.f16212c; i10++) {
                try {
                    K kH = h(i10);
                    V vL = l(i10);
                    Object orDefault = hVar.getOrDefault(kH, null);
                    if (vL == null) {
                        if (orDefault != null || !hVar.containsKey(kH)) {
                            return false;
                        }
                    } else if (!vL.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f16212c != map.size()) {
                return false;
            }
            for (int i11 = 0; i11 < this.f16212c; i11++) {
                try {
                    K kH2 = h(i11);
                    V vL2 = l(i11);
                    Object obj2 = map.get(kH2);
                    if (vL2 == null) {
                        if (obj2 != null || !map.containsKey(kH2)) {
                            return false;
                        }
                    } else if (!vL2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f() {
        int i10 = this.f16212c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int iM = m.m(i10, 0, this.f16210a);
            if (iM < 0 || this.f16211b[iM << 1] == null) {
                return iM;
            }
            int i11 = iM + 1;
            while (i11 < i10 && this.f16210a[i11] == 0) {
                if (this.f16211b[i11 << 1] == null) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = iM - 1; i12 >= 0 && this.f16210a[i12] == 0; i12--) {
                if (this.f16211b[i12 << 1] == null) {
                    return i12;
                }
            }
            return ~i11;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    final int g(Object obj) {
        int i10 = this.f16212c * 2;
        Object[] objArr = this.f16211b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (obj.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public final V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final V getOrDefault(Object obj, V v10) {
        int iE = e(obj);
        return iE >= 0 ? (V) this.f16211b[(iE << 1) + 1] : v10;
    }

    public final K h(int i10) {
        return (K) this.f16211b[i10 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f16210a;
        Object[] objArr = this.f16211b;
        int i10 = this.f16212c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public void i(h<? extends K, ? extends V> hVar) {
        int i10 = hVar.f16212c;
        b(this.f16212c + i10);
        if (this.f16212c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(hVar.h(i11), hVar.l(i11));
            }
        } else if (i10 > 0) {
            System.arraycopy(hVar.f16210a, 0, this.f16210a, 0, i10);
            System.arraycopy(hVar.f16211b, 0, this.f16211b, 0, i10 << 1);
            this.f16212c = i10;
        }
    }

    public final boolean isEmpty() {
        return this.f16212c <= 0;
    }

    public V j(int i10) {
        Object[] objArr = this.f16211b;
        int i11 = i10 << 1;
        V v10 = (V) objArr[i11 + 1];
        int i12 = this.f16212c;
        int i13 = 0;
        if (i12 <= 1) {
            c(this.f16210a, objArr, i12);
            this.f16210a = m.A;
            this.f16211b = m.C;
        } else {
            int i14 = i12 - 1;
            int[] iArr = this.f16210a;
            if (iArr.length <= 8 || i12 >= iArr.length / 3) {
                if (i10 < i14) {
                    int i15 = i10 + 1;
                    int i16 = i14 - i10;
                    System.arraycopy(iArr, i15, iArr, i10, i16);
                    Object[] objArr2 = this.f16211b;
                    System.arraycopy(objArr2, i15 << 1, objArr2, i11, i16 << 1);
                }
                Object[] objArr3 = this.f16211b;
                int i17 = i14 << 1;
                objArr3[i17] = null;
                objArr3[i17 + 1] = null;
            } else {
                a(i12 > 8 ? i12 + (i12 >> 1) : 8);
                if (i12 != this.f16212c) {
                    throw new ConcurrentModificationException();
                }
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.f16210a, 0, i10);
                    System.arraycopy(objArr, 0, this.f16211b, 0, i11);
                }
                if (i10 < i14) {
                    int i18 = i10 + 1;
                    int i19 = i14 - i10;
                    System.arraycopy(iArr, i18, this.f16210a, i10, i19);
                    System.arraycopy(objArr, i18 << 1, this.f16211b, i11, i19 << 1);
                }
            }
            i13 = i14;
        }
        if (i12 != this.f16212c) {
            throw new ConcurrentModificationException();
        }
        this.f16212c = i13;
        return v10;
    }

    public V k(int i10, V v10) {
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f16211b;
        V v11 = (V) objArr[i11];
        objArr[i11] = v10;
        return v11;
    }

    public final V l(int i10) {
        return (V) this.f16211b[(i10 << 1) + 1];
    }

    public V put(K k10, V v10) {
        int i10;
        int iD;
        int i11 = this.f16212c;
        if (k10 == null) {
            iD = f();
            i10 = 0;
        } else {
            int iHashCode = k10.hashCode();
            i10 = iHashCode;
            iD = d(iHashCode, k10);
        }
        if (iD >= 0) {
            int i12 = (iD << 1) + 1;
            Object[] objArr = this.f16211b;
            V v11 = (V) objArr[i12];
            objArr[i12] = v10;
            return v11;
        }
        int i13 = ~iD;
        int[] iArr = this.f16210a;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            Object[] objArr2 = this.f16211b;
            a(i14);
            if (i11 != this.f16212c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f16210a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f16211b, 0, objArr2.length);
            }
            c(iArr, objArr2, i11);
        }
        if (i13 < i11) {
            int[] iArr3 = this.f16210a;
            int i15 = i13 + 1;
            System.arraycopy(iArr3, i13, iArr3, i15, i11 - i13);
            Object[] objArr3 = this.f16211b;
            System.arraycopy(objArr3, i13 << 1, objArr3, i15 << 1, (this.f16212c - i13) << 1);
        }
        int i16 = this.f16212c;
        if (i11 == i16) {
            int[] iArr4 = this.f16210a;
            if (i13 < iArr4.length) {
                iArr4[i13] = i10;
                Object[] objArr4 = this.f16211b;
                int i17 = i13 << 1;
                objArr4[i17] = k10;
                objArr4[i17 + 1] = v10;
                this.f16212c = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V putIfAbsent(K k10, V v10) {
        V orDefault = getOrDefault(k10, null);
        return orDefault == null ? put(k10, v10) : orDefault;
    }

    public final V remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return j(iE);
        }
        return null;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        V vL = l(iE);
        if (obj2 != vL && (obj2 == null || !obj2.equals(vL))) {
            return false;
        }
        j(iE);
        return true;
    }

    public final V replace(K k10, V v10) {
        int iE = e(k10);
        if (iE >= 0) {
            return k(iE, v10);
        }
        return null;
    }

    public final boolean replace(K k10, V v10, V v11) {
        int iE = e(k10);
        if (iE < 0) {
            return false;
        }
        V vL = l(iE);
        if (vL != v10 && (v10 == null || !v10.equals(vL))) {
            return false;
        }
        k(iE, v11);
        return true;
    }

    public final int size() {
        return this.f16212c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f16212c * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f16212c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            K kH = h(i10);
            if (kH != this) {
                sb2.append(kH);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vL = l(i10);
            if (vL != this) {
                sb2.append(vL);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
