package wa;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class i4 extends nb.a {
    public static final Parcelable.Creator<i4> CREATOR = new j4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r2 f17694c;
    public final Bundle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f17698h;

    public i4(String str, long j10, r2 r2Var, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.f17692a = str;
        this.f17693b = j10;
        this.f17694c = r2Var;
        this.d = bundle;
        this.f17695e = str2;
        this.f17696f = str3;
        this.f17697g = str4;
        this.f17698h = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 1, this.f17692a);
        a.m.J0(parcel, 2, this.f17693b);
        a.m.K0(parcel, 3, this.f17694c, i10);
        a.m.F0(parcel, 4, this.d);
        a.m.L0(parcel, 5, this.f17695e);
        a.m.L0(parcel, 6, this.f17696f);
        a.m.L0(parcel, 7, this.f17697g);
        a.m.L0(parcel, 8, this.f17698h);
        a.m.T0(parcel, iQ0);
    }
}
