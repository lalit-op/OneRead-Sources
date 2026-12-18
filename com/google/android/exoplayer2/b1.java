package com.google.android.exoplayer2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f5939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l1[] f5940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object[] f5941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<Object, Integer> f5942l;

    public b1(List list, u9.b0 b0Var) {
        super(b0Var);
        int size = list.size();
        this.f5938h = new int[size];
        this.f5939i = new int[size];
        this.f5940j = new l1[size];
        this.f5941k = new Object[size];
        this.f5942l = new HashMap<>();
        Iterator it = list.iterator();
        int iO = 0;
        int iH = 0;
        int i10 = 0;
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            this.f5940j[i10] = t0Var.b();
            this.f5939i[i10] = iO;
            this.f5938h[i10] = iH;
            iO += this.f5940j[i10].o();
            iH += this.f5940j[i10].h();
            this.f5941k[i10] = t0Var.a();
            this.f5942l.put(this.f5941k[i10], Integer.valueOf(i10));
            i10++;
        }
        this.f5936f = iO;
        this.f5937g = iH;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int h() {
        return this.f5937g;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int o() {
        return this.f5936f;
    }
}
