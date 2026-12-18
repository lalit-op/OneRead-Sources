package wb;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18260a;

    public p6(Context context) {
        com.google.android.gms.common.internal.l.h(context);
        this.f18260a = context;
    }

    public final void a(Intent intent) {
        if (intent == null) {
            c().f18035f.a("onRebind called with null intent");
        } else {
            c().f18043n.b(intent.getAction(), "onRebind called. action");
        }
    }

    public final void b(Intent intent) {
        if (intent == null) {
            c().f18035f.a("onUnbind called with null intent");
        } else {
            c().f18043n.b(intent.getAction(), "onUnbind called for intent. action");
        }
    }

    public final i3 c() {
        i3 i3Var = l4.o(this.f18260a, null, null).f18131i;
        l4.g(i3Var);
        return i3Var;
    }
}
