package com.my.target;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<p4> f9549a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9550b = 60;

    public static final o4 c() {
        return new o4();
    }

    public int a() {
        return this.f9550b;
    }

    public void a(int i10) {
        this.f9550b = i10;
    }

    public void a(p4 p4Var) {
        int size = this.f9549a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (p4Var.f() > this.f9549a.get(i10).f()) {
                this.f9549a.add(i10, p4Var);
                return;
            }
        }
        this.f9549a.add(p4Var);
    }

    public boolean b() {
        return !this.f9549a.isEmpty();
    }

    public p4 d() {
        if (this.f9549a.isEmpty()) {
            return null;
        }
        return this.f9549a.remove(0);
    }
}
