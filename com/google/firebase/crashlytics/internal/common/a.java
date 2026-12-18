package com.google.firebase.crashlytics.internal.common;

import android.util.Log;
import de.e;
import java.util.concurrent.TimeoutException;
import wd.j0;
import wd.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f8411a;

    public a(b bVar) {
        this.f8411a = bVar;
    }

    public final void a(e eVar, Thread thread, Throwable th2) {
        b bVar = this.f8411a;
        synchronized (bVar) {
            String str = "Handling uncaught exception \"" + th2 + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            try {
                try {
                    j0.a(bVar.f8416e.b(new l(bVar, System.currentTimeMillis(), th2, thread, eVar)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e4) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e4);
            }
        }
    }
}
