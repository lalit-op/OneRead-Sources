package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzavb;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends zzasv implements n0 {
    public l0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // wa.n0
    public final void zzB() {
        zzbh(6, zza());
    }

    @Override // wa.n0
    public final void zzC(x xVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, xVar);
        zzbh(20, parcelZza);
    }

    @Override // wa.n0
    public final void zzD(a0 a0Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, a0Var);
        zzbh(7, parcelZza);
    }

    @Override // wa.n0
    public final void zzF(e4 e4Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, e4Var);
        zzbh(13, parcelZza);
    }

    @Override // wa.n0
    public final void zzG(u0 u0Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, u0Var);
        zzbh(8, parcelZza);
    }

    @Override // wa.n0
    public final void zzH(zzavb zzavbVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzavbVar);
        zzbh(40, parcelZza);
    }

    @Override // wa.n0
    public final void zzI(k4 k4Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, k4Var);
        zzbh(39, parcelZza);
    }

    @Override // wa.n0
    public final void zzJ(b1 b1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, b1Var);
        zzbh(45, parcelZza);
    }

    @Override // wa.n0
    public final void zzL(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(34, parcelZza);
    }

    @Override // wa.n0
    public final void zzN(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(22, parcelZza);
    }

    @Override // wa.n0
    public final void zzP(x1 x1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, x1Var);
        zzbh(42, parcelZza);
    }

    @Override // wa.n0
    public final void zzU(t3 t3Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, t3Var);
        zzbh(29, parcelZza);
    }

    @Override // wa.n0
    public final void zzW(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(44, parcelZza);
    }

    @Override // wa.n0
    public final boolean zzaa(z3 z3Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, z3Var);
        Parcel parcelZzbg = zzbg(4, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // wa.n0
    public final e4 zzg() {
        Parcel parcelZzbg = zzbg(12, zza());
        e4 e4Var = (e4) zzasx.zza(parcelZzbg, e4.CREATOR);
        parcelZzbg.recycle();
        return e4Var;
    }

    @Override // wa.n0
    public final a0 zzi() {
        a0 yVar;
        Parcel parcelZzbg = zzbg(33, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
            yVar = iInterfaceQueryLocalInterface instanceof a0 ? (a0) iInterfaceQueryLocalInterface : new y(strongBinder);
        }
        parcelZzbg.recycle();
        return yVar;
    }

    @Override // wa.n0
    public final u0 zzj() {
        u0 r0Var;
        Parcel parcelZzbg = zzbg(32, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            r0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            r0Var = iInterfaceQueryLocalInterface instanceof u0 ? (u0) iInterfaceQueryLocalInterface : new r0(strongBinder);
        }
        parcelZzbg.recycle();
        return r0Var;
    }

    @Override // wa.n0
    public final e2 zzk() {
        e2 c2Var;
        Parcel parcelZzbg = zzbg(41, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            c2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            c2Var = iInterfaceQueryLocalInterface instanceof e2 ? (e2) iInterfaceQueryLocalInterface : new c2(strongBinder);
        }
        parcelZzbg.recycle();
        return c2Var;
    }

    @Override // wa.n0
    public final h2 zzl() {
        h2 f2Var;
        Parcel parcelZzbg = zzbg(26, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            f2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            f2Var = iInterfaceQueryLocalInterface instanceof h2 ? (h2) iInterfaceQueryLocalInterface : new f2(strongBinder);
        }
        parcelZzbg.recycle();
        return f2Var;
    }

    @Override // wa.n0
    public final sb.a zzn() {
        return a.i.k(zzbg(1, zza()));
    }

    @Override // wa.n0
    public final String zzr() {
        Parcel parcelZzbg = zzbg(31, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // wa.n0
    public final void zzx() {
        zzbh(2, zza());
    }

    @Override // wa.n0
    public final void zzy(z3 z3Var, d0 d0Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, d0Var);
        zzbh(43, parcelZza);
    }

    @Override // wa.n0
    public final void zzz() {
        zzbh(5, zza());
    }
}
