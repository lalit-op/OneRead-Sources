package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
final class zzju {
    private final zzck zza = new zzck();
    private final zzcm zzb = new zzcm();
    private final zzlb zzc;
    private final zzdv zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzjr zzh;
    private zzjr zzi;
    private zzjr zzj;
    private int zzk;
    private Object zzl;
    private long zzm;

    public zzju(zzlb zzlbVar, zzdv zzdvVar) {
        this.zzc = zzlbVar;
        this.zzd = zzdvVar;
    }

    private final boolean zzA(zzcn zzcnVar, zzss zzssVar) {
        if (zzC(zzssVar)) {
            return zzcnVar.zze(zzcnVar.zzn(zzssVar.zza, this.zza).zzd, this.zzb, 0L).zzp == zzcnVar.zza(zzssVar.zza);
        }
        return false;
    }

    private final boolean zzB(zzcn zzcnVar) {
        zzjr zzjrVarZzg = this.zzh;
        if (zzjrVarZzg == null) {
            return true;
        }
        int iZza = zzcnVar.zza(zzjrVarZzg.zzb);
        while (true) {
            iZza = zzcnVar.zzi(iZza, this.zza, this.zzb, this.zzf, this.zzg);
            while (zzjrVarZzg.zzg() != null && !zzjrVarZzg.zzf.zzg) {
                zzjrVarZzg = zzjrVarZzg.zzg();
            }
            zzjr zzjrVarZzg2 = zzjrVarZzg.zzg();
            if (iZza == -1 || zzjrVarZzg2 == null || zzcnVar.zza(zzjrVarZzg2.zzb) != iZza) {
                break;
            }
            zzjrVarZzg = zzjrVarZzg2;
        }
        boolean zZzm = zzm(zzjrVarZzg);
        zzjrVarZzg.zzf = zzg(zzcnVar, zzjrVarZzg.zzf);
        return !zZzm;
    }

    private static final boolean zzC(zzss zzssVar) {
        return !zzssVar.zzb() && zzssVar.zze == -1;
    }

    private final long zzs(zzcn zzcnVar, Object obj, int i10) {
        zzcnVar.zzn(obj, this.zza);
        this.zza.zzh(i10);
        this.zza.zzj(i10);
        return 0L;
    }

    private final zzjs zzt(zzcn zzcnVar, zzjr zzjrVar, long j10) {
        long j11;
        zzjs zzjsVar = zzjrVar.zzf;
        long jZze = (zzjrVar.zze() + zzjsVar.zze) - j10;
        if (!zzjsVar.zzg) {
            zzss zzssVar = zzjsVar.zza;
            zzcnVar.zzn(zzssVar.zza, this.zza);
            if (!zzssVar.zzb()) {
                int iZze = this.zza.zze(zzssVar.zze);
                this.zza.zzl(zzssVar.zze);
                if (iZze != this.zza.zza(zzssVar.zze)) {
                    return zzv(zzcnVar, zzssVar.zza, zzssVar.zze, iZze, zzjsVar.zze, zzssVar.zzd);
                }
                zzs(zzcnVar, zzssVar.zza, zzssVar.zze);
                return zzw(zzcnVar, zzssVar.zza, 0L, zzjsVar.zze, zzssVar.zzd);
            }
            int i10 = zzssVar.zzb;
            if (this.zza.zza(i10) == -1) {
                return null;
            }
            int iZzf = this.zza.zzf(i10, zzssVar.zzc);
            if (iZzf < 0) {
                return zzv(zzcnVar, zzssVar.zza, i10, iZzf, zzjsVar.zzc, zzssVar.zzd);
            }
            long jLongValue = zzjsVar.zzc;
            if (jLongValue == -9223372036854775807L) {
                zzcm zzcmVar = this.zzb;
                zzck zzckVar = this.zza;
                Pair pairZzm = zzcnVar.zzm(zzcmVar, zzckVar, zzckVar.zzd, -9223372036854775807L, Math.max(0L, jZze));
                if (pairZzm == null) {
                    return null;
                }
                jLongValue = ((Long) pairZzm.second).longValue();
            }
            zzs(zzcnVar, zzssVar.zza, zzssVar.zzb);
            return zzw(zzcnVar, zzssVar.zza, Math.max(0L, jLongValue), zzjsVar.zzc, zzssVar.zzd);
        }
        long j12 = 0;
        int iZzi = zzcnVar.zzi(zzcnVar.zza(zzjsVar.zza.zza), this.zza, this.zzb, this.zzf, this.zzg);
        if (iZzi == -1) {
            return null;
        }
        int i11 = zzcnVar.zzd(iZzi, this.zza, true).zzd;
        Object obj = this.zza.zzc;
        obj.getClass();
        long j13 = zzjsVar.zza.zzd;
        if (zzcnVar.zze(i11, this.zzb, 0L).zzo == iZzi) {
            Pair pairZzm2 = zzcnVar.zzm(this.zzb, this.zza, i11, -9223372036854775807L, Math.max(0L, jZze));
            if (pairZzm2 == null) {
                return null;
            }
            obj = pairZzm2.first;
            long jLongValue2 = ((Long) pairZzm2.second).longValue();
            zzjr zzjrVarZzg = zzjrVar.zzg();
            if (zzjrVarZzg == null || !zzjrVarZzg.zzb.equals(obj)) {
                j13 = this.zze;
                this.zze = 1 + j13;
            } else {
                j13 = zzjrVarZzg.zzf.zza.zzd;
            }
            j11 = jLongValue2;
            j12 = -9223372036854775807L;
        } else {
            j11 = 0;
        }
        zzss zzssVarZzx = zzx(zzcnVar, obj, j11, j13, this.zzb, this.zza);
        if (j12 != -9223372036854775807L && zzjsVar.zzc != -9223372036854775807L) {
            zzcnVar.zzn(zzjsVar.zza.zza, this.zza).zzb();
        }
        return zzu(zzcnVar, zzssVarZzx, j12, j11);
    }

    private final zzjs zzu(zzcn zzcnVar, zzss zzssVar, long j10, long j11) {
        zzcnVar.zzn(zzssVar.zza, this.zza);
        boolean zZzb = zzssVar.zzb();
        Object obj = zzssVar.zza;
        return zZzb ? zzv(zzcnVar, obj, zzssVar.zzb, zzssVar.zzc, j10, zzssVar.zzd) : zzw(zzcnVar, obj, j11, j10, zzssVar.zzd);
    }

    private final zzjs zzv(zzcn zzcnVar, Object obj, int i10, int i11, long j10, long j11) {
        zzss zzssVar = new zzss(obj, i10, i11, j11);
        long jZzg = zzcnVar.zzn(zzssVar.zza, this.zza).zzg(zzssVar.zzb, zzssVar.zzc);
        if (i11 == this.zza.zze(i10)) {
            this.zza.zzi();
        }
        this.zza.zzl(zzssVar.zzb);
        long jMax = 0;
        if (jZzg != -9223372036854775807L && jZzg <= 0) {
            jMax = Math.max(0L, (-1) + jZzg);
        }
        return new zzjs(zzssVar, jMax, j10, -9223372036854775807L, jZzg, false, false, false, false);
    }

    private final zzjs zzw(zzcn zzcnVar, Object obj, long j10, long j11, long j12) {
        long j13;
        long j14;
        long j15;
        long jMax = j10;
        zzcnVar.zzn(obj, this.zza);
        int iZzc = this.zza.zzc(jMax);
        zzck zzckVar = this.zza;
        if (iZzc == -1) {
            zzckVar.zzb();
        } else {
            zzckVar.zzl(iZzc);
        }
        zzss zzssVar = new zzss(obj, j12, iZzc);
        boolean zZzC = zzC(zzssVar);
        boolean zZzA = zzA(zzcnVar, zzssVar);
        boolean zZzz = zzz(zzcnVar, zzssVar, zZzC);
        if (iZzc != -1) {
            this.zza.zzl(iZzc);
        }
        if (iZzc != -1) {
            this.zza.zzh(iZzc);
            j13 = 0;
        } else {
            j13 = -9223372036854775807L;
        }
        if (j13 != -9223372036854775807L) {
            j15 = j13;
            j14 = j15;
        } else {
            j14 = this.zza.zze;
            j15 = -9223372036854775807L;
        }
        if (j14 != -9223372036854775807L && jMax >= j14) {
            jMax = Math.max(0L, j14 - 1);
        }
        return new zzjs(zzssVar, jMax, j11, j15, j14, false, zZzC, zZzA, zZzz);
    }

    private static zzss zzx(zzcn zzcnVar, Object obj, long j10, long j11, zzcm zzcmVar, zzck zzckVar) {
        zzcnVar.zzn(obj, zzckVar);
        zzcnVar.zze(zzckVar.zzd, zzcmVar, 0L);
        zzcnVar.zza(obj);
        if (zzckVar.zze == 0) {
            zzckVar.zzb();
        }
        zzcnVar.zzn(obj, zzckVar);
        int iZzd = zzckVar.zzd(j10);
        return iZzd == -1 ? new zzss(obj, j11, zzckVar.zzc(j10)) : new zzss(obj, iZzd, zzckVar.zze(iZzd), j11);
    }

    private final void zzy() {
        final zzfqh zzfqhVarZzi = zzfqk.zzi();
        for (zzjr zzjrVarZzg = this.zzh; zzjrVarZzg != null; zzjrVarZzg = zzjrVarZzg.zzg()) {
            zzfqhVarZzi.zzf(zzjrVarZzg.zzf.zza);
        }
        zzjr zzjrVar = this.zzi;
        final zzss zzssVar = zzjrVar == null ? null : zzjrVar.zzf.zza;
        this.zzd.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzjt
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzj(zzfqhVarZzi, zzssVar);
            }
        });
    }

    private final boolean zzz(zzcn zzcnVar, zzss zzssVar, boolean z10) {
        int iZza = zzcnVar.zza(zzssVar.zza);
        return !zzcnVar.zze(zzcnVar.zzd(iZza, this.zza, false).zzd, this.zzb, 0L).zzi && zzcnVar.zzi(iZza, this.zza, this.zzb, this.zzf, this.zzg) == -1 && z10;
    }

    public final zzjr zza() {
        zzjr zzjrVar = this.zzh;
        if (zzjrVar == null) {
            return null;
        }
        if (zzjrVar == this.zzi) {
            this.zzi = zzjrVar.zzg();
        }
        zzjrVar.zzn();
        int i10 = this.zzk - 1;
        this.zzk = i10;
        if (i10 == 0) {
            this.zzj = null;
            zzjr zzjrVar2 = this.zzh;
            this.zzl = zzjrVar2.zzb;
            this.zzm = zzjrVar2.zzf.zza.zzd;
        }
        this.zzh = this.zzh.zzg();
        zzy();
        return this.zzh;
    }

    public final zzjr zzb() {
        zzjr zzjrVar = this.zzi;
        boolean z10 = false;
        if (zzjrVar != null && zzjrVar.zzg() != null) {
            z10 = true;
        }
        zzdl.zzf(z10);
        this.zzi = this.zzi.zzg();
        zzy();
        return this.zzi;
    }

    public final zzjr zzc() {
        return this.zzj;
    }

    public final zzjr zzd() {
        return this.zzh;
    }

    public final zzjr zze() {
        return this.zzi;
    }

    public final zzjs zzf(long j10, zzkh zzkhVar) {
        zzjr zzjrVar = this.zzj;
        return zzjrVar == null ? zzu(zzkhVar.zza, zzkhVar.zzb, zzkhVar.zzc, zzkhVar.zzr) : zzt(zzkhVar.zza, zzjrVar, j10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final zzjs zzg(zzcn zzcnVar, zzjs zzjsVar) {
        long j10;
        long jZzg;
        long j11;
        long j12;
        int i10;
        int i11;
        zzss zzssVar = zzjsVar.zza;
        boolean zZzC = zzC(zzssVar);
        boolean zZzA = zzA(zzcnVar, zzssVar);
        boolean zZzz = zzz(zzcnVar, zzssVar, zZzC);
        zzcnVar.zzn(zzjsVar.zza.zza, this.zza);
        if (zzssVar.zzb() || (i11 = zzssVar.zze) == -1) {
            j10 = -9223372036854775807L;
        } else {
            this.zza.zzh(i11);
            j10 = 0;
        }
        if (!zzssVar.zzb()) {
            if (j10 != -9223372036854775807L) {
                j11 = 0;
                j12 = 0;
            } else {
                jZzg = this.zza.zze;
            }
            if (zzssVar.zzb()) {
                this.zza.zzl(zzssVar.zzb);
            } else {
                i10 = zzssVar.zze;
                if (i10 != -1) {
                    this.zza.zzl(i10);
                }
            }
            return new zzjs(zzssVar, zzjsVar.zzb, zzjsVar.zzc, j11, j12, false, zZzC, zZzA, zZzz);
        }
        jZzg = this.zza.zzg(zzssVar.zzb, zzssVar.zzc);
        j11 = j10;
        j12 = jZzg;
        if (zzssVar.zzb()) {
            this.zza.zzl(zzssVar.zzb);
        } else {
            i10 = zzssVar.zze;
            if (i10 != -1) {
                this.zza.zzl(i10);
            }
        }
        return new zzjs(zzssVar, zzjsVar.zzb, zzjsVar.zzc, j11, j12, false, zZzC, zZzA, zZzz);
    }

    public final zzss zzh(zzcn zzcnVar, Object obj, long j10) {
        long j11;
        int iZza;
        int i10 = zzcnVar.zzn(obj, this.zza).zzd;
        Object obj2 = this.zzl;
        if (obj2 == null || (iZza = zzcnVar.zza(obj2)) == -1 || zzcnVar.zzd(iZza, this.zza, false).zzd != i10) {
            zzjr zzjrVarZzg = this.zzh;
            while (true) {
                if (zzjrVarZzg == null) {
                    zzjrVarZzg = this.zzh;
                    while (true) {
                        if (zzjrVarZzg == null) {
                            j11 = this.zze;
                            this.zze = 1 + j11;
                            if (this.zzh != null) {
                                break;
                            }
                            this.zzl = obj;
                            this.zzm = j11;
                            break;
                        }
                        int iZza2 = zzcnVar.zza(zzjrVarZzg.zzb);
                        if (iZza2 == -1 || zzcnVar.zzd(iZza2, this.zza, false).zzd != i10) {
                            zzjrVarZzg = zzjrVarZzg.zzg();
                        }
                    }
                } else if (!zzjrVarZzg.zzb.equals(obj)) {
                    zzjrVarZzg = zzjrVarZzg.zzg();
                }
                j11 = zzjrVarZzg.zzf.zza.zzd;
                break;
            }
        } else {
            j11 = this.zzm;
        }
        long j12 = j11;
        zzcnVar.zzn(obj, this.zza);
        zzcnVar.zze(this.zza.zzd, this.zzb, 0L);
        int iZza3 = zzcnVar.zza(obj);
        Object obj3 = obj;
        while (true) {
            zzcm zzcmVar = this.zzb;
            if (iZza3 < zzcmVar.zzo) {
                return zzx(zzcnVar, obj3, j10, j12, zzcmVar, this.zza);
            }
            zzcnVar.zzd(iZza3, this.zza, true);
            this.zza.zzb();
            zzck zzckVar = this.zza;
            if (zzckVar.zzd(zzckVar.zze) != -1) {
                obj3 = this.zza.zzc;
                obj3.getClass();
            }
            iZza3--;
        }
    }

    public final void zzi() {
        if (this.zzk == 0) {
            return;
        }
        zzjr zzjrVarZzg = this.zzh;
        zzdl.zzb(zzjrVarZzg);
        this.zzl = zzjrVarZzg.zzb;
        this.zzm = zzjrVarZzg.zzf.zza.zzd;
        while (zzjrVarZzg != null) {
            zzjrVarZzg.zzn();
            zzjrVarZzg = zzjrVarZzg.zzg();
        }
        this.zzh = null;
        this.zzj = null;
        this.zzi = null;
        this.zzk = 0;
        zzy();
    }

    public final /* synthetic */ void zzj(zzfqh zzfqhVar, zzss zzssVar) {
        this.zzc.zzT(zzfqhVar.zzi(), zzssVar);
    }

    public final void zzk(long j10) {
        zzjr zzjrVar = this.zzj;
        if (zzjrVar != null) {
            zzjrVar.zzm(j10);
        }
    }

    public final boolean zzl(zzsq zzsqVar) {
        zzjr zzjrVar = this.zzj;
        return zzjrVar != null && zzjrVar.zza == zzsqVar;
    }

    public final boolean zzm(zzjr zzjrVar) {
        boolean z10 = false;
        zzdl.zzf(zzjrVar != null);
        if (zzjrVar.equals(this.zzj)) {
            return false;
        }
        this.zzj = zzjrVar;
        while (zzjrVar.zzg() != null) {
            zzjrVar = zzjrVar.zzg();
            if (zzjrVar == this.zzi) {
                this.zzi = this.zzh;
                z10 = true;
            }
            zzjrVar.zzn();
            this.zzk--;
        }
        this.zzj.zzo(null);
        zzy();
        return z10;
    }

    public final boolean zzn() {
        zzjr zzjrVar = this.zzj;
        if (zzjrVar != null) {
            return !zzjrVar.zzf.zzi && zzjrVar.zzr() && this.zzj.zzf.zze != -9223372036854775807L && this.zzk < 100;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    public final boolean zzo(zzcn zzcnVar, long j10, long j11) {
        zzjs zzjsVarZzg;
        boolean z10;
        zzjr zzjrVar = null;
        for (zzjr zzjrVarZzg = this.zzh; zzjrVarZzg != null; zzjrVarZzg = zzjrVarZzg.zzg()) {
            zzjs zzjsVar = zzjrVarZzg.zzf;
            if (zzjrVar == null) {
                zzjsVarZzg = zzg(zzcnVar, zzjsVar);
            } else {
                zzjs zzjsVarZzt = zzt(zzcnVar, zzjrVar, j10);
                if (zzjsVarZzt == null) {
                    return !zzm(zzjrVar);
                }
                if (zzjsVar.zzb != zzjsVarZzt.zzb || !zzjsVar.zza.equals(zzjsVarZzt.zza)) {
                    return !zzm(zzjrVar);
                }
                zzjsVarZzg = zzjsVarZzt;
            }
            zzjrVarZzg.zzf = zzjsVarZzg.zza(zzjsVar.zzc);
            long j12 = zzjsVar.zze;
            long j13 = zzjsVarZzg.zze;
            if (j12 != -9223372036854775807L && j12 != j13) {
                zzjrVarZzg.zzq();
                long j14 = zzjsVarZzg.zze;
                long jZze = j14 == -9223372036854775807L ? Long.MAX_VALUE : j14 + zzjrVarZzg.zze();
                if (zzjrVarZzg == this.zzi) {
                    boolean z11 = zzjrVarZzg.zzf.zzf;
                    if (j11 == Long.MIN_VALUE || j11 >= jZze) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return (zzm(zzjrVarZzg) || z10) ? false : true;
            }
            zzjrVar = zzjrVarZzg;
        }
        return true;
    }

    public final boolean zzp(zzcn zzcnVar, int i10) {
        this.zzf = i10;
        return zzB(zzcnVar);
    }

    public final boolean zzq(zzcn zzcnVar, boolean z10) {
        this.zzg = z10;
        return zzB(zzcnVar);
    }

    public final zzjr zzr(zzko[] zzkoVarArr, zzwk zzwkVar, zzwt zzwtVar, zzkg zzkgVar, zzjs zzjsVar, zzwl zzwlVar) {
        zzjr zzjrVar = this.zzj;
        zzjr zzjrVar2 = new zzjr(zzkoVarArr, zzjrVar == null ? 1000000000000L : (zzjrVar.zze() + zzjrVar.zzf.zze) - zzjsVar.zzb, zzwkVar, zzwtVar, zzkgVar, zzjsVar, zzwlVar, null);
        zzjr zzjrVar3 = this.zzj;
        if (zzjrVar3 != null) {
            zzjrVar3.zzo(zzjrVar2);
        } else {
            this.zzh = zzjrVar2;
            this.zzi = zzjrVar2;
        }
        this.zzl = null;
        this.zzj = zzjrVar2;
        this.zzk++;
        zzy();
        return zzjrVar2;
    }
}
