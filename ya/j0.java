package ya;

import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.ads.zzfkr;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f19170a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zzfkr f19171b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19172c = 0;
    public final Object d = new Object();

    public final Looper a() {
        Looper looper;
        synchronized (this.d) {
            if (this.f19172c != 0) {
                com.google.android.gms.common.internal.l.i(this.f19170a, "Invalid state: handlerThread should already been initialized.");
            } else if (this.f19170a == null) {
                x0.a("Starting the looper thread.");
                HandlerThread handlerThread = new HandlerThread("LooperProvider");
                this.f19170a = handlerThread;
                handlerThread.start();
                this.f19171b = new zzfkr(this.f19170a.getLooper());
                x0.a("Looper thread started.");
            } else {
                x0.a("Resuming the looper thread");
                this.d.notifyAll();
            }
            this.f19172c++;
            looper = this.f19170a.getLooper();
        }
        return looper;
    }
}
