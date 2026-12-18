package com.google.android.gms.internal.ads;

import a.m;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbtn extends nb.a {
    public static final Parcelable.Creator<zzbtn> CREATOR = new zzbto();
    public final Bundle zza;
    public final zzbzg zzb;
    public final ApplicationInfo zzc;
    public final String zzd;
    public final List zze;
    public final PackageInfo zzf;
    public final String zzg;
    public final String zzh;
    public zzfaq zzi;
    public String zzj;
    public final boolean zzk;
    public final boolean zzl;

    public zzbtn(Bundle bundle, zzbzg zzbzgVar, ApplicationInfo applicationInfo, String str, List list, PackageInfo packageInfo, String str2, String str3, zzfaq zzfaqVar, String str4, boolean z10, boolean z11) {
        this.zza = bundle;
        this.zzb = zzbzgVar;
        this.zzd = str;
        this.zzc = applicationInfo;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = zzfaqVar;
        this.zzj = str4;
        this.zzk = z10;
        this.zzl = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.F0(parcel, 1, this.zza);
        m.K0(parcel, 2, this.zzb, i10);
        m.K0(parcel, 3, this.zzc, i10);
        m.L0(parcel, 4, this.zzd);
        m.N0(parcel, 5, this.zze);
        m.K0(parcel, 6, this.zzf, i10);
        m.L0(parcel, 7, this.zzg);
        m.L0(parcel, 9, this.zzh);
        m.K0(parcel, 10, this.zzi, i10);
        m.L0(parcel, 11, this.zzj);
        m.E0(parcel, 12, this.zzk);
        m.E0(parcel, 13, this.zzl);
        m.T0(parcel, iQ0);
    }
}
