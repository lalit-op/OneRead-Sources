package com.google.common.collect;

import java.util.Comparator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparator<? super T> f8361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T[] f8362c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @CheckForNull
    public T f8363e;

    public g0(int i10, Comparator comparator) {
        if (comparator == null) {
            throw new NullPointerException("comparator");
        }
        this.f8361b = comparator;
        this.f8360a = i10;
        com.google.common.base.f.b(i10, "k (%s) must be >= 0", i10 >= 0);
        com.google.common.base.f.b(i10, "k (%s) must be <= Integer.MAX_VALUE / 2", i10 <= 1073741823);
        long j10 = ((long) i10) * ((long) 2);
        int i11 = (int) j10;
        if (j10 == ((long) i11)) {
            this.f8362c = (T[]) new Object[i11];
            this.d = 0;
            this.f8363e = null;
        } else {
            StringBuilder sb2 = new StringBuilder(51);
            sb2.append("overflow: checkedMultiply(");
            sb2.append(i10);
            sb2.append(", 2)");
            throw new ArithmeticException(sb2.toString());
        }
    }
}
