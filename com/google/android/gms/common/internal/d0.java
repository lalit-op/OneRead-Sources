package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends nb.a {
    public static final Parcelable.Creator<d0> CREATOR = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f7276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lb.b f7277c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7278e;

    public d0(int i10, IBinder iBinder, lb.b bVar, boolean z10, boolean z11) {
        this.f7275a = i10;
        this.f7276b = iBinder;
        this.f7277c = bVar;
        this.d = z10;
        this.f7278e = z11;
    }

    public final boolean equals(Object obj) {
        Object h1Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f7277c.equals(d0Var.f7277c)) {
            Object h1Var2 = null;
            IBinder iBinder = this.f7276b;
            if (iBinder == null) {
                h1Var = null;
            } else {
                int i10 = h.a.f7309a;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                h1Var = iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new h1(iBinder);
            }
            IBinder iBinder2 = d0Var.f7276b;
            if (iBinder2 != null) {
                int i11 = h.a.f7309a;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                h1Var2 = iInterfaceQueryLocalInterface2 instanceof h ? (h) iInterfaceQueryLocalInterface2 : new h1(iBinder2);
            }
            if (k.a(h1Var, h1Var2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f7275a);
        a.m.H0(parcel, 2, this.f7276b);
        a.m.K0(parcel, 3, this.f7277c, i10);
        a.m.E0(parcel, 4, this.d);
        a.m.E0(parcel, 5, this.f7278e);
        a.m.T0(parcel, iQ0);
    }
}
