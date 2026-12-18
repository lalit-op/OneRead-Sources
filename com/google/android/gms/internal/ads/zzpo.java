package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzpo extends zzdf {
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private byte[] zzh = zzew.zzf;
    private int zzi;
    private long zzj;

    @Override // com.google.android.gms.internal.ads.zzdf, com.google.android.gms.internal.ads.zzde
    public final ByteBuffer zzb() {
        int i10;
        if (super.zzh() && (i10 = this.zzi) > 0) {
            zzj(i10).put(this.zzh, 0, this.zzi).flip();
            this.zzi = 0;
        }
        return super.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzde
    public final void zze(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.zzg);
        this.zzj += (long) (iMin / this.zzb.zze);
        this.zzg -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.zzg > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.zzi + i11) - this.zzh.length;
        ByteBuffer byteBufferZzj = zzj(length);
        int iZzf = zzew.zzf(length, 0, this.zzi);
        byteBufferZzj.put(this.zzh, 0, iZzf);
        int iZzf2 = zzew.zzf(length - iZzf, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iZzf2);
        byteBufferZzj.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iZzf2;
        int i13 = this.zzi - iZzf;
        this.zzi = i13;
        byte[] bArr = this.zzh;
        System.arraycopy(bArr, iZzf, bArr, 0, i13);
        byteBuffer.get(this.zzh, this.zzi, i12);
        this.zzi += i12;
        byteBufferZzj.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzdf, com.google.android.gms.internal.ads.zzde
    public final boolean zzh() {
        return super.zzh() && this.zzi == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdf
    public final zzdc zzi(zzdc zzdcVar) throws zzdd {
        if (zzdcVar.zzd != 2) {
            throw new zzdd(zzdcVar);
        }
        this.zzf = true;
        return (this.zzd == 0 && this.zze == 0) ? zzdc.zza : zzdcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdf
    public final void zzk() {
        if (this.zzf) {
            this.zzf = false;
            int i10 = this.zze;
            int i11 = this.zzb.zze;
            this.zzh = new byte[i10 * i11];
            this.zzg = this.zzd * i11;
        }
        this.zzi = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdf
    public final void zzl() {
        if (this.zzf) {
            int i10 = this.zzi;
            if (i10 > 0) {
                this.zzj += (long) (i10 / this.zzb.zze);
            }
            this.zzi = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdf
    public final void zzm() {
        this.zzh = zzew.zzf;
    }

    public final long zzo() {
        return this.zzj;
    }

    public final void zzp() {
        this.zzj = 0L;
    }

    public final void zzq(int i10, int i11) {
        this.zzd = i10;
        this.zze = i11;
    }
}
