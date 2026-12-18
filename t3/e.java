package t3;

import a.m;

/* JADX INFO: loaded from: classes.dex */
public final class e<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f16190e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f16192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f16193c;
    public int d;

    public e() {
        this(10);
    }

    public e(int i10) {
        this.f16191a = false;
        if (i10 == 0) {
            this.f16192b = m.B;
            this.f16193c = m.C;
            return;
        }
        int i11 = i10 * 8;
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
        }
        int i14 = i11 / 8;
        this.f16192b = new long[i14];
        this.f16193c = new Object[i14];
    }

    public final void a(long j10, Long l10) {
        int i10 = this.d;
        if (i10 != 0 && j10 <= this.f16192b[i10 - 1]) {
            f(j10, l10);
            return;
        }
        if (this.f16191a && i10 >= this.f16192b.length) {
            d();
        }
        int i11 = this.d;
        if (i11 >= this.f16192b.length) {
            int i12 = (i11 + 1) * 8;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 8;
            long[] jArr = new long[i15];
            Object[] objArr = new Object[i15];
            long[] jArr2 = this.f16192b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f16193c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f16192b = jArr;
            this.f16193c = objArr;
        }
        this.f16192b[i11] = j10;
        this.f16193c[i11] = l10;
        this.d = i11 + 1;
    }

    public final void b() {
        int i10 = this.d;
        Object[] objArr = this.f16193c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.d = 0;
        this.f16191a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f16192b = (long[]) this.f16192b.clone();
            eVar.f16193c = (Object[]) this.f16193c.clone();
            return eVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public final void d() {
        int i10 = this.d;
        long[] jArr = this.f16192b;
        Object[] objArr = this.f16193c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f16190e) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f16191a = false;
        this.d = i11;
    }

    public final Object e(long j10, Long l10) {
        Object obj;
        int iN = m.n(this.f16192b, this.d, j10);
        return (iN < 0 || (obj = this.f16193c[iN]) == f16190e) ? l10 : obj;
    }

    public final void f(long j10, E e4) {
        int iN = m.n(this.f16192b, this.d, j10);
        if (iN >= 0) {
            this.f16193c[iN] = e4;
            return;
        }
        int i10 = ~iN;
        int i11 = this.d;
        if (i10 < i11) {
            Object[] objArr = this.f16193c;
            if (objArr[i10] == f16190e) {
                this.f16192b[i10] = j10;
                objArr[i10] = e4;
                return;
            }
        }
        if (this.f16191a && i11 >= this.f16192b.length) {
            d();
            i10 = ~m.n(this.f16192b, this.d, j10);
        }
        int i12 = this.d;
        if (i12 >= this.f16192b.length) {
            int i13 = (i12 + 1) * 8;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 8;
            long[] jArr = new long[i16];
            Object[] objArr2 = new Object[i16];
            long[] jArr2 = this.f16192b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f16193c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f16192b = jArr;
            this.f16193c = objArr2;
        }
        int i17 = this.d - i10;
        if (i17 != 0) {
            long[] jArr3 = this.f16192b;
            int i18 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i18, i17);
            Object[] objArr4 = this.f16193c;
            System.arraycopy(objArr4, i10, objArr4, i18, this.d - i10);
        }
        this.f16192b[i10] = j10;
        this.f16193c[i10] = e4;
        this.d++;
    }

    public final int g() {
        if (this.f16191a) {
            d();
        }
        return this.d;
    }

    public final E h(int i10) {
        if (this.f16191a) {
            d();
        }
        return (E) this.f16193c[i10];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            if (this.f16191a) {
                d();
            }
            sb2.append(this.f16192b[i10]);
            sb2.append('=');
            E eH = h(i10);
            if (eH != this) {
                sb2.append(eH);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
