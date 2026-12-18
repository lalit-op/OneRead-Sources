package wa;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends oa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17762a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public oa.b f17763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s2 f17764c;

    public q2(s2 s2Var) {
        this.f17764c = s2Var;
    }

    @Override // oa.b, wa.a
    public final void onAdClicked() {
        synchronized (this.f17762a) {
            oa.b bVar = this.f17763b;
            if (bVar != null) {
                bVar.onAdClicked();
            }
        }
    }

    @Override // oa.b
    public final void onAdClosed() {
        synchronized (this.f17762a) {
            oa.b bVar = this.f17763b;
            if (bVar != null) {
                bVar.onAdClosed();
            }
        }
    }

    @Override // oa.b
    public final void onAdFailedToLoad(oa.j jVar) {
        h2 h2VarZzl;
        s2 s2Var = this.f17764c;
        oa.s sVar = s2Var.f17780c;
        n0 n0Var = s2Var.f17785i;
        if (n0Var != null) {
            try {
                h2VarZzl = n0Var.zzl();
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
                h2VarZzl = null;
            }
        } else {
            h2VarZzl = null;
        }
        sVar.b(h2VarZzl);
        synchronized (this.f17762a) {
            oa.b bVar = this.f17763b;
            if (bVar != null) {
                bVar.onAdFailedToLoad(jVar);
            }
        }
    }

    @Override // oa.b
    public final void onAdImpression() {
        synchronized (this.f17762a) {
            oa.b bVar = this.f17763b;
            if (bVar != null) {
                bVar.onAdImpression();
            }
        }
    }

    @Override // oa.b
    public final void onAdLoaded() {
        h2 h2VarZzl;
        s2 s2Var = this.f17764c;
        oa.s sVar = s2Var.f17780c;
        n0 n0Var = s2Var.f17785i;
        if (n0Var != null) {
            try {
                h2VarZzl = n0Var.zzl();
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
                h2VarZzl = null;
            }
        } else {
            h2VarZzl = null;
        }
        sVar.b(h2VarZzl);
        synchronized (this.f17762a) {
            oa.b bVar = this.f17763b;
            if (bVar != null) {
                bVar.onAdLoaded();
            }
        }
    }

    @Override // oa.b
    public final void onAdOpened() {
        synchronized (this.f17762a) {
            oa.b bVar = this.f17763b;
            if (bVar != null) {
                bVar.onAdOpened();
            }
        }
    }
}
