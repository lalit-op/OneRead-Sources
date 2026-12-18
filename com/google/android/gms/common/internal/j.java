package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j extends nb.a {
    public static final Parcelable.Creator<j> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7315c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f7318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7320i;

    public j(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f7313a = i10;
        this.f7314b = i11;
        this.f7315c = i12;
        this.d = j10;
        this.f7316e = j11;
        this.f7317f = str;
        this.f7318g = str2;
        this.f7319h = i13;
        this.f7320i = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f7313a);
        a.m.I0(parcel, 2, this.f7314b);
        a.m.I0(parcel, 3, this.f7315c);
        a.m.J0(parcel, 4, this.d);
        a.m.J0(parcel, 5, this.f7316e);
        a.m.L0(parcel, 6, this.f7317f);
        a.m.L0(parcel, 7, this.f7318g);
        a.m.I0(parcel, 8, this.f7319h);
        a.m.I0(parcel, 9, this.f7320i);
        a.m.T0(parcel, iQ0);
    }
}
