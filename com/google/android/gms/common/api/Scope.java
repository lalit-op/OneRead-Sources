package com.google.android.gms.common.api;

import a.m;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends nb.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7222b;

    public Scope() {
        throw null;
    }

    public Scope(int i10, String str) {
        l.f("scopeUri must not be null or empty", str);
        this.f7221a = i10;
        this.f7222b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f7222b.equals(((Scope) obj).f7222b);
    }

    public final int hashCode() {
        return this.f7222b.hashCode();
    }

    public final String toString() {
        return this.f7222b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.f7221a);
        m.L0(parcel, 2, this.f7222b);
        m.T0(parcel, iQ0);
    }
}
