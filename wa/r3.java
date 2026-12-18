package wa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class r3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            if (((char) i10) != 15) {
                SafeParcelReader.n(parcel, i10);
            } else {
                strD = SafeParcelReader.d(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new q3(strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new q3[i10];
    }
}
