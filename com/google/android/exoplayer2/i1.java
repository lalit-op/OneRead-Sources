package com.google.android.exoplayer2;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends c1 {
    public static final n4.m d = new n4.m(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6158c;

    public i1(int i10) {
        ka.a.b("maxStars must be a positive integer", i10 > 0);
        this.f6157b = i10;
        this.f6158c = -1.0f;
    }

    public i1(int i10, float f10) {
        boolean z10 = false;
        ka.a.b("maxStars must be a positive integer", i10 > 0);
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        ka.a.b("starRating is out of range [0, maxStars]", z10);
        this.f6157b = i10;
        this.f6158c = f10;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f6157b == i1Var.f6157b && this.f6158c == i1Var.f6158c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6157b), Float.valueOf(this.f6158c)});
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 2);
        bundle.putInt(a(1), this.f6157b);
        bundle.putFloat(a(2), this.f6158c);
        return bundle;
    }
}
