package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p5.h;
import p5.l;
import q5.j;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements f5.b<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4375a = h.e("WrkMgrInitializer");

    @Override // f5.b
    public final List<Class<? extends f5.b<?>>> a() {
        return Collections.emptyList();
    }

    @Override // f5.b
    public final j b(Context context) {
        h.c().a(f4375a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        j.d(context, new a(new a.C0032a()));
        return j.c(context);
    }
}
