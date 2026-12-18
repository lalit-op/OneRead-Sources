package com.google.android.gms.common.api;

import a.m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.k;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends nb.a implements g, ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f7223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f7224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f7225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Status f7226i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7229c;
    public final PendingIntent d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lb.b f7230e;

    static {
        new Status(-1, null);
        f7223f = new Status(0, null);
        new Status(14, null);
        f7224g = new Status(8, null);
        f7225h = new Status(15, null);
        f7226i = new Status(16, null);
        new Status(17, null);
        new Status(18, null);
        CREATOR = new j();
    }

    public Status() {
        throw null;
    }

    public Status(int i10, int i11, String str, PendingIntent pendingIntent, lb.b bVar) {
        this.f7227a = i10;
        this.f7228b = i11;
        this.f7229c = str;
        this.d = pendingIntent;
        this.f7230e = bVar;
    }

    public Status(int i10, String str) {
        this(1, i10, str, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f7227a == status.f7227a && this.f7228b == status.f7228b && k.a(this.f7229c, status.f7229c) && k.a(this.d, status.d) && k.a(this.f7230e, status.f7230e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7227a), Integer.valueOf(this.f7228b), this.f7229c, this.d, this.f7230e});
    }

    @Override // com.google.android.gms.common.api.g
    public final Status l() {
        return this;
    }

    public final String toString() {
        k.a aVar = new k.a(this);
        String strA = this.f7229c;
        if (strA == null) {
            strA = b.a(this.f7228b);
        }
        aVar.a(strA, "statusCode");
        aVar.a(this.d, "resolution");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.f7228b);
        m.L0(parcel, 2, this.f7229c);
        m.K0(parcel, 3, this.d, i10);
        m.K0(parcel, 4, this.f7230e, i10);
        m.I0(parcel, 1000, this.f7227a);
        m.T0(parcel, iQ0);
    }
}
