package com.google.android.exoplayer2;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends c1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f6899c = new a0(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6900b;

    public w0() {
        this.f6900b = -1.0f;
    }

    public w0(float f10) {
        ka.a.b("percent must be in the range of [0, 100]", f10 >= 0.0f && f10 <= 100.0f);
        this.f6900b = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w0) {
            return this.f6900b == ((w0) obj).f6900b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f6900b)});
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), 1);
        bundle.putFloat(Integer.toString(1, 36), this.f6900b);
        return bundle;
    }
}
