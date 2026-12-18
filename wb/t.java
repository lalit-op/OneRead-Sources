package wb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Parcelable.Creator {
    public static void a(s sVar, Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 2, sVar.f18297a);
        a.m.K0(parcel, 3, sVar.f18298b, i10);
        a.m.L0(parcel, 4, sVar.f18299c);
        a.m.J0(parcel, 5, sVar.d);
        a.m.T0(parcel, iQ0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        long jL = 0;
        String strD = null;
        q qVar = null;
        String strD2 = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 2) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 3) {
                qVar = (q) SafeParcelReader.c(parcel, i10, q.CREATOR);
            } else if (c4 == 4) {
                strD2 = SafeParcelReader.d(parcel, i10);
            } else if (c4 != 5) {
                SafeParcelReader.n(parcel, i10);
            } else {
                jL = SafeParcelReader.l(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new s(strD, qVar, strD2, jL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new s[i10];
    }
}
