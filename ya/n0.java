package ya;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbza;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19191a;

    public n0(Context context) {
        this.f19191a = context;
    }

    @Override // ya.v
    public final void zza() {
        boolean zA;
        try {
            zA = AdvertisingIdClient.a(this.f19191a);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e4) {
            zzbza.zzh("Fail to get isAdIdFakeForDebugLogging", e4);
            zA = false;
        }
        zzbyz.zzj(zA);
        zzbza.zzj("Update ad debug logging enablement as " + zA);
    }
}
