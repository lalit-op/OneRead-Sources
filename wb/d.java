package wb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        String strD2 = null;
        g7 g7Var = null;
        String strD3 = null;
        s sVar = null;
        s sVar2 = null;
        s sVar3 = null;
        long jL = 0;
        long jL2 = 0;
        long jL3 = 0;
        boolean zI = false;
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
                    g7Var = (g7) SafeParcelReader.c(parcel, i10, g7.CREATOR);
                    break;
                case 5:
                    jL = SafeParcelReader.l(parcel, i10);
                    break;
                case 6:
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case 7:
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\b':
                    sVar = (s) SafeParcelReader.c(parcel, i10, s.CREATOR);
                    break;
                case '\t':
                    jL2 = SafeParcelReader.l(parcel, i10);
                    break;
                case '\n':
                    sVar2 = (s) SafeParcelReader.c(parcel, i10, s.CREATOR);
                    break;
                case 11:
                    jL3 = SafeParcelReader.l(parcel, i10);
                    break;
                case '\f':
                    sVar3 = (s) SafeParcelReader.c(parcel, i10, s.CREATOR);
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new c(strD, strD2, g7Var, jL, zI, strD3, sVar, jL2, sVar2, jL3, sVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
