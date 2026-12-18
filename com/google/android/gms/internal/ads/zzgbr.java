package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbr implements zzfvv {
    private final zzgbv zza;
    private final zzgbt zzb;
    private final zzgbp zzc;
    private final zzgbo zzd;

    private zzgbr(zzgbv zzgbvVar, zzgbt zzgbtVar, zzgbo zzgboVar, zzgbp zzgbpVar, int i10, byte[] bArr) {
        this.zza = zzgbvVar;
        this.zzb = zzgbtVar;
        this.zzd = zzgboVar;
        this.zzc = zzgbpVar;
    }

    public static zzgbr zza(zzgkq zzgkqVar) throws GeneralSecurityException {
        int i10;
        zzgbv zzgbvVarZza;
        if (!zzgkqVar.zzk()) {
            throw new IllegalArgumentException("HpkePrivateKey is missing public_key field.");
        }
        if (!zzgkqVar.zzf().zzl()) {
            throw new IllegalArgumentException("HpkePrivateKey.public_key is missing params field.");
        }
        if (zzgkqVar.zzg().zzD()) {
            throw new IllegalArgumentException("HpkePrivateKey.private_key is empty.");
        }
        zzgkn zzgknVarZzc = zzgkqVar.zzf().zzc();
        zzgbt zzgbtVarZzb = zzgbw.zzb(zzgknVarZzc);
        zzgbo zzgboVarZzc = zzgbw.zzc(zzgknVarZzc);
        zzgbp zzgbpVarZza = zzgbw.zza(zzgknVarZzc);
        int iZzg = zzgknVarZzc.zzg();
        int i11 = iZzg - 2;
        if (i11 == 1) {
            i10 = 32;
        } else if (i11 == 2) {
            i10 = 65;
        } else if (i11 == 3) {
            i10 = 97;
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("Unable to determine KEM-encoding length for ".concat(zzgkh.zza(iZzg)));
            }
            i10 = ShapeTypes.FLOW_CHART_DECISION;
        }
        int iZzg2 = zzgkqVar.zzf().zzc().zzg() - 2;
        if (iZzg2 == 1) {
            zzgbvVarZza = zzgcg.zza(zzgkqVar.zzg().zzE());
        } else {
            if (iZzg2 != 2 && iZzg2 != 3 && iZzg2 != 4) {
                throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
            }
            zzgbvVarZza = zzgce.zza(zzgkqVar.zzg().zzE(), zzgkqVar.zzf().zzh().zzE(), zzgcc.zzg(zzgkqVar.zzf().zzc().zzg()));
        }
        return new zzgbr(zzgbvVarZza, zzgbtVarZzb, zzgboVarZzc, zzgbpVarZza, i10, null);
    }
}
