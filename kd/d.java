package kd;

import android.os.Bundle;
import wb.a5;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f13477a;

    public d(e eVar) {
        this.f13477a = eVar;
    }

    @Override // wb.a5
    public final void a(String str, String str2, Bundle bundle, long j10) {
        if (str == null || !(!a.f13469a.contains(str2))) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        ((sd.b) this.f13477a.f13478a).a(3, bundle2);
    }
}
