package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbuk extends nb.a {
    public static final Parcelable.Creator<zzbuk> CREATOR = new zzbul();
    public final z3 zza;
    public final String zzb;

    public zzbuk(z3 z3Var, String str) {
        this.zza = z3Var;
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.K0(parcel, 2, this.zza, i10);
        m.L0(parcel, 3, this.zzb);
        m.T0(parcel, iQ0);
    }
}
