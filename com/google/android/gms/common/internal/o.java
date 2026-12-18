package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class o extends nb.a {
    public static final Parcelable.Creator<o> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public List<j> f7334b;

    public o(int i10, @Nullable List<j> list) {
        this.f7333a = i10;
        this.f7334b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f7333a);
        a.m.P0(parcel, 2, this.f7334b);
        a.m.T0(parcel, iQ0);
    }
}
