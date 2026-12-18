package mb;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb.b f14478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f14479b;

    public c0(d0 d0Var, lb.b bVar) {
        this.f14479b = d0Var;
        this.f14478a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.internal.h hVar;
        d0 d0Var = this.f14479b;
        a0 a0Var = (a0) d0Var.f14502f.f14492j.get(d0Var.f14499b);
        if (a0Var == null) {
            return;
        }
        lb.b bVar = this.f14478a;
        if (!(bVar.f13907b == 0)) {
            a0Var.m(bVar, null);
            return;
        }
        d0Var.f14501e = true;
        com.google.android.gms.common.api.a.e eVar = d0Var.f14498a;
        if (eVar.requiresSignIn()) {
            if (!d0Var.f14501e || (hVar = d0Var.f14500c) == null) {
                return;
            }
            eVar.getRemoteService(hVar, d0Var.d);
            return;
        }
        try {
            eVar.getRemoteService(null, eVar.getScopesForConnectionlessNonSignIn());
        } catch (SecurityException e4) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e4);
            eVar.disconnect("Failed to get service from broker.");
            a0Var.m(new lb.b(10), null);
        }
    }
}
