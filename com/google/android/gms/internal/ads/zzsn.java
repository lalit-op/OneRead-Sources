package com.google.android.gms.internal.ads;

import android.util.Pair;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsn extends zzut {
    private final boolean zzb;
    private final zzcm zzc;
    private final zzck zzd;
    private zzsl zze;
    private zzsk zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzsn(zzsu zzsuVar, boolean z10) {
        boolean z11;
        super(zzsuVar);
        if (z10) {
            zzsuVar.zzu();
            z11 = true;
        } else {
            z11 = false;
        }
        this.zzb = z11;
        this.zzc = new zzcm();
        this.zzd = new zzck();
        zzsuVar.zzL();
        this.zze = zzsl.zzq(zzsuVar.zzI());
    }

    private final Object zzJ(Object obj) {
        return (this.zze.zzf == null || !obj.equals(zzsl.zzd)) ? obj : this.zze.zzf;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private final void zzK(long j10) {
        zzsk zzskVar = this.zzf;
        int iZza = this.zze.zza(zzskVar.zza.zza);
        if (iZza == -1) {
            return;
        }
        zzsl zzslVar = this.zze;
        zzck zzckVar = this.zzd;
        zzslVar.zzd(iZza, zzckVar, false);
        long j11 = zzckVar.zze;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        zzskVar.zzs(j10);
    }

    public final zzcn zzB() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final zzss zzC(zzss zzssVar) {
        Object obj = zzssVar.zza;
        if (this.zze.zzf != null && this.zze.zzf.equals(obj)) {
            obj = zzsl.zzd;
        }
        return zzssVar.zzc(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzD(zzcn zzcnVar) {
        long j10;
        zzss zzssVarZzc = null;
        if (this.zzh) {
            this.zze = this.zze.zzp(zzcnVar);
            zzsk zzskVar = this.zzf;
            if (zzskVar != null) {
                zzK(zzskVar.zzn());
            }
        } else if (zzcnVar.zzo()) {
            this.zze = this.zzi ? this.zze.zzp(zzcnVar) : zzsl.zzr(zzcnVar, zzcm.zza, zzsl.zzd);
        } else {
            zzcnVar.zze(0, this.zzc, 0L);
            Object obj = this.zzc.zzc;
            zzsk zzskVar2 = this.zzf;
            if (zzskVar2 != null) {
                long jZzq = zzskVar2.zzq();
                this.zze.zzn(zzskVar2.zza.zza, this.zzd);
                this.zze.zze(0, this.zzc, 0L);
                if (jZzq != 0) {
                    j10 = jZzq;
                } else {
                    j10 = 0;
                }
            } else {
                j10 = 0;
            }
            Pair pairZzl = zzcnVar.zzl(this.zzc, this.zzd, 0, j10);
            Object obj2 = pairZzl.first;
            long jLongValue = ((Long) pairZzl.second).longValue();
            this.zze = this.zzi ? this.zze.zzp(zzcnVar) : zzsl.zzr(zzcnVar, obj, obj2);
            zzsk zzskVar3 = this.zzf;
            if (zzskVar3 != null) {
                zzK(jLongValue);
                zzss zzssVar = zzskVar3.zza;
                zzssVarZzc = zzssVar.zzc(zzJ(zzssVar.zza));
            }
        }
        this.zzi = true;
        this.zzh = true;
        zzo(this.zze);
        if (zzssVarZzc != null) {
            zzsk zzskVar4 = this.zzf;
            zzskVar4.getClass();
            zzskVar4.zzr(zzssVarZzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzE() {
        if (this.zzb) {
            return;
        }
        this.zzg = true;
        zzA(null, ((zzut) this).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzut, com.google.android.gms.internal.ads.zzsu
    public final void zzF(zzsq zzsqVar) {
        ((zzsk) zzsqVar).zzt();
        if (zzsqVar == this.zzf) {
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut, com.google.android.gms.internal.ads.zzsu
    /* JADX INFO: renamed from: zzG, reason: merged with bridge method [inline-methods] */
    public final zzsk zzH(zzss zzssVar, zzwt zzwtVar, long j10) {
        zzsk zzskVar = new zzsk(zzssVar, zzwtVar, j10, null);
        zzskVar.zzu(((zzut) this).zza);
        if (this.zzh) {
            zzskVar.zzr(zzssVar.zzc(zzJ(zzssVar.zza)));
        } else {
            this.zzf = zzskVar;
            if (!this.zzg) {
                this.zzg = true;
                zzA(null, ((zzut) this).zza);
            }
        }
        return zzskVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsb, com.google.android.gms.internal.ads.zzrt
    public final void zzq() {
        this.zzh = false;
        this.zzg = false;
        super.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzsb, com.google.android.gms.internal.ads.zzsu
    public final void zzy() {
    }
}
