package com.google.android.gms.internal.ads;

import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzdgb implements zzatf {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdgd zzb;

    public zzdgb(zzdgd zzdgdVar, String str) {
        this.zzb = zzdgdVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzatf
    public final void zzc(zzate zzateVar) {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzbA)).booleanValue()) {
            if (zzateVar.zzj) {
                this.zzb.zzy.put(this.zza, Boolean.TRUE);
                zzdgd zzdgdVar = this.zzb;
                zzdgdVar.zzA(zzdgdVar.zzo.zzf(), this.zzb.zzo.zzl(), this.zzb.zzo.zzm(), true);
                return;
            }
            return;
        }
        synchronized (this) {
            if (zzateVar.zzj) {
                zzdgd zzdgdVar2 = this.zzb;
                if (zzdgdVar2.zzo == null) {
                    return;
                }
                zzdgdVar2.zzy.put(this.zza, Boolean.TRUE);
                zzdgd zzdgdVar3 = this.zzb;
                zzdgdVar3.zzA(zzdgdVar3.zzo.zzf(), this.zzb.zzo.zzl(), this.zzb.zzo.zzm(), true);
            }
        }
    }
}
