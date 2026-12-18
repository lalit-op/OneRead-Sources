package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class r2 extends nb.a {
    public static final Parcelable.Creator<r2> CREATOR = new j3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17769c;
    public r2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f17770e;

    public r2(int i10, String str, String str2, r2 r2Var, IBinder iBinder) {
        this.f17767a = i10;
        this.f17768b = str;
        this.f17769c = str2;
        this.d = r2Var;
        this.f17770e = iBinder;
    }

    public final oa.a s() {
        r2 r2Var = this.d;
        return new oa.a(this.f17767a, this.f17768b, this.f17769c, r2Var != null ? new oa.a(r2Var.f17767a, r2Var.f17768b, r2Var.f17769c, null) : null);
    }

    public final oa.j t() {
        oa.a aVar;
        e2 c2Var;
        r2 r2Var = this.d;
        if (r2Var == null) {
            aVar = null;
        } else {
            aVar = new oa.a(r2Var.f17767a, r2Var.f17768b, r2Var.f17769c, null);
        }
        int i10 = this.f17767a;
        String str = this.f17768b;
        String str2 = this.f17769c;
        IBinder iBinder = this.f17770e;
        if (iBinder == null) {
            c2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            c2Var = iInterfaceQueryLocalInterface instanceof e2 ? (e2) iInterfaceQueryLocalInterface : new c2(iBinder);
        }
        return new oa.j(i10, str, str2, aVar, c2Var != null ? new oa.q(c2Var) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f17767a);
        a.m.L0(parcel, 2, this.f17768b);
        a.m.L0(parcel, 3, this.f17769c);
        a.m.K0(parcel, 4, this.d, i10);
        a.m.H0(parcel, 5, this.f17770e);
        a.m.T0(parcel, iQ0);
    }
}
