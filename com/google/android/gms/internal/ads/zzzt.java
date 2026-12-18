package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzt implements zzabb {
    private final byte[] zza = new byte[4096];

    @Override // com.google.android.gms.internal.ads.zzabb
    public final /* synthetic */ int zze(zzr zzrVar, int i10, boolean z10) {
        return zzaaz.zza(this, zzrVar, i10, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final int zzf(zzr zzrVar, int i10, boolean z10, int i11) throws EOFException {
        int iZza = zzrVar.zza(this.zza, 0, Math.min(4096, i10));
        if (iZza != -1) {
            return iZza;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzk(zzaf zzafVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final /* synthetic */ void zzq(zzen zzenVar, int i10) {
        zzaaz.zzb(this, zzenVar, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzr(zzen zzenVar, int i10, int i11) {
        zzenVar.zzG(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzs(long j10, int i10, int i11, int i12, zzaba zzabaVar) {
    }
}
