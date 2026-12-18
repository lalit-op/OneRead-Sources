package wb;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m7 extends nb.a {
    public static final Parcelable.Creator<m7> CREATOR = new n7();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18189c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f18195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f18196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public final long f18197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f18198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f18199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f18200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f18201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f18202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Boolean f18203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f18204s;
    public final List t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f18205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f18206v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f18207w;
    public final String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f18208y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f18209z;

    public m7(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j14, List list, String str8, String str9, String str10, boolean z14, long j15) {
        com.google.android.gms.common.internal.l.e(str);
        this.f18187a = str;
        this.f18188b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f18189c = str3;
        this.f18195j = j10;
        this.d = str4;
        this.f18190e = j11;
        this.f18191f = j12;
        this.f18192g = str5;
        this.f18193h = z10;
        this.f18194i = z11;
        this.f18196k = str6;
        this.f18197l = 0L;
        this.f18198m = j13;
        this.f18199n = i10;
        this.f18200o = z12;
        this.f18201p = z13;
        this.f18202q = str7;
        this.f18203r = bool;
        this.f18204s = j14;
        this.t = list;
        this.f18205u = null;
        this.f18206v = str8;
        this.f18207w = str9;
        this.x = str10;
        this.f18208y = z14;
        this.f18209z = j15;
    }

    public m7(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, long j14, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j15, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z14, long j16) {
        this.f18187a = str;
        this.f18188b = str2;
        this.f18189c = str3;
        this.f18195j = j12;
        this.d = str4;
        this.f18190e = j10;
        this.f18191f = j11;
        this.f18192g = str5;
        this.f18193h = z10;
        this.f18194i = z11;
        this.f18196k = str6;
        this.f18197l = j13;
        this.f18198m = j14;
        this.f18199n = i10;
        this.f18200o = z12;
        this.f18201p = z13;
        this.f18202q = str7;
        this.f18203r = bool;
        this.f18204s = j15;
        this.t = arrayList;
        this.f18205u = str8;
        this.f18206v = str9;
        this.f18207w = str10;
        this.x = str11;
        this.f18208y = z14;
        this.f18209z = j16;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 2, this.f18187a);
        a.m.L0(parcel, 3, this.f18188b);
        a.m.L0(parcel, 4, this.f18189c);
        a.m.L0(parcel, 5, this.d);
        a.m.J0(parcel, 6, this.f18190e);
        a.m.J0(parcel, 7, this.f18191f);
        a.m.L0(parcel, 8, this.f18192g);
        a.m.E0(parcel, 9, this.f18193h);
        a.m.E0(parcel, 10, this.f18194i);
        a.m.J0(parcel, 11, this.f18195j);
        a.m.L0(parcel, 12, this.f18196k);
        a.m.J0(parcel, 13, this.f18197l);
        a.m.J0(parcel, 14, this.f18198m);
        a.m.I0(parcel, 15, this.f18199n);
        a.m.E0(parcel, 16, this.f18200o);
        a.m.E0(parcel, 18, this.f18201p);
        a.m.L0(parcel, 19, this.f18202q);
        Boolean bool = this.f18203r;
        if (bool != null) {
            parcel.writeInt(262165);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        a.m.J0(parcel, 22, this.f18204s);
        a.m.N0(parcel, 23, this.t);
        a.m.L0(parcel, 24, this.f18205u);
        a.m.L0(parcel, 25, this.f18206v);
        a.m.L0(parcel, 26, this.f18207w);
        a.m.L0(parcel, 27, this.x);
        a.m.E0(parcel, 28, this.f18208y);
        a.m.J0(parcel, 29, this.f18209z);
        a.m.T0(parcel, iQ0);
    }
}
