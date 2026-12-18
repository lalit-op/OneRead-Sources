package com.google.android.gms.internal.ads;

import a.m;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbsr extends nb.a {
    public static final Parcelable.Creator<zzbsr> CREATOR = new zzbss();
    public final ApplicationInfo zza;
    public final String zzb;
    public final PackageInfo zzc;
    public final String zzd;
    public final int zze;
    public final String zzf;
    public final List zzg;
    public final boolean zzh;
    public final boolean zzi;

    public zzbsr(ApplicationInfo applicationInfo, String str, PackageInfo packageInfo, String str2, int i10, String str3, List list, boolean z10, boolean z11) {
        this.zzb = str;
        this.zza = applicationInfo;
        this.zzc = packageInfo;
        this.zzd = str2;
        this.zze = i10;
        this.zzf = str3;
        this.zzg = list;
        this.zzh = z10;
        this.zzi = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.K0(parcel, 1, this.zza, i10);
        m.L0(parcel, 2, this.zzb);
        m.K0(parcel, 3, this.zzc, i10);
        m.L0(parcel, 4, this.zzd);
        m.I0(parcel, 5, this.zze);
        m.L0(parcel, 6, this.zzf);
        m.N0(parcel, 7, this.zzg);
        m.E0(parcel, 8, this.zzh);
        m.E0(parcel, 9, this.zzi);
        m.T0(parcel, iQ0);
    }
}
