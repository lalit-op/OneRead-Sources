package ra;

import a.m;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends nb.a {
    public static final Parcelable.Creator<a> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f15808b;

    public a(boolean z10, IBinder iBinder) {
        this.f15807a = z10;
        this.f15808b = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.E0(parcel, 1, this.f15807a);
        m.H0(parcel, 2, this.f15808b);
        m.T0(parcel, iQ0);
    }
}
