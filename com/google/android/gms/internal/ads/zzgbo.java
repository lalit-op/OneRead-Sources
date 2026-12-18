package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbo {
    private final String zza;

    public zzgbo(String str) {
        this.zza = str;
    }

    private final byte[] zzf(byte[] bArr, byte[] bArr2, int i10) throws GeneralSecurityException {
        Mac mac = (Mac) zzgnn.zzb.zza(this.zza);
        if (i10 > mac.getMacLength() * FunctionEval.FunctionID.EXTERNAL_FUNC) {
            throw new GeneralSecurityException("size too large");
        }
        byte[] bArr3 = new byte[i10];
        mac.init(new SecretKeySpec(bArr, this.zza));
        byte[] bArrDoFinal = new byte[0];
        int i11 = 1;
        int i12 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i11);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i13 = i12 + length;
            if (i13 >= i10) {
                System.arraycopy(bArrDoFinal, 0, bArr3, i12, i10 - i12);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, i12, length);
            i11++;
            i12 = i13;
        }
    }

    private final byte[] zzg(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        Mac mac = (Mac) zzgnn.zzb.zza(this.zza);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], this.zza));
        } else {
            mac.init(new SecretKeySpec(bArr2, this.zza));
        }
        return mac.doFinal(bArr);
    }

    public final int zza() {
        return Mac.getInstance(this.zza).getMacLength();
    }

    public final byte[] zzb(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, String str2, byte[] bArr4, int i10) {
        return zzf(zzg(zzgcc.zze("eae_prk", bArr2, bArr4), null), zzgcc.zzf("shared_secret", bArr3, bArr4, i10), i10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final byte[] zzc() throws GeneralSecurityException {
        byte b10;
        String str = this.zza;
        int iHashCode = str.hashCode();
        if (iHashCode != 984523022) {
            if (iHashCode != 984524074) {
                if (iHashCode == 984525777 && str.equals("HmacSha512")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("HmacSha384")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str.equals("HmacSha256")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            return zzgcc.zzf;
        }
        if (b10 == 1) {
            return zzgcc.zzg;
        }
        if (b10 == 2) {
            return zzgcc.zzh;
        }
        throw new GeneralSecurityException("Could not determine HPKE KDF ID");
    }

    public final byte[] zzd(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, int i10) {
        return zzf(bArr, zzgcc.zzf(str, bArr2, bArr3, i10), i10);
    }

    public final byte[] zze(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return zzg(zzgcc.zze(str, bArr2, bArr3), bArr);
    }
}
