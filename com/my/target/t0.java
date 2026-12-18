package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class t0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t0 f9848p = new t0(4096);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t0 f9849q = new t0(64);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9852c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9859k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f9860l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f9861m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f9862n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f9863o;

    public t0(int i10) {
        this.f9863o = i10;
        this.f9850a = (i10 & 1) == 1;
        this.f9851b = (i10 & 2) == 2;
        this.f9852c = (i10 & 4) == 4;
        this.d = (i10 & 8) == 8;
        this.f9853e = (i10 & 16) == 16;
        this.f9854f = (i10 & 32) == 32;
        this.f9855g = (i10 & 64) == 64;
        this.f9856h = (i10 & 128) == 128;
        this.f9857i = (i10 & 256) == 256;
        this.f9858j = (i10 & 512) == 512;
        this.f9859k = (i10 & 1024) == 1024;
        this.f9860l = (i10 & 2048) == 2048;
        this.f9861m = (i10 & 4096) == 4096;
        this.f9862n = (i10 & 8192) == 8192;
    }

    public static t0 a(int i10) {
        return new t0(i10);
    }

    public int a() {
        return this.f9863o;
    }
}
