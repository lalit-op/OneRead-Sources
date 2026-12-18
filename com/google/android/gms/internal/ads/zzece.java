package com.google.android.gms.internal.ads;

import android.view.View;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
final class zzece extends zzbop {
    final /* synthetic */ zzecf zza;
    private final zzeaw zzb;

    public /* synthetic */ zzece(zzecf zzecfVar, zzeaw zzeawVar, zzecd zzecdVar) {
        this.zza = zzecfVar;
        this.zzb = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zze(String str) {
        ((zzecq) this.zzb.zzc).zzi(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zzf(r2 r2Var) {
        ((zzecq) this.zzb.zzc).zzh(r2Var);
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zzg(sb.a aVar) {
        this.zza.zzc = (View) sb.b.I(aVar);
        ((zzecq) this.zzb.zzc).zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zzh(zzbno zzbnoVar) {
        this.zza.zzd = zzbnoVar;
        ((zzecq) this.zzb.zzc).zzo();
    }
}
