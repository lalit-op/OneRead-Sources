package hb;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends nb.a {
    public static final Parcelable.Creator<e> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12234b;

    public e(String str, int i10) {
        this.f12233a = str;
        this.f12234b = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.f12233a);
        m.I0(parcel, 2, this.f12234b);
        m.T0(parcel, iQ0);
    }
}
