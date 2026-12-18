package wa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends nb.a {
    public static final Parcelable.Creator<s0> CREATOR = new r1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17777b;

    public s0(String str, String str2) {
        this.f17776a = str;
        this.f17777b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 1, this.f17776a);
        a.m.L0(parcel, 2, this.f17777b);
        a.m.T0(parcel, iQ0);
    }
}
