package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbbl extends zzasw implements zzbbm {
    public zzbbl() {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String strZzb;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                    zzasx.zzc(parcel);
                    zzd(aVarR);
                } else if (i10 == 4) {
                    zze();
                } else {
                    if (i10 != 5) {
                        return false;
                    }
                    zzf();
                }
                parcel2.writeNoException();
            } else {
                strZzb = zzc();
            }
            return true;
        }
        strZzb = zzb();
        parcel2.writeNoException();
        parcel2.writeString(strZzb);
        return true;
    }
}
