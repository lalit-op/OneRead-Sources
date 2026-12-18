package vd;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {
    @Override // vd.b
    public final void g(a aVar) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
        }
    }
}
