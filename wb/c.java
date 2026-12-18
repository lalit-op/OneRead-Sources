package wb;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends nb.a {
    public static final Parcelable.Creator<c> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g7 f17893c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f17896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f17898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f17899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f17900k;

    public c(String str, String str2, g7 g7Var, long j10, boolean z10, String str3, s sVar, long j11, s sVar2, long j12, s sVar3) {
        this.f17891a = str;
        this.f17892b = str2;
        this.f17893c = g7Var;
        this.d = j10;
        this.f17894e = z10;
        this.f17895f = str3;
        this.f17896g = sVar;
        this.f17897h = j11;
        this.f17898i = sVar2;
        this.f17899j = j12;
        this.f17900k = sVar3;
    }

    public c(c cVar) {
        com.google.android.gms.common.internal.l.h(cVar);
        this.f17891a = cVar.f17891a;
        this.f17892b = cVar.f17892b;
        this.f17893c = cVar.f17893c;
        this.d = cVar.d;
        this.f17894e = cVar.f17894e;
        this.f17895f = cVar.f17895f;
        this.f17896g = cVar.f17896g;
        this.f17897h = cVar.f17897h;
        this.f17898i = cVar.f17898i;
        this.f17899j = cVar.f17899j;
        this.f17900k = cVar.f17900k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 2, this.f17891a);
        a.m.L0(parcel, 3, this.f17892b);
        a.m.K0(parcel, 4, this.f17893c, i10);
        a.m.J0(parcel, 5, this.d);
        a.m.E0(parcel, 6, this.f17894e);
        a.m.L0(parcel, 7, this.f17895f);
        a.m.K0(parcel, 8, this.f17896g, i10);
        a.m.J0(parcel, 9, this.f17897h);
        a.m.K0(parcel, 10, this.f17898i, i10);
        a.m.J0(parcel, 11, this.f17899j);
        a.m.K0(parcel, 12, this.f17900k, i10);
        a.m.T0(parcel, iQ0);
    }
}
