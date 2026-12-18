package wa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class q3 extends nb.a {
    public static final Parcelable.Creator<q3> CREATOR = new r3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17765a;

    public q3() {
        throw null;
    }

    public q3(String str) {
        this.f17765a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 15, this.f17765a);
        a.m.T0(parcel, iQ0);
    }
}
