package lb;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        int iK = 0;
        PendingIntent pendingIntent = null;
        String strD = null;
        int iK2 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                iK2 = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.c(parcel, i10, PendingIntent.CREATOR);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                strD = SafeParcelReader.d(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new b(iK, iK2, pendingIntent, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
