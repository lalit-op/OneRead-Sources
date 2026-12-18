package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes2.dex */
final class zzafw {
    public final zzabb zza;
    public zzagj zzd;
    public zzafs zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private boolean zzl;
    public final zzagi zzb = new zzagi();
    public final zzen zzc = new zzen();
    private final zzen zzj = new zzen(1);
    private final zzen zzk = new zzen();

    public zzafw(zzabb zzabbVar, zzagj zzagjVar, zzafs zzafsVar) {
        this.zza = zzabbVar;
        this.zzd = zzagjVar;
        this.zze = zzafsVar;
        zzh(zzagjVar, zzafsVar);
    }

    public final int zza() {
        int i10;
        if (this.zzl) {
            i10 = this.zzb.zzj[this.zzf] ? 1 : 0;
        } else {
            i10 = this.zzd.zzg[this.zzf];
        }
        return zzf() != null ? i10 | 1073741824 : i10;
    }

    public final int zzb() {
        return !this.zzl ? this.zzd.zzd[this.zzf] : this.zzb.zzh[this.zzf];
    }

    public final int zzc(int i10, int i11) {
        zzen zzenVar;
        zzagh zzaghVarZzf = zzf();
        if (zzaghVarZzf == null) {
            return 0;
        }
        int i12 = zzaghVarZzf.zzd;
        if (i12 != 0) {
            zzenVar = this.zzb.zzn;
        } else {
            byte[] bArr = (byte[]) zzew.zzH(zzaghVarZzf.zze);
            zzen zzenVar2 = this.zzk;
            int length = bArr.length;
            zzenVar2.zzD(bArr, length);
            zzenVar = this.zzk;
            i12 = length;
        }
        boolean zZzb = this.zzb.zzb(this.zzf);
        boolean z10 = zZzb || i11 != 0;
        zzen zzenVar3 = this.zzj;
        zzenVar3.zzH()[0] = (byte) ((true != z10 ? 0 : 128) | i12);
        zzenVar3.zzF(0);
        this.zza.zzr(this.zzj, 1, 1);
        this.zza.zzr(zzenVar, i12, 1);
        if (!z10) {
            return i12 + 1;
        }
        if (!zZzb) {
            this.zzc.zzC(8);
            zzen zzenVar4 = this.zzc;
            byte[] bArrZzH = zzenVar4.zzH();
            bArrZzH[0] = 0;
            bArrZzH[1] = 1;
            bArrZzH[2] = 0;
            bArrZzH[3] = (byte) i11;
            bArrZzH[4] = (byte) ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            bArrZzH[5] = (byte) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            bArrZzH[6] = (byte) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            bArrZzH[7] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
            this.zza.zzr(zzenVar4, 8, 1);
            return i12 + 9;
        }
        zzen zzenVar5 = this.zzb.zzn;
        int iZzo = zzenVar5.zzo();
        zzenVar5.zzG(-2);
        int i13 = (iZzo * 6) + 2;
        if (i11 != 0) {
            this.zzc.zzC(i13);
            byte[] bArrZzH2 = this.zzc.zzH();
            zzenVar5.zzB(bArrZzH2, 0, i13);
            int i14 = (((bArrZzH2[2] & 255) << 8) | (bArrZzH2[3] & 255)) + i11;
            bArrZzH2[2] = (byte) ((i14 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            bArrZzH2[3] = (byte) (i14 & FunctionEval.FunctionID.EXTERNAL_FUNC);
            zzenVar5 = this.zzc;
        }
        this.zza.zzr(zzenVar5, i13, 1);
        return i12 + 1 + i13;
    }

    public final long zzd() {
        return !this.zzl ? this.zzd.zzc[this.zzf] : this.zzb.zzf[this.zzh];
    }

    public final long zze() {
        if (!this.zzl) {
            return this.zzd.zzf[this.zzf];
        }
        zzagi zzagiVar = this.zzb;
        return zzagiVar.zzi[this.zzf];
    }

    public final zzagh zzf() {
        if (!this.zzl) {
            return null;
        }
        zzagi zzagiVar = this.zzb;
        zzafs zzafsVar = zzagiVar.zza;
        int i10 = zzew.zza;
        int i11 = zzafsVar.zza;
        zzagh zzaghVarZza = zzagiVar.zzm;
        if (zzaghVarZza == null) {
            zzaghVarZza = this.zzd.zza.zza(i11);
        }
        if (zzaghVarZza == null || !zzaghVarZza.zza) {
            return null;
        }
        return zzaghVarZza;
    }

    public final void zzh(zzagj zzagjVar, zzafs zzafsVar) {
        this.zzd = zzagjVar;
        this.zze = zzafsVar;
        this.zza.zzk(zzagjVar.zza.zzf);
        zzi();
    }

    public final void zzi() {
        zzagi zzagiVar = this.zzb;
        zzagiVar.zzd = 0;
        zzagiVar.zzp = 0L;
        zzagiVar.zzq = false;
        zzagiVar.zzk = false;
        zzagiVar.zzo = false;
        zzagiVar.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzl = false;
    }

    public final boolean zzk() {
        this.zzf++;
        if (!this.zzl) {
            return false;
        }
        int i10 = this.zzg + 1;
        this.zzg = i10;
        int[] iArr = this.zzb.zzg;
        int i11 = this.zzh;
        if (i10 != iArr[i11]) {
            return true;
        }
        this.zzh = i11 + 1;
        this.zzg = 0;
        return false;
    }
}
