package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbvk extends nb.a {
    public static final Parcelable.Creator<zzbvk> CREATOR = new zzbvl();
    public final String zza;
    public final String zzb;

    public zzbvk(fb.e eVar) {
        throw null;
    }

    public zzbvk(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.zza);
        m.L0(parcel, 2, this.zzb);
        m.T0(parcel, iQ0);
    }
}
