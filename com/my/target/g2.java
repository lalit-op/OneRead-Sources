package com.my.target;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g2 extends l<j2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<p> f9169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w7 f9170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f9171j;

    public static class b implements l.a<j2> {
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
        public n<j2> c() {
            return i2.a();
        }

        @Override // com.my.target.l.a
        public m<j2> d() {
            return h2.a();
        }
    }

    public g2(j jVar, y4.a aVar, int i10) {
        this(null, jVar, aVar, i10);
    }

    public g2(List<p> list, j jVar, y4.a aVar, int i10) {
        super(new b(), jVar, aVar);
        this.f9169h = list;
        this.f9170i = w7.a(i10 * 1000);
    }

    public static l<j2> a(j jVar, y4.a aVar, int i10) {
        return new g2(jVar, aVar, i10);
    }

    public static l<j2> a(p pVar, j jVar, y4.a aVar, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVar);
        return new g2(arrayList, jVar, aVar, i10);
    }

    public static l<j2> a(List<p> list, j jVar, y4.a aVar, int i10) {
        return new g2(list, jVar, aVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(y4 y4Var, Context context) {
        this.f9170i.b(this.f9171j);
        a((o) null, "ad loading timeout", y4Var, context);
    }

    @Override // com.my.target.l
    public l<j2> a(y4 y4Var, Context context) {
        if (this.f9171j == null) {
            this.f9171j = new r.a(3, this, y4Var, context);
        }
        this.f9170i.a(this.f9171j);
        return super.a(y4Var, context);
    }

    @Override // com.my.target.l
    public void a(y4 y4Var, Context context, l.b<j2> bVar) {
        if (this.f9169h == null) {
            super.a(y4Var, context, bVar);
        } else {
            j2 j2VarA = a(a(this.f9169h, (o) null, (m<o>) this.f9377a.d(), q1.d(), y4Var, context), context);
            bVar.a(j2VarA, j2VarA != null ? null : "error occurred while handling result of request");
        }
    }
}
