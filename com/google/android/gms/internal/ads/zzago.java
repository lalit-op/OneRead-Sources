package com.google.android.gms.internal.ads;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes2.dex */
final class zzago extends zzagy {
    private zzaah zza;
    private zzagn zzb;

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final long zza(zzen zzenVar) {
        if (!zzd(zzenVar.zzH())) {
            return -1L;
        }
        int i10 = (zzenVar.zzH()[2] & 255) >> 4;
        if (i10 == 6) {
            zzenVar.zzG(4);
            zzenVar.zzu();
        } else if (i10 == 7) {
            i10 = 7;
            zzenVar.zzG(4);
            zzenVar.zzu();
        }
        int iZza = zzaad.zza(zzenVar, i10);
        zzenVar.zzF(0);
        return iZza;
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final void zzb(boolean z10) {
        super.zzb(z10);
        if (z10) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean zzc(zzen zzenVar, long j10, zzagv zzagvVar) {
        byte[] bArrZzH = zzenVar.zzH();
        zzaah zzaahVar = this.zza;
        if (zzaahVar == null) {
            zzaah zzaahVar2 = new zzaah(bArrZzH, 17);
            this.zza = zzaahVar2;
            zzagvVar.zza = zzaahVar2.zzc(Arrays.copyOfRange(bArrZzH, 9, zzenVar.zzd()), null);
            return true;
        }
        if ((bArrZzH[0] & 127) == 3) {
            zzaag zzaagVarZzb = zzaae.zzb(zzenVar);
            zzaah zzaahVarZzf = zzaahVar.zzf(zzaagVarZzb);
            this.zza = zzaahVarZzf;
            this.zzb = new zzagn(zzaahVarZzf, zzaagVarZzb);
            return true;
        }
        if (!zzd(bArrZzH)) {
            return true;
        }
        zzagn zzagnVar = this.zzb;
        if (zzagnVar != null) {
            zzagnVar.zza(j10);
            zzagvVar.zzb = this.zzb;
        }
        zzagvVar.zza.getClass();
        return false;
    }
}
