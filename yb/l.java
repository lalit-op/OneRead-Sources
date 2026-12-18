package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.d0;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends nb.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lb.b f19258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f19259c;

    public l(int i10, lb.b bVar, d0 d0Var) {
        this.f19257a = i10;
        this.f19258b = bVar;
        this.f19259c = d0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f19257a);
        a.m.K0(parcel, 2, this.f19258b, i10);
        a.m.K0(parcel, 3, this.f19259c, i10);
        a.m.T0(parcel, iQ0);
    }
}
