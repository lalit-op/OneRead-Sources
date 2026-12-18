package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.RemoteException;
import oa.i;
import oa.n;
import oa.q;
import wa.e2;
import wa.n3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzauu extends qa.a {
    i zza;
    private final zzauy zzb;
    private final String zzc;
    private final zzauv zzd = new zzauv();
    private n zze;

    public zzauu(zzauy zzauyVar, String str) {
        this.zzb = zzauyVar;
        this.zzc = str;
    }

    @Override // qa.a
    public final String getAdUnitId() {
        return this.zzc;
    }

    @Override // qa.a
    public final i getFullScreenContentCallback() {
        return this.zza;
    }

    @Override // qa.a
    public final n getOnPaidEventListener() {
        return this.zze;
    }

    @Override // qa.a
    public final q getResponseInfo() {
        e2 e2VarZzf;
        try {
            e2VarZzf = this.zzb.zzf();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
            e2VarZzf = null;
        }
        return new q(e2VarZzf);
    }

    @Override // qa.a
    public final void setFullScreenContentCallback(i iVar) {
        this.zza = iVar;
        this.zzd.zzg(iVar);
    }

    @Override // qa.a
    public final void setImmersiveMode(boolean z10) {
        try {
            this.zzb.zzg(z10);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // qa.a
    public final void setOnPaidEventListener(n nVar) {
        this.zze = nVar;
        try {
            this.zzb.zzh(new n3(nVar));
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // qa.a
    public final void show(Activity activity) {
        try {
            this.zzb.zzi(new sb.b(activity), this.zzd);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
