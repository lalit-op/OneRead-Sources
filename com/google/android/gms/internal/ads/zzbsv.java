package com.google.android.gms.internal.ads;

import a.m;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbsv extends nb.a {
    public static final Parcelable.Creator<zzbsv> CREATOR = new zzbsw();
    public final String zza;
    public final int zzb;
    public final Bundle zzc;
    public final byte[] zzd;
    public final boolean zze;
    public final String zzf;
    public final String zzg;

    public zzbsv(String str, int i10, Bundle bundle, byte[] bArr, boolean z10, String str2, String str3) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = bundle;
        this.zzd = bArr;
        this.zze = z10;
        this.zzf = str2;
        this.zzg = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.zza);
        m.I0(parcel, 2, this.zzb);
        m.F0(parcel, 3, this.zzc);
        m.G0(parcel, 4, this.zzd);
        m.E0(parcel, 5, this.zze);
        m.L0(parcel, 6, this.zzf);
        m.L0(parcel, 7, this.zzg);
        m.T0(parcel, iQ0);
    }
}
