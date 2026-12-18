package hb;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends nb.a {
    public static final Parcelable.Creator<c> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12232b;

    public c(String str, String str2) {
        this.f12231a = str;
        this.f12232b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.L0(parcel, 1, this.f12231a);
        m.L0(parcel, 2, this.f12232b);
        m.T0(parcel, iQ0);
    }
}
