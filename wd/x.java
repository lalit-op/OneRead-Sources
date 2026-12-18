package wd;

import android.util.Log;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f18626a;

    public x(w wVar) {
        this.f18626a = wVar;
    }

    @Override // java.util.concurrent.Callable
    public final Boolean call() {
        com.google.firebase.crashlytics.internal.common.b bVar = this.f18626a.f18617h;
        h2.c cVar = bVar.f8415c;
        be.d dVar = (be.d) cVar.f11748b;
        String str = (String) cVar.f11747a;
        dVar.getClass();
        if (!new File(dVar.f4785b, str).exists()) {
            String strF = bVar.f();
            boolean z10 = strF != null && bVar.f8421j.d(strF);
            return Boolean.valueOf(z10);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
        }
        be.d dVar2 = (be.d) cVar.f11748b;
        String str2 = (String) cVar.f11747a;
        dVar2.getClass();
        new File(dVar2.f4785b, str2).delete();
        return Boolean.valueOf(z10);
    }
}
