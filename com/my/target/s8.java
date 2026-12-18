package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class s8 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l8 f9842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9843c = true;

    public static s8 e() {
        return new s8();
    }

    @Override // com.my.target.o
    public int a() {
        return this.f9842b == null ? 0 : 1;
    }

    public void a(l8 l8Var) {
        this.f9842b = l8Var;
    }

    public void a(boolean z10) {
        this.f9843c = z10;
    }

    public l8 c() {
        return this.f9842b;
    }

    public boolean d() {
        return this.f9843c;
    }
}
