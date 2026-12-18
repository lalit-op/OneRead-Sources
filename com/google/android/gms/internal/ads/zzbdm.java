package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import wa.t3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        t3 t3Var = null;
        int iK = 0;
        boolean zI = false;
        int iK2 = 0;
        boolean zI2 = false;
        int iK3 = 0;
        boolean zI3 = false;
        int iK4 = 0;
        int iK5 = 0;
        boolean zI4 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 2:
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case 3:
                    iK2 = SafeParcelReader.k(parcel, i10);
                    break;
                case 4:
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
                case 5:
                    iK3 = SafeParcelReader.k(parcel, i10);
                    break;
                case 6:
                    t3Var = (t3) SafeParcelReader.c(parcel, i10, t3.CREATOR);
                    break;
                case 7:
                    zI3 = SafeParcelReader.i(parcel, i10);
                    break;
                case '\b':
                    iK4 = SafeParcelReader.k(parcel, i10);
                    break;
                case '\t':
                    iK5 = SafeParcelReader.k(parcel, i10);
                    break;
                case '\n':
                    zI4 = SafeParcelReader.i(parcel, i10);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbdl(iK, zI, iK2, zI2, iK3, t3Var, zI3, iK4, iK5, zI4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbdl[i10];
    }
}
