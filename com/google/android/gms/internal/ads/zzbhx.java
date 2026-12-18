package com.google.android.gms.internal.ads;

import java.util.Map;
import xa.p;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhx implements p {
    boolean zza = false;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ wa.a zzc;
    final /* synthetic */ Map zzd;
    final /* synthetic */ Map zze;

    public zzbhx(zzbhz zzbhzVar, boolean z10, wa.a aVar, Map map, Map map2) {
        this.zzb = z10;
        this.zzc = aVar;
        this.zzd = map;
        this.zze = map2;
    }

    @Override // xa.p
    public final void zza(boolean z10) {
        if (this.zza) {
            return;
        }
        if (z10 && this.zzb) {
            ((zzdcc) this.zzc).zzr();
        }
        this.zza = true;
        this.zzd.put((String) this.zze.get("event_id"), Boolean.valueOf(z10));
        ((zzbki) this.zzc).zzd("openIntentAsync", this.zzd);
    }

    @Override // xa.p
    public final void zzb(int i10) {
    }
}
