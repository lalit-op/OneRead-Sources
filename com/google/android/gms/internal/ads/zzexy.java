package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import wa.q0;

/* JADX INFO: loaded from: classes2.dex */
final class zzexy implements fb.a {
    final /* synthetic */ q0 zza;
    final /* synthetic */ zzexz zzb;

    public zzexy(zzexz zzexzVar, q0 q0Var) {
        this.zzb = zzexzVar;
        this.zza = q0Var;
    }

    @Override // fb.a
    public final void onAdMetadataChanged() {
        if (this.zzb.zzd != null) {
            try {
                this.zza.zze();
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
    }
}
