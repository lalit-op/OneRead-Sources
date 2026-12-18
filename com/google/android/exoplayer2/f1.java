package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f1 f6103b = new f1(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6104a;

    public f1(boolean z10) {
        this.f6104a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && f1.class == obj.getClass() && this.f6104a == ((f1) obj).f6104a;
    }

    public final int hashCode() {
        return !this.f6104a ? 1 : 0;
    }
}
