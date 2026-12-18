package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfar implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        int iK6 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 2:
                    iK2 = SafeParcelReader.k(parcel, i10);
                    break;
                case 3:
                    iK3 = SafeParcelReader.k(parcel, i10);
                    break;
                case 4:
                    iK4 = SafeParcelReader.k(parcel, i10);
                    break;
                case 5:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 6:
                    iK5 = SafeParcelReader.k(parcel, i10);
                    break;
                case 7:
                    iK6 = SafeParcelReader.k(parcel, i10);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzfaq(iK, iK2, iK3, iK4, strD, iK5, iK6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzfaq[i10];
    }
}
