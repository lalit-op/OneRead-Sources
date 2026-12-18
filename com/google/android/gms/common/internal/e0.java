package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Parcelable.Creator<d0> {
    @Override // android.os.Parcelable.Creator
    public final d0 createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        IBinder iBinderJ = null;
        lb.b bVar = null;
        int iK = 0;
        boolean zI = false;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                iBinderJ = SafeParcelReader.j(parcel, i10);
            } else if (c4 == 3) {
                bVar = (lb.b) SafeParcelReader.c(parcel, i10, lb.b.CREATOR);
            } else if (c4 == 4) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 != 5) {
                SafeParcelReader.n(parcel, i10);
            } else {
                zI2 = SafeParcelReader.i(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new d0(iK, iBinderJ, bVar, zI, zI2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ d0[] newArray(int i10) {
        return new d0[i10];
    }
}
