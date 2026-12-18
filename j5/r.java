package j5;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class r extends rb.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static boolean f12830d0 = true;

    @SuppressLint({"NewApi"})
    public float w0(View view) {
        if (f12830d0) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f12830d0 = false;
            }
        }
        return view.getAlpha();
    }

    @SuppressLint({"NewApi"})
    public void x0(View view, float f10) {
        if (f12830d0) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f12830d0 = false;
            }
        }
        view.setAlpha(f10);
    }
}
