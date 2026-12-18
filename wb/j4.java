package wb;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class j4 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue f18075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18076c = false;
    public final /* synthetic */ k4 d;

    public j4(k4 k4Var, String str, BlockingQueue blockingQueue) {
        this.d = k4Var;
        com.google.android.gms.common.internal.l.h(blockingQueue);
        this.f18074a = new Object();
        this.f18075b = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.f18074a) {
            this.f18074a.notifyAll();
        }
    }

    public final void b() {
        synchronized (this.d.f18098i) {
            try {
                if (!this.f18076c) {
                    this.d.f18099j.release();
                    this.d.f18098i.notifyAll();
                    k4 k4Var = this.d;
                    if (this == k4Var.f18093c) {
                        k4Var.f18093c = null;
                    } else if (this == k4Var.d) {
                        k4Var.d = null;
                    } else {
                        i3 i3Var = k4Var.f18367a.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.a("Current scheduler thread is neither worker nor network");
                    }
                    this.f18076c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(InterruptedException interruptedException) {
        i3 i3Var = this.d.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18038i.b(interruptedException, String.valueOf(getName()).concat(" was interrupted"));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        while (!z10) {
            try {
                this.d.f18099j.acquire();
                z10 = true;
            } catch (InterruptedException e4) {
                c(e4);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                i4 i4Var = (i4) this.f18075b.poll();
                if (i4Var != null) {
                    Process.setThreadPriority(true != i4Var.f18045b ? 10 : threadPriority);
                    i4Var.run();
                } else {
                    synchronized (this.f18074a) {
                        try {
                            if (this.f18075b.peek() == null) {
                                this.d.getClass();
                                try {
                                    this.f18074a.wait(30000L);
                                } catch (InterruptedException e10) {
                                    c(e10);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    synchronized (this.d.f18098i) {
                        if (this.f18075b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            b();
            throw th3;
        }
    }
}
