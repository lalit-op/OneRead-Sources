package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzua extends zzrt implements zztr {
    private final zzbg zza;
    private final zzay zzb;
    private final zzff zzc;
    private final zzpz zzd;
    private final int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private boolean zzi;
    private zzgi zzj;
    private final zztx zzk;
    private final zzwx zzl;

    public /* synthetic */ zzua(zzbg zzbgVar, zzff zzffVar, zztx zztxVar, zzpz zzpzVar, zzwx zzwxVar, int i10, zztz zztzVar, byte[] bArr) {
        zzay zzayVar = zzbgVar.zzd;
        zzayVar.getClass();
        this.zzb = zzayVar;
        this.zza = zzbgVar;
        this.zzc = zzffVar;
        this.zzk = zztxVar;
        this.zzd = zzpzVar;
        this.zzl = zzwxVar;
        this.zze = i10;
        this.zzf = true;
        this.zzg = -9223372036854775807L;
    }

    private final void zzv() {
        long j10 = this.zzg;
        boolean z10 = this.zzh;
        boolean z11 = this.zzi;
        zzbg zzbgVar = this.zza;
        zzun zzunVar = new zzun(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j10, 0L, 0L, z10, false, false, null, zzbgVar, z11 ? zzbgVar.zzf : null);
        zzo(this.zzf ? new zztw(this, zzunVar) : zzunVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsu
    public final void zzF(zzsq zzsqVar) {
        ((zztv) zzsqVar).zzM();
    }

    @Override // com.google.android.gms.internal.ads.zzsu
    public final zzsq zzH(zzss zzssVar, zzwt zzwtVar, long j10) {
        zzfg zzfgVarZza = this.zzc.zza();
        zzgi zzgiVar = this.zzj;
        if (zzgiVar != null) {
            zzfgVarZza.zzf(zzgiVar);
        }
        Uri uri = this.zzb.zza;
        zztx zztxVar = this.zzk;
        zzb();
        return new zztv(uri, zzfgVarZza, new zzrv(zztxVar.zza), this.zzd, zzc(zzssVar), this.zzl, zze(zzssVar), this, zzwtVar, null, this.zze, null);
    }

    @Override // com.google.android.gms.internal.ads.zzsu
    public final zzbg zzI() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zztr
    public final void zza(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.zzg;
        }
        if (!this.zzf && this.zzg == j10 && this.zzh == z10 && this.zzi == z11) {
            return;
        }
        this.zzg = j10;
        this.zzh = z10;
        this.zzi = z11;
        this.zzf = false;
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzrt
    public final void zzn(zzgi zzgiVar) {
        this.zzj = zzgiVar;
        Looper.myLooper().getClass();
        zzb();
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzrt
    public final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zzsu
    public final void zzy() {
    }
}
