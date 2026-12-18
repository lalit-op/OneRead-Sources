package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbss implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        ApplicationInfo applicationInfo = null;
        String strD = null;
        PackageInfo packageInfo = null;
        String strD2 = null;
        String strD3 = null;
        ArrayList<String> arrayListF = null;
        int iK = 0;
        boolean zI = false;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    applicationInfo = (ApplicationInfo) SafeParcelReader.c(parcel, i10, ApplicationInfo.CREATOR);
                    break;
                case 2:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 3:
                    packageInfo = (PackageInfo) SafeParcelReader.c(parcel, i10, PackageInfo.CREATOR);
                    break;
                case 4:
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case 5:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 6:
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case 7:
                    arrayListF = SafeParcelReader.f(parcel, i10);
                    break;
                case '\b':
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case '\t':
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbsr(applicationInfo, strD, packageInfo, strD2, iK, strD3, arrayListF, zI, zI2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbsr[i10];
    }
}
