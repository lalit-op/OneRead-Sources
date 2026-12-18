package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaro extends zzasm {
    private static volatile Long zzi;
    private static final Object zzj = new Object();

    public zzaro(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11) {
        super(zzaqxVar, "IGEgHKB/MIXVrIwjsdJywrnrloRmyYIq/vBgAhtfd4dogeVW5FuA76GSnZhGb7Ph", "q1ESzGxy3mMibo5bvVHy9HD4wURWKxH/5T27mG6V0M4=", zzamvVar, i10, 44);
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
            this.zze.zzo(zzi.longValue());
        }
    }
}
