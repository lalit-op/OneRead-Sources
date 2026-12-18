package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes2.dex */
final class zzagu extends zzagy {
    private static final byte[] zza = {Field.AUTOTEXT, 112, 117, 115, Field.NOTEREF, 101, 97, 100};
    private static final byte[] zzb = {Field.AUTOTEXT, 112, 117, 115, Field.ADVANCE, 97, 103, 115};
    private boolean zzc;

    public static boolean zzd(zzen zzenVar) {
        return zzk(zzenVar, zza);
    }

    private static boolean zzk(zzen zzenVar, byte[] bArr) {
        if (zzenVar.zza() < 8) {
            return false;
        }
        int iZzc = zzenVar.zzc();
        byte[] bArr2 = new byte[8];
        zzenVar.zzB(bArr2, 0, 8);
        zzenVar.zzF(iZzc);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final long zza(zzen zzenVar) {
        return zzg(zzaas.zzb(zzenVar.zzH()));
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final void zzb(boolean z10) {
        super.zzb(z10);
        if (z10) {
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean zzc(zzen zzenVar, long j10, zzagv zzagvVar) {
        zzaf zzafVarZzY;
        if (zzk(zzenVar, zza)) {
            byte[] bArrCopyOf = Arrays.copyOf(zzenVar.zzH(), zzenVar.zzd());
            int i10 = bArrCopyOf[9] & 255;
            List listZzc = zzaas.zzc(bArrCopyOf);
            if (zzagvVar.zza != null) {
                return true;
            }
            zzad zzadVar = new zzad();
            zzadVar.zzS("audio/opus");
            zzadVar.zzw(i10);
            zzadVar.zzT(48000);
            zzadVar.zzI(listZzc);
            zzafVarZzY = zzadVar.zzY();
        } else {
            if (!zzk(zzenVar, zzb)) {
                zzdl.zzb(zzagvVar.zza);
                return false;
            }
            zzdl.zzb(zzagvVar.zza);
            if (this.zzc) {
                return true;
            }
            this.zzc = true;
            zzenVar.zzG(8);
            zzbq zzbqVarZzb = zzabh.zzb(zzfqk.zzn(zzabh.zzc(zzenVar, false, false).zzb));
            if (zzbqVarZzb == null) {
                return true;
            }
            zzad zzadVarZzb = zzagvVar.zza.zzb();
            zzadVarZzb.zzM(zzbqVarZzb.zzd(zzagvVar.zza.zzk));
            zzafVarZzY = zzadVarZzb.zzY();
        }
        zzagvVar.zza = zzafVarZzY;
        return true;
    }
}
