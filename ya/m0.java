package ya;

import android.os.SystemClock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public long f19187b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19188c = new Object();

    public m0(long j10) {
        this.f19186a = j10;
    }

    public final boolean a() {
        synchronized (this.f19188c) {
            va.q.B.f17166j.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f19187b + this.f19186a > jElapsedRealtime) {
                return false;
            }
            this.f19187b = jElapsedRealtime;
            return true;
        }
    }
}
