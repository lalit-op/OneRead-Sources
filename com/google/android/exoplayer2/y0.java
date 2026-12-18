package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements h {
    public static final y0 d = new y0(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6925c;

    public y0(float f10, float f11) {
        ka.a.c(f10 > 0.0f);
        ka.a.c(f11 > 0.0f);
        this.f6923a = f10;
        this.f6924b = f11;
        this.f6925c = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y0.class != obj.getClass()) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f6923a == y0Var.f6923a && this.f6924b == y0Var.f6924b;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f6924b) + ((Float.floatToRawIntBits(this.f6923a) + 527) * 31);
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(Integer.toString(0, 36), this.f6923a);
        bundle.putFloat(Integer.toString(1, 36), this.f6924b);
        return bundle;
    }

    public final String toString() {
        return ka.z.l("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f6923a), Float.valueOf(this.f6924b));
    }
}
