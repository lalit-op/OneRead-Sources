package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbsu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        ArrayList<String> arrayListF = null;
        boolean zI = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 2) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 != 3) {
                SafeParcelReader.n(parcel, i10);
            } else {
                arrayListF = SafeParcelReader.f(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbst(zI, arrayListF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbst[i10];
    }
}
