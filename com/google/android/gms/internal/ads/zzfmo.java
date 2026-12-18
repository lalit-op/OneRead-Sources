package com.google.android.gms.internal.ads;

import zb.h;

/* JADX INFO: loaded from: classes2.dex */
final class zzfmo extends zzfml {
    final /* synthetic */ h zza;
    final /* synthetic */ zzfml zzb;
    final /* synthetic */ zzfmv zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfmo(zzfmv zzfmvVar, h hVar, h hVar2, zzfml zzfmlVar) {
        super(hVar);
        this.zzc = zzfmvVar;
        this.zza = hVar2;
        this.zzb = zzfmlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfml
    public final void zza() {
        synchronized (this.zzc.zzg) {
            zzfmv.zzn(this.zzc, this.zza);
            if (this.zzc.zzl.getAndIncrement() > 0) {
                this.zzc.zzc.zzc("Already connected to the service.", new Object[0]);
            }
            zzfmv.zzp(this.zzc, this.zzb);
        }
    }
}
