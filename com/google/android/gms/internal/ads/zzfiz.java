package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfiz extends nb.a {
    public static final Parcelable.Creator<zzfiz> CREATOR = new zzfja();
    public final int zza;
    private zzans zzb = null;
    private byte[] zzc;

    public zzfiz(int i10, byte[] bArr) {
        this.zza = i10;
        this.zzc = bArr;
        zzb();
    }

    private final void zzb() {
        zzans zzansVar = this.zzb;
        if (zzansVar != null || this.zzc == null) {
            if (zzansVar == null || this.zzc != null) {
                if (zzansVar != null && this.zzc != null) {
                    throw new IllegalStateException("Invalid internal representation - full");
                }
                if (zzansVar != null || this.zzc != null) {
                    throw new IllegalStateException("Impossible");
                }
                throw new IllegalStateException("Invalid internal representation - empty");
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.zza);
        byte[] bArrZzax = this.zzc;
        if (bArrZzax == null) {
            bArrZzax = this.zzb.zzax();
        }
        m.G0(parcel, 2, bArrZzax);
        m.T0(parcel, iQ0);
    }

    public final zzans zza() {
        if (this.zzb == null) {
            try {
                this.zzb = zzans.zze(this.zzc, zzgpy.zza());
                this.zzc = null;
            } catch (zzgqy | NullPointerException e4) {
                throw new IllegalStateException(e4);
            }
        }
        zzb();
        return this.zzb;
    }
}
