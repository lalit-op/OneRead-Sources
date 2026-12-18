package com.my.target;

import android.os.Handler;
import android.os.Looper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class w7 implements Closeable {
    public static final w7 d = new w7(1000);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f10001e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f10002a = new defpackage.b(this, 22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap<Runnable, Boolean> f10003b = new WeakHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10004c;

    public w7(int i10) {
        this.f10004c = i10;
    }

    public static w7 a(int i10) {
        return new w7(i10);
    }

    public final void a() {
        f10001e.postDelayed(this.f10002a, this.f10004c);
    }

    public void a(Runnable runnable) {
        synchronized (this) {
            int size = this.f10003b.size();
            if (this.f10003b.put(runnable, Boolean.TRUE) == null && size == 0) {
                a();
            }
        }
    }

    public void b() {
        synchronized (this) {
            Iterator it = new ArrayList(this.f10003b.keySet()).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (this.f10003b.keySet().size() > 0) {
                a();
            }
        }
    }

    public void b(Runnable runnable) {
        synchronized (this) {
            this.f10003b.remove(runnable);
            if (this.f10003b.size() == 0) {
                f10001e.removeCallbacks(this.f10002a);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10003b.clear();
        f10001e.removeCallbacks(this.f10002a);
    }
}
