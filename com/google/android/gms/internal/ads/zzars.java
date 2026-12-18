package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzars extends zzasm {
    private final zzaqy zzi;

    public zzars(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11, zzaqy zzaqyVar) {
        super(zzaqxVar, "WiBvNElQIWLcD1MAWzkQBcjrDQoEuYCN1R/XT/Sg3LhVQ2iulZRZfofRQLig8S+e", "bmivrcLZaHzijOhh62Orf3BoYYHHdZV06MDdRRTWkIM=", zzamvVar, i10, 85);
        this.zzi = zzaqyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        long[] jArr = (long[]) this.zzf.invoke(null, Long.valueOf(this.zzi.zzd()), Long.valueOf(this.zzi.zzh()), Long.valueOf(this.zzi.zzb()), Long.valueOf(this.zzi.zzf()));
        synchronized (this.zze) {
            this.zze.zzv(jArr[0]);
            this.zze.zzu(jArr[1]);
        }
    }
}
