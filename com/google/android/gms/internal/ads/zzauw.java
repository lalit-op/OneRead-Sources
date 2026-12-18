package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.d2;
import wa.e2;
import wa.n0;
import wa.x1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzauw extends zzasv implements zzauy {
    public zzauw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final n0 zze() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final e2 zzf() {
        Parcel parcelZzbg = zzbg(5, zza());
        e2 e2VarZzb = d2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return e2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final void zzg(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final void zzh(x1 x1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, x1Var);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzauy
    public final void zzi(sb.a aVar, zzavf zzavfVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzavfVar);
        zzbh(4, parcelZza);
    }
}
