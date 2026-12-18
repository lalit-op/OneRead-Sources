package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzagm implements zzagt {
    private final zzags zza;
    private final long zzb;
    private final long zzc;
    private final zzagy zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzagm(zzagy zzagyVar, long j10, long j11, long j12, long j13, boolean z10) {
        zzdl.zzd(j10 >= 0 && j11 > j10);
        this.zzd = zzagyVar;
        this.zzb = j10;
        this.zzc = j11;
        if (j12 == j11 - j10 || z10) {
            this.zzf = j13;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzags();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    @Override // com.google.android.gms.internal.ads.zzagt
    public final long zzd(zzzv zzzvVar) throws IOException {
        long j10;
        zzags zzagsVar;
        long jZzr;
        int i10 = this.zze;
        long j11 = -1;
        if (i10 == 0) {
            long jZzf = zzzvVar.zzf();
            this.zzg = jZzf;
            this.zze = 1;
            long j12 = this.zzc - 65307;
            if (j12 > jZzf) {
                return j12;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long j13 = this.zzi;
                long j14 = this.zzj;
                if (j13 == j14) {
                    jZzr = -1;
                } else {
                    long jZzf2 = zzzvVar.zzf();
                    if (this.zza.zzc(zzzvVar, j14)) {
                        this.zza.zzb(zzzvVar, false);
                        zzzvVar.zzj();
                        long j15 = this.zzh;
                        zzags zzagsVar2 = this.zza;
                        long j16 = zzagsVar2.zzb;
                        long j17 = j15 - j16;
                        int i11 = zzagsVar2.zzd + zzagsVar2.zze;
                        if (j17 < 0 || j17 >= 72000) {
                            if (j17 < 0) {
                                this.zzj = jZzf2;
                                this.zzl = j16;
                            } else {
                                this.zzi = zzzvVar.zzf() + ((long) i11);
                                this.zzk = j16;
                            }
                            long j18 = this.zzj;
                            long j19 = this.zzi;
                            long j20 = j18 - j19;
                            if (j20 < 100000) {
                                this.zzj = j19;
                                jZzr = j19;
                            } else {
                                j11 = -1;
                                jZzr = zzew.zzr(((j17 * j20) / (this.zzl - this.zzk)) + (zzzvVar.zzf() - (((long) i11) * (j17 <= 0 ? 2L : 1L))), j19, j18 - 1);
                            }
                        } else {
                            jZzr = -1;
                        }
                    } else {
                        jZzr = this.zzi;
                        if (jZzr == jZzf2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                }
                if (jZzr != j11) {
                    return jZzr;
                }
                this.zze = 3;
            } else if (i10 != 3) {
                return -1L;
            }
            while (true) {
                this.zza.zzc(zzzvVar, j11);
                this.zza.zzb(zzzvVar, false);
                zzags zzagsVar3 = this.zza;
                if (zzagsVar3.zzb > this.zzh) {
                    zzzvVar.zzj();
                    this.zze = 4;
                    return -(this.zzk + 2);
                }
                ((zzzk) zzzvVar).zzo(zzagsVar3.zzd + zzagsVar3.zze, false);
                this.zzi = zzzvVar.zzf();
                this.zzk = this.zza.zzb;
                j11 = -1;
            }
        }
        this.zza.zza();
        if (!this.zza.zzc(zzzvVar, -1L)) {
            throw new EOFException();
        }
        this.zza.zzb(zzzvVar, false);
        zzags zzagsVar4 = this.zza;
        ((zzzk) zzzvVar).zzo(zzagsVar4.zzd + zzagsVar4.zze, false);
        do {
            j10 = this.zza.zzb;
            zzags zzagsVar5 = this.zza;
            if ((zzagsVar5.zza & 4) == 4 || !zzagsVar5.zzc(zzzvVar, -1L) || zzzvVar.zzf() >= this.zzc || !this.zza.zzb(zzzvVar, true)) {
                break;
            }
            zzagsVar = this.zza;
        } while (zzzy.zze(zzzvVar, zzagsVar.zzd + zzagsVar.zze));
        this.zzf = j10;
        this.zze = 4;
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzagt
    public final /* bridge */ /* synthetic */ zzaax zze() {
        zzagk zzagkVar = null;
        if (this.zzf != 0) {
            return new zzagl(this, zzagkVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzagt
    public final void zzg(long j10) {
        this.zzh = zzew.zzr(j10, 0L, (-1) + this.zzf);
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }
}
