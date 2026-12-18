package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class g5 extends m9 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9174g;

    public g5(String str, String str2, float f10, int i10, boolean z10) {
        super(str, str2, i10);
        this.f9174g = 0.0f;
        this.f9172e = f10;
        this.f9173f = z10;
    }

    public static g5 a(String str, float f10, int i10, boolean z10) {
        return new g5("mrcStat", str, f10, i10, z10);
    }

    public void a(float f10) {
        this.f9174g = f10;
    }

    public float d() {
        return this.f9174g;
    }
}
