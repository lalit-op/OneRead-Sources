package com.my.target;

import android.content.Context;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
public class i7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u6 f9246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9248c = true;

    public i7(u6 u6Var, Context context) {
        this.f9246a = u6Var;
        this.f9247b = context;
    }

    public static i7 a(u6 u6Var, Context context) {
        return new i7(u6Var, context);
    }

    public k7 a(d9 d9Var, boolean z10) {
        return new k7(this.f9247b, d9Var, z10, this.f9248c);
    }

    public s0 a() {
        return new s0(this.f9247b);
    }

    public y6 a(k4<VideoData> k4Var) {
        return y6.a(k4Var, this.f9246a, this.f9247b);
    }

    public void a(boolean z10) {
        this.f9248c = z10;
    }

    public d4 b() {
        return new h7(this.f9247b, this);
    }

    public h9 b(d9 d9Var, boolean z10) {
        return new h9(this.f9247b, d9Var, z10);
    }

    public d4 c() {
        return new p7(this.f9247b, this.f9248c);
    }
}
