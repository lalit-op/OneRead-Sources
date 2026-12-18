package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.l;
import wa.e2;
import wa.n0;
import wa.u;
import wa.x1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcof extends zzaux {
    private final zzcoe zza;
    private final n0 zzb;
    private final zzeua zzc;
    private boolean zzd = false;

    public zzcof(zzcoe zzcoeVar, n0 n0Var, zzeua zzeuaVar) {
        this.zza = zzcoeVar;
        this.zzb = n0Var;
        this.zzc = zzeuaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final n0 zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final e2 zzf() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzgp)).booleanValue()) {
            return this.zza.zzl();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final void zzg(boolean z10) {
        this.zzd = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final void zzh(x1 x1Var) {
        l.d("setOnPaidEventListener must be called on the main UI thread.");
        zzeua zzeuaVar = this.zzc;
        if (zzeuaVar != null) {
            zzeuaVar.zzo(x1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final void zzi(sb.a aVar, zzavf zzavfVar) {
        try {
            this.zzc.zzq(zzavfVar);
            this.zza.zzd((Activity) sb.b.I(aVar), zzavfVar, this.zzd);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
