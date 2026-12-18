package wd;

import android.util.Log;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements zb.f<de.b, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Executor f18590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f18591b;

    public m(n nVar, Executor executor) {
        this.f18591b = nVar;
        this.f18590a = executor;
    }

    @Override // zb.f
    public final zb.g<Void> h(de.b bVar) {
        if (bVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
        } else {
            n nVar = this.f18591b;
            com.google.firebase.crashlytics.internal.common.b.b(nVar.f18593b.f18595b);
            o oVar = nVar.f18593b;
            oVar.f18595b.f8423l.e(null, this.f18590a);
            oVar.f18595b.f8427p.d(null);
        }
        return zb.j.e(null);
    }
}
