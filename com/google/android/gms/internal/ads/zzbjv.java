package com.google.android.gms.internal.ads;

import a.m;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjv extends nb.a {
    public static final Parcelable.Creator<zzbjv> CREATOR = new zzbjw();
    public final String zza;
    public final Bundle zzb;

    public zzbjv(String str, Bundle bundle) {
        this.zza = str;
        this.zzb = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.zza);
        m.F0(parcel, 2, this.zzb);
        m.T0(parcel, iQ0);
    }
}
