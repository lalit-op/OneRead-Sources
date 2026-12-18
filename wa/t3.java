package wa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class t3 extends nb.a {
    public static final Parcelable.Creator<t3> CREATOR = new u3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17799c;

    public t3(oa.t tVar) {
        this(tVar.f15073a, tVar.f15074b, tVar.f15075c);
    }

    public t3(boolean z10, boolean z11, boolean z12) {
        this.f17797a = z10;
        this.f17798b = z11;
        this.f17799c = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.E0(parcel, 2, this.f17797a);
        a.m.E0(parcel, 3, this.f17798b);
        a.m.E0(parcel, 4, this.f17799c);
        a.m.T0(parcel, iQ0);
    }
}
