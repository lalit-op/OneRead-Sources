package lb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.i1;
import com.google.android.gms.common.internal.j1;
import com.google.android.gms.common.internal.k1;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends nb.a {
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final s f13910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13911c;
    public final boolean d;

    public b0(String str, @Nullable IBinder iBinder, boolean z10, boolean z11) {
        this.f13909a = str;
        t tVar = null;
        if (iBinder != null) {
            try {
                int i10 = j1.f7321a;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                sb.a aVarZzd = (iInterfaceQueryLocalInterface instanceof k1 ? (k1) iInterfaceQueryLocalInterface : new i1(iBinder)).zzd();
                byte[] bArr = aVarZzd == null ? null : (byte[]) sb.b.I(aVarZzd);
                if (bArr != null) {
                    tVar = new t(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e4) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e4);
            }
        }
        this.f13910b = tVar;
        this.f13911c = z10;
        this.d = z11;
    }

    public b0(String str, @Nullable s sVar, boolean z10, boolean z11) {
        this.f13909a = str;
        this.f13910b = sVar;
        this.f13911c = z10;
        this.d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 1, this.f13909a);
        s sVar = this.f13910b;
        if (sVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            sVar = null;
        }
        a.m.H0(parcel, 2, sVar);
        a.m.E0(parcel, 3, this.f13911c);
        a.m.E0(parcel, 4, this.d);
        a.m.T0(parcel, iQ0);
    }
}
