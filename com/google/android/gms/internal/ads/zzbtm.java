package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                SafeParcelReader.n(parcel, i10);
            } else {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.c(parcel, i10, ParcelFileDescriptor.CREATOR);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbtl(parcelFileDescriptor);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbtl[i10];
    }
}
