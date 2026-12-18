package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends zzasv implements b1 {
    public z0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // wa.b1
    public final void zzb() {
        zzbh(5, zza());
    }

    @Override // wa.b1
    public final void zzc() {
        zzbh(3, zza());
    }

    @Override // wa.b1
    public final void zzd(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(1, parcelZza);
    }

    @Override // wa.b1
    public final void zze() {
        zzbh(4, zza());
    }

    @Override // wa.b1
    public final void zzf() {
        zzbh(2, zza());
    }
}
