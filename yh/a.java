package yh;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f19612a = 0;

    /* JADX INFO: renamed from: yh.a$a, reason: collision with other inner class name */
    public final class C0236a extends ContextWrapper {
        public C0236a(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final Object getSystemService(String str) {
            if (!"window".equals(str)) {
                return super.getSystemService(str);
            }
            return a.this.new b((WindowManager) getBaseContext().getSystemService(str));
        }
    }

    public final class b implements WindowManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowManager f19614a;

        public b(WindowManager windowManager) {
            this.f19614a = windowManager;
        }

        @Override // android.view.ViewManager
        public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
            try {
                Log.d("WindowManagerWrapper", "WindowManager's addView(view, params) has been hooked.");
                this.f19614a.addView(view, layoutParams);
            } catch (WindowManager.BadTokenException e4) {
                Log.i("WindowManagerWrapper", e4.getMessage());
                int i10 = a.f19612a;
                a.this.getClass();
            } catch (Throwable th2) {
                Log.e("WindowManagerWrapper", "[addView]", th2);
            }
        }

        @Override // android.view.WindowManager
        public final Display getDefaultDisplay() {
            return this.f19614a.getDefaultDisplay();
        }

        @Override // android.view.ViewManager
        public final void removeView(View view) {
            this.f19614a.removeView(view);
        }

        @Override // android.view.WindowManager
        public final void removeViewImmediate(View view) {
            this.f19614a.removeViewImmediate(view);
        }

        @Override // android.view.ViewManager
        public final void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
            this.f19614a.updateViewLayout(view, layoutParams);
        }
    }

    public a(Context context, Toast toast) {
        super(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return new C0236a(getBaseContext().getApplicationContext());
    }
}
