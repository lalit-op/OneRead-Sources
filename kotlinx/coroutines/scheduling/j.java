package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f13654a = rb.a.l0("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Long.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f13655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13656c;
    public static final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f13657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f13658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f13659g;

    static {
        int i10 = n.f13598a;
        if (i10 < 2) {
            i10 = 2;
        }
        f13655b = rb.a.m0("kotlinx.coroutines.scheduler.core.pool.size", i10, 1, 0, 8);
        f13656c = rb.a.m0("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        d = TimeUnit.SECONDS.toNanos(rb.a.l0("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f13657e = d.f13648a;
        f13658f = new h(0);
        f13659g = new h(1);
    }
}
