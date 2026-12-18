package qb;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f15528a = new e();

    @Override // qb.c
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // qb.c
    public final long b() {
        return System.currentTimeMillis();
    }
}
