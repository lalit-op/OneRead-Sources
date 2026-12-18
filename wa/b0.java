package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends zzasv implements d0 {
    public b0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // wa.d0
    public final void zzb(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(2, parcelZza);
    }

    @Override // wa.d0
    public final void zzc() {
        zzbh(1, zza());
    }
}
