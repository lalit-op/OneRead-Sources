package ta;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<AdvertisingIdClient> f16290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CountDownLatch f16292c = new CountDownLatch(1);
    public boolean d = false;

    public a(AdvertisingIdClient advertisingIdClient, long j10) {
        this.f16290a = new WeakReference<>(advertisingIdClient);
        this.f16291b = j10;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AdvertisingIdClient advertisingIdClient;
        WeakReference<AdvertisingIdClient> weakReference = this.f16290a;
        try {
            if (this.f16292c.await(this.f16291b, TimeUnit.MILLISECONDS) || (advertisingIdClient = weakReference.get()) == null) {
                return;
            }
            advertisingIdClient.b();
            this.d = true;
        } catch (InterruptedException unused) {
            AdvertisingIdClient advertisingIdClient2 = weakReference.get();
            if (advertisingIdClient2 != null) {
                advertisingIdClient2.b();
                this.d = true;
            }
        }
    }
}
