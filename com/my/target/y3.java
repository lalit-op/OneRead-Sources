package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class y3 implements x3, l0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3 f10040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x3.a f10041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10042c;

    public y3(b3 b3Var, x3.a aVar) {
        this.f10040a = b3Var;
        this.f10041b = aVar;
    }

    public static x3 a(b3 b3Var, x3.a aVar) {
        return new y3(b3Var, aVar);
    }

    @Override // com.my.target.x3
    public void a(l0 l0Var) {
        l0Var.setBanner(null);
        l0Var.setListener(null);
    }

    @Override // com.my.target.x3
    public void a(l0 l0Var, int i10) {
        this.f10042c = i10;
        this.f10041b.a(this.f10040a);
        l0Var.setBanner(this.f10040a);
        l0Var.setListener(this);
    }

    @Override // com.my.target.l0.a
    public void a(boolean z10) {
        this.f10041b.a(this.f10040a, z10, this.f10042c);
    }
}
