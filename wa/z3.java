package wa;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzbzb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z3 extends nb.a {
    public static final Parcelable.Creator<z3> CREATOR = new b4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final long f17825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f17826c;

    @Deprecated
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f17827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f17831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q3 f17832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Location f17833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f17834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bundle f17835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bundle f17836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f17837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f17838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f17839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Deprecated
    public final boolean f17840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s0 f17841s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f17842u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List f17843v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f17844w;
    public final String x;

    public z3(int i10, long j10, Bundle bundle, int i11, List list, boolean z10, int i12, boolean z11, String str, q3 q3Var, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z12, s0 s0Var, int i13, String str5, List list3, int i14, String str6) {
        this.f17824a = i10;
        this.f17825b = j10;
        this.f17826c = bundle == null ? new Bundle() : bundle;
        this.d = i11;
        this.f17827e = list;
        this.f17828f = z10;
        this.f17829g = i12;
        this.f17830h = z11;
        this.f17831i = str;
        this.f17832j = q3Var;
        this.f17833k = location;
        this.f17834l = str2;
        this.f17835m = bundle2 == null ? new Bundle() : bundle2;
        this.f17836n = bundle3;
        this.f17837o = list2;
        this.f17838p = str3;
        this.f17839q = str4;
        this.f17840r = z12;
        this.f17841s = s0Var;
        this.t = i13;
        this.f17842u = str5;
        this.f17843v = list3 == null ? new ArrayList() : list3;
        this.f17844w = i14;
        this.x = str6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return this.f17824a == z3Var.f17824a && this.f17825b == z3Var.f17825b && zzbzb.zza(this.f17826c, z3Var.f17826c) && this.d == z3Var.d && com.google.android.gms.common.internal.k.a(this.f17827e, z3Var.f17827e) && this.f17828f == z3Var.f17828f && this.f17829g == z3Var.f17829g && this.f17830h == z3Var.f17830h && com.google.android.gms.common.internal.k.a(this.f17831i, z3Var.f17831i) && com.google.android.gms.common.internal.k.a(this.f17832j, z3Var.f17832j) && com.google.android.gms.common.internal.k.a(this.f17833k, z3Var.f17833k) && com.google.android.gms.common.internal.k.a(this.f17834l, z3Var.f17834l) && zzbzb.zza(this.f17835m, z3Var.f17835m) && zzbzb.zza(this.f17836n, z3Var.f17836n) && com.google.android.gms.common.internal.k.a(this.f17837o, z3Var.f17837o) && com.google.android.gms.common.internal.k.a(this.f17838p, z3Var.f17838p) && com.google.android.gms.common.internal.k.a(this.f17839q, z3Var.f17839q) && this.f17840r == z3Var.f17840r && this.t == z3Var.t && com.google.android.gms.common.internal.k.a(this.f17842u, z3Var.f17842u) && com.google.android.gms.common.internal.k.a(this.f17843v, z3Var.f17843v) && this.f17844w == z3Var.f17844w && com.google.android.gms.common.internal.k.a(this.x, z3Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17824a), Long.valueOf(this.f17825b), this.f17826c, Integer.valueOf(this.d), this.f17827e, Boolean.valueOf(this.f17828f), Integer.valueOf(this.f17829g), Boolean.valueOf(this.f17830h), this.f17831i, this.f17832j, this.f17833k, this.f17834l, this.f17835m, this.f17836n, this.f17837o, this.f17838p, this.f17839q, Boolean.valueOf(this.f17840r), Integer.valueOf(this.t), this.f17842u, this.f17843v, Integer.valueOf(this.f17844w), this.x});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f17824a);
        a.m.J0(parcel, 2, this.f17825b);
        a.m.F0(parcel, 3, this.f17826c);
        a.m.I0(parcel, 4, this.d);
        a.m.N0(parcel, 5, this.f17827e);
        a.m.E0(parcel, 6, this.f17828f);
        a.m.I0(parcel, 7, this.f17829g);
        a.m.E0(parcel, 8, this.f17830h);
        a.m.L0(parcel, 9, this.f17831i);
        a.m.K0(parcel, 10, this.f17832j, i10);
        a.m.K0(parcel, 11, this.f17833k, i10);
        a.m.L0(parcel, 12, this.f17834l);
        a.m.F0(parcel, 13, this.f17835m);
        a.m.F0(parcel, 14, this.f17836n);
        a.m.N0(parcel, 15, this.f17837o);
        a.m.L0(parcel, 16, this.f17838p);
        a.m.L0(parcel, 17, this.f17839q);
        a.m.E0(parcel, 18, this.f17840r);
        a.m.K0(parcel, 19, this.f17841s, i10);
        a.m.I0(parcel, 20, this.t);
        a.m.L0(parcel, 21, this.f17842u);
        a.m.N0(parcel, 22, this.f17843v);
        a.m.I0(parcel, 23, this.f17844w);
        a.m.L0(parcel, 24, this.x);
        a.m.T0(parcel, iQ0);
    }
}
