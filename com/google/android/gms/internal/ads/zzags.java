package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzags {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf = new int[FunctionEval.FunctionID.EXTERNAL_FUNC];
    private final zzen zzg = new zzen(FunctionEval.FunctionID.EXTERNAL_FUNC);

    public final void zza() {
        this.zza = 0;
        this.zzb = 0L;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean zzb(zzzv zzzvVar, boolean z10) throws zzbu {
        zza();
        this.zzg.zzC(27);
        if (zzzy.zzc(zzzvVar, this.zzg.zzH(), 0, 27, z10) && this.zzg.zzs() == 1332176723) {
            if (this.zzg.zzk() != 0) {
                if (z10) {
                    return false;
                }
                throw zzbu.zzc("unsupported bit stream revision");
            }
            this.zza = this.zzg.zzk();
            this.zzb = this.zzg.zzp();
            this.zzg.zzq();
            this.zzg.zzq();
            this.zzg.zzq();
            int iZzk = this.zzg.zzk();
            this.zzc = iZzk;
            this.zzd = iZzk + 27;
            this.zzg.zzC(iZzk);
            if (zzzy.zzc(zzzvVar, this.zzg.zzH(), 0, this.zzc, z10)) {
                for (int i10 = 0; i10 < this.zzc; i10++) {
                    this.zzf[i10] = this.zzg.zzk();
                    this.zze += this.zzf[i10];
                }
                return true;
            }
        }
        return false;
    }

    public final boolean zzc(zzzv zzzvVar, long j10) throws EOFException, InterruptedIOException {
        zzdl.zzd(zzzvVar.zzf() == zzzvVar.zze());
        this.zzg.zzC(4);
        while (true) {
            if ((j10 != -1 && zzzvVar.zzf() + 4 >= j10) || !zzzy.zzc(zzzvVar, this.zzg.zzH(), 0, 4, true)) {
                break;
            }
            this.zzg.zzF(0);
            if (this.zzg.zzs() == 1332176723) {
                zzzvVar.zzj();
                return true;
            }
            ((zzzk) zzzvVar).zzo(1, false);
        }
        do {
            if (j10 != -1 && zzzvVar.zzf() >= j10) {
                break;
            }
        } while (zzzvVar.zzc(1) != -1);
        return false;
    }
}
