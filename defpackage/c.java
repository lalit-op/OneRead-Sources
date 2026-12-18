package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import fd.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak"})
public final class c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Activity f4808c;
    public static Activity d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f4810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Handler f4811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static defpackage.a f4812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static b f4813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Activity f4814j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f4806a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList<a> f4807b = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ArrayList<Activity> f4809e = new ArrayList<>();

    public interface a {

        /* JADX INFO: renamed from: c$a$a, reason: collision with other inner class name */
        public static class C0042a implements a {
            @Override // c.a
            public final void b(Activity activity) {
            }

            @Override // c.a
            public final void c(Activity activity) {
            }
        }

        void a(Activity activity);

        void b(Activity activity);

        void c(Activity activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        f.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        f.f(activity, "activity");
        try {
            if (f.a(activity, f4808c)) {
                f4808c = null;
            }
            if (f.a(activity, f4814j)) {
                f4814j = null;
            }
            if (f.a(activity, d)) {
                d = null;
            }
            ArrayList<Activity> arrayList = f4809e;
            if (arrayList.contains(activity)) {
                arrayList.remove(activity);
            }
        } catch (Throwable th2) {
            b.P("afobhod", th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Handler handler;
        f.f(activity, "activity");
        defpackage.a aVar = f4812h;
        if (aVar == null || (handler = f4811g) == null) {
            return;
        }
        handler.removeCallbacks(aVar);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Handler handler;
        Handler handler2;
        f.f(activity, "activity");
        f4808c = activity;
        if ((activity instanceof f8.a) || (activity instanceof v.c)) {
            f4814j = activity;
        }
        b bVar = f4813i;
        if (bVar != null && (handler2 = f4811g) != null) {
            handler2.removeCallbacks(bVar);
        }
        defpackage.a aVar = f4812h;
        if (aVar != null && (handler = f4811g) != null) {
            handler.removeCallbacks(aVar);
        }
        if (f4811g == null) {
            f4811g = new Handler(Looper.getMainLooper());
        }
        defpackage.a aVar2 = new defpackage.a(activity, 0);
        f4812h = aVar2;
        Handler handler3 = f4811g;
        if (handler3 != null) {
            handler3.postDelayed(aVar2, 10L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        f.f(activity, "activity");
        f.f(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Handler handler;
        f.f(activity, "activity");
        try {
            if (!f4810f) {
                b bVar = f4813i;
                if (bVar != null && (handler = f4811g) != null) {
                    handler.removeCallbacks(bVar);
                }
                if (f4811g == null) {
                    f4811g = new Handler(Looper.getMainLooper());
                }
                b bVar2 = new b(activity, 0);
                f4813i = bVar2;
                Handler handler2 = f4811g;
                if (handler2 != null) {
                    handler2.postDelayed(bVar2, 200L);
                }
            }
            ArrayList<Activity> arrayList = f4809e;
            if (!arrayList.contains(activity)) {
                arrayList.add(activity);
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                if ((i10 >= 0 && i10 < arrayList.size()) && (arrayList.get(i10).isFinishing() || arrayList.get(i10).isDestroyed())) {
                    arrayList.remove(i10);
                }
                i10++;
            }
        } catch (Throwable th2) {
            b.P("afbhosa", th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Handler handler;
        f.f(activity, "activity");
        try {
            b bVar = f4813i;
            if (bVar != null && (handler = f4811g) != null) {
                handler.removeCallbacks(bVar);
            }
            ArrayList<Activity> arrayList = f4809e;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && arrayList.contains(activity))) {
                f4810f = false;
                Activity activity2 = f4808c;
                if (activity2 == null) {
                    activity2 = activity;
                }
                Iterator<a> it = f4807b.iterator();
                while (it.hasNext()) {
                    it.next().b(activity2);
                }
            }
            arrayList.remove(activity);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                if ((i10 >= 0 && i10 < arrayList.size()) && (arrayList.get(i10).isFinishing() || arrayList.get(i10).isDestroyed())) {
                    arrayList.remove(i10);
                }
                i10++;
            }
        } catch (Throwable th2) {
            b.P("afbhost", th2);
        }
    }
}
