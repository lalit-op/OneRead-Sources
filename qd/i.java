package qd;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements me.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15609a;

    public /* synthetic */ i(int i10) {
        this.f15609a = i10;
    }

    @Override // me.b
    public final Object get() {
        switch (this.f15609a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            default:
                o<ScheduledExecutorService> oVar = ExecutorsRegistrar.f8389a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 23) {
                    builderDetectNetwork.detectResourceMismatches();
                    if (i10 >= 26) {
                        builderDetectNetwork.detectUnbufferedIo();
                    }
                }
                return ExecutorsRegistrar.a(Executors.newFixedThreadPool(4, new rd.a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())));
        }
    }
}
