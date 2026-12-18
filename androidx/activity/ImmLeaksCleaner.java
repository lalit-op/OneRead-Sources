package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f1594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f1595c;
    public static Field d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f1596e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1597a;

    public ImmLeaksCleaner(Activity activity) {
        this.f1597a = activity;
    }

    @Override // androidx.lifecycle.d
    public final void a(f fVar, Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f1594b == 0) {
            try {
                f1594b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f1596e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f1595c = declaredField3;
                declaredField3.setAccessible(true);
                f1594b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f1594b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f1597a.getSystemService("input_method");
            try {
                Object obj = f1595c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f1596e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        } catch (IllegalAccessException unused4) {
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
