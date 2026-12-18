package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzaai implements zzzv {
    private final zzzv zza;

    public zzaai(zzzv zzzvVar) {
        this.zza = zzzvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzv, com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) {
        return this.zza.zza(bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final int zzb(byte[] bArr, int i10, int i11) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final int zzc(int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public long zzd() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public long zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public long zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzg(int i10) throws EOFException, InterruptedIOException {
        ((zzzk) this.zza).zzl(i10, false);
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzh(byte[] bArr, int i10, int i11) {
        ((zzzk) this.zza).zzm(bArr, i10, i11, false);
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzi(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        ((zzzk) this.zza).zzn(bArr, i10, i11, false);
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzj() {
        this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzk(int i10) throws EOFException, InterruptedIOException {
        ((zzzk) this.zza).zzo(i10, false);
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final boolean zzm(byte[] bArr, int i10, int i11, boolean z10) {
        return this.zza.zzm(bArr, 0, 8, true);
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final boolean zzn(byte[] bArr, int i10, int i11, boolean z10) {
        return this.zza.zzn(bArr, 0, 8, true);
    }
}
