package com.my.target;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Executor f10058a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Executor f10059b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Executor f10060c = new a();
    public static final Handler d = new Handler(Looper.getMainLooper());

    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            z.d.post(runnable);
        }
    }

    public static void a(Runnable runnable) {
        f10058a.execute(runnable);
    }

    public static void a(Runnable runnable, int i10) {
        d.postDelayed(runnable, i10);
    }

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void b(Runnable runnable) {
        f10059b.execute(runnable);
    }

    public static void c(Runnable runnable) {
        f10060c.execute(runnable);
    }
}
