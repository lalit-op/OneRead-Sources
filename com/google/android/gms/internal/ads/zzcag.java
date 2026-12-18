package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcag implements Runnable {
    final /* synthetic */ zzcan zza;

    public zzcag(zzcan zzcanVar) {
        this.zza = zzcanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcan zzcanVar = this.zza;
        if (zzcanVar.zzr != null) {
            zzcanVar.zzr.zza();
        }
    }
}
