package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzavz implements com.google.android.gms.common.internal.b.InterfaceC0072b {
    final /* synthetic */ zzbzs zza;
    final /* synthetic */ zzawa zzb;

    public zzavz(zzawa zzawaVar, zzbzs zzbzsVar) {
        this.zzb = zzawaVar;
        this.zza = zzbzsVar;
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        synchronized (this.zzb.zzd) {
            this.zza.zze(new RuntimeException("Connection failed."));
        }
    }
}
