package com.google.android.gms.internal.ads;

import a.m;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbsa extends nb.a {
    public static final Parcelable.Creator<zzbsa> CREATOR = new zzbsb();
    public final View zza;
    public final Map zzb;

    public zzbsa(IBinder iBinder, IBinder iBinder2) {
        this.zza = (View) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder));
        this.zzb = (Map) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.H0(parcel, 1, new sb.b(this.zza).asBinder());
        m.H0(parcel, 2, new sb.b(this.zzb).asBinder());
        m.T0(parcel, iQ0);
    }
}
