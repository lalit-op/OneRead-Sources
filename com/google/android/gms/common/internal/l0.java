package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends zza implements n0 {
    public l0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.n0
    public final lb.z B(lb.x xVar) {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, xVar);
        Parcel parcelZzB = zzB(6, parcelZza);
        lb.z zVar = (lb.z) zzc.zza(parcelZzB, lb.z.CREATOR);
        parcelZzB.recycle();
        return zVar;
    }

    @Override // com.google.android.gms.common.internal.n0
    public final boolean o(lb.b0 b0Var, sb.b bVar) {
        Parcel parcelZza = zza();
        zzc.zzd(parcelZza, b0Var);
        zzc.zzf(parcelZza, bVar);
        Parcel parcelZzB = zzB(5, parcelZza);
        boolean zZzg = zzc.zzg(parcelZzB);
        parcelZzB.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.common.internal.n0
    public final boolean zzi() {
        Parcel parcelZzB = zzB(7, zza());
        boolean zZzg = zzc.zzg(parcelZzB);
        parcelZzB.recycle();
        return zZzg;
    }
}
