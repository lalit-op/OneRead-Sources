package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends nb.a {
    public static final Parcelable.Creator<w0> CREATOR = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f7359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lb.d[] f7360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7361c;
    public final d d;

    public w0() {
    }

    public w0(Bundle bundle, lb.d[] dVarArr, int i10, d dVar) {
        this.f7359a = bundle;
        this.f7360b = dVarArr;
        this.f7361c = i10;
        this.d = dVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.F0(parcel, 1, this.f7359a);
        a.m.O0(parcel, 2, this.f7360b, i10);
        a.m.I0(parcel, 3, this.f7361c);
        a.m.K0(parcel, 4, this.d, i10);
        a.m.T0(parcel, iQ0);
    }
}
