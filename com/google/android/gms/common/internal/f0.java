package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends nb.a {
    public static final Parcelable.Creator<f0> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7301c;

    @Deprecated
    public final Scope[] d;

    public f0(int i10, int i11, int i12, Scope[] scopeArr) {
        this.f7299a = i10;
        this.f7300b = i11;
        this.f7301c = i12;
        this.d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f7299a);
        a.m.I0(parcel, 2, this.f7300b);
        a.m.I0(parcel, 3, this.f7301c);
        a.m.O0(parcel, 4, this.d, i10);
        a.m.T0(parcel, iQ0);
    }
}
