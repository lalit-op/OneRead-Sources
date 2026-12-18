package lb;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class z extends nb.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f13953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13954c;
    public final int d;

    public z(int i10, int i11, String str, boolean z10) {
        this.f13952a = z10;
        this.f13953b = str;
        this.f13954c = rb.a.u0(i10) - 1;
        this.d = alldocumentreader.office.viewer.filereader.utils.o.s(i11) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.E0(parcel, 1, this.f13952a);
        a.m.L0(parcel, 2, this.f13953b);
        a.m.I0(parcel, 3, this.f13954c);
        a.m.I0(parcel, 4, this.d);
        a.m.T0(parcel, iQ0);
    }
}
