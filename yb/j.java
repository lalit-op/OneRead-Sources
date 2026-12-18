package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.b0;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends nb.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f19256b;

    public j(int i10, b0 b0Var) {
        this.f19255a = i10;
        this.f19256b = b0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f19255a);
        a.m.K0(parcel, 2, this.f19256b, i10);
        a.m.T0(parcel, iQ0);
    }
}
