package com.my.target;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class o0 extends RecyclerView.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f9542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x3 f9543b;

    public o0(l0 l0Var) {
        super(l0Var.a());
        this.f9542a = l0Var;
    }

    public void a() {
        x3 x3Var = this.f9543b;
        if (x3Var != null) {
            x3Var.a(this.f9542a);
        }
        this.f9543b = null;
    }

    public void a(x3 x3Var, int i10) {
        this.f9543b = x3Var;
        x3Var.a(this.f9542a, i10);
    }
}
