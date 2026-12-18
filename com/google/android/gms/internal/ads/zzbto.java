package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbto implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        Bundle bundleA = null;
        zzbzg zzbzgVar = null;
        ApplicationInfo applicationInfo = null;
        String strD = null;
        ArrayList<String> arrayListF = null;
        PackageInfo packageInfo = null;
        String strD2 = null;
        String strD3 = null;
        zzfaq zzfaqVar = null;
        String strD4 = null;
        boolean zI = false;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    bundleA = SafeParcelReader.a(parcel, i10);
                    break;
                case 2:
                    zzbzgVar = (zzbzg) SafeParcelReader.c(parcel, i10, zzbzg.CREATOR);
                    break;
                case 3:
                    applicationInfo = (ApplicationInfo) SafeParcelReader.c(parcel, i10, ApplicationInfo.CREATOR);
                    break;
                case 4:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 5:
                    arrayListF = SafeParcelReader.f(parcel, i10);
                    break;
                case 6:
                    packageInfo = (PackageInfo) SafeParcelReader.c(parcel, i10, PackageInfo.CREATOR);
                    break;
                case 7:
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\b':
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
                case '\t':
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\n':
                    zzfaqVar = (zzfaq) SafeParcelReader.c(parcel, i10, zzfaq.CREATOR);
                    break;
                case 11:
                    strD4 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\f':
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case '\r':
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new zzbtn(bundleA, zzbzgVar, applicationInfo, strD, arrayListF, packageInfo, strD2, strD3, zzfaqVar, strD4, zI, zI2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbtn[i10];
    }
}
