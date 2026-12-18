package oa;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbza;
import javax.annotation.concurrent.GuardedBy;
import wa.h2;
import wa.s3;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15070a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public h2 f15071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public a f15072c;

    public static abstract class a {
        public void onVideoEnd() {
        }

        public void onVideoMute(boolean z10) {
        }

        public void onVideoPause() {
        }

        public void onVideoPlay() {
        }

        public void onVideoStart() {
        }
    }

    public final void a(a aVar) {
        synchronized (this.f15070a) {
            this.f15072c = aVar;
            h2 h2Var = this.f15071b;
            if (h2Var != null) {
                try {
                    h2Var.zzm(new s3(aVar));
                } catch (RemoteException e4) {
                    zzbza.zzh("Unable to call setVideoLifecycleCallbacks on video controller.", e4);
                }
            }
        }
    }

    public final void b(h2 h2Var) {
        synchronized (this.f15070a) {
            this.f15071b = h2Var;
            a aVar = this.f15072c;
            if (aVar != null) {
                a(aVar);
            }
        }
    }
}
