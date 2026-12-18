package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzha implements zzkn, zzko {
    private final int zza;
    private zzkp zzc;
    private int zzd;
    private zzno zze;
    private int zzf;
    private zzuj zzg;
    private zzaf[] zzh;
    private long zzi;
    private boolean zzk;
    private boolean zzl;
    private final zzjo zzb = new zzjo();
    private long zzj = Long.MIN_VALUE;

    public zzha(int i10) {
        this.zza = i10;
    }

    private final void zzP(long j10, boolean z10) {
        this.zzk = false;
        this.zzj = j10;
        zzu(j10, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzA() {
        zzdl.zzf(this.zzf == 0);
        zzjo zzjoVar = this.zzb;
        zzjoVar.zzb = null;
        zzjoVar.zza = null;
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzB(long j10) {
        zzP(j10, false);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzC() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public /* synthetic */ void zzD(float f10, float f11) {
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzE() {
        zzdl.zzf(this.zzf == 1);
        this.zzf = 2;
        zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzF() {
        zzdl.zzf(this.zzf == 2);
        this.zzf = 1;
        zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final boolean zzG() {
        return this.zzj == Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final boolean zzH() {
        return this.zzk;
    }

    public final boolean zzI() {
        if (zzG()) {
            return this.zzk;
        }
        zzuj zzujVar = this.zzg;
        zzujVar.getClass();
        return zzujVar.zze();
    }

    public final zzaf[] zzJ() {
        zzaf[] zzafVarArr = this.zzh;
        zzafVarArr.getClass();
        return zzafVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzkn, com.google.android.gms.internal.ads.zzko
    public final int zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final int zzbc() {
        return this.zzf;
    }

    public final int zzbd(zzjo zzjoVar, zzgr zzgrVar, int i10) {
        zzuj zzujVar = this.zzg;
        zzujVar.getClass();
        int iZza = zzujVar.zza(zzjoVar, zzgrVar, i10);
        if (iZza == -4) {
            if (zzgrVar.zzg()) {
                this.zzj = Long.MIN_VALUE;
                return this.zzk ? -4 : -3;
            }
            long j10 = zzgrVar.zzd + this.zzi;
            zzgrVar.zzd = j10;
            this.zzj = Math.max(this.zzj, j10);
        } else if (iZza == -5) {
            zzaf zzafVar = zzjoVar.zza;
            zzafVar.getClass();
            long j11 = zzafVar.zzq;
            if (j11 != Long.MAX_VALUE) {
                zzad zzadVarZzb = zzafVar.zzb();
                zzadVarZzb.zzW(j11 + this.zzi);
                zzjoVar.zza = zzadVarZzb.zzY();
                return -5;
            }
        }
        return iZza;
    }

    public final zzhj zzbe(Throwable th2, zzaf zzafVar, boolean z10, int i10) {
        int i11;
        if (zzafVar == null || this.zzl) {
            i11 = 4;
        } else {
            this.zzl = true;
            try {
                int iZzO = zzO(zzafVar) & 7;
                this.zzl = false;
                i11 = iZzO;
            } catch (zzhj unused) {
                this.zzl = false;
                i11 = 4;
            } catch (Throwable th3) {
                this.zzl = false;
                throw th3;
            }
        }
        return zzhj.zzb(th2, zzK(), this.zzd, zzafVar, i11, z10, i10);
    }

    public final int zzd(long j10) {
        zzuj zzujVar = this.zzg;
        zzujVar.getClass();
        return zzujVar.zzb(j10 - this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzko
    public int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final long zzf() {
        return this.zzj;
    }

    public final zzjo zzh() {
        zzjo zzjoVar = this.zzb;
        zzjoVar.zzb = null;
        zzjoVar.zza = null;
        return zzjoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public zzjq zzi() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final zzko zzj() {
        return this;
    }

    public final zzkp zzk() {
        zzkp zzkpVar = this.zzc;
        zzkpVar.getClass();
        return zzkpVar;
    }

    public final zzno zzl() {
        zzno zznoVar = this.zze;
        zznoVar.getClass();
        return zznoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final zzuj zzm() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzn() {
        zzdl.zzf(this.zzf == 1);
        zzjo zzjoVar = this.zzb;
        zzjoVar.zzb = null;
        zzjoVar.zza = null;
        this.zzf = 0;
        this.zzg = null;
        this.zzh = null;
        this.zzk = false;
        zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzo(zzkp zzkpVar, zzaf[] zzafVarArr, zzuj zzujVar, long j10, boolean z10, boolean z11, long j11, long j12) {
        zzdl.zzf(this.zzf == 0);
        this.zzc = zzkpVar;
        this.zzf = 1;
        zzt(z10, z11);
        zzz(zzafVarArr, zzujVar, j11, j12);
        zzP(j10, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzkj
    public void zzp(int i10, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzq(int i10, zzno zznoVar) {
        this.zzd = i10;
        this.zze = zznoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzr() {
        zzuj zzujVar = this.zzg;
        zzujVar.getClass();
        zzujVar.zzd();
    }

    public void zzs() {
        throw null;
    }

    public void zzt(boolean z10, boolean z11) {
    }

    public void zzu(long j10, boolean z10) {
        throw null;
    }

    public void zzv() {
    }

    public void zzw() {
    }

    public void zzx() {
    }

    public void zzy(zzaf[] zzafVarArr, long j10, long j11) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void zzz(zzaf[] zzafVarArr, zzuj zzujVar, long j10, long j11) {
        zzdl.zzf(!this.zzk);
        this.zzg = zzujVar;
        if (this.zzj == Long.MIN_VALUE) {
            this.zzj = j10;
        }
        this.zzh = zzafVarArr;
        this.zzi = j11;
        zzy(zzafVarArr, j10, j11);
    }
}
