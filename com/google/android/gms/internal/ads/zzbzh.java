package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbzh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        int iK = 0;
        int iK2 = 0;
        boolean zI = false;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 2) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 3) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 4) {
                iK2 = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 5) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 != 6) {
                SafeParcelReader.n(parcel, i10);
            } else {
                zI2 = SafeParcelReader.i(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbzg(strD, iK, iK2, zI, zI2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbzg[i10];
    }
}
