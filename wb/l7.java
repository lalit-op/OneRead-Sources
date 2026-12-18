package wb;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes2.dex */
public final class l7 implements a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzci f18152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f18153b;

    public l7(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.f18153b = appMeasurementDynamiteService;
        this.f18152a = zzciVar;
    }

    @Override // wb.a5
    public final void a(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f18152a.zze(str, str2, bundle, j10);
        } catch (RemoteException e4) {
            l4 l4Var = this.f18153b.f7387a;
            if (l4Var != null) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.b(e4, "Event listener threw exception");
            }
        }
    }
}
