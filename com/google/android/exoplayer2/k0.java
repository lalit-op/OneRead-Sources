package com.google.android.exoplayer2;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends c1 {
    public static final h8.b d = new h8.b(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6237c;

    public k0() {
        this.f6236b = false;
        this.f6237c = false;
    }

    public k0(boolean z10) {
        this.f6236b = true;
        this.f6237c = z10;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f6237c == k0Var.f6237c && this.f6236b == k0Var.f6236b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f6236b), Boolean.valueOf(this.f6237c)});
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 0);
        bundle.putBoolean(a(1), this.f6236b);
        bundle.putBoolean(a(2), this.f6237c);
        return bundle;
    }
}
