package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjg extends nb.a {
    public static final Parcelable.Creator<zzfjg> CREATOR = new zzfjh();
    public final int zza;
    public final int zzb;
    public final String zzc;
    public final String zzd;
    public final int zze;

    public zzfjg(int i10, int i11, int i12, String str, String str2) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = str;
        this.zzd = str2;
        this.zze = i12;
    }

    public zzfjg(int i10, int i11, String str, String str2) {
        this(1, 1, i11 - 1, str, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        m.I0(parcel, 2, this.zzb);
        m.L0(parcel, 3, this.zzc);
        m.L0(parcel, 4, this.zzd);
        m.I0(parcel, 5, this.zze);
        m.T0(parcel, iQ0);
    }
}
