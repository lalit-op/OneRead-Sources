package wa;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class g4 extends nb.a {
    public static final Parcelable.Creator<g4> CREATOR = new h4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17683c;
    public final long d;

    public g4(int i10, int i11, long j10, String str) {
        this.f17681a = i10;
        this.f17682b = i11;
        this.f17683c = str;
        this.d = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f17681a);
        a.m.I0(parcel, 2, this.f17682b);
        a.m.L0(parcel, 3, this.f17683c);
        a.m.J0(parcel, 4, this.d);
        a.m.T0(parcel, iQ0);
    }
}
