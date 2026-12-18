package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfiy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        String strD2 = null;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 != 3) {
                SafeParcelReader.n(parcel, i10);
            } else {
                strD2 = SafeParcelReader.d(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzfix(iK, strD, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzfix[i10];
    }
}
