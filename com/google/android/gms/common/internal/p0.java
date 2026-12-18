package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean zI = false;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 == 3) {
                zI2 = SafeParcelReader.i(parcel, i10);
            } else if (c4 == 4) {
                iK2 = SafeParcelReader.k(parcel, i10);
            } else if (c4 != 5) {
                SafeParcelReader.n(parcel, i10);
            } else {
                iK3 = SafeParcelReader.k(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new n(iK, iK2, iK3, zI, zI2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new n[i10];
    }
}
