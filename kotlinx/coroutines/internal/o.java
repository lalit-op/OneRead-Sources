package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.p;

/* JADX INFO: loaded from: classes2.dex */
public class o<T extends p & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f13599a;

    public final void a(f0.b bVar) {
        bVar.c((f0.c) this);
        T[] tArr = this.f13599a;
        if (tArr == null) {
            tArr = (T[]) new p[4];
            this.f13599a = tArr;
        } else if (this._size >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, this._size * 2);
            kotlin.jvm.internal.f.e(objArrCopyOf, "copyOf(this, newSize)");
            tArr = (T[]) ((p[]) objArrCopyOf);
            this.f13599a = tArr;
        }
        int i10 = this._size;
        this._size = i10 + 1;
        tArr[i10] = bVar;
        bVar.f13558b = i10;
        g(i10);
    }

    public final boolean b() {
        return this._size == 0;
    }

    public final T c() {
        T t;
        synchronized (this) {
            T[] tArr = this.f13599a;
            t = tArr != null ? tArr[0] : null;
        }
        return t;
    }

    public final void d(p pVar) {
        synchronized (this) {
            if (pVar.a() != null) {
                e(pVar.getIndex());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d A[LOOP:0: B:9:0x0033->B:20:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[EDGE_INSN: B:23:0x0072->B:21:0x0072 BREAK  A[LOOP:0: B:9:0x0033->B:20:0x006d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[EDGE_INSN: B:24:0x0072->B:21:0x0072 BREAK  A[LOOP:0: B:9:0x0033->B:20:0x006d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:? A[SYNTHETIC] */
    public final T e(int i10) {
        int i11;
        T[] tArr;
        int i12;
        T t;
        T t10;
        T t11;
        T t12;
        T[] tArr2 = this.f13599a;
        kotlin.jvm.internal.f.c(tArr2);
        this._size--;
        if (i10 < this._size) {
            h(i10, this._size);
            int i13 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t13 = tArr2[i10];
                kotlin.jvm.internal.f.c(t13);
                T t14 = tArr2[i13];
                kotlin.jvm.internal.f.c(t14);
                if (((Comparable) t13).compareTo(t14) < 0) {
                    h(i10, i13);
                    g(i13);
                } else {
                    while (true) {
                        i11 = (i10 * 2) + 1;
                        if (i11 >= this._size) {
                            break;
                        }
                        tArr = this.f13599a;
                        kotlin.jvm.internal.f.c(tArr);
                        i12 = i11 + 1;
                        if (i12 < this._size) {
                            t11 = tArr[i12];
                            kotlin.jvm.internal.f.c(t11);
                            t12 = tArr[i11];
                            kotlin.jvm.internal.f.c(t12);
                            if (((Comparable) t11).compareTo(t12) < 0) {
                                i11 = i12;
                            }
                        }
                        t = tArr[i10];
                        kotlin.jvm.internal.f.c(t);
                        t10 = tArr[i11];
                        kotlin.jvm.internal.f.c(t10);
                        if (((Comparable) t).compareTo(t10) <= 0) {
                            break;
                        }
                        h(i10, i11);
                        i10 = i11;
                    }
                }
            } else {
                while (true) {
                    i11 = (i10 * 2) + 1;
                    if (i11 >= this._size) {
                        break;
                        break;
                    }
                    tArr = this.f13599a;
                    kotlin.jvm.internal.f.c(tArr);
                    i12 = i11 + 1;
                    if (i12 < this._size) {
                        t11 = tArr[i12];
                        kotlin.jvm.internal.f.c(t11);
                        t12 = tArr[i11];
                        kotlin.jvm.internal.f.c(t12);
                        if (((Comparable) t11).compareTo(t12) < 0) {
                            i11 = i12;
                        }
                    }
                    t = tArr[i10];
                    kotlin.jvm.internal.f.c(t);
                    t10 = tArr[i11];
                    kotlin.jvm.internal.f.c(t10);
                    if (((Comparable) t).compareTo(t10) <= 0) {
                        break;
                        break;
                    }
                    h(i10, i11);
                    i10 = i11;
                }
            }
        }
        T t15 = tArr2[this._size];
        kotlin.jvm.internal.f.c(t15);
        t15.c(null);
        t15.setIndex(-1);
        tArr2[this._size] = null;
        return t15;
    }

    public final T f() {
        T t;
        synchronized (this) {
            t = this._size > 0 ? (T) e(0) : null;
        }
        return t;
    }

    public final void g(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f13599a;
            kotlin.jvm.internal.f.c(tArr);
            int i11 = (i10 - 1) / 2;
            T t = tArr[i11];
            kotlin.jvm.internal.f.c(t);
            T t10 = tArr[i10];
            kotlin.jvm.internal.f.c(t10);
            if (((Comparable) t).compareTo(t10) <= 0) {
                return;
            }
            h(i10, i11);
            i10 = i11;
        }
    }

    public final void h(int i10, int i11) {
        T[] tArr = this.f13599a;
        kotlin.jvm.internal.f.c(tArr);
        T t = tArr[i11];
        kotlin.jvm.internal.f.c(t);
        T t10 = tArr[i10];
        kotlin.jvm.internal.f.c(t10);
        tArr[i10] = t;
        tArr[i11] = t10;
        t.setIndex(i10);
        t10.setIndex(i11);
    }
}
