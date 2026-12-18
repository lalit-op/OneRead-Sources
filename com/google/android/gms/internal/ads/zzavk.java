package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes2.dex */
final class zzavk implements com.google.android.gms.common.internal.b.a {
    final /* synthetic */ zzavm zza;

    public zzavk(zzavm zzavmVar) {
        this.zza = zzavmVar;
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnected(Bundle bundle) {
        synchronized (this.zza.zzc) {
            try {
                zzavm zzavmVar = this.zza;
                if (zzavmVar.zzd != null) {
                    zzavmVar.zzf = zzavmVar.zzd.zzq();
                }
            } catch (DeadObjectException e4) {
                zzbza.zzh("Unable to obtain a cache service instance.", e4);
                zzavm.zzh(this.zza);
            }
            this.zza.zzc.notifyAll();
        }
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i10) {
        synchronized (this.zza.zzc) {
            this.zza.zzf = null;
            this.zza.zzc.notifyAll();
        }
    }
}
