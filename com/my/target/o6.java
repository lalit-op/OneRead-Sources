package com.my.target;

import android.content.Context;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
public final class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u6 f9556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9558c = true;

    public o6(u6 u6Var, Context context) {
        this.f9556a = u6Var;
        this.f9557b = context;
    }

    public static o6 a(u6 u6Var, Context context) {
        return new o6(u6Var, context);
    }

    public t a() {
        return n4.a(this.f9558c, this.f9557b);
    }

    public y6 a(k4<VideoData> k4Var) {
        return y6.a(k4Var, this.f9556a, this.f9557b);
    }

    public void a(boolean z10) {
        this.f9558c = z10;
    }
}
