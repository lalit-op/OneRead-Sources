package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class n extends nb.a {
    public static final Parcelable.Creator<n> CREATOR = new p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7331c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7332e;

    public n(int i10, int i11, int i12, boolean z10, boolean z11) {
        this.f7329a = i10;
        this.f7330b = z10;
        this.f7331c = z11;
        this.d = i11;
        this.f7332e = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f7329a);
        a.m.E0(parcel, 2, this.f7330b);
        a.m.E0(parcel, 3, this.f7331c);
        a.m.I0(parcel, 4, this.d);
        a.m.I0(parcel, 5, this.f7332e);
        a.m.T0(parcel, iQ0);
    }
}
