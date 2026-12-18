package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzzg {
    protected final zzza zza;
    protected final zzzf zzb;
    protected zzzc zzc;
    private final int zzd;

    public zzzg(zzzd zzzdVar, zzzf zzzfVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.zzb = zzzfVar;
        this.zzd = i10;
        this.zza = new zzza(zzzdVar, j10, 0L, j12, j13, j14, j15);
    }

    public static final int zzf(zzzv zzzvVar, long j10, zzaau zzaauVar) {
        if (j10 == zzzvVar.zzf()) {
            return 0;
        }
        zzaauVar.zza = j10;
        return 1;
    }

    public static final boolean zzg(zzzv zzzvVar, long j10) throws EOFException, InterruptedIOException {
        long jZzf = j10 - zzzvVar.zzf();
        if (jZzf < 0 || jZzf > 262144) {
            return false;
        }
        ((zzzk) zzzvVar).zzo((int) jZzf, false);
        return true;
    }

    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws EOFException, InterruptedIOException {
        while (true) {
            zzzc zzzcVar = this.zzc;
            zzdl.zzb(zzzcVar);
            long j10 = zzzcVar.zzf;
            long j11 = zzzcVar.zzg - j10;
            long j12 = zzzcVar.zzh;
            if (j11 <= this.zzd) {
                zzc(false, j10);
                return zzf(zzzvVar, j10, zzaauVar);
            }
            if (!zzg(zzzvVar, j12)) {
                return zzf(zzzvVar, j12, zzaauVar);
            }
            zzzvVar.zzj();
            zzze zzzeVarZza = this.zzb.zza(zzzvVar, zzzcVar.zzb);
            int i10 = zzzeVarZza.zzb;
            if (i10 == -3) {
                zzc(false, j12);
                return zzf(zzzvVar, j12, zzaauVar);
            }
            if (i10 == -2) {
                zzzc.zzh(zzzcVar, zzzeVarZza.zzc, zzzeVarZza.zzd);
            } else {
                if (i10 != -1) {
                    zzg(zzzvVar, zzzeVarZza.zzd);
                    zzc(true, zzzeVarZza.zzd);
                    return zzf(zzzvVar, zzzeVarZza.zzd, zzaauVar);
                }
                zzzc.zzg(zzzcVar, zzzeVarZza.zzc, zzzeVarZza.zzd);
            }
        }
    }

    public final zzaax zzb() {
        return this.zza;
    }

    public final void zzc(boolean z10, long j10) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final void zzd(long j10) {
        zzzc zzzcVar = this.zzc;
        if (zzzcVar == null || zzzcVar.zza != j10) {
            long jZzf = this.zza.zzf(j10);
            zzza zzzaVar = this.zza;
            this.zzc = new zzzc(j10, jZzf, 0L, zzzaVar.zzc, zzzaVar.zzd, zzzaVar.zze, zzzaVar.zzf);
        }
    }

    public final boolean zze() {
        return this.zzc != null;
    }
}
