package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzbbw {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbbw(String str, Object obj, int i10) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i10;
    }

    public static zzbbw zza(String str, double d) {
        return new zzbbw(str, Double.valueOf(d), 3);
    }

    public static zzbbw zzb(String str, long j10) {
        return new zzbbw(str, Long.valueOf(j10), 2);
    }

    public static zzbbw zzc(String str, String str2) {
        return new zzbbw(str, str2, 4);
    }

    public static zzbbw zzd(String str, boolean z10) {
        return new zzbbw(str, Boolean.valueOf(z10), 1);
    }

    public final Object zze() {
        zzbda zzbdaVarZza = zzbdc.zza();
        if (zzbdaVarZza == null) {
            if (zzbdc.zzb() != null) {
                zzbdc.zzb().zza();
            }
            return this.zzb;
        }
        int i10 = this.zzc - 1;
        if (i10 == 0) {
            return zzbdaVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i10 != 1) {
            return i10 != 2 ? zzbdaVarZza.zzd(this.zza, (String) this.zzb) : zzbdaVarZza.zzb(this.zza, ((Double) this.zzb).doubleValue());
        }
        return zzbdaVarZza.zzc(this.zza, ((Long) this.zzb).longValue());
    }
}
