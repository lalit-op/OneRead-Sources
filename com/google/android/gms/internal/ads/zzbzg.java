package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbzg extends nb.a {
    public static final Parcelable.Creator<zzbzg> CREATOR = new zzbzh();
    public String zza;
    public int zzb;
    public int zzc;
    public boolean zzd;
    public boolean zze;

    public zzbzg(int i10, int i11, boolean z10, boolean z11) {
        this(ModuleDescriptor.MODULE_VERSION, i11, true, false, z11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzbzg(int i10, int i11, boolean z10, boolean z11, boolean z12) {
        String str = z10 ? "0" : "1";
        StringBuilder sbJ = a.a.j("afma-sdk-a-v", i10, ".", i11, ".");
        sbJ.append(str);
        this(sbJ.toString(), i10, i11, z10, z12);
    }

    public zzbzg(String str, int i10, int i11, boolean z10, boolean z11) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = z10;
        this.zze = z11;
    }

    public static zzbzg zza() {
        return new zzbzg(12451000, 12451000, true, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 2, this.zza);
        m.I0(parcel, 3, this.zzb);
        m.I0(parcel, 4, this.zzc);
        m.E0(parcel, 5, this.zzd);
        m.E0(parcel, 6, this.zze);
        m.T0(parcel, iQ0);
    }
}
