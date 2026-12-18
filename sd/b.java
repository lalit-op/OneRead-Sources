package sd;

import android.os.Bundle;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements jd.a.InterfaceC0141a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ud.b f16069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ud.b f16070b;

    public final void a(int i10, Bundle bundle) {
        String str = String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i10), bundle);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            ud.b bVar = "clx".equals(bundle2.getString("_o")) ? this.f16069a : this.f16070b;
            if (bVar == null) {
                return;
            }
            bVar.h(bundle2, string);
        }
    }
}
