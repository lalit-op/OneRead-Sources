package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzapo implements Runnable {
    final /* synthetic */ zzapp zza;

    public zzapo(zzapp zzappVar) {
        this.zza = zzappVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zzo) {
            if (this.zza.zzp) {
                return;
            }
            this.zza.zzp = true;
            try {
                zzapp.zzj(this.zza);
            } catch (Exception e4) {
                this.zza.zzh.zzc(2023, -1L, e4);
            }
            synchronized (this.zza.zzo) {
                this.zza.zzp = false;
            }
        }
    }
}
