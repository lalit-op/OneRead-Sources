package com.google.android.gms.internal.ads;

import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbop extends zzasw implements zzboq {
    public zzbop() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
            zzasx.zzc(parcel);
            zzg(aVarR);
        } else if (i10 == 2) {
            String string = parcel.readString();
            zzasx.zzc(parcel);
            zze(string);
        } else if (i10 == 3) {
            r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
            zzasx.zzc(parcel);
            zzf(r2Var);
        } else {
            if (i10 != 4) {
                return false;
            }
            zzbno zzbnoVarZzb = zzbnn.zzb(parcel.readStrongBinder());
            zzasx.zzc(parcel);
            zzh(zzbnoVarZzb);
        }
        parcel2.writeNoException();
        return true;
    }
}
