package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaru extends zzasm {
    private static volatile Long zzi;
    private static final Object zzj = new Object();

    public zzaru(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11) {
        super(zzaqxVar, "YqTS1o+C7XbcWZ1ePdCg6lS0vIYMM7HzMu7AOHCWvWhuNgyk3szL95200diFQtk9", "HoawD5bopn0ma7odT68Aadbw04A5xMOxr41zcgTyqd8=", zzamvVar, i10, 22);
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        if (zzi == null) {
            synchronized (zzj) {
                if (zzi == null) {
                    zzi = (Long) this.zzf.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.zze) {
            this.zze.zzy(zzi.longValue());
        }
    }
}
