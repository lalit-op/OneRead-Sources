package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p5.d;
import p5.e;
import p5.k;
import p5.o;
import z5.p;
import z5.q;
import z5.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WorkerParameters f4367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f4368c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4369e;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        public static final class C0031a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.b f4370a = androidx.work.b.f4398c;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0031a.class != obj.getClass()) {
                    return false;
                }
                return this.f4370a.equals(((C0031a) obj).f4370a);
            }

            public final int hashCode() {
                return this.f4370a.hashCode() + (C0031a.class.getName().hashCode() * 31);
            }

            public final String toString() {
                return "Failure {mOutputData=" + this.f4370a + '}';
            }
        }

        public static final class b extends a {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public final int hashCode() {
                return b.class.getName().hashCode();
            }

            public final String toString() {
                return "Retry";
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.b f4371a;

            public c() {
                this(androidx.work.b.f4398c);
            }

            public c(androidx.work.b bVar) {
                this.f4371a = bVar;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f4371a.equals(((c) obj).f4371a);
            }

            public final int hashCode() {
                return this.f4371a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            public final String toString() {
                return "Success {mOutputData=" + this.f4371a + '}';
            }
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f4366a = context;
        this.f4367b = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.f4366a;
    }

    public Executor getBackgroundExecutor() {
        return this.f4367b.f4382f;
    }

    public ed.a<d> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.a aVar = new androidx.work.impl.utils.futures.a();
        aVar.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return aVar;
    }

    public final UUID getId() {
        return this.f4367b.f4378a;
    }

    public final b getInputData() {
        return this.f4367b.f4379b;
    }

    public final Network getNetwork() {
        return this.f4367b.d.f4389c;
    }

    public final int getRunAttemptCount() {
        return this.f4367b.f4381e;
    }

    public final Set<String> getTags() {
        return this.f4367b.f4380c;
    }

    public a6.a getTaskExecutor() {
        return this.f4367b.f4383g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.f4367b.d.f4387a;
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.f4367b.d.f4388b;
    }

    public o getWorkerFactory() {
        return this.f4367b.f4384h;
    }

    public boolean isRunInForeground() {
        return this.f4369e;
    }

    public final boolean isStopped() {
        return this.f4368c;
    }

    public final boolean isUsed() {
        return this.d;
    }

    public void onStopped() {
    }

    public final ed.a<Void> setForegroundAsync(d dVar) {
        this.f4369e = true;
        e eVar = this.f4367b.f4386j;
        Context applicationContext = getApplicationContext();
        UUID id2 = getId();
        p pVar = (p) eVar;
        pVar.getClass();
        androidx.work.impl.utils.futures.a aVar = new androidx.work.impl.utils.futures.a();
        ((a6.b) pVar.f19749a).a(new z5.o(pVar, aVar, id2, dVar, applicationContext));
        return aVar;
    }

    public ed.a<Void> setProgressAsync(b bVar) {
        k kVar = this.f4367b.f4385i;
        getApplicationContext();
        UUID id2 = getId();
        r rVar = (r) kVar;
        rVar.getClass();
        androidx.work.impl.utils.futures.a aVar = new androidx.work.impl.utils.futures.a();
        ((a6.b) rVar.f19757b).a(new q(rVar, id2, bVar, aVar));
        return aVar;
    }

    public void setRunInForeground(boolean z10) {
        this.f4369e = z10;
    }

    public final void setUsed() {
        this.d = true;
    }

    public abstract ed.a<a> startWork();

    public final void stop() {
        this.f4368c = true;
        onStopped();
    }
}
