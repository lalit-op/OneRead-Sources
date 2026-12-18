package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM;
        int iDataPosition;
        int iO = SafeParcelReader.o(parcel);
        n nVar = null;
        int[] iArrCreateIntArray = null;
        int[] iArrCreateIntArray2 = null;
        boolean zI = false;
        boolean zI2 = false;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    nVar = (n) SafeParcelReader.c(parcel, i10, n.CREATOR);
                    continue;
                case 2:
                    zI = SafeParcelReader.i(parcel, i10);
                    continue;
                case 3:
                    zI2 = SafeParcelReader.i(parcel, i10);
                    continue;
                case 4:
                    iM = SafeParcelReader.m(parcel, i10);
                    iDataPosition = parcel.dataPosition();
                    if (iM != 0) {
                        iArrCreateIntArray = parcel.createIntArray();
                    } else {
                        iArrCreateIntArray = null;
                    }
                    break;
                case 5:
                    iK = SafeParcelReader.k(parcel, i10);
                    continue;
                case 6:
                    iM = SafeParcelReader.m(parcel, i10);
                    iDataPosition = parcel.dataPosition();
                    if (iM != 0) {
                        iArrCreateIntArray2 = parcel.createIntArray();
                    } else {
                        iArrCreateIntArray2 = null;
                    }
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    continue;
            }
            parcel.setDataPosition(iDataPosition + iM);
        }
        SafeParcelReader.h(parcel, iO);
        return new d(nVar, zI, zI2, iArrCreateIntArray, iK, iArrCreateIntArray2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d[i10];
    }
}
