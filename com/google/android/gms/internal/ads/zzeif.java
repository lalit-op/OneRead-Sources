package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import javax.annotation.concurrent.GuardedBy;
import wa.x;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeif implements wa.a, zzdcc {

    @GuardedBy("this")
    private x zza;

    @Override // wa.a
    public final synchronized void onAdClicked() {
        x xVar = this.zza;
        if (xVar != null) {
            try {
                xVar.zzb();
            } catch (RemoteException e4) {
                zzbza.zzk("Remote Exception at onAdClicked.", e4);
            }
        }
    }

    public final synchronized void zza(x xVar) {
        this.zza = xVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final synchronized void zzr() {
        x xVar = this.zza;
        if (xVar != null) {
            try {
                xVar.zzb();
            } catch (RemoteException e4) {
                zzbza.zzk("Remote Exception at onPhysicalClick.", e4);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final synchronized void zzs() {
    }
}
