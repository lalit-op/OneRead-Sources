package com.google.android.gms.common.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.android.gms.common.api.a.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f7338c = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7339b = null;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            return k.a(this.f7339b, ((p) obj).f7339b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7339b});
    }
}
