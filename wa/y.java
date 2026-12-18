package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class y extends zzasv implements a0 {
    public y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // wa.a0
    public final void zzc() {
        zzbh(6, zza());
    }

    @Override // wa.a0
    public final void zzd() {
        zzbh(1, zza());
    }

    @Override // wa.a0
    public final void zze(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(2, parcelZza);
    }

    @Override // wa.a0
    public final void zzf(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(8, parcelZza);
    }

    @Override // wa.a0
    public final void zzg() {
        zzbh(7, zza());
    }

    @Override // wa.a0
    public final void zzh() {
        zzbh(3, zza());
    }

    @Override // wa.a0
    public final void zzi() {
        zzbh(4, zza());
    }

    @Override // wa.a0
    public final void zzj() {
        zzbh(5, zza());
    }

    @Override // wa.a0
    public final void zzk() {
        zzbh(9, zza());
    }
}
