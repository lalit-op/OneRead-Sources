package wa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o3 extends nb.a {
    public static final Parcelable.Creator<o3> CREATOR = new p3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17749b;

    public o3(int i10, int i11) {
        this.f17748a = i10;
        this.f17749b = i11;
    }

    public o3(oa.p pVar) {
        this.f17748a = pVar.f15058a;
        this.f17749b = pVar.f15059b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f17748a);
        a.m.I0(parcel, 2, this.f17749b);
        a.m.T0(parcel, iQ0);
    }
}
