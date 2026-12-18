package com.google.android.gms.internal.ads;

import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbpe extends zzasw implements zzbpf {
    public zzbpe() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            String string = parcel.readString();
            zzasx.zzc(parcel);
            zze(string);
        } else if (i10 == 2) {
            String string2 = parcel.readString();
            zzasx.zzc(parcel);
            zzf(string2);
        } else {
            if (i10 != 3) {
                return false;
            }
            r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
            zzasx.zzc(parcel);
            zzg(r2Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
