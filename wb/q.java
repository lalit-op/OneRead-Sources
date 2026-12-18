package wb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends nb.a implements Iterable<String> {
    public static final Parcelable.Creator<q> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f18268a;

    public q(Bundle bundle) {
        this.f18268a = bundle;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new p(this);
    }

    public final Bundle s() {
        return new Bundle(this.f18268a);
    }

    public final Double t() {
        return Double.valueOf(this.f18268a.getDouble("value"));
    }

    public final String toString() {
        return this.f18268a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.F0(parcel, 2, s());
        a.m.T0(parcel, iQ0);
    }
}
