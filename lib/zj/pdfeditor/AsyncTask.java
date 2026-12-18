package lib.zj.pdfeditor;

import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AsyncTask<Params, Progress, Result> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadPoolExecutor f13979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f13980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile g f13981h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f13982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f13983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Status f13984c = Status.PENDING;
    public final AtomicBoolean d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f13985e = new AtomicBoolean();

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f13987a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AsyncTask #" + this.f13987a.getAndIncrement());
        }
    }

    public class b extends h<Params, Result> {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        public final Result call() {
            AsyncTask asyncTask = AsyncTask.this;
            asyncTask.f13985e.set(true);
            Process.setThreadPriority(10);
            Result result = (Result) asyncTask.b(this.f13997a);
            AsyncTask.f13980g.obtainMessage(1, new e(asyncTask, result)).sendToTarget();
            return result;
        }
    }

    public class c extends FutureTask<Result> {
        public c(b bVar) {
            super(bVar);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            AsyncTask asyncTask = AsyncTask.this;
            try {
                Result result = get();
                if (asyncTask.f13985e.get()) {
                    return;
                }
                AsyncTask.f13980g.obtainMessage(1, new e(asyncTask, result)).sendToTarget();
            } catch (InterruptedException e4) {
                Log.w("AsyncTask", e4);
            } catch (CancellationException unused) {
                if (asyncTask.f13985e.get()) {
                    return;
                }
                AsyncTask.f13980g.obtainMessage(1, new e(asyncTask, null)).sendToTarget();
            } catch (ExecutionException e10) {
                throw new RuntimeException("An error occured while executing doInBackground()", e10.getCause());
            }
        }
    }

    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13990a;

        static {
            int[] iArr = new int[Status.values().length];
            f13990a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13990a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class e<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AsyncTask f13991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Data[] f13992b;

        public e(AsyncTask asyncTask, Data... dataArr) {
            this.f13991a = asyncTask;
            this.f13992b = dataArr;
        }
    }

    public static class f extends Handler {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                eVar.f13991a.getClass();
            } else {
                AsyncTask asyncTask = eVar.f13991a;
                Object obj = eVar.f13992b[0];
                if (asyncTask.d.get()) {
                    asyncTask.e(obj);
                } else {
                    asyncTask.f(obj);
                }
                asyncTask.f13984c = Status.FINISHED;
            }
        }
    }

    public static class g implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque<Runnable> f13993a = new ArrayDeque<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Runnable f13994b;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f13995a;

            public a(Runnable runnable) {
                this.f13995a = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g gVar = g.this;
                try {
                    this.f13995a.run();
                } finally {
                    gVar.a();
                }
            }
        }

        public final synchronized void a() {
            Runnable runnablePoll = this.f13993a.poll();
            this.f13994b = runnablePoll;
            if (runnablePoll != null) {
                AsyncTask.f13979f.execute(runnablePoll);
            }
        }

        @Override // java.util.concurrent.Executor
        public final synchronized void execute(Runnable runnable) {
            this.f13993a.offer(new a(runnable));
            if (this.f13994b == null) {
                a();
            }
        }
    }

    public static abstract class h<Params, Result> implements Callable<Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Params[] f13997a;
    }

    static {
        a aVar = new a();
        f13979f = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), aVar);
        g gVar = new g();
        f13980g = new f();
        f13981h = gVar;
    }

    public AsyncTask() {
        b bVar = new b();
        this.f13982a = bVar;
        this.f13983b = new c(bVar);
    }

    public final void a() {
        this.d.set(true);
        this.f13983b.cancel(true);
    }

    public abstract Result b(Params... paramsArr);

    public final void c(Object... objArr) {
        d(f13981h, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Executor executor, Object... objArr) {
        if (this.f13984c != Status.PENDING) {
            int i10 = d.f13990a[this.f13984c.ordinal()];
            if (i10 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i10 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f13984c = Status.RUNNING;
        g();
        this.f13982a.f13997a = objArr;
        executor.execute(this.f13983b);
    }

    public void e(Result result) {
    }

    public abstract void f(Result result);

    public void g() {
    }
}
