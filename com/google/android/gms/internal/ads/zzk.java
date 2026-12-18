package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk {
    public final int zzc = 1;
    private zzi zzi;
    public static final zzk zza = new zzk(0, 0, 1, 1, 0, null);
    private static final String zzd = zzew.zzP(0);
    private static final String zze = zzew.zzP(1);
    private static final String zzf = zzew.zzP(2);
    private static final String zzg = zzew.zzP(3);
    private static final String zzh = zzew.zzP(4);
    public static final zzn zzb = new zzn() { // from class: com.google.android.gms.internal.ads.zze
    };

    public /* synthetic */ zzk(int i10, int i11, int i12, int i13, int i14, zzj zzjVar) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzk.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 486696559;
    }

    public final zzi zza() {
        if (this.zzi == null) {
            this.zzi = new zzi(this, null);
        }
        return this.zzi;
    }
}
