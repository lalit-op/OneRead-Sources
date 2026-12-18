package androidx.work;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k2.c;
import p5.g;
import p5.n;
import p5.o;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f4390a = a(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f4391b = a(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f4392c;
    public final g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f4393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4396h;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public static final class C0032a {
    }

    public interface b {
        a a();
    }

    public a(C0032a c0032a) {
        String str = o.f15219a;
        this.f4392c = new n();
        this.d = new g();
        this.f4393e = new c(2);
        this.f4394f = 4;
        this.f4395g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f4396h = 20;
    }

    public static ExecutorService a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new p5.a(z10));
    }
}
