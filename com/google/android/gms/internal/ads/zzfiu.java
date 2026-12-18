package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfiu extends nb.a {
    public static final Parcelable.Creator<zzfiu> CREATOR = new zzfiv();
    public final int zza;
    public final byte[] zzb;

    public zzfiu(int i10, byte[] bArr) {
        this.zza = i10;
        this.zzb = bArr;
    }

    public zzfiu(byte[] bArr) {
        this(1, bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        m.G0(parcel, 2, this.zzb);
        m.T0(parcel, iQ0);
    }
}
