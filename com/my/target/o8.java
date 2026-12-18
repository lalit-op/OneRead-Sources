package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class o8 extends l<s8> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s8 f9559h;

    public static class b implements l.a<s8> {
        public b() {
        }

        @Override // com.my.target.l.a
        public q a() {
            return q.a();
        }

        @Override // com.my.target.l.a
        public boolean b() {
            return false;
        }

        @Override // com.my.target.l.a
        public n<s8> c() {
            return r8.a();
        }

        @Override // com.my.target.l.a
        public m<s8> d() {
            return q8.a();
        }
    }

    public o8(j jVar, y4.a aVar, s8 s8Var) {
        super(new b(), jVar, aVar);
        this.f9559h = s8Var;
    }

    public static l<s8> a(j jVar, y4.a aVar) {
        return new o8(jVar, aVar, null);
    }

    public static l<s8> a(s8 s8Var, j jVar, y4.a aVar) {
        return new o8(jVar, aVar, s8Var);
    }

    @Override // com.my.target.l
    public void a(y4 y4Var, Context context, l.b<s8> bVar) {
        s8 s8Var = this.f9559h;
        if (s8Var == null) {
            super.a(y4Var, context, bVar);
        } else {
            s8 s8VarA = a(s8Var, context);
            bVar.a(s8VarA, s8VarA != null ? null : "error occurred while handling result of request");
        }
    }
}
