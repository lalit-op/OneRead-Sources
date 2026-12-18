package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbiy extends nb.a {
    public static final Parcelable.Creator<zzbiy> CREATOR = new zzbiz();
    public final String zza;
    public final String[] zzb;
    public final String[] zzc;

    public zzbiy(String str, String[] strArr, String[] strArr2) {
        this.zza = str;
        this.zzb = strArr;
        this.zzc = strArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.zza);
        m.M0(parcel, 2, this.zzb);
        m.M0(parcel, 3, this.zzc);
        m.T0(parcel, iQ0);
    }
}
