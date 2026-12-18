package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends nb.a implements com.google.android.gms.common.api.g {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f19253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19254b;

    public h(String str, ArrayList arrayList) {
        this.f19253a = arrayList;
        this.f19254b = str;
    }

    @Override // com.google.android.gms.common.api.g
    public final Status l() {
        return this.f19254b != null ? Status.f7223f : Status.f7226i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.N0(parcel, 1, this.f19253a);
        a.m.L0(parcel, 2, this.f19254b);
        a.m.T0(parcel, iQ0);
    }
}
