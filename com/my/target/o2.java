package com.my.target;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o2 extends l<r2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<p> f9545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w7 f9546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f9547j;

    public static class b implements l.a<r2> {
        public b() {
        }

        @Override // com.my.target.l.a
        public q a() {
            return q.a();
        }

        @Override // com.my.target.l.a
        public boolean b() {
            return true;
        }

        @Override // com.my.target.l.a
        public n<r2> c() {
            return q2.a();
        }

        @Override // com.my.target.l.a
        public m<r2> d() {
            return p2.a();
        }
    }

    public o2(j jVar, y4.a aVar, int i10) {
        this(null, jVar, aVar, i10);
    }

    public o2(List<p> list, j jVar, y4.a aVar, int i10) {
        super(new b(), jVar, aVar);
        this.f9545h = list;
        this.f9546i = w7.a(i10 * 1000);
    }

    public static l<r2> a(j jVar, y4.a aVar, int i10) {
        return new o2(jVar, aVar, i10);
    }

    public static l<r2> a(p pVar, j jVar, y4.a aVar, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVar);
        return new o2(arrayList, jVar, aVar, i10);
    }

    public static l<r2> a(List<p> list, j jVar, y4.a aVar, int i10) {
        return new o2(list, jVar, aVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(y4 y4Var, Context context) {
        this.f9546i.b(this.f9547j);
        a((o) null, "ad loading timeout", y4Var, context);
    }

    @Override // com.my.target.l
    public l<r2> a(y4 y4Var, Context context) {
        if (this.f9547j == null) {
            this.f9547j = new u9.p(3, this, y4Var, context);
        }
        this.f9546i.a(this.f9547j);
        return super.a(y4Var, context);
    }

    @Override // com.my.target.l
    public void a(y4 y4Var, Context context, l.b<r2> bVar) {
        if (this.f9545h == null) {
            super.a(y4Var, context, bVar);
        } else {
            r2 r2VarA = a(a(this.f9545h, (o) null, (m<o>) this.f9377a.d(), q1.d(), y4Var, context), context);
            bVar.a(r2VarA, r2VarA != null ? null : "error occurred while handling result of request");
        }
    }
}
