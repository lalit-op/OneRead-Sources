package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import oa.i;
import oa.n;
import wa.d4;
import wa.e2;
import wa.e4;
import wa.j;
import wa.n0;
import wa.n3;
import wa.o2;
import wa.q;
import wa.s;
import wa.v;
import wa.w3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbkh extends pa.b {
    private final Context zza;
    private final d4 zzb;
    private final n0 zzc;
    private final String zzd;
    private final zzbnc zze;
    private pa.d zzf;
    private i zzg;
    private n zzh;

    public zzbkh(Context context, String str) {
        zzbnc zzbncVar = new zzbnc();
        this.zze = zzbncVar;
        this.zza = context;
        this.zzd = str;
        this.zzb = d4.f17655a;
        q qVar = s.f17771f.f17773b;
        e4 e4Var = new e4();
        qVar.getClass();
        this.zzc = (n0) new j(qVar, context, e4Var, str, zzbncVar).d(context, false);
    }

    @Override // za.a
    public final String getAdUnitId() {
        return this.zzd;
    }

    @Override // pa.b
    public final pa.d getAppEventListener() {
        return this.zzf;
    }

    @Override // za.a
    public final i getFullScreenContentCallback() {
        return this.zzg;
    }

    @Override // za.a
    public final n getOnPaidEventListener() {
        return this.zzh;
    }

    @Override // za.a
    public final oa.q getResponseInfo() {
        e2 e2VarZzk = null;
        try {
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                e2VarZzk = n0Var.zzk();
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        return new oa.q(e2VarZzk);
    }

    @Override // pa.b
    public final void setAppEventListener(pa.d dVar) {
        try {
            this.zzf = dVar;
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                n0Var.zzG(dVar != null ? new zzatt(dVar) : null);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // za.a
    public final void setFullScreenContentCallback(i iVar) {
        try {
            this.zzg = iVar;
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                n0Var.zzJ(new v(iVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // za.a
    public final void setImmersiveMode(boolean z10) {
        try {
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                n0Var.zzL(z10);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // za.a
    public final void setOnPaidEventListener(n nVar) {
        try {
            this.zzh = nVar;
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                n0Var.zzP(new n3(nVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // za.a
    public final void show(Activity activity) {
        if (activity == null) {
            zzbza.zzj("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                n0Var.zzW(new sb.b(activity));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void zza(o2 o2Var, oa.c cVar) {
        try {
            n0 n0Var = this.zzc;
            if (n0Var != null) {
                d4 d4Var = this.zzb;
                Context context = this.zza;
                d4Var.getClass();
                n0Var.zzy(d4.a(context, o2Var), new w3(cVar, this));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
            cVar.onAdFailedToLoad(new oa.j(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }
}
