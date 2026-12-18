package p8;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import j8.r;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f15256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f15257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15258c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ c(i iVar, j8.j jVar, int i10, Runnable runnable) {
        this.f15256a = iVar;
        this.f15257b = jVar;
        this.f15258c = i10;
        this.d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final r rVar = this.f15257b;
        final int i10 = this.f15258c;
        Runnable runnable = this.d;
        final i iVar = this.f15256a;
        r8.a aVar = iVar.f15278f;
        int i11 = 1;
        try {
            try {
                q8.d dVar = iVar.f15276c;
                Objects.requireNonNull(dVar);
                aVar.a(new s6.b(dVar, i11));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) iVar.f15274a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    iVar.a(rVar, i10);
                } else {
                    aVar.a(new r8.a.InterfaceC0188a() { // from class: p8.d
                        @Override // r8.a.InterfaceC0188a
                        public final Object c() {
                            iVar.d.a(rVar, i10 + 1);
                            return null;
                        }
                    });
                }
            } catch (SynchronizationException unused) {
                iVar.d.a(rVar, i10 + 1);
            }
        } finally {
            runnable.run();
        }
    }
}
