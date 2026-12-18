package t3;

import a.m;

/* JADX INFO: loaded from: classes.dex */
public final class i<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f16213e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f16215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f16216c;
    public int d;

    public i() {
        this(10);
    }

    public i(int i10) {
        this.f16214a = false;
        if (i10 == 0) {
            this.f16215b = m.A;
            this.f16216c = m.C;
            return;
        }
        int i11 = i10 * 4;
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
        }
        int i14 = i11 / 4;
        this.f16215b = new int[i14];
        this.f16216c = new Object[i14];
    }

    public final void a(int i10, E e4) {
        int i11 = this.d;
        if (i11 != 0 && i10 <= this.f16215b[i11 - 1]) {
            e(i10, e4);
            return;
        }
        if (this.f16214a && i11 >= this.f16215b.length) {
            c();
        }
        int i12 = this.d;
        if (i12 >= this.f16215b.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArr = new int[i16];
            Object[] objArr = new Object[i16];
            int[] iArr2 = this.f16215b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f16216c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f16215b = iArr;
            this.f16216c = objArr;
        }
        this.f16215b[i12] = i10;
        this.f16216c[i12] = e4;
        this.d = i12 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f16215b = (int[]) this.f16215b.clone();
            iVar.f16216c = (Object[]) this.f16216c.clone();
            return iVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void c() {
        int i10 = this.d;
        int[] iArr = this.f16215b;
        Object[] objArr = this.f16216c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f16213e) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f16214a = false;
        this.d = i11;
    }

    public final Object d(int i10, Integer num) {
        Object obj;
        int iM = m.m(this.d, i10, this.f16215b);
        return (iM < 0 || (obj = this.f16216c[iM]) == f16213e) ? num : obj;
    }

    public final void e(int i10, E e4) {
        int iM = m.m(this.d, i10, this.f16215b);
        if (iM >= 0) {
            this.f16216c[iM] = e4;
            return;
        }
        int i11 = ~iM;
        int i12 = this.d;
        if (i11 < i12) {
            Object[] objArr = this.f16216c;
            if (objArr[i11] == f16213e) {
                this.f16215b[i11] = i10;
                objArr[i11] = e4;
                return;
            }
        }
        if (this.f16214a && i12 >= this.f16215b.length) {
            c();
            i11 = ~m.m(this.d, i10, this.f16215b);
        }
        int i13 = this.d;
        if (i13 >= this.f16215b.length) {
            int i14 = (i13 + 1) * 4;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 4;
            int[] iArr = new int[i17];
            Object[] objArr2 = new Object[i17];
            int[] iArr2 = this.f16215b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f16216c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f16215b = iArr;
            this.f16216c = objArr2;
        }
        int i18 = this.d - i11;
        if (i18 != 0) {
            int[] iArr3 = this.f16215b;
            int i19 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i19, i18);
            Object[] objArr4 = this.f16216c;
            System.arraycopy(objArr4, i11, objArr4, i19, this.d - i11);
        }
        this.f16215b[i11] = i10;
        this.f16216c[i11] = e4;
        this.d++;
    }

    public final int f() {
        if (this.f16214a) {
            c();
        }
        return this.d;
    }

    public final E g(int i10) {
        if (this.f16214a) {
            c();
        }
        return (E) this.f16216c[i10];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            if (this.f16214a) {
                c();
            }
            sb2.append(this.f16215b[i10]);
            sb2.append('=');
            E eG = g(i10);
            if (eG != this) {
                sb2.append(eG);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
