package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        long jL = 0;
        String strD = null;
        byte[] bArrB = null;
        String[] strArrE = null;
        String[] strArrE2 = null;
        boolean zI = false;
        int iK = 0;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case 2:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 3:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 4:
                    bArrB = SafeParcelReader.b(parcel, i10);
                    break;
                case 5:
                    strArrE = SafeParcelReader.e(parcel, i10);
                    break;
                case 6:
                    strArrE2 = SafeParcelReader.e(parcel, i10);
                    break;
                case 7:
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
                case '\b':
                    jL = SafeParcelReader.l(parcel, i10);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbja(zI, strD, iK, bArrB, strArrE, strArrE2, zI2, jL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbja[i10];
    }
}
