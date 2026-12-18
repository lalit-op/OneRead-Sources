package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcch extends zzalx {
    static final zzcch zzb = new zzcch();

    @Override // com.google.android.gms.internal.ads.zzalx
    public final zzamb zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzamd();
        }
        return "mvhd".equals(str) ? new zzame() : new zzamf(str);
    }
}
