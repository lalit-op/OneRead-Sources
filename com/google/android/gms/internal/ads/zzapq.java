package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzapq implements Runnable {
    final /* synthetic */ zzapr zza;

    public zzapq(zzapr zzaprVar) {
        this.zza = zzaprVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        if (this.zza.zzb != null) {
            return;
        }
        synchronized (zzapr.zzc) {
            if (this.zza.zzb != null) {
                return;
            }
            boolean z10 = false;
            try {
                zBooleanValue = ((Boolean) zzbar.zzce.zze()).booleanValue();
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    zzapr.zza = zzfjr.zzb(this.zza.zze.zza, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z10 = zBooleanValue;
            this.zza.zzb = Boolean.valueOf(z10);
            zzapr.zzc.open();
        }
    }
}
