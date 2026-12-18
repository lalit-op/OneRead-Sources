package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgox extends zzgpa {
    private final int zzc;
    private final int zzd;

    public zzgox(byte[] bArr, int i10, int i11) {
        super(bArr);
        zzgpe.zzq(i10, i10 + i11, bArr.length);
        this.zzc = i10;
        this.zzd = i11;
    }

    @Override // com.google.android.gms.internal.ads.zzgpa, com.google.android.gms.internal.ads.zzgpe
    public final byte zza(int i10) {
        zzgpe.zzB(i10, this.zzd);
        return this.zza[this.zzc + i10];
    }

    @Override // com.google.android.gms.internal.ads.zzgpa, com.google.android.gms.internal.ads.zzgpe
    public final byte zzb(int i10) {
        return this.zza[this.zzc + i10];
    }

    @Override // com.google.android.gms.internal.ads.zzgpa
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgpa, com.google.android.gms.internal.ads.zzgpe
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgpa, com.google.android.gms.internal.ads.zzgpe
    public final void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zza, this.zzc + i10, bArr, i11, i12);
    }
}
