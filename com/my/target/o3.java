package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class o3 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z2 f9548b;

    public static o3 d() {
        return new o3();
    }

    @Override // com.my.target.o
    public int a() {
        return this.f9548b == null ? 0 : 1;
    }

    public void a(z2 z2Var) {
        this.f9548b = z2Var;
    }

    public z2 c() {
        return this.f9548b;
    }
}
