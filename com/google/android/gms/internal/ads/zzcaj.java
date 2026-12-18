package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcaj implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzcan zzc;

    public zzcaj(zzcan zzcanVar, int i10, int i11) {
        this.zzc = zzcanVar;
        this.zza = i10;
        this.zzb = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcan zzcanVar = this.zzc;
        if (zzcanVar.zzr != null) {
            zzcanVar.zzr.zzj(this.zza, this.zzb);
        }
    }
}
