package com.google.android.exoplayer2;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends c1 {
    public static final a5.a d = new a5.a(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6239c;

    public k1() {
        this.f6238b = false;
        this.f6239c = false;
    }

    public k1(boolean z10) {
        this.f6238b = true;
        this.f6239c = z10;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return this.f6239c == k1Var.f6239c && this.f6238b == k1Var.f6238b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f6238b), Boolean.valueOf(this.f6239c)});
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 3);
        bundle.putBoolean(a(1), this.f6238b);
        bundle.putBoolean(a(2), this.f6239c);
        return bundle;
    }
}
