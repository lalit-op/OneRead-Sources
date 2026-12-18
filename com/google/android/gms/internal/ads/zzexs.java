package com.google.android.gms.internal.ads;

import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzexs implements zzeiq {
    final /* synthetic */ zzext zza;

    public zzexs(zzext zzextVar) {
        this.zza = zzextVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeiq
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzh = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeiq
    public final void zzb(Object obj) {
        synchronized (this.zza) {
            this.zza.zzh = (zzdlu) obj;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzdb)).booleanValue()) {
                ((zzdlu) obj).zzd().zza = this.zza.zzd;
            }
            this.zza.zzh.zzj();
        }
    }
}
