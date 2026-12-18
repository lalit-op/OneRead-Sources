package wb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                SafeParcelReader.n(parcel, i10);
            } else {
                bundleA = SafeParcelReader.a(parcel, i10);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new q(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new q[i10];
    }
}
