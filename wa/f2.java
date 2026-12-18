package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends zzasv implements h2 {
    public f2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // wa.h2
    public final float zze() {
        throw null;
    }

    @Override // wa.h2
    public final float zzf() {
        throw null;
    }

    @Override // wa.h2
    public final float zzg() {
        throw null;
    }

    @Override // wa.h2
    public final k2 zzi() {
        k2 i2Var;
        Parcel parcelZzbg = zzbg(11, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            i2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            i2Var = iInterfaceQueryLocalInterface instanceof k2 ? (k2) iInterfaceQueryLocalInterface : new i2(strongBinder);
        }
        parcelZzbg.recycle();
        return i2Var;
    }

    @Override // wa.h2
    public final void zzm(k2 k2Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, k2Var);
        zzbh(8, parcelZza);
    }
}
