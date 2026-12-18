package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static m f7325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f7326c = new n(0, 0, 0, false, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f7327a;

    public static synchronized m a() {
        if (f7325b == null) {
            f7325b = new m();
        }
        return f7325b;
    }
}
