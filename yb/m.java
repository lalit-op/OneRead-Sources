package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.d0;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Parcelable.Creator<l> {
    @Override // android.os.Parcelable.Creator
    public final l createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        int iK = 0;
        lb.b bVar = null;
        d0 d0Var = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                bVar = (lb.b) SafeParcelReader.c(parcel, i10, lb.b.CREATOR);
            } else if (c4 != 3) {
                SafeParcelReader.n(parcel, i10);
            } else {
                d0Var = (d0) SafeParcelReader.c(parcel, i10, d0.CREATOR);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new l(iK, bVar, d0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ l[] newArray(int i10) {
        return new l[i10];
    }
}
