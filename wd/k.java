package wd;

import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements zb.f<de.b, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Executor f18582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f18584c;

    public k(l lVar, Executor executor, String str) {
        this.f18584c = lVar;
        this.f18582a = executor;
        this.f18583b = str;
    }

    @Override // zb.f
    public final zb.g<Void> h(de.b bVar) {
        if (bVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return zb.j.e(null);
        }
        zb.g[] gVarArr = new zb.g[2];
        l lVar = this.f18584c;
        gVarArr[0] = com.google.firebase.crashlytics.internal.common.b.b(lVar.f18589f);
        gVarArr[1] = lVar.f18589f.f8423l.e(lVar.f18588e ? this.f18583b : null, this.f18582a);
        return zb.j.f(Arrays.asList(gVarArr));
    }
}
