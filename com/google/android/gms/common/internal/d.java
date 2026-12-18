package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d extends nb.a {
    public static final Parcelable.Creator<d> CREATOR = new y0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f7270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7272c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f7274f;

    public d(n nVar, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f7270a = nVar;
        this.f7271b = z10;
        this.f7272c = z11;
        this.d = iArr;
        this.f7273e = i10;
        this.f7274f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.K0(parcel, 1, this.f7270a, i10);
        a.m.E0(parcel, 2, this.f7271b);
        a.m.E0(parcel, 3, this.f7272c);
        int[] iArr = this.d;
        if (iArr != null) {
            int iQ1 = a.m.Q0(parcel, 4);
            parcel.writeIntArray(iArr);
            a.m.T0(parcel, iQ1);
        }
        a.m.I0(parcel, 5, this.f7273e);
        int[] iArr2 = this.f7274f;
        if (iArr2 != null) {
            int iQ2 = a.m.Q0(parcel, 6);
            parcel.writeIntArray(iArr2);
            a.m.T0(parcel, iQ2);
        }
        a.m.T0(parcel, iQ0);
    }
}
