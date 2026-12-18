package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzbao implements zzbda {
    final /* synthetic */ zzbap zza;

    public zzbao(zzbap zzbapVar) {
        this.zza = zzbapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbda
    public final Boolean zza(String str, boolean z10) {
        try {
            return Boolean.valueOf(this.zza.zze.getBoolean(str, z10));
        } catch (ClassCastException unused) {
            return Boolean.valueOf(this.zza.zze.getString(str, String.valueOf(z10)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbda
    public final Double zzb(String str, double d) {
        try {
            return Double.valueOf(this.zza.zze.getFloat(str, (float) d));
        } catch (ClassCastException unused) {
            return Double.valueOf(this.zza.zze.getString(str, String.valueOf(d)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbda
    public final Long zzc(String str, long j10) {
        try {
            return Long.valueOf(this.zza.zze.getLong(str, j10));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.zza.zze.getInt(str, (int) j10));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbda
    public final String zzd(String str, String str2) {
        return this.zza.zze.getString(str, str2);
    }
}
