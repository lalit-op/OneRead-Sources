package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgch {
    private final zzfvo zza;
    private final zzfvu zzb;

    public zzgch(zzfvo zzfvoVar) {
        this.zza = zzfvoVar;
        this.zzb = null;
    }

    public zzgch(zzfvu zzfvuVar) {
        this.zza = null;
        this.zzb = zzfvuVar;
    }

    public final byte[] zza(byte[] bArr, byte[] bArr2) {
        zzfvo zzfvoVar = this.zza;
        return zzfvoVar != null ? zzfvoVar.zzb(bArr, bArr2) : this.zzb.zza(bArr, bArr2);
    }
}
