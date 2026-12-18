package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbdl;
import com.google.android.gms.internal.ads.zzbfb;
import com.google.android.gms.internal.ads.zzbfe;
import com.google.android.gms.internal.ads.zzbfl;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends zzasv implements j0 {
    public h0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // wa.j0
    public final g0 zze() {
        g0 e0Var;
        Parcel parcelZzbg = zzbg(1, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            e0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            e0Var = iInterfaceQueryLocalInterface instanceof g0 ? (g0) iInterfaceQueryLocalInterface : new e0(strongBinder);
        }
        parcelZzbg.recycle();
        return e0Var;
    }

    @Override // wa.j0
    public final void zzh(String str, zzbfe zzbfeVar, zzbfb zzbfbVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbfeVar);
        zzasx.zzg(parcelZza, zzbfbVar);
        zzbh(5, parcelZza);
    }

    @Override // wa.j0
    public final void zzk(zzbfl zzbflVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbflVar);
        zzbh(10, parcelZza);
    }

    @Override // wa.j0
    public final void zzl(a0 a0Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, a0Var);
        zzbh(2, parcelZza);
    }

    @Override // wa.j0
    public final void zzo(zzbdl zzbdlVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzbdlVar);
        zzbh(6, parcelZza);
    }
}
