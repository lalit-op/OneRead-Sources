package wa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends nb.a {
    public static final Parcelable.Creator<z2> CREATOR = new a3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17823c;

    public z2() {
        this(ModuleDescriptor.MODULE_VERSION, ModuleDescriptor.MODULE_VERSION, "22.0.0");
    }

    public z2(int i10, int i11, String str) {
        this.f17821a = i10;
        this.f17822b = i11;
        this.f17823c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f17821a);
        a.m.I0(parcel, 2, this.f17822b);
        a.m.L0(parcel, 3, this.f17823c);
        a.m.T0(parcel, iQ0);
    }
}
