package kd;

import a.m;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzjb;
import wb.a5;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f13474a;

    public b(c cVar) {
        this.f13474a = cVar;
    }

    @Override // wb.a5
    public final void a(String str, String str2, Bundle bundle, long j10) {
        c cVar = this.f13474a;
        if (cVar.f13475a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            zzjb zzjbVar = a.f13469a;
            String strS0 = m.S0(str2, a0.b.f88a0, a0.b.Y);
            if (strS0 != null) {
                str2 = strS0;
            }
            bundle2.putString("events", str2);
            ((sd.b) cVar.f13476b).a(2, bundle2);
        }
    }
}
