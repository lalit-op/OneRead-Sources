package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzbjj implements com.google.android.gms.common.internal.b.InterfaceC0072b {
    final /* synthetic */ zzbzs zza;

    public zzbjj(zzbjk zzbjkVar, zzbzs zzbzsVar) {
        this.zza = zzbzsVar;
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        this.zza.zze(new RuntimeException("Connection failed."));
    }
}
