package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarz extends zzasm {
    private static volatile String zzi;
    private static final Object zzj = new Object();

    public zzarz(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11) {
        super(zzaqxVar, "yYeL9qjPbrcPTY9ceVqgR0oHzmGoUGEuRTuU4UpOsMR57oewRJ2iJf5VjUsh44nU", "0QJdUleGFbUoMNzD5fazqxL5C8zhAUBMAOlt+v3NY80=", zzamvVar, i10, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        this.zze.zzB("E");
        if (zzi == null) {
            synchronized (zzj) {
                if (zzi == null) {
                    zzi = (String) this.zzf.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.zze) {
            this.zze.zzB(zzi);
        }
    }
}
