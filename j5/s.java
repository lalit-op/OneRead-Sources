package j5;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class s extends r {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static boolean f12831e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static boolean f12832f0 = true;

    @SuppressLint({"NewApi"})
    public void y0(View view, Matrix matrix) {
        if (f12831e0) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f12831e0 = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void z0(View view, Matrix matrix) {
        if (f12832f0) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f12832f0 = false;
            }
        }
    }
}
