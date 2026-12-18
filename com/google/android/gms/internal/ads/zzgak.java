package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgak {
    int[] zza;
    private final int zzb;

    public zzgak(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = zzgag.zzd(bArr);
        this.zzb = i10;
    }

    private final void zzf(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != zza()) {
            throw new GeneralSecurityException(alldocumentreader.office.viewer.filereader.utils.d.b("The nonce length (in bytes) must be ", zza()));
        }
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i11 >= i12) {
                return;
            }
            ByteBuffer byteBufferZzc = zzc(bArr, this.zzb + i11);
            if (i11 == i12 - 1) {
                zzgmv.zza(byteBuffer, byteBuffer2, byteBufferZzc, iRemaining % 64);
            } else {
                zzgmv.zza(byteBuffer, byteBuffer2, byteBufferZzc, 64);
            }
            i11++;
        }
    }

    public abstract int zza();

    public abstract int[] zzb(int[] iArr, int i10);

    public final ByteBuffer zzc(byte[] bArr, int i10) {
        int[] iArrZzb = zzb(zzgag.zzd(bArr), i10);
        int[] iArr = (int[]) iArrZzb.clone();
        zzgag.zzc(iArr);
        for (int i11 = 0; i11 < 16; i11++) {
            iArrZzb[i11] = iArrZzb[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZzb, 0, 16);
        return byteBufferOrder;
    }

    public final void zzd(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        zzf(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
    }

    public final byte[] zze(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        zzf(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }
}
