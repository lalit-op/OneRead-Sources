package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends zzasv implements k2 {
    public i2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // wa.k2
    public final void zze() {
        zzbh(4, zza());
    }

    @Override // wa.k2
    public final void zzf(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(5, parcelZza);
    }

    @Override // wa.k2
    public final void zzg() {
        zzbh(3, zza());
    }

    @Override // wa.k2
    public final void zzh() {
        zzbh(2, zza());
    }

    @Override // wa.k2
    public final void zzi() {
        zzbh(1, zza());
    }
}
