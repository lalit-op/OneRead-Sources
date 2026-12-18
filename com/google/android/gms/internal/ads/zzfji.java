package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfji extends nb.a {
    public static final Parcelable.Creator<zzfji> CREATOR = new zzfjj();
    public final int zza;
    public final byte[] zzb;
    public final int zzc;

    public zzfji(int i10, byte[] bArr, int i11) {
        this.zza = i10;
        this.zzb = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.zzc = i11;
    }

    public zzfji(byte[] bArr, int i10) {
        this(1, null, 1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        m.G0(parcel, 2, this.zzb);
        m.I0(parcel, 3, this.zzc);
        m.T0(parcel, iQ0);
    }
}
