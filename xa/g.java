package xa;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends nb.a {
    public static final Parcelable.Creator<g> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18748c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f18752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f18753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f18754j;

    public g(Intent intent, p pVar) {
        this(null, null, null, null, null, null, null, intent, new sb.b(pVar).asBinder(), false);
    }

    public g(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean z10) {
        this.f18746a = str;
        this.f18747b = str2;
        this.f18748c = str3;
        this.d = str4;
        this.f18749e = str5;
        this.f18750f = str6;
        this.f18751g = str7;
        this.f18752h = intent;
        this.f18753i = (p) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder));
        this.f18754j = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 2, this.f18746a);
        a.m.L0(parcel, 3, this.f18747b);
        a.m.L0(parcel, 4, this.f18748c);
        a.m.L0(parcel, 5, this.d);
        a.m.L0(parcel, 6, this.f18749e);
        a.m.L0(parcel, 7, this.f18750f);
        a.m.L0(parcel, 8, this.f18751g);
        a.m.K0(parcel, 9, this.f18752h, i10);
        a.m.H0(parcel, 10, new sb.b(this.f18753i).asBinder());
        a.m.E0(parcel, 11, this.f18754j);
        a.m.T0(parcel, iQ0);
    }

    public g(String str, String str2, String str3, String str4, String str5, String str6, String str7, p pVar) {
        this(str, str2, str3, str4, str5, str6, str7, null, new sb.b(pVar).asBinder(), false);
    }
}
