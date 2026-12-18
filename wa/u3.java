package wa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class u3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        boolean zI = false;
        boolean zI2 = false;
        boolean zI3 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 2) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 == 3) {
                zI2 = SafeParcelReader.i(parcel, i10);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                zI3 = SafeParcelReader.i(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new t3(zI, zI2, zI3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new t3[i10];
    }
}
