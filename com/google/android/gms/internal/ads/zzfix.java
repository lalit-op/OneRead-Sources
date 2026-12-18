package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfix extends nb.a {
    public static final Parcelable.Creator<zzfix> CREATOR = new zzfiy();
    public final int zza;
    public final String zzb;
    public final String zzc;

    public zzfix(int i10, String str, String str2) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
    }

    public zzfix(String str, String str2) {
        this(1, str, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        m.L0(parcel, 2, this.zzb);
        m.L0(parcel, 3, this.zzc);
        m.T0(parcel, iQ0);
    }
}
