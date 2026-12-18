package com.google.android.gms.internal.ads;

import a.j;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmu implements zzfvu {
    private static final Collection zza = Arrays.asList(64);
    private static final byte[] zzb = new byte[16];
    private final zzgnz zzc;
    private final byte[] zzd;

    public zzgmu(byte[] bArr) throws GeneralSecurityException {
        if (!zzgas.zza(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        Collection collection = zza;
        int length = bArr.length;
        if (!collection.contains(Integer.valueOf(length))) {
            throw new InvalidKeyException(j.h("invalid key size: ", length, " bytes; key must have 64 bytes"));
        }
        int i10 = length >> 1;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i10);
        this.zzd = Arrays.copyOfRange(bArr, i10, length);
        this.zzc = new zzgnz(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.ads.zzfvu
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrZzc;
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) zzgnn.zza.zza("AES/CTR/NoPadding");
        byte[][] bArr3 = {bArr2, bArr};
        byte[] bArrZza = this.zzc.zza(zzb, 16);
        for (int i10 = 0; i10 <= 0; i10++) {
            byte[] bArr4 = bArr3[i10];
            if (bArr4 == null) {
                bArr4 = new byte[0];
            }
            bArrZza = zzgmv.zzc(zzggg.zzb(bArrZza), this.zzc.zza(bArr4, 16));
        }
        byte[] bArr5 = bArr3[1];
        int length = bArr5.length;
        if (length >= 16) {
            int length2 = bArrZza.length;
            if (length < length2) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            bArrZzc = Arrays.copyOf(bArr5, length);
            for (int i11 = 0; i11 < bArrZza.length; i11++) {
                int i12 = (length - length2) + i11;
                bArrZzc[i12] = (byte) (bArrZzc[i12] ^ bArrZza[i11]);
            }
        } else {
            bArrZzc = zzgmv.zzc(zzggg.zza(bArr5), zzggg.zzb(bArrZza));
        }
        byte[] bArrZza2 = this.zzc.zza(bArrZzc, 16);
        byte[] bArr6 = (byte[]) bArrZza2.clone();
        bArr6[8] = (byte) (bArr6[8] & 127);
        bArr6[12] = (byte) (bArr6[12] & 127);
        cipher.init(1, new SecretKeySpec(this.zzd, "AES"), new IvParameterSpec(bArr6));
        return zzgmv.zzb(bArrZza2, cipher.doFinal(bArr));
    }
}
