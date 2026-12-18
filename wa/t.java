package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;

/* JADX INFO: loaded from: classes.dex */
public final class t extends zzasw implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f17793a;

    public t(a aVar) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.f17793a = aVar;
    }

    @Override // wa.x
    public final void zzb() {
        this.f17793a.onAdClicked();
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        zzb();
        parcel2.writeNoException();
        return true;
    }
}
