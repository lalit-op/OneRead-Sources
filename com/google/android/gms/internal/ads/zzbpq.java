package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import javax.annotation.ParametersAreNonnullByDefault;
import oa.r;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbpq extends nb.a {
    public static final Parcelable.Creator<zzbpq> CREATOR = new zzbpr();
    public final int zza;
    public final int zzb;
    public final int zzc;

    public zzbpq(int i10, int i11, int i12) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
    }

    public static zzbpq zza(r rVar) {
        return new zzbpq(rVar.f15067a, rVar.f15068b, rVar.f15069c);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzbpq)) {
            zzbpq zzbpqVar = (zzbpq) obj;
            if (zzbpqVar.zzc == this.zzc && zzbpqVar.zzb == this.zzb && zzbpqVar.zza == this.zza) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.zza, this.zzb, this.zzc});
    }

    public final String toString() {
        return this.zza + "." + this.zzb + "." + this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        m.I0(parcel, 2, this.zzb);
        m.I0(parcel, 3, this.zzc);
        m.T0(parcel, iQ0);
    }
}
