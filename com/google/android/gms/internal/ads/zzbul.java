package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbul implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        z3 z3Var = null;
        String strD = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 2) {
                z3Var = (z3) SafeParcelReader.c(parcel, i10, z3.CREATOR);
            } else if (c4 != 3) {
                SafeParcelReader.n(parcel, i10);
            } else {
                strD = SafeParcelReader.d(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbuk(z3Var, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbuk[i10];
    }
}
