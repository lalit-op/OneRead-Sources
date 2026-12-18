package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;
import wa.e4;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbxv extends nb.a {
    public static final Parcelable.Creator<zzbxv> CREATOR = new zzbxw();

    @Deprecated
    public final String zza;
    public final String zzb;

    @Deprecated
    public final e4 zzc;
    public final z3 zzd;

    public zzbxv(String str, String str2, e4 e4Var, z3 z3Var) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = e4Var;
        this.zzd = z3Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.zza);
        m.L0(parcel, 2, this.zzb);
        m.K0(parcel, 3, this.zzc, i10);
        m.K0(parcel, 4, this.zzd, i10);
        m.T0(parcel, iQ0);
    }
}
