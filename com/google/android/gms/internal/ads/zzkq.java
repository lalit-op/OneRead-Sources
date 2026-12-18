package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzkq {
    public static final zzkq zza;
    public static final zzkq zzb;
    public static final zzkq zzc;
    public static final zzkq zzd;
    public static final zzkq zze;
    public final long zzf;
    public final long zzg;

    static {
        zzkq zzkqVar = new zzkq(0L, 0L);
        zza = zzkqVar;
        zzb = new zzkq(Long.MAX_VALUE, Long.MAX_VALUE);
        zzc = new zzkq(Long.MAX_VALUE, 0L);
        zzd = new zzkq(0L, Long.MAX_VALUE);
        zze = zzkqVar;
    }

    public zzkq(long j10, long j11) {
        zzdl.zzd(j10 >= 0);
        zzdl.zzd(j11 >= 0);
        this.zzf = j10;
        this.zzg = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzkq.class == obj.getClass()) {
            zzkq zzkqVar = (zzkq) obj;
            if (this.zzf == zzkqVar.zzf && this.zzg == zzkqVar.zzg) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.zzf) * 31) + ((int) this.zzg);
    }
}
