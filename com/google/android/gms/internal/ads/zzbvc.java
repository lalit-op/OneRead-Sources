package com.google.android.gms.internal.ads;

import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbvc extends zzasw implements zzbvd {
    public zzbvc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zzg();
        } else if (i10 == 2) {
            int i12 = parcel.readInt();
            zzasx.zzc(parcel);
            zze(i12);
        } else {
            if (i10 != 3) {
                return false;
            }
            r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
            zzasx.zzc(parcel);
            zzf(r2Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
