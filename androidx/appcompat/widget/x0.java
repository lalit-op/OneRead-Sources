package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2929a = new Object();

    public static void a(Context context) {
        if ((context instanceof x0) || (context.getResources() instanceof z0)) {
            return;
        }
        context.getResources();
        int i10 = h1.f2326a;
    }
}
