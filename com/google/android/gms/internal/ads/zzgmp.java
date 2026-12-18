package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmp implements zzgny {
    private static final ThreadLocal zza = new zzgmo();
    private final SecretKeySpec zzb;
    private final int zzc;
    private final int zzd;

    public zzgmp(byte[] bArr, int i10) throws GeneralSecurityException {
        if (!zzgas.zza(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzgog.zza(bArr.length);
        this.zzb = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) zza.get()).getBlockSize();
        this.zzd = blockSize;
        if (i10 < 12 || i10 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.zzc = i10;
    }

    private final void zzc(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, boolean z10) throws GeneralSecurityException {
        Cipher cipher = (Cipher) zza.get();
        byte[] bArr4 = new byte[this.zzd];
        System.arraycopy(bArr3, 0, bArr4, 0, this.zzc);
        cipher.init(z10 ? 1 : 2, this.zzb, new IvParameterSpec(bArr4));
        if (cipher.doFinal(bArr, i10, i11, bArr2, i12) != i11) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgny
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.zzc;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int i11 = this.zzc;
        int i12 = length - i11;
        byte[] bArr3 = new byte[i12];
        zzc(bArr, i11, i12, bArr3, 0, bArr2, false);
        return bArr3;
    }

    @Override // com.google.android.gms.internal.ads.zzgny
    public final byte[] zzb(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.zzc;
        if (length > com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER - i10) {
            throw new GeneralSecurityException(alldocumentreader.office.viewer.filereader.utils.d.b("plaintext length can not exceed ", com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER - this.zzc));
        }
        byte[] bArr2 = new byte[i10 + length];
        byte[] bArrZza = zzgoe.zza(i10);
        System.arraycopy(bArrZza, 0, bArr2, 0, this.zzc);
        zzc(bArr, 0, length, bArr2, this.zzc, bArrZza, true);
        return bArr2;
    }
}
