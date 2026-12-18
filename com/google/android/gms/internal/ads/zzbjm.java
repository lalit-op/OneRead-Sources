package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        String strD2 = null;
        boolean zI = false;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 2) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 == 3) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                strD2 = SafeParcelReader.d(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbjl(strD, zI, iK, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbjl[i10];
    }
}
