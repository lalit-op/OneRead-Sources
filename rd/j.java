package rd;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import qd.o;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements me.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15879a;

    @Override // me.b
    public final Object get() {
        switch (this.f15879a) {
            case 0:
                o<ScheduledExecutorService> oVar = ExecutorsRegistrar.f8389a;
                return ExecutorsRegistrar.a(Executors.newCachedThreadPool(new a("Firebase Blocking", 11, null)));
            default:
                Random random = te.i.f16324j;
                return null;
        }
    }
}
