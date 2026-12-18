package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        PendingIntent pendingIntent = null;
        lb.b bVar = null;
        int iK = 0;
        int iK2 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK2 = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.c(parcel, i10, PendingIntent.CREATOR);
            } else if (c4 == 4) {
                bVar = (lb.b) SafeParcelReader.c(parcel, i10, lb.b.CREATOR);
            } else if (c4 != 1000) {
                SafeParcelReader.n(parcel, i10);
            } else {
                iK = SafeParcelReader.k(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new Status(iK, iK2, strD, pendingIntent, bVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
