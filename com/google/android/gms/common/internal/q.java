package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator<o> {
    @Override // android.os.Parcelable.Creator
    public final o createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        int iK = 0;
        while (true) {
            ArrayList arrayListCreateTypedArrayList = null;
            while (true) {
                if (parcel.dataPosition() >= iO) {
                    SafeParcelReader.h(parcel, iO);
                    return new o(iK, arrayListCreateTypedArrayList);
                }
                int i10 = parcel.readInt();
                char c4 = (char) i10;
                if (c4 == 1) {
                    iK = SafeParcelReader.k(parcel, i10);
                } else if (c4 != 2) {
                    SafeParcelReader.n(parcel, i10);
                } else {
                    Parcelable.Creator<j> creator = j.CREATOR;
                    int iM = SafeParcelReader.m(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iM == 0) {
                        break;
                    }
                    arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
                    parcel.setDataPosition(iDataPosition + iM);
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ o[] newArray(int i10) {
        return new o[i10];
    }
}
