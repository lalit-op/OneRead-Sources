package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbsw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        Bundle bundleA = null;
        byte[] bArrB = null;
        String strD2 = null;
        String strD3 = null;
        int iK = 0;
        boolean zI = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 2:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 3:
                    bundleA = SafeParcelReader.a(parcel, i10);
                    break;
                case 4:
                    bArrB = SafeParcelReader.b(parcel, i10);
                    break;
                case 5:
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case 6:
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case 7:
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbsv(strD, iK, bundleA, bArrB, zI, strD2, strD3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbsv[i10];
    }
}
