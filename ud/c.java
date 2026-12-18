package ud;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1.b f16736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TimeUnit f16737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16738c = new Object();
    public CountDownLatch d;

    public c(r1.b bVar, TimeUnit timeUnit) {
        this.f16736a = bVar;
        this.f16737b = timeUnit;
    }

    @Override // ud.a
    public final void e(Bundle bundle) {
        synchronized (this.f16738c) {
            a0.b bVar = a0.b.O;
            bVar.w("Logging event _ae to Firebase Analytics with params " + bundle);
            this.d = new CountDownLatch(1);
            this.f16736a.e(bundle);
            bVar.w("Awaiting app exception callback from Analytics...");
            try {
                if (this.d.await(500, this.f16737b)) {
                    bVar.w("App exception callback received from Analytics listener.");
                } else {
                    bVar.x("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                }
            } catch (InterruptedException unused) {
                Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
            }
            this.d = null;
        }
    }

    @Override // ud.b
    public final void h(Bundle bundle, String str) {
        CountDownLatch countDownLatch = this.d;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
