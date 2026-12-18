package lb;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class x extends nb.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13950c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13951e;

    public x(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12) {
        this.f13948a = str;
        this.f13949b = z10;
        this.f13950c = z11;
        this.d = (Context) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder));
        this.f13951e = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 1, this.f13948a);
        a.m.E0(parcel, 2, this.f13949b);
        a.m.E0(parcel, 3, this.f13950c);
        a.m.H0(parcel, 4, new sb.b(this.d));
        a.m.E0(parcel, 5, this.f13951e);
        a.m.T0(parcel, iQ0);
    }
}
