package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        Bundle bundleA = null;
        lb.d[] dVarArr = null;
        d dVar = null;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                bundleA = SafeParcelReader.a(parcel, i10);
            } else if (c4 == 2) {
                dVarArr = (lb.d[]) SafeParcelReader.g(parcel, i10, lb.d.CREATOR);
            } else if (c4 == 3) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                dVar = (d) SafeParcelReader.c(parcel, i10, d.CREATOR);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new w0(bundleA, dVarArr, iK, dVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new w0[i10];
    }
}
