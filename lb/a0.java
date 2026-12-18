package lb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        boolean zI = false;
        String strD = null;
        int iK = 0;
        int iK2 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 == 2) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 3) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                iK2 = SafeParcelReader.k(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new z(iK, iK2, strD, zI);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new z[i10];
    }
}
