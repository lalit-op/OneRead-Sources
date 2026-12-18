package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
final class zzgpp extends zzgpt {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    public zzgpp(byte[] bArr, int i10, int i11) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.zza = bArr;
        this.zzc = 0;
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzN() {
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzO(byte b10) throws zzgpq {
        try {
            byte[] bArr = this.zza;
            int i10 = this.zzc;
            this.zzc = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e4) {
            throw new zzgpq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzP(int i10, boolean z10) throws zzgpq {
        zzs(i10 << 3);
        zzO(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzQ(int i10, zzgpe zzgpeVar) throws zzgpq {
        zzs((i10 << 3) | 2);
        zzs(zzgpeVar.zzd());
        zzgpeVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt, com.google.android.gms.internal.ads.zzgot
    public final void zza(byte[] bArr, int i10, int i11) throws zzgpq {
        zze(bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] bArr, int i10, int i11) throws zzgpq {
        try {
            System.arraycopy(bArr, i10, this.zza, this.zzc, i11);
            this.zzc += i11;
        } catch (IndexOutOfBoundsException e4) {
            throw new zzgpq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), Integer.valueOf(i11)), e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzh(int i10, int i11) throws zzgpq {
        zzs((i10 << 3) | 5);
        zzi(i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzi(int i10) throws zzgpq {
        try {
            byte[] bArr = this.zza;
            int i11 = this.zzc;
            int i12 = i11 + 1;
            bArr[i11] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            this.zzc = i14 + 1;
            bArr[i14] = (byte) ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        } catch (IndexOutOfBoundsException e4) {
            throw new zzgpq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzj(int i10, long j10) throws zzgpq {
        zzs((i10 << 3) | 1);
        zzk(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzk(long j10) throws zzgpq {
        try {
            byte[] bArr = this.zza;
            int i10 = this.zzc;
            int i11 = i10 + 1;
            bArr[i10] = (byte) (((int) j10) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i12 = i11 + 1;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i13 = i12 + 1;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i15 = i14 + 1;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i16 = i15 + 1;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            this.zzc = i17 + 1;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        } catch (IndexOutOfBoundsException e4) {
            throw new zzgpq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzl(int i10, int i11) throws zzgpq {
        zzs(i10 << 3);
        zzm(i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzm(int i10) throws zzgpq {
        if (i10 >= 0) {
            zzs(i10);
        } else {
            zzu(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzn(int i10, zzgrw zzgrwVar, zzgsp zzgspVar) throws zzgpq {
        zzs((i10 << 3) | 2);
        zzs(((zzgon) zzgrwVar).zzat(zzgspVar));
        zzgspVar.zzm(zzgrwVar, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzo(int i10, String str) throws zzgpq {
        zzs((i10 << 3) | 2);
        zzp(str);
    }

    public final void zzp(String str) throws zzgpq {
        int i10 = this.zzc;
        try {
            int iZzE = zzgpt.zzE(str.length() * 3);
            int iZzE2 = zzgpt.zzE(str.length());
            if (iZzE2 != iZzE) {
                zzs(zzgtv.zze(str));
                byte[] bArr = this.zza;
                int i11 = this.zzc;
                this.zzc = zzgtv.zzd(str, bArr, i11, this.zzb - i11);
                return;
            }
            int i12 = i10 + iZzE2;
            this.zzc = i12;
            int iZzd = zzgtv.zzd(str, this.zza, i12, this.zzb - i12);
            this.zzc = i10;
            zzs((iZzd - i10) - iZzE2);
            this.zzc = iZzd;
        } catch (zzgtu e4) {
            this.zzc = i10;
            zzJ(str, e4);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgpq(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzq(int i10, int i11) throws zzgpq {
        zzs((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzr(int i10, int i11) throws zzgpq {
        zzs(i10 << 3);
        zzs(i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzs(int i10) throws zzgpq {
        while ((i10 & (-128)) != 0) {
            try {
                byte[] bArr = this.zza;
                int i11 = this.zzc;
                this.zzc = i11 + 1;
                bArr[i11] = (byte) ((i10 & ShapeTypes.VERTICAL_SCROLL) | 128);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e4) {
                throw new zzgpq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e4);
            }
        }
        byte[] bArr2 = this.zza;
        int i12 = this.zzc;
        this.zzc = i12 + 1;
        bArr2[i12] = (byte) i10;
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzt(int i10, long j10) throws zzgpq {
        zzs(i10 << 3);
        zzu(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzgpt
    public final void zzu(long j10) throws zzgpq {
        if (zzgpt.zzb && this.zzb - this.zzc >= 10) {
            while ((j10 & (-128)) != 0) {
                byte[] bArr = this.zza;
                int i10 = this.zzc;
                this.zzc = i10 + 1;
                zzgtq.zzq(bArr, i10, (byte) ((((int) j10) & ShapeTypes.VERTICAL_SCROLL) | 128));
                j10 >>>= 7;
            }
            byte[] bArr2 = this.zza;
            int i11 = this.zzc;
            this.zzc = i11 + 1;
            zzgtq.zzq(bArr2, i11, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            try {
                byte[] bArr3 = this.zza;
                int i12 = this.zzc;
                this.zzc = i12 + 1;
                bArr3[i12] = (byte) ((((int) j10) & ShapeTypes.VERTICAL_SCROLL) | 128);
                j10 >>>= 7;
            } catch (IndexOutOfBoundsException e4) {
                throw new zzgpq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e4);
            }
        }
        byte[] bArr4 = this.zza;
        int i13 = this.zzc;
        this.zzc = i13 + 1;
        bArr4[i13] = (byte) j10;
    }
}
