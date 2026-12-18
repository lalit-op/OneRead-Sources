package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzck {
    public Object zzb;
    public Object zzc;
    public int zzd;
    public long zze;
    public long zzf;
    public boolean zzg;
    private zzd zzm = zzd.zza;
    private static final String zzh = zzew.zzP(0);
    private static final String zzi = zzew.zzP(1);
    private static final String zzj = zzew.zzP(2);
    private static final String zzk = zzew.zzP(3);
    private static final String zzl = zzew.zzP(4);
    public static final zzn zza = new zzn() { // from class: com.google.android.gms.internal.ads.zzcj
    };

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzck.class.equals(obj.getClass())) {
            zzck zzckVar = (zzck) obj;
            if (zzew.zzU(this.zzb, zzckVar.zzb) && zzew.zzU(this.zzc, zzckVar.zzc) && this.zzd == zzckVar.zzd && this.zze == zzckVar.zze && this.zzg == zzckVar.zzg && zzew.zzU(this.zzm, zzckVar.zzm)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.zzb;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzc;
        int iHashCode2 = ((((iHashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.zzd;
        long j10 = this.zze;
        return this.zzm.hashCode() + (((((iHashCode2 * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 961) + (this.zzg ? 1 : 0)) * 31);
    }

    public final int zza(int i10) {
        return this.zzm.zza(i10).zzc;
    }

    public final int zzb() {
        int i10 = this.zzm.zzc;
        return 0;
    }

    public final int zzc(long j10) {
        return -1;
    }

    public final int zzd(long j10) {
        return -1;
    }

    public final int zze(int i10) {
        return this.zzm.zza(i10).zza(-1);
    }

    public final int zzf(int i10, int i11) {
        return this.zzm.zza(i10).zza(i11);
    }

    public final long zzg(int i10, int i11) {
        zzc zzcVarZza = this.zzm.zza(i10);
        if (zzcVarZza.zzc != -1) {
            return zzcVarZza.zzf[i11];
        }
        return -9223372036854775807L;
    }

    public final long zzh(int i10) {
        long j10 = this.zzm.zza(i10).zzb;
        return 0L;
    }

    public final long zzi() {
        long j10 = this.zzm.zzd;
        return 0L;
    }

    public final long zzj(int i10) {
        long j10 = this.zzm.zza(i10).zzg;
        return 0L;
    }

    public final zzck zzk(Object obj, Object obj2, int i10, long j10, long j11, zzd zzdVar, boolean z10) {
        this.zzb = obj;
        this.zzc = obj2;
        this.zzd = 0;
        this.zze = j10;
        this.zzf = 0L;
        this.zzm = zzdVar;
        this.zzg = z10;
        return this;
    }

    public final boolean zzl(int i10) {
        boolean z10 = this.zzm.zza(i10).zzh;
        return false;
    }
}
