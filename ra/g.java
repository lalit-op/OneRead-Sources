package ra;

import a.m;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import wa.t0;
import wa.u0;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class g extends nb.a {
    public static final Parcelable.Creator<g> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u0 f15822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f15823c;

    public g(boolean z10, IBinder iBinder, IBinder iBinder2) {
        this.f15821a = z10;
        this.f15822b = iBinder != null ? t0.zzd(iBinder) : null;
        this.f15823c = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.E0(parcel, 1, this.f15821a);
        u0 u0Var = this.f15822b;
        m.H0(parcel, 2, u0Var == null ? null : u0Var.asBinder());
        m.H0(parcel, 3, this.f15823c);
        m.T0(parcel, iQ0);
    }
}
