package lb;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        IBinder iBinderJ = null;
        boolean zI = false;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                strD = SafeParcelReader.d(parcel, i10);
            } else if (c4 == 2) {
                iBinderJ = SafeParcelReader.j(parcel, i10);
            } else if (c4 == 3) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                zI2 = SafeParcelReader.i(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new b0(strD, iBinderJ, zI, zI2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b0[i10];
    }
}
