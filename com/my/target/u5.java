package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class u5 extends l<a6> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a6 f9923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9924i;

    public static class a implements l.a<a6> {
        @Override // com.my.target.l.a
        public q a() {
            return b6.b();
        }

        @Override // com.my.target.l.a
        public boolean b() {
            return false;
        }

        @Override // com.my.target.l.a
        public n<a6> c() {
            return z5.a();
        }

        @Override // com.my.target.l.a
        public m<a6> d() {
            return y5.a();
        }
    }

    public u5(j jVar, y4.a aVar, a6 a6Var, String str) {
        super(new a(), jVar, aVar);
        this.f9923h = a6Var;
        this.f9924i = str;
    }

    public static l<a6> a(a6 a6Var, j jVar, y4.a aVar) {
        return new u5(jVar, aVar, a6Var, null);
    }

    public static l<a6> a(j jVar, y4.a aVar) {
        return new u5(jVar, aVar, null, null);
    }

    public static l<a6> a(String str, j jVar, y4.a aVar) {
        return new u5(jVar, aVar, null, str);
    }

    @Override // com.my.target.l
    public void a(y4 y4Var, Context context, l.b<a6> bVar) {
        if (this.f9924i != null) {
            a6 a6VarA = a((a6) this.f9377a.d().a(this.f9924i, p.b(""), this.f9923h, this.f9378b, this.f9379c, y4Var, null, context), context);
            bVar.a(a6VarA, a6VarA == null ? "error occurred while handling result of response" : null);
            return;
        }
        a6 a6Var = this.f9923h;
        if (a6Var == null) {
            super.a(y4Var, context, bVar);
        } else {
            a6 a6VarA2 = a(a6Var, context);
            bVar.a(a6VarA2, a6VarA2 == null ? "error occurred while handling result of section" : null);
        }
    }
}
