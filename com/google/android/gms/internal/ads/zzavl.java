package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzavl implements com.google.android.gms.common.internal.b.InterfaceC0072b {
    final /* synthetic */ zzavm zza;

    public zzavl(zzavm zzavmVar) {
        this.zza = zzavmVar;
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        synchronized (this.zza.zzc) {
            this.zza.zzf = null;
            zzavm zzavmVar = this.zza;
            if (zzavmVar.zzd != null) {
                zzavmVar.zzd = null;
            }
            this.zza.zzc.notifyAll();
        }
    }
}
