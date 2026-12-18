package va;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class i extends nb.a {
    public static final Parcelable.Creator<i> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17136c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f17137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17141i;

    public i(boolean z10, boolean z11, String str, boolean z12, float f10, int i10, boolean z13, boolean z14, boolean z15) {
        this.f17134a = z10;
        this.f17135b = z11;
        this.f17136c = str;
        this.d = z12;
        this.f17137e = f10;
        this.f17138f = i10;
        this.f17139g = z13;
        this.f17140h = z14;
        this.f17141i = z15;
    }

    public i(boolean z10, boolean z11, boolean z12, float f10, boolean z13, boolean z14, boolean z15) {
        this(z10, z11, null, z12, f10, -1, z13, z14, z15);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.E0(parcel, 2, this.f17134a);
        a.m.E0(parcel, 3, this.f17135b);
        a.m.L0(parcel, 4, this.f17136c);
        a.m.E0(parcel, 5, this.d);
        parcel.writeInt(262150);
        parcel.writeFloat(this.f17137e);
        a.m.I0(parcel, 7, this.f17138f);
        a.m.E0(parcel, 8, this.f17139g);
        a.m.E0(parcel, 9, this.f17140h);
        a.m.E0(parcel, 10, this.f17141i);
        a.m.T0(parcel, iQ0);
    }
}
