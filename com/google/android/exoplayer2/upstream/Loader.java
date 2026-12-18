package com.google.android.exoplayer2.upstream;

import a.j;
import a.m;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class Loader {
    public static final b d = new b(0, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f6780e = new b(2, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f6781f = new b(3, -9223372036854775807L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f6782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<? extends d> f6783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f6784c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th2) {
            String simpleName = th2.getClass().getSimpleName();
            String message = th2.getMessage();
            StringBuilder sb2 = new StringBuilder(j.f(message, simpleName.length() + 13));
            sb2.append("Unexpected ");
            sb2.append(simpleName);
            sb2.append(": ");
            sb2.append(message);
            super(sb2.toString(), th2);
        }
    }

    public interface a<T extends d> {
        void g(T t, long j10, long j11, boolean z10);

        void h(T t, long j10, long j11);

        b q(T t, long j10, long j11, IOException iOException, int i10);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6786b;

        public b(int i10, long j10) {
            this.f6785a = i10;
            this.f6786b = j10;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public final class c<T extends d> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f6788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6789c;
        public a<T> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public IOException f6790e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6791f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Thread f6792g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f6793h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f6794i;

        public c(Looper looper, T t, a<T> aVar, int i10, long j10) {
            super(looper);
            this.f6788b = t;
            this.d = aVar;
            this.f6787a = i10;
            this.f6789c = j10;
        }

        public final void a(boolean z10) {
            this.f6794i = z10;
            this.f6790e = null;
            if (hasMessages(0)) {
                this.f6793h = true;
                removeMessages(0);
                if (!z10) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.f6793h = true;
                    this.f6788b.a();
                    Thread thread = this.f6792g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z10) {
                Loader.this.f6783b = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                a<T> aVar = this.d;
                aVar.getClass();
                aVar.g(this.f6788b, jElapsedRealtime, jElapsedRealtime - this.f6789c, true);
                this.d = null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(long j10) {
            Loader loader = Loader.this;
            ka.a.e(loader.f6783b == null);
            loader.f6783b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(0, j10);
                return;
            }
            this.f6790e = null;
            ExecutorService executorService = loader.f6782a;
            c<? extends d> cVar = loader.f6783b;
            cVar.getClass();
            executorService.execute(cVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.f6794i) {
                return;
            }
            int i10 = message.what;
            if (i10 == 0) {
                this.f6790e = null;
                Loader loader = Loader.this;
                ExecutorService executorService = loader.f6782a;
                c<? extends d> cVar = loader.f6783b;
                cVar.getClass();
                executorService.execute(cVar);
                return;
            }
            if (i10 == 3) {
                throw ((Error) message.obj);
            }
            Loader.this.f6783b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f6789c;
            a<T> aVar = this.d;
            aVar.getClass();
            if (this.f6793h) {
                aVar.g(this.f6788b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 1) {
                try {
                    aVar.h(this.f6788b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e4) {
                    ka.a.g("LoadTask", "Unexpected exception handling load completed", e4);
                    Loader.this.f6784c = new UnexpectedLoaderException(e4);
                    return;
                }
            }
            if (i11 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f6790e = iOException;
            int i12 = this.f6791f + 1;
            this.f6791f = i12;
            b bVarQ = aVar.q(this.f6788b, jElapsedRealtime, j10, iOException, i12);
            int i13 = bVarQ.f6785a;
            if (i13 == 3) {
                Loader.this.f6784c = this.f6790e;
            } else if (i13 != 2) {
                if (i13 == 1) {
                    this.f6791f = 1;
                }
                long jMin = bVarQ.f6786b;
                if (jMin == -9223372036854775807L) {
                    jMin = Math.min((this.f6791f - 1) * 1000, 5000);
                }
                b(jMin);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            UnexpectedLoaderException unexpectedLoaderException;
            Message messageObtainMessage;
            boolean z10;
            try {
                synchronized (this) {
                    z10 = !this.f6793h;
                    this.f6792g = Thread.currentThread();
                }
                if (z10) {
                    String simpleName = this.f6788b.getClass().getSimpleName();
                    m.l(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f6788b.load();
                        m.B();
                    } catch (Throwable th2) {
                        m.B();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f6792g = null;
                    Thread.interrupted();
                }
                if (this.f6794i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e4) {
                if (this.f6794i) {
                    return;
                }
                messageObtainMessage = obtainMessage(2, e4);
                messageObtainMessage.sendToTarget();
            } catch (Exception e10) {
                if (this.f6794i) {
                    return;
                }
                ka.a.g("LoadTask", "Unexpected exception loading stream", e10);
                unexpectedLoaderException = new UnexpectedLoaderException(e10);
                messageObtainMessage = obtainMessage(2, unexpectedLoaderException);
                messageObtainMessage.sendToTarget();
            } catch (OutOfMemoryError e11) {
                if (this.f6794i) {
                    return;
                }
                ka.a.g("LoadTask", "OutOfMemory error loading stream", e11);
                unexpectedLoaderException = new UnexpectedLoaderException(e11);
                messageObtainMessage = obtainMessage(2, unexpectedLoaderException);
                messageObtainMessage.sendToTarget();
            } catch (Error e12) {
                if (!this.f6794i) {
                    ka.a.g("LoadTask", "Unexpected error loading stream", e12);
                    obtainMessage(3, e12).sendToTarget();
                }
                throw e12;
            }
        }
    }

    public interface d {
        void a();

        void load();
    }

    public interface e {
        void f();
    }

    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f6796a;

        public f(e eVar) {
            this.f6796a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f6796a.f();
        }
    }

    public Loader(String str) {
        final String strConcat = str.length() != 0 ? "ExoPlayer:Loader:".concat(str) : new String("ExoPlayer:Loader:");
        int i10 = z.f13456a;
        this.f6782a = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: ka.y
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, strConcat);
            }
        });
    }

    public final void a() {
        c<? extends d> cVar = this.f6783b;
        ka.a.f(cVar);
        cVar.a(false);
    }

    public final boolean b() {
        return this.f6783b != null;
    }

    public final void c(e eVar) {
        c<? extends d> cVar = this.f6783b;
        if (cVar != null) {
            cVar.a(true);
        }
        ExecutorService executorService = this.f6782a;
        if (eVar != null) {
            executorService.execute(new f(eVar));
        }
        executorService.shutdown();
    }

    public final <T extends d> long d(T t, a<T> aVar, int i10) {
        Looper looperMyLooper = Looper.myLooper();
        ka.a.f(looperMyLooper);
        this.f6784c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new c(looperMyLooper, t, aVar, i10, jElapsedRealtime).b(0L);
        return jElapsedRealtime;
    }
}
