package xa;

import android.app.Activity;
import android.os.Bundle;
import ya.x0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.google.android.gms.ads.internal.overlay.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f18745v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Activity activity, int i10) {
        super(activity);
        this.f18745v = i10;
    }

    @Override // com.google.android.gms.ads.internal.overlay.b, com.google.android.gms.internal.ads.zzbrc
    public final void zzk(Bundle bundle) {
        switch (this.f18745v) {
            case 1:
                x0.a("AdOverlayParcel is null or does not contain valid overlay type.");
                this.t = 4;
                this.f7059a.finish();
                break;
            default:
                super.zzk(bundle);
                break;
        }
    }
}
