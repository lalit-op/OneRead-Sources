package lb;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d extends nb.a {
    public static final Parcelable.Creator<d> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final int f13916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13917c;

    public d(int i10, long j10, String str) {
        this.f13915a = str;
        this.f13916b = i10;
        this.f13917c = j10;
    }

    public d(String str) {
        this.f13915a = str;
        this.f13917c = 1L;
        this.f13916b = -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f13915a;
            if (((str != null && str.equals(dVar.f13915a)) || (str == null && dVar.f13915a == null)) && s() == dVar.s()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13915a, Long.valueOf(s())});
    }

    public final long s() {
        long j10 = this.f13917c;
        return j10 == -1 ? this.f13916b : j10;
    }

    public final String toString() {
        com.google.android.gms.common.internal.k.a aVar = new com.google.android.gms.common.internal.k.a(this);
        aVar.a(this.f13915a, "name");
        aVar.a(Long.valueOf(s()), "version");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 1, this.f13915a);
        a.m.I0(parcel, 2, this.f13916b);
        a.m.J0(parcel, 3, s());
        a.m.T0(parcel, iQ0);
    }
}
