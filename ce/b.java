package ce;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import wd.j0;
import wd.z;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f5109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f5110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5111c;
    public final /* synthetic */ z d;

    public /* synthetic */ b(c cVar, h hVar, boolean z10, z zVar) {
        this.f5109a = cVar;
        this.f5110b = hVar;
        this.f5111c = z10;
        this.d = zVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    public final void a(Exception exc) throws Throwable {
        c cVar = this.f5109a;
        cVar.getClass();
        h hVar = this.f5110b;
        if (exc != null) {
            hVar.c(exc);
            return;
        }
        if (this.f5111c) {
            boolean z10 = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new alldocumentreader.office.viewer.filereader.main.a(11, cVar, countDownLatch)).start();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ExecutorService executorService = j0.f18581a;
            boolean z11 = false;
            try {
                long nanos = timeUnit.toNanos(2L);
                long jNanoTime = System.nanoTime() + nanos;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            nanos = jNanoTime - System.nanoTime();
                            z11 = true;
                        } catch (Throwable th2) {
                            th = th2;
                            z10 = z11;
                            if (z10) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (z10) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z11) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th4) {
                th = th4;
                z10 = false;
            }
        }
        hVar.d(this.d);
    }
}
