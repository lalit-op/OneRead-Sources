package ue;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f16763e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f16764a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f16765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f16766c;
    public final e d;

    static {
        Charset.forName("UTF-8");
        Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public h(ScheduledExecutorService scheduledExecutorService, e eVar, e eVar2) {
        this.f16765b = scheduledExecutorService;
        this.f16766c = eVar;
        this.d = eVar2;
    }

    public static f b(e eVar) {
        synchronized (eVar) {
            x xVar = eVar.f16751c;
            if (xVar != null && xVar.o()) {
                return (f) eVar.f16751c.l();
            }
            try {
                return (f) e.a(eVar.b(), TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e4) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e4);
                return null;
            }
        }
    }

    public final void a(te.g gVar) {
        synchronized (this.f16764a) {
            this.f16764a.add(gVar);
        }
    }
}
