package wd;

import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Callable<zb.g<Void>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f18586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Thread f18587c;
    public final /* synthetic */ de.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18588e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.common.b f18589f;

    public l(com.google.firebase.crashlytics.internal.common.b bVar, long j10, Throwable th2, Thread thread, de.e eVar) {
        this.f18589f = bVar;
        this.f18585a = j10;
        this.f18586b = th2;
        this.f18587c = thread;
        this.d = eVar;
    }

    @Override // java.util.concurrent.Callable
    public final zb.g<Void> call() throws Throwable {
        long j10 = this.f18585a;
        long j11 = j10 / 1000;
        com.google.firebase.crashlytics.internal.common.b bVar = this.f18589f;
        String strF = bVar.f();
        if (strF == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
        } else {
            bVar.f8415c.d();
            Throwable th2 = this.f18586b;
            Thread thread = this.f18587c;
            i0 i0Var = bVar.f8423l;
            i0Var.getClass();
            String strConcat = "Persisting fatal event for session ".concat(strF);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strConcat, null);
            }
            i0Var.d(th2, thread, strF, "crash", j11, true);
            bVar.d(j10);
            de.e eVar = this.d;
            bVar.c(false, eVar);
            new f(bVar.f8417f);
            com.google.firebase.crashlytics.internal.common.b.a(bVar, f.f18563b);
            if (bVar.f8414b.b()) {
                Executor executor = bVar.f8416e.f18571a;
                return ((com.google.firebase.crashlytics.internal.settings.a) eVar).f8441i.get().f19910a.p(executor, new k(this, executor, strF));
            }
        }
        return zb.j.e(null);
    }
}
