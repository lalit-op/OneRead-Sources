package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfgy implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (zzfhb.zzc != null) {
            zzfhb.zzc.post(zzfhb.zzd);
            zzfhb.zzc.postDelayed(zzfhb.zze, 200L);
        }
    }
}
