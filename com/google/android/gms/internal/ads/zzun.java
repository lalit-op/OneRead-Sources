package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class zzun extends zzcn {
    private static final Object zzc = new Object();
    private static final zzbg zzd;
    private final long zze;
    private final long zzf;
    private final boolean zzg;
    private final zzbg zzh;
    private final zzaw zzi;

    static {
        zzaj zzajVar = new zzaj();
        zzajVar.zza("SinglePeriodTimeline");
        zzajVar.zzb(Uri.EMPTY);
        zzd = zzajVar.zzc();
    }

    public zzun(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, zzbg zzbgVar, zzaw zzawVar) {
        this.zze = j13;
        this.zzf = j14;
        this.zzg = z10;
        this.zzh = zzbgVar;
        this.zzi = zzawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final int zza(Object obj) {
        return zzc.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final zzck zzd(int i10, zzck zzckVar, boolean z10) {
        zzdl.zza(i10, 0, 1);
        zzckVar.zzk(null, z10 ? zzc : null, 0, this.zze, 0L, zzd.zza, false);
        return zzckVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final zzcm zze(int i10, zzcm zzcmVar, long j10) {
        zzdl.zza(i10, 0, 1);
        zzcmVar.zza(zzcm.zza, this.zzh, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.zzg, false, this.zzi, 0L, this.zzf, 0, 0, 0L);
        return zzcmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final Object zzf(int i10) {
        zzdl.zza(i10, 0, 1);
        return zzc;
    }
}
