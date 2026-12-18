package d4;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f10170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f10171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f10172c;
    public static final Method d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f10173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f10174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f10175g = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f10176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f10177b;

        public a(c cVar, Object obj) {
            this.f10176a = cVar;
            this.f10177b = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f10176a.f10180a = this.f10177b;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Application f10178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f10179b;

        public b(Application application, c cVar) {
            this.f10178a = application;
            this.f10179b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f10178a.unregisterActivityLifecycleCallbacks(this.f10179b);
        }
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f10180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f10181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10182c;
        public boolean d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f10183e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f10184f = false;

        public c(Activity activity) {
            this.f10181b = activity;
            this.f10182c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.f10181b == activity) {
                this.f10181b = null;
                this.f10183e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.f10183e || this.f10184f || this.d) {
                return;
            }
            Object obj = this.f10180a;
            boolean z10 = false;
            try {
                Object obj2 = d.f10172c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f10182c) {
                    d.f10175g.postAtFrontOfQueue(new e(d.f10171b.get(activity), obj2));
                    z10 = true;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            }
            if (z10) {
                this.f10184f = true;
                this.f10180a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.f10181b == activity) {
                this.d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f10170a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f10171b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f10172c = declaredField2;
        Class<?> cls2 = f10170a;
        if (cls2 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        d = declaredMethod;
        Class<?> cls3 = f10170a;
        if (cls3 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls3.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f10173e = declaredMethod2;
        Class<?> cls4 = f10170a;
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 == 26 || i10 == 27) && cls4 != null) {
            try {
                Class<?> cls5 = Boolean.TYPE;
                Method declaredMethod3 = cls4.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls5, Configuration.class, Configuration.class, cls5, cls5);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f10174f = method;
    }

    public static boolean a(Activity activity) {
        Object obj;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            activity.recreate();
            return true;
        }
        boolean z10 = i10 == 26 || i10 == 27;
        Method method = f10174f;
        if (z10 && method == null) {
            return false;
        }
        if (f10173e == null && d == null) {
            return false;
        }
        try {
            Object obj2 = f10172c.get(activity);
            if (obj2 == null || (obj = f10171b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            c cVar = new c(activity);
            application.registerActivityLifecycleCallbacks(cVar);
            Handler handler = f10175g;
            handler.post(new a(cVar, obj2));
            try {
                if (i10 == 26 || i10 == 27) {
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, cVar));
                return true;
            } catch (Throwable th2) {
                handler.post(new b(application, cVar));
                throw th2;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
