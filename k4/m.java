package k4;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class m implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13248a = "fonts-androidx";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13249b = 10;

    public static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13250a;

        public a(Runnable runnable, String str, int i10) {
            super(runnable, str);
            this.f13250a = i10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.f13250a);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, this.f13248a, this.f13249b);
    }
}
