package jb;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.l;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f13131c = new ReentrantLock();

    @GuardedBy("sLk")
    public static a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f13132a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("mLk")
    public final SharedPreferences f13133b;

    public a(Context context) {
        this.f13133b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static a a(Context context) {
        l.h(context);
        ReentrantLock reentrantLock = f13131c;
        reentrantLock.lock();
        try {
            if (d == null) {
                d = new a(context.getApplicationContext());
            }
            return d;
        } finally {
            reentrantLock.unlock();
        }
    }
}
