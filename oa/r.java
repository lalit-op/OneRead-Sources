package oa;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15069c;

    public r(int i10, int i11, int i12) {
        this.f15067a = i10;
        this.f15068b = i11;
        this.f15069c = i12;
    }

    public final String toString() {
        return String.format(Locale.US, "%d.%d.%d", Integer.valueOf(this.f15067a), Integer.valueOf(this.f15068b), Integer.valueOf(this.f15069c));
    }
}
