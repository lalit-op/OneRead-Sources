package ra;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        IBinder iBinderJ = null;
        IBinder iBinderJ2 = null;
        boolean zI = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                zI = SafeParcelReader.i(parcel, i10);
            } else if (c4 == 2) {
                iBinderJ = SafeParcelReader.j(parcel, i10);
            } else if (c4 != 3) {
                SafeParcelReader.n(parcel, i10);
            } else {
                iBinderJ2 = SafeParcelReader.j(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new g(zI, iBinderJ, iBinderJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
