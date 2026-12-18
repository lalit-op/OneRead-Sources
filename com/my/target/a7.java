package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class a7 extends w8 {
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8781e;

    public a7(String str) {
        super("playheadReachedValue", str);
        this.d = -1.0f;
        this.f8781e = -1.0f;
    }

    public static a7 a(String str) {
        return new a7(str);
    }

    public void a(float f10) {
        this.f8781e = f10;
    }

    public void b(float f10) {
        this.d = f10;
    }

    public float d() {
        return this.f8781e;
    }

    public float e() {
        return this.d;
    }

    public String toString() {
        return "ProgressStat{value=" + this.d + ", pvalue=" + this.f8781e + '}';
    }
}
