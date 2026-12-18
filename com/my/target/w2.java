package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class w2 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t2 f9992b;

    public static w2 d() {
        return new w2();
    }

    @Override // com.my.target.o
    public int a() {
        return this.f9992b != null ? 1 : 0;
    }

    public void a(t2 t2Var) {
        this.f9992b = t2Var;
    }

    public t2 c() {
        return this.f9992b;
    }
}
