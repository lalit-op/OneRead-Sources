package yb;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends nb.a implements com.google.android.gms.common.api.g {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f19252c;

    public b() {
        this(2, 0, null);
    }

    public b(int i10, int i11, Intent intent) {
        this.f19250a = i10;
        this.f19251b = i11;
        this.f19252c = intent;
    }

    @Override // com.google.android.gms.common.api.g
    public final Status l() {
        return this.f19251b == 0 ? Status.f7223f : Status.f7226i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f19250a);
        a.m.I0(parcel, 2, this.f19251b);
        a.m.K0(parcel, 3, this.f19252c, i10);
        a.m.T0(parcel, iQ0);
    }
}
