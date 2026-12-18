package wa;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        Bundle bundleA = null;
        ArrayList<String> arrayListF = null;
        String strD = null;
        q3 q3Var = null;
        Location location = null;
        String strD2 = null;
        Bundle bundleA2 = null;
        Bundle bundleA3 = null;
        ArrayList<String> arrayListF2 = null;
        String strD3 = null;
        String strD4 = null;
        s0 s0Var = null;
        String strD5 = null;
        ArrayList<String> arrayListF3 = null;
        String strD6 = null;
        long jL = 0;
        int iK = 0;
        int iK2 = 0;
        boolean zI = false;
        int iK3 = 0;
        boolean zI2 = false;
        boolean zI3 = false;
        int iK4 = 0;
        int iK5 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 2:
                    jL = SafeParcelReader.l(parcel, i10);
                    break;
                case 3:
                    bundleA = SafeParcelReader.a(parcel, i10);
                    break;
                case 4:
                    iK2 = SafeParcelReader.k(parcel, i10);
                    break;
                case 5:
                    arrayListF = SafeParcelReader.f(parcel, i10);
                    break;
                case 6:
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case 7:
                    iK3 = SafeParcelReader.k(parcel, i10);
                    break;
                case '\b':
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
                case '\t':
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case '\n':
                    q3Var = (q3) SafeParcelReader.c(parcel, i10, q3.CREATOR);
                    break;
                case 11:
                    location = (Location) SafeParcelReader.c(parcel, i10, Location.CREATOR);
                    break;
                case '\f':
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\r':
                    bundleA2 = SafeParcelReader.a(parcel, i10);
                    break;
                case 14:
                    bundleA3 = SafeParcelReader.a(parcel, i10);
                    break;
                case 15:
                    arrayListF2 = SafeParcelReader.f(parcel, i10);
                    break;
                case 16:
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case 17:
                    strD4 = SafeParcelReader.d(parcel, i10);
                    break;
                case 18:
                    zI3 = SafeParcelReader.i(parcel, i10);
                    break;
                case 19:
                    s0Var = (s0) SafeParcelReader.c(parcel, i10, s0.CREATOR);
                    break;
                case 20:
                    iK4 = SafeParcelReader.k(parcel, i10);
                    break;
                case 21:
                    strD5 = SafeParcelReader.d(parcel, i10);
                    break;
                case 22:
                    arrayListF3 = SafeParcelReader.f(parcel, i10);
                    break;
                case 23:
                    iK5 = SafeParcelReader.k(parcel, i10);
                    break;
                case 24:
                    strD6 = SafeParcelReader.d(parcel, i10);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new z3(iK, jL, bundleA, iK2, arrayListF, zI, iK3, zI2, strD, q3Var, location, strD2, bundleA2, bundleA3, arrayListF2, strD3, strD4, zI3, s0Var, iK4, strD5, arrayListF3, iK5, strD6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new z3[i10];
    }
}
