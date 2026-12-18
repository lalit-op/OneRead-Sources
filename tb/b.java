package tb;

import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ClassLoader f16293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Thread f16294b;

    public static synchronized ClassLoader a() {
        if (f16293a == null) {
            f16293a = b();
        }
        return f16293a;
    }

    public static synchronized ClassLoader b() {
        ClassLoader contextClassLoader = null;
        if (f16294b == null) {
            f16294b = c();
            if (f16294b == null) {
                return null;
            }
        }
        synchronized (f16294b) {
            try {
                contextClassLoader = f16294b.getContextClassLoader();
            } catch (SecurityException e4) {
                Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e4.getMessage());
            }
        }
        return contextClassLoader;
    }

    public static synchronized Thread c() {
        SecurityException e4;
        Thread aVar;
        Thread thread;
        ThreadGroup threadGroup;
        ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup2 == null) {
            return null;
        }
        synchronized (Void.class) {
            try {
                int iActiveGroupCount = threadGroup2.activeGroupCount();
                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                threadGroup2.enumerate(threadGroupArr);
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= iActiveGroupCount) {
                        threadGroup = null;
                        break;
                    }
                    threadGroup = threadGroupArr[i11];
                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                        break;
                    }
                    i11++;
                }
                if (threadGroup == null) {
                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                }
                int iActiveCount = threadGroup.activeCount();
                Thread[] threadArr = new Thread[iActiveCount];
                threadGroup.enumerate(threadArr);
                while (true) {
                    if (i10 >= iActiveCount) {
                        thread = null;
                        break;
                    }
                    thread = threadArr[i10];
                    if ("GmsDynamite".equals(thread.getName())) {
                        break;
                    }
                    i10++;
                }
                if (thread == null) {
                    try {
                        aVar = new a(threadGroup);
                        try {
                            aVar.setContextClassLoader(null);
                            aVar.start();
                        } catch (SecurityException e10) {
                            e4 = e10;
                            Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e4.getMessage());
                        }
                    } catch (SecurityException e11) {
                        e4 = e11;
                        aVar = thread;
                    }
                    thread = aVar;
                }
            } catch (SecurityException e12) {
                e4 = e12;
                aVar = null;
            }
        }
        return thread;
    }
}
