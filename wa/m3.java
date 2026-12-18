package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;

/* JADX INFO: loaded from: classes.dex */
public final class m3 extends zzasw implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fb.a f17714a;

    public m3(fb.a aVar) {
        super("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
        this.f17714a = aVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        zze();
        parcel2.writeNoException();
        return true;
    }

    @Override // wa.u1
    public final void zze() {
        fb.a aVar = this.f17714a;
        if (aVar != null) {
            aVar.onAdMetadataChanged();
        }
    }
}
