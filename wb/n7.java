package wb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n7 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        long jL = 0;
        long jL2 = 0;
        long jL3 = 0;
        long jL4 = 0;
        long jL5 = 0;
        long jL6 = 0;
        String strD = null;
        String strD2 = null;
        String strD3 = null;
        String strD4 = null;
        String strD5 = null;
        String strD6 = null;
        String strD7 = null;
        Boolean boolValueOf = null;
        ArrayList<String> arrayListF = null;
        String strD8 = null;
        String strD9 = null;
        String strD10 = "";
        String strD11 = strD10;
        long jL7 = -2147483648L;
        boolean zI = true;
        boolean zI2 = false;
        int iK = 0;
        boolean zI3 = true;
        boolean zI4 = false;
        boolean zI5 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 3:
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case 4:
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case 5:
                    strD4 = SafeParcelReader.d(parcel, i10);
                    break;
                case 6:
                    jL = SafeParcelReader.l(parcel, i10);
                    break;
                case 7:
                    jL2 = SafeParcelReader.l(parcel, i10);
                    break;
                case '\b':
                    strD5 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\t':
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case '\n':
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
                case 11:
                    jL7 = SafeParcelReader.l(parcel, i10);
                    break;
                case '\f':
                    strD6 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\r':
                    jL3 = SafeParcelReader.l(parcel, i10);
                    break;
                case 14:
                    jL4 = SafeParcelReader.l(parcel, i10);
                    break;
                case 15:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 16:
                    zI3 = SafeParcelReader.i(parcel, i10);
                    break;
                case 17:
                case 20:
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
                case 18:
                    zI4 = SafeParcelReader.i(parcel, i10);
                    break;
                case 19:
                    strD7 = SafeParcelReader.d(parcel, i10);
                    break;
                case 21:
                    int iM = SafeParcelReader.m(parcel, i10);
                    if (iM != 0) {
                        SafeParcelReader.p(parcel, iM, 4);
                        boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case 22:
                    jL5 = SafeParcelReader.l(parcel, i10);
                    break;
                case 23:
                    arrayListF = SafeParcelReader.f(parcel, i10);
                    break;
                case 24:
                    strD8 = SafeParcelReader.d(parcel, i10);
                    break;
                case 25:
                    strD10 = SafeParcelReader.d(parcel, i10);
                    break;
                case 26:
                    strD11 = SafeParcelReader.d(parcel, i10);
                    break;
                case 27:
                    strD9 = SafeParcelReader.d(parcel, i10);
                    break;
                case 28:
                    zI5 = SafeParcelReader.i(parcel, i10);
                    break;
                case 29:
                    jL6 = SafeParcelReader.l(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new m7(strD, strD2, strD3, strD4, jL, jL2, strD5, zI, zI2, jL7, strD6, jL3, jL4, iK, zI3, zI4, strD7, boolValueOf, jL5, arrayListF, strD8, strD10, strD11, strD9, zI5, jL6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new m7[i10];
    }
}
