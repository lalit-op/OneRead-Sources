package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbst extends nb.a {
    public static final Parcelable.Creator<zzbst> CREATOR = new zzbsu();
    public final boolean zza;
    public final List zzb;

    public zzbst() {
        this(false, Collections.emptyList());
    }

    public zzbst(boolean z10, List list) {
        this.zza = z10;
        this.zzb = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.E0(parcel, 2, this.zza);
        m.N0(parcel, 3, this.zzb);
        m.T0(parcel, iQ0);
    }
}
