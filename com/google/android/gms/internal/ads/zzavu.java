package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzavu extends zzbzs {
    final /* synthetic */ zzawa zza;

    public zzavu(zzawa zzawaVar) {
        this.zza = zzawaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbzs, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        zzawa.zze(this.zza);
        return super.cancel(z10);
    }
}
