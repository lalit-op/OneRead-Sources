package ya;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzezx;
import com.google.android.gms.internal.ads.zzfoj;
import wa.r2;

/* JADX INFO: loaded from: classes.dex */
public final class u extends nb.a {
    public static final Parcelable.Creator<u> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19225b;

    public u(String str, int i10) {
        this.f19224a = str == null ? "" : str;
        this.f19225b = i10;
    }

    public static u s(Throwable th2) {
        r2 r2VarZza = zzezx.zza(th2);
        return new u(zzfoj.zzd(th2.getMessage()) ? r2VarZza.f17768b : th2.getMessage(), r2VarZza.f17767a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 1, this.f19224a);
        a.m.I0(parcel, 2, this.f19225b);
        a.m.T0(parcel, iQ0);
    }
}
