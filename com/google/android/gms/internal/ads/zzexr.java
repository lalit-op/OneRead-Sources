package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import wa.u1;

/* JADX INFO: loaded from: classes2.dex */
final class zzexr implements fb.a {
    final /* synthetic */ u1 zza;
    final /* synthetic */ zzext zzb;

    public zzexr(zzext zzextVar, u1 u1Var) {
        this.zzb = zzextVar;
        this.zza = u1Var;
    }

    @Override // fb.a
    public final void onAdMetadataChanged() {
        if (this.zzb.zzh != null) {
            try {
                this.zza.zze();
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
    }
}
