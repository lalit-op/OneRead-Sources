package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends zzasv implements x1 {
    public v1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    @Override // wa.x1
    public final void s(g4 g4Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, g4Var);
        zzbh(1, parcelZza);
    }
}
