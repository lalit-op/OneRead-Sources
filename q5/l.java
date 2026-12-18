package q5;

import android.annotation.SuppressLint;
import androidx.work.ListenableWorker;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.futures.a f15439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f15441c;

    public l(m mVar, androidx.work.impl.utils.futures.a aVar, String str) {
        this.f15441c = mVar;
        this.f15439a = aVar;
        this.f15440b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    @SuppressLint({"SyntheticAccessor"})
    public final void run() {
        String str = this.f15440b;
        m mVar = this.f15441c;
        try {
            try {
                ListenableWorker.a aVar = (ListenableWorker.a) this.f15439a.get();
                if (aVar == null) {
                    p5.h.c().b(m.t, String.format("%s returned a null result. Treating it as a failure.", mVar.f15445e.f18896c), new Throwable[0]);
                } else {
                    p5.h.c().a(m.t, String.format("%s returned a %s result.", mVar.f15445e.f18896c, aVar), new Throwable[0]);
                    mVar.f15448h = aVar;
                }
            } catch (InterruptedException e4) {
                e = e4;
                p5.h.c().b(m.t, String.format("%s failed because it threw an exception/error", str), e);
            } catch (CancellationException e10) {
                p5.h.c().d(m.t, String.format("%s was cancelled", str), e10);
            } catch (ExecutionException e11) {
                e = e11;
                p5.h.c().b(m.t, String.format("%s failed because it threw an exception/error", str), e);
            }
            mVar.c();
        } catch (Throwable th2) {
            mVar.c();
            throw th2;
        }
    }
}
