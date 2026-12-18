package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import wa.e4;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        String strD2 = null;
        e4 e4Var = null;
        z3 z3Var = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 2) {
                strD2 = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 3) {
                e4Var = (e4) SafeParcelReader.c(parcel, i10, e4.CREATOR);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                z3Var = (z3) SafeParcelReader.c(parcel, i10, z3.CREATOR);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbxv(strD, strD2, e4Var, z3Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbxv[i10];
    }
}
