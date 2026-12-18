package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzabx implements zzzf {
    private final zzaah zza;
    private final int zzb;
    private final zzaac zzc = new zzaac();

    public /* synthetic */ zzabx(zzaah zzaahVar, int i10, zzabw zzabwVar) {
        this.zza = zzaahVar;
        this.zzb = i10;
    }

    private final long zzc(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        while (zzzvVar.zze() < zzzvVar.zzd() - 6) {
            zzaah zzaahVar = this.zza;
            int i10 = this.zzb;
            zzaac zzaacVar = this.zzc;
            long jZze = zzzvVar.zze();
            byte[] bArr = new byte[2];
            zzzk zzzkVar = (zzzk) zzzvVar;
            zzzkVar.zzm(bArr, 0, 2, false);
            if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
                zzzvVar.zzj();
                zzzkVar.zzl((int) (jZze - zzzvVar.zzf()), false);
            } else {
                zzen zzenVar = new zzen(16);
                System.arraycopy(bArr, 0, zzenVar.zzH(), 0, 2);
                zzenVar.zzE(zzzy.zza(zzzvVar, zzenVar.zzH(), 2, 14));
                zzzvVar.zzj();
                zzzkVar.zzl((int) (jZze - zzzvVar.zzf()), false);
                if (zzaad.zzc(zzenVar, zzaahVar, i10, zzaacVar)) {
                    break;
                }
            }
            zzzkVar.zzl(1, false);
        }
        if (zzzvVar.zze() < zzzvVar.zzd() - 6) {
            return this.zzc.zza;
        }
        ((zzzk) zzzvVar).zzl((int) (zzzvVar.zzd() - zzzvVar.zze()), false);
        return this.zza.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzzf
    public final zzze zza(zzzv zzzvVar, long j10) throws EOFException, InterruptedIOException {
        long jZzf = zzzvVar.zzf();
        long jZzc = zzc(zzzvVar);
        long jZze = zzzvVar.zze();
        ((zzzk) zzzvVar).zzl(Math.max(6, this.zza.zzc), false);
        long jZzc2 = zzc(zzzvVar);
        long jZze2 = zzzvVar.zze();
        if (jZzc > j10 || jZzc2 <= j10) {
            return jZzc2 <= j10 ? zzze.zzf(jZzc2, jZze2) : zzze.zzd(jZzc, jZzf);
        }
        return zzze.zze(jZze);
    }

    @Override // com.google.android.gms.internal.ads.zzzf
    public final /* synthetic */ void zzb() {
    }
}
