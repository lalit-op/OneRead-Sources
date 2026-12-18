package t3;

import a.m;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f16181e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f16182f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object[] f16183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f16184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object[] f16185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f16186j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f16188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16189c;
    public c d;

    public d() {
        this(0);
    }

    public d(int i10) {
        if (i10 == 0) {
            this.f16187a = f16181e;
            this.f16188b = f16182f;
        } else {
            a(i10);
        }
        this.f16189c = 0;
    }

    public static void b(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (d.class) {
                if (f16186j < 10) {
                    objArr[0] = f16185i;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f16185i = objArr;
                    f16186j++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (d.class) {
                if (f16184h < 10) {
                    objArr[0] = f16183g;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f16183g = objArr;
                    f16184h++;
                }
            }
        }
    }

    public final void a(int i10) {
        if (i10 == 8) {
            synchronized (d.class) {
                Object[] objArr = f16185i;
                if (objArr != null) {
                    this.f16188b = objArr;
                    f16185i = (Object[]) objArr[0];
                    this.f16187a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f16186j--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (d.class) {
                Object[] objArr2 = f16183g;
                if (objArr2 != null) {
                    this.f16188b = objArr2;
                    f16183g = (Object[]) objArr2[0];
                    this.f16187a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f16184h--;
                    return;
                }
            }
        }
        this.f16187a = new int[i10];
        this.f16188b = new Object[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e4) {
        int i10;
        int iC;
        if (e4 == null) {
            iC = d();
            i10 = 0;
        } else {
            int iHashCode = e4.hashCode();
            i10 = iHashCode;
            iC = c(iHashCode, e4);
        }
        if (iC >= 0) {
            return false;
        }
        int i11 = ~iC;
        int i12 = this.f16189c;
        int[] iArr = this.f16187a;
        if (i12 >= iArr.length) {
            int i13 = 8;
            if (i12 >= 8) {
                i13 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f16188b;
            a(i13);
            int[] iArr2 = this.f16187a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f16188b, 0, objArr.length);
            }
            b(iArr, objArr, this.f16189c);
        }
        int i14 = this.f16189c;
        if (i11 < i14) {
            int[] iArr3 = this.f16187a;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr2 = this.f16188b;
            System.arraycopy(objArr2, i11, objArr2, i15, this.f16189c - i11);
        }
        this.f16187a[i11] = i10;
        this.f16188b[i11] = e4;
        this.f16189c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f16189c;
        int[] iArr = this.f16187a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f16188b;
            a(size);
            int i10 = this.f16189c;
            if (i10 > 0) {
                System.arraycopy(iArr, 0, this.f16187a, 0, i10);
                System.arraycopy(objArr, 0, this.f16188b, 0, this.f16189c);
            }
            b(iArr, objArr, this.f16189c);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(int i10, Object obj) {
        int i11 = this.f16189c;
        if (i11 == 0) {
            return -1;
        }
        int iM = m.m(i11, i10, this.f16187a);
        if (iM < 0 || obj.equals(this.f16188b[iM])) {
            return iM;
        }
        int i12 = iM + 1;
        while (i12 < i11 && this.f16187a[i12] == i10) {
            if (obj.equals(this.f16188b[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM - 1; i13 >= 0 && this.f16187a[i13] == i10; i13--) {
            if (obj.equals(this.f16188b[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i10 = this.f16189c;
        if (i10 != 0) {
            b(this.f16187a, this.f16188b, i10);
            this.f16187a = f16181e;
            this.f16188b = f16182f;
            this.f16189c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i10 = this.f16189c;
        if (i10 == 0) {
            return -1;
        }
        int iM = m.m(i10, 0, this.f16187a);
        if (iM < 0 || this.f16188b[iM] == null) {
            return iM;
        }
        int i11 = iM + 1;
        while (i11 < i10 && this.f16187a[i11] == 0) {
            if (this.f16188b[i11] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM - 1; i12 >= 0 && this.f16187a[i12] == 0; i12--) {
            if (this.f16188b[i12] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final void e(int i10) {
        Object[] objArr = this.f16188b;
        Object obj = objArr[i10];
        int i11 = this.f16189c;
        if (i11 <= 1) {
            b(this.f16187a, objArr, i11);
            this.f16187a = f16181e;
            this.f16188b = f16182f;
            this.f16189c = 0;
            return;
        }
        int[] iArr = this.f16187a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            int i12 = i11 - 1;
            this.f16189c = i12;
            if (i10 < i12) {
                int i13 = i10 + 1;
                System.arraycopy(iArr, i13, iArr, i10, i12 - i10);
                Object[] objArr2 = this.f16188b;
                System.arraycopy(objArr2, i13, objArr2, i10, this.f16189c - i10);
            }
            this.f16188b[this.f16189c] = null;
            return;
        }
        a(i11 > 8 ? i11 + (i11 >> 1) : 8);
        this.f16189c--;
        if (i10 > 0) {
            System.arraycopy(iArr, 0, this.f16187a, 0, i10);
            System.arraycopy(objArr, 0, this.f16188b, 0, i10);
        }
        int i14 = this.f16189c;
        if (i10 < i14) {
            int i15 = i10 + 1;
            System.arraycopy(iArr, i15, this.f16187a, i10, i14 - i10);
            System.arraycopy(objArr, i15, this.f16188b, i10, this.f16189c - i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f16189c != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f16189c; i10++) {
                try {
                    if (!set.contains(this.f16188b[i10])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f16187a;
        int i10 = this.f16189c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d() : c(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f16189c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.d == null) {
            this.d = new c(this);
        }
        c cVar = this.d;
        if (cVar.f16195b == null) {
            cVar.f16195b = new g.c();
        }
        return (Iterator<E>) cVar.f16195b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.f16189c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f16188b[i10])) {
                e(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f16189c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i10 = this.f16189c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f16188b, 0, objArr, 0, i10);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f16189c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f16189c));
        }
        System.arraycopy(this.f16188b, 0, tArr, 0, this.f16189c);
        int length = tArr.length;
        int i10 = this.f16189c;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f16189c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f16189c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f16188b[i10];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
