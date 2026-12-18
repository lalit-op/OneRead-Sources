package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public final class w6 extends m9 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10000g;

    public w6(String str, String str2, int i10) {
        super(str, str2, i10);
        this.f9999f = -1.0f;
        this.f10000g = -1.0f;
    }

    public static w6 a(String str, int i10) {
        return new w6("ovvStat", str, i10);
    }

    public void a(float f10) {
        this.f10000g = f10;
    }

    public void b(float f10) {
        this.f9999f = f10;
    }

    public void b(boolean z10) {
        this.f9998e = z10;
    }

    public float d() {
        return this.f10000g;
    }

    public float e() {
        return this.f9999f;
    }

    public boolean f() {
        return this.f9998e;
    }
}
