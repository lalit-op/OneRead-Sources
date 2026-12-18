package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbja extends nb.a {
    public static final Parcelable.Creator<zzbja> CREATOR = new zzbjb();
    public final boolean zza;
    public final String zzb;
    public final int zzc;
    public final byte[] zzd;
    public final String[] zze;
    public final String[] zzf;
    public final boolean zzg;
    public final long zzh;

    public zzbja(boolean z10, String str, int i10, byte[] bArr, String[] strArr, String[] strArr2, boolean z11, long j10) {
        this.zza = z10;
        this.zzb = str;
        this.zzc = i10;
        this.zzd = bArr;
        this.zze = strArr;
        this.zzf = strArr2;
        this.zzg = z11;
        this.zzh = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.E0(parcel, 1, this.zza);
        m.L0(parcel, 2, this.zzb);
        m.I0(parcel, 3, this.zzc);
        m.G0(parcel, 4, this.zzd);
        m.M0(parcel, 5, this.zze);
        m.M0(parcel, 6, this.zzf);
        m.E0(parcel, 7, this.zzg);
        m.J0(parcel, 8, this.zzh);
        m.T0(parcel, iQ0);
    }
}
