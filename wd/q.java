package wd;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f18600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Thread f18601c;
    public final /* synthetic */ com.google.firebase.crashlytics.internal.common.b d;

    public q(com.google.firebase.crashlytics.internal.common.b bVar, long j10, Throwable th2, Thread thread) {
        this.d = bVar;
        this.f18599a = j10;
        this.f18600b = th2;
        this.f18601c = thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.firebase.crashlytics.internal.common.b bVar = this.d;
        com.google.firebase.crashlytics.internal.common.c cVar = bVar.f8424m;
        if (cVar != null && cVar.f8432e.get()) {
            return;
        }
        long j10 = this.f18599a / 1000;
        String strF = bVar.f();
        if (strF == null) {
            Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
            return;
        }
        Throwable th2 = this.f18600b;
        Thread thread = this.f18601c;
        i0 i0Var = bVar.f8423l;
        i0Var.getClass();
        String strConcat = "Persisting non-fatal event for session ".concat(strF);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        i0Var.d(th2, thread, strF, "error", j10, false);
    }
}
