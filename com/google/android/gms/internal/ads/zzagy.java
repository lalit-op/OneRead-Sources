package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzagy {
    private zzabb zzb;
    private zzzx zzc;
    private zzagt zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzagr zza = new zzagr();
    private zzagv zzj = new zzagv();

    public abstract long zza(zzen zzenVar);

    public void zzb(boolean z10) {
        int i10;
        if (z10) {
            this.zzj = new zzagv();
            this.zzf = 0L;
            i10 = 0;
        } else {
            i10 = 1;
        }
        this.zzh = i10;
        this.zze = -1L;
        this.zzg = 0L;
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public abstract boolean zzc(zzen zzenVar, long j10, zzagv zzagvVar);

    public final int zze(zzzv zzzvVar, zzaau zzaauVar) throws EOFException, InterruptedIOException {
        zzdl.zzb(this.zzb);
        int i10 = zzew.zza;
        int i11 = this.zzh;
        if (i11 == 0) {
            while (this.zza.zze(zzzvVar)) {
                long jZzf = zzzvVar.zzf();
                long j10 = this.zzf;
                this.zzk = jZzf - j10;
                if (!zzc(this.zza.zza(), j10, this.zzj)) {
                    zzaf zzafVar = this.zzj.zza;
                    this.zzi = zzafVar.zzA;
                    if (!this.zzm) {
                        this.zzb.zzk(zzafVar);
                        this.zzm = true;
                    }
                    zzagt zzagtVar = this.zzj.zzb;
                    if (zzagtVar != null) {
                        this.zzd = zzagtVar;
                    } else if (zzzvVar.zzd() == -1) {
                        this.zzd = new zzagx(null);
                    } else {
                        zzags zzagsVarZzb = this.zza.zzb();
                        this.zzd = new zzagm(this, this.zzf, zzzvVar.zzd(), zzagsVarZzb.zzd + zzagsVarZzb.zze, zzagsVarZzb.zzb, (zzagsVarZzb.zza & 4) != 0);
                    }
                    this.zzh = 2;
                    this.zza.zzd();
                    return 0;
                }
                this.zzf = zzzvVar.zzf();
            }
            this.zzh = 3;
            return -1;
        }
        if (i11 == 1) {
            ((zzzk) zzzvVar).zzo((int) this.zzf, false);
            this.zzh = 2;
            return 0;
        }
        if (i11 != 2) {
            return -1;
        }
        long jZzd = this.zzd.zzd(zzzvVar);
        if (jZzd >= 0) {
            zzaauVar.zza = jZzd;
            return 1;
        }
        if (jZzd < -1) {
            zzi(-(jZzd + 2));
        }
        if (!this.zzl) {
            zzaax zzaaxVarZze = this.zzd.zze();
            zzdl.zzb(zzaaxVarZze);
            this.zzc.zzN(zzaaxVarZze);
            this.zzl = true;
        }
        if (this.zzk <= 0 && !this.zza.zze(zzzvVar)) {
            this.zzh = 3;
            return -1;
        }
        this.zzk = 0L;
        zzen zzenVarZza = this.zza.zza();
        long jZza = zza(zzenVarZza);
        if (jZza >= 0) {
            long j11 = this.zzg;
            if (j11 + jZza >= this.zze) {
                long jZzf2 = zzf(j11);
                zzaaz.zzb(this.zzb, zzenVarZza, zzenVarZza.zzd());
                this.zzb.zzs(jZzf2, 1, zzenVarZza.zzd(), 0, null);
                this.zze = -1L;
            }
        }
        this.zzg += jZza;
        return 0;
    }

    public final long zzf(long j10) {
        return (j10 * 1000000) / ((long) this.zzi);
    }

    public final long zzg(long j10) {
        return (((long) this.zzi) * j10) / 1000000;
    }

    public final void zzh(zzzx zzzxVar, zzabb zzabbVar) {
        this.zzc = zzzxVar;
        this.zzb = zzabbVar;
        zzb(true);
    }

    public void zzi(long j10) {
        this.zzg = j10;
    }

    public final void zzj(long j10, long j11) {
        this.zza.zzc();
        if (j10 == 0) {
            zzb(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            long jZzg = zzg(j11);
            this.zze = jZzg;
            zzagt zzagtVar = this.zzd;
            int i10 = zzew.zza;
            zzagtVar.zzg(jZzg);
            this.zzh = 2;
        }
    }
}
