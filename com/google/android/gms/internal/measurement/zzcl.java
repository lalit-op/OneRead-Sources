package com.google.android.gms.internal.measurement;

import a.m;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import nb.a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcl extends a {
    public static final Parcelable.Creator<zzcl> CREATOR = new zzcm();
    public final long zza;
    public final long zzb;
    public final boolean zzc;
    public final String zzd;
    public final String zze;
    public final String zzf;
    public final Bundle zzg;
    public final String zzh;

    public zzcl(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.zza = j10;
        this.zzb = j11;
        this.zzc = z10;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.J0(parcel, 1, this.zza);
        m.J0(parcel, 2, this.zzb);
        m.E0(parcel, 3, this.zzc);
        m.L0(parcel, 4, this.zzd);
        m.L0(parcel, 5, this.zze);
        m.L0(parcel, 6, this.zzf);
        m.F0(parcel, 7, this.zzg);
        m.L0(parcel, 8, this.zzh);
        m.T0(parcel, iQ0);
    }
}
