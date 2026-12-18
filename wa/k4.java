package wa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k4 extends nb.a {
    public static final Parcelable.Creator<k4> CREATOR = new l4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17707a;

    public k4(int i10) {
        this.f17707a = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 2, this.f17707a);
        a.m.T0(parcel, iQ0);
    }
}
