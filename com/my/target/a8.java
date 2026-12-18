package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class a8 extends g5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8783i;

    public a8(String str, float f10, int i10, boolean z10) {
        super("playheadViewabilityValue", str, f10, i10, z10);
    }

    public static a8 b(String str, float f10, int i10, boolean z10) {
        return new a8(str, f10, i10, z10);
    }

    public void a(int i10) {
        this.f8783i = i10;
    }

    public void b(int i10) {
        this.f8782h = i10;
    }

    public int e() {
        return this.f8783i;
    }

    public int f() {
        return this.f8782h;
    }
}
