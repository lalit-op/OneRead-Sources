package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class z7 extends w8 {
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10072f;

    public z7(String str) {
        super("playheadTimerValue", str);
        this.f10072f = 1;
    }

    public static z7 a(String str) {
        return new z7(str);
    }

    public void a(int i10) {
        this.f10071e = i10;
    }

    public void b(int i10) {
        this.f10072f = i10;
    }

    public void c(int i10) {
        this.d = i10;
    }

    public int d() {
        return this.f10071e;
    }

    public int e() {
        return this.f10072f;
    }

    public int f() {
        return this.d;
    }
}
