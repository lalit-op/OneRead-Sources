package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        Bundle bundleA = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 != 2) {
                SafeParcelReader.n(parcel, i10);
            } else {
                bundleA = SafeParcelReader.a(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbjv(strD, bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbjv[i10];
    }
}
