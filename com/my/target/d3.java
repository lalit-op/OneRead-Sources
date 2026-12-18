package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class d3 extends l<o3> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o3 f8946h;

    public static class b implements l.a<o3> {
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
        public n<o3> c() {
            return n3.a();
        }

        @Override // com.my.target.l.a
        public m<o3> d() {
            return m3.a();
        }
    }

    public d3(j jVar, y4.a aVar, o3 o3Var) {
        super(new b(), jVar, aVar);
        this.f8946h = o3Var;
    }

    public static l<o3> a(j jVar, y4.a aVar) {
        return new d3(jVar, aVar, null);
    }

    public static l<o3> a(o3 o3Var, j jVar, y4.a aVar) {
        return new d3(jVar, aVar, o3Var);
    }

    @Override // com.my.target.l
    public void a(y4 y4Var, Context context, l.b<o3> bVar) {
        o3 o3Var = this.f8946h;
        if (o3Var == null) {
            super.a(y4Var, context, bVar);
        } else {
            o3 o3VarA = a(o3Var, context);
            bVar.a(o3VarA, o3VarA != null ? null : "error occurred while handling result of request");
        }
    }
}
