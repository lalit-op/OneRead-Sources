package wb;

import android.os.Handler;
import com.google.android.gms.internal.measurement.zzby;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static volatile zzby d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x4 f18113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.ads.nonagon.signalgeneration.o f18114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f18115c;

    public l(x4 x4Var) {
        com.google.android.gms.common.internal.l.h(x4Var);
        this.f18113a = x4Var;
        this.f18114b = new com.google.android.gms.ads.nonagon.signalgeneration.o(this, x4Var, 2);
    }

    public final void a() {
        this.f18115c = 0L;
        d().removeCallbacks(this.f18114b);
    }

    public abstract void b();

    public final void c(long j10) {
        a();
        if (j10 >= 0) {
            this.f18115c = this.f18113a.zzax().b();
            if (d().postDelayed(this.f18114b, j10)) {
                return;
            }
            this.f18113a.zzaA().f18035f.b(Long.valueOf(j10), "Failed to schedule delayed post. time");
        }
    }

    public final Handler d() {
        zzby zzbyVar;
        if (d != null) {
            return d;
        }
        synchronized (l.class) {
            if (d == null) {
                d = new zzby(this.f18113a.zzaw().getMainLooper());
            }
            zzbyVar = d;
        }
        return zzbyVar;
    }
}
