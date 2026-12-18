package ka;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class t implements c {
    @Override // ka.c
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // ka.c
    public final long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // ka.c
    public final u c(Looper looper, Handler.Callback callback) {
        return new u(new Handler(looper, callback));
    }

    @Override // ka.c
    public final void d() {
    }
}
