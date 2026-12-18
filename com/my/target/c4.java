package com.my.target;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c4 implements f4, e7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e7 f8867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f4.a f8868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f8869c;
    public final List<b> d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<b3> f8870e;

    public c4(e7 e7Var, List<b3> list, f4.a aVar) {
        this.f8867a = e7Var;
        this.f8868b = aVar;
        this.f8870e = new ArrayList(list);
        this.f8869c = new boolean[list.size()];
        e7Var.setListener(this);
    }

    public static f4 a(e7 e7Var, List<b3> list, f4.a aVar) {
        return new c4(e7Var, list, aVar);
    }

    @Override // com.my.target.x3.a
    public void a(b bVar) {
        if (this.d.contains(bVar)) {
            return;
        }
        this.f8868b.c(bVar);
        this.d.add(bVar);
    }

    @Override // com.my.target.x3.a
    public void a(b bVar, boolean z10, int i10) {
        if (!this.f8867a.a(i10)) {
            this.f8867a.b(i10);
        } else if (z10) {
            this.f8868b.a(bVar);
        }
    }

    @Override // com.my.target.e7.a
    public void a(int[] iArr) {
        for (int i10 : iArr) {
            if (i10 >= 0) {
                boolean[] zArr = this.f8869c;
                if (i10 < zArr.length && !zArr[i10]) {
                    zArr[i10] = true;
                    this.f8868b.b(this.f8870e.get(i10));
                }
            }
        }
    }
}
