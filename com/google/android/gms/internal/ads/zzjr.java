package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzjr {
    public final zzsq zza;
    public final Object zzb;
    public final zzuj[] zzc;
    public boolean zzd;
    public boolean zze;
    public zzjs zzf;
    public boolean zzg;
    private final boolean[] zzh;
    private final zzko[] zzi;
    private final zzwk zzj;
    private final zzkg zzk;
    private zzjr zzl;
    private zzur zzm;
    private zzwl zzn;
    private long zzo;

    public zzjr(zzko[] zzkoVarArr, long j10, zzwk zzwkVar, zzwt zzwtVar, zzkg zzkgVar, zzjs zzjsVar, zzwl zzwlVar, byte[] bArr) {
        this.zzi = zzkoVarArr;
        this.zzo = j10;
        this.zzj = zzwkVar;
        this.zzk = zzkgVar;
        zzss zzssVar = zzjsVar.zza;
        this.zzb = zzssVar.zza;
        this.zzf = zzjsVar;
        this.zzm = zzur.zza;
        this.zzn = zzwlVar;
        this.zzc = new zzuj[2];
        this.zzh = new boolean[2];
        long j11 = zzjsVar.zzb;
        long j12 = zzjsVar.zzd;
        zzsq zzsqVarZzo = zzkgVar.zzo(zzssVar, zzwtVar, j11);
        this.zza = j12 != -9223372036854775807L ? new zzrx(zzsqVarZzo, true, 0L, j12) : zzsqVarZzo;
    }

    private final void zzs() {
        if (!zzu()) {
            return;
        }
        int i10 = 0;
        while (true) {
            zzwl zzwlVar = this.zzn;
            if (i10 >= zzwlVar.zza) {
                return;
            }
            zzwlVar.zzb(i10);
            zzwe zzweVar = this.zzn.zzc[i10];
            i10++;
        }
    }

    private final void zzt() {
        if (!zzu()) {
            return;
        }
        int i10 = 0;
        while (true) {
            zzwl zzwlVar = this.zzn;
            if (i10 >= zzwlVar.zza) {
                return;
            }
            zzwlVar.zzb(i10);
            zzwe zzweVar = this.zzn.zzc[i10];
            i10++;
        }
    }

    private final boolean zzu() {
        return this.zzl == null;
    }

    public final long zza(zzwl zzwlVar, long j10, boolean z10) {
        return zzb(zzwlVar, j10, false, new boolean[2]);
    }

    public final long zzb(zzwl zzwlVar, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= zzwlVar.zza) {
                break;
            }
            boolean[] zArr2 = this.zzh;
            if (z10 || !zzwlVar.zza(this.zzn, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        int i11 = 0;
        while (true) {
            zzko[] zzkoVarArr = this.zzi;
            if (i11 >= 2) {
                break;
            }
            zzkoVarArr[i11].zzb();
            i11++;
        }
        zzs();
        this.zzn = zzwlVar;
        zzt();
        long jZzf = this.zza.zzf(zzwlVar.zzc, this.zzh, this.zzc, zArr, j10);
        int i12 = 0;
        while (true) {
            zzko[] zzkoVarArr2 = this.zzi;
            if (i12 >= 2) {
                break;
            }
            zzkoVarArr2[i12].zzb();
            i12++;
        }
        this.zze = false;
        int i13 = 0;
        while (true) {
            zzuj[] zzujVarArr = this.zzc;
            if (i13 >= 2) {
                return jZzf;
            }
            if (zzujVarArr[i13] != null) {
                zzdl.zzf(zzwlVar.zzb(i13));
                this.zzi[i13].zzb();
                this.zze = true;
            } else {
                zzdl.zzf(zzwlVar.zzc[i13] == null);
            }
            i13++;
        }
    }

    public final long zzc() {
        if (!this.zzd) {
            return this.zzf.zzb;
        }
        long jZzb = this.zze ? this.zza.zzb() : Long.MIN_VALUE;
        return jZzb == Long.MIN_VALUE ? this.zzf.zze : jZzb;
    }

    public final long zzd() {
        if (this.zzd) {
            return this.zza.zzc();
        }
        return 0L;
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        return this.zzf.zzb + this.zzo;
    }

    public final zzjr zzg() {
        return this.zzl;
    }

    public final zzur zzh() {
        return this.zzm;
    }

    public final zzwl zzi() {
        return this.zzn;
    }

    public final zzwl zzj(float f10, zzcn zzcnVar) {
        zzwl zzwlVarZzn = this.zzj.zzn(this.zzi, this.zzm, this.zzf.zza, zzcnVar);
        for (zzwe zzweVar : zzwlVarZzn.zzc) {
        }
        return zzwlVarZzn;
    }

    public final void zzk(long j10) {
        zzdl.zzf(zzu());
        this.zza.zzo(j10 - this.zzo);
    }

    public final void zzl(float f10, zzcn zzcnVar) {
        this.zzd = true;
        this.zzm = this.zza.zzh();
        zzwl zzwlVarZzj = zzj(f10, zzcnVar);
        zzjs zzjsVar = this.zzf;
        long jMax = zzjsVar.zzb;
        long j10 = zzjsVar.zze;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jZza = zza(zzwlVarZzj, jMax, false);
        long j11 = this.zzo;
        zzjs zzjsVar2 = this.zzf;
        this.zzo = (zzjsVar2.zzb - jZza) + j11;
        this.zzf = zzjsVar2.zzb(jZza);
    }

    public final void zzm(long j10) {
        zzdl.zzf(zzu());
        if (this.zzd) {
            this.zza.zzm(j10 - this.zzo);
        }
    }

    public final void zzn() {
        zzs();
        zzkg zzkgVar = this.zzk;
        zzsq zzsqVar = this.zza;
        try {
            if (zzsqVar instanceof zzrx) {
                zzkgVar.zzh(((zzrx) zzsqVar).zza);
            } else {
                zzkgVar.zzh(zzsqVar);
            }
        } catch (RuntimeException e4) {
            zzee.zzc("MediaPeriodHolder", "Period release failed.", e4);
        }
    }

    public final void zzo(zzjr zzjrVar) {
        if (zzjrVar == this.zzl) {
            return;
        }
        zzs();
        this.zzl = zzjrVar;
        zzt();
    }

    public final void zzp(long j10) {
        this.zzo = 1000000000000L;
    }

    public final void zzq() {
        zzsq zzsqVar = this.zza;
        if (zzsqVar instanceof zzrx) {
            long j10 = this.zzf.zzd;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((zzrx) zzsqVar).zzn(0L, j10);
        }
    }

    public final boolean zzr() {
        if (this.zzd) {
            return !this.zze || this.zza.zzb() == Long.MIN_VALUE;
        }
        return false;
    }
}
