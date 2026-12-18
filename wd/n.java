package wd;

import android.util.Log;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Callable<zb.g<Void>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Boolean f18592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f18593b;

    public n(o oVar, Boolean bool) {
        this.f18593b = oVar;
        this.f18592a = bool;
    }

    @Override // java.util.concurrent.Callable
    public final zb.g<Void> call() {
        Boolean bool = this.f18592a;
        boolean zBooleanValue = bool.booleanValue();
        o oVar = this.f18593b;
        if (zBooleanValue) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean zBooleanValue2 = bool.booleanValue();
            a0 a0Var = oVar.f18595b.f8414b;
            if (!zBooleanValue2) {
                a0Var.getClass();
                throw new IllegalStateException("An invalid data collection token was used.");
            }
            a0Var.f18543h.d(null);
            Executor executor = oVar.f18595b.f8416e.f18571a;
            return oVar.f18594a.p(executor, new m(this, executor));
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        com.google.firebase.crashlytics.internal.common.b bVar = oVar.f18595b;
        Iterator it = be.d.f(bVar.f8418g.f4785b.listFiles(com.google.firebase.crashlytics.internal.common.b.f8412r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        com.google.firebase.crashlytics.internal.common.b bVar2 = oVar.f18595b;
        be.d dVar = bVar2.f8423l.f18578b.f4782b;
        be.c.a(be.d.f(dVar.d.listFiles()));
        be.c.a(be.d.f(dVar.f4787e.listFiles()));
        be.c.a(be.d.f(dVar.f4788f.listFiles()));
        bVar2.f8427p.d(null);
        return zb.j.e(null);
    }
}
