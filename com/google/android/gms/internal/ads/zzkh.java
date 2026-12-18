package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzkh {
    private static final zzss zzs = new zzss(new Object());
    public final zzcn zza;
    public final zzss zzb;
    public final long zzc;
    public final long zzd;
    public final int zze;
    public final zzhj zzf;
    public final boolean zzg;
    public final zzur zzh;
    public final zzwl zzi;
    public final List zzj;
    public final zzss zzk;
    public final boolean zzl;
    public final int zzm;
    public final zzby zzn;
    public final boolean zzo;
    public volatile long zzp;
    public volatile long zzq;
    public volatile long zzr;

    public zzkh(zzcn zzcnVar, zzss zzssVar, long j10, long j11, int i10, zzhj zzhjVar, boolean z10, zzur zzurVar, zzwl zzwlVar, List list, zzss zzssVar2, boolean z11, int i11, zzby zzbyVar, long j12, long j13, long j14, boolean z12) {
        this.zza = zzcnVar;
        this.zzb = zzssVar;
        this.zzc = j10;
        this.zzd = j11;
        this.zze = i10;
        this.zzf = zzhjVar;
        this.zzg = z10;
        this.zzh = zzurVar;
        this.zzi = zzwlVar;
        this.zzj = list;
        this.zzk = zzssVar2;
        this.zzl = z11;
        this.zzm = i11;
        this.zzn = zzbyVar;
        this.zzp = j12;
        this.zzq = j13;
        this.zzr = j14;
        this.zzo = z12;
    }

    public static zzkh zzg(zzwl zzwlVar) {
        zzcn zzcnVar = zzcn.zza;
        zzss zzssVar = zzs;
        return new zzkh(zzcnVar, zzssVar, -9223372036854775807L, 0L, 1, null, false, zzur.zza, zzwlVar, zzfqk.zzo(), zzssVar, false, 0, zzby.zza, 0L, 0L, 0L, false);
    }

    public static zzss zzh() {
        return zzs;
    }

    public final zzkh zza(zzss zzssVar) {
        return new zzkh(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, zzssVar, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzo);
    }

    public final zzkh zzb(zzss zzssVar, long j10, long j11, long j12, long j13, zzur zzurVar, zzwl zzwlVar, List list) {
        return new zzkh(this.zza, zzssVar, j11, j12, this.zze, this.zzf, this.zzg, zzurVar, zzwlVar, list, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, j13, j10, this.zzo);
    }

    public final zzkh zzc(boolean z10, int i10) {
        return new zzkh(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, z10, i10, this.zzn, this.zzp, this.zzq, this.zzr, this.zzo);
    }

    public final zzkh zzd(zzhj zzhjVar) {
        return new zzkh(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzhjVar, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzo);
    }

    public final zzkh zze(int i10) {
        return new zzkh(this.zza, this.zzb, this.zzc, this.zzd, i10, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzo);
    }

    public final zzkh zzf(zzcn zzcnVar) {
        return new zzkh(zzcnVar, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzo);
    }
}
