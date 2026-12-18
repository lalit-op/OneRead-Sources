package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends zzasv implements g0 {
    public e0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // wa.g0
    public final void zzg(z3 z3Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, z3Var);
        zzbh(1, parcelZza);
    }
}
