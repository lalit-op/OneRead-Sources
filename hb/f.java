package hb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator<e> {
    @Override // android.os.Parcelable.Creator
    public final e createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 != 2) {
                SafeParcelReader.n(parcel, i10);
            } else {
                iK = SafeParcelReader.k(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new e(strD, iK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ e[] newArray(int i10) {
        return new e[i10];
    }
}
