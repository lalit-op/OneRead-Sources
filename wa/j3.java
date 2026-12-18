package wa;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class j3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        String strD2 = null;
        r2 r2Var = null;
        IBinder iBinderJ = null;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 3) {
                strD2 = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 4) {
                r2Var = (r2) SafeParcelReader.c(parcel, i10, r2.CREATOR);
            } else if (c4 != 5) {
                SafeParcelReader.n(parcel, i10);
            } else {
                iBinderJ = SafeParcelReader.j(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new r2(iK, strD, strD2, r2Var, iBinderJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r2[i10];
    }
}
