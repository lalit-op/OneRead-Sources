package j5;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class t extends s {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static boolean f12833g0 = true;

    @Override // rb.a
    @SuppressLint({"NewApi"})
    public void g0(View view, int i10, int i11, int i12, int i13) {
        if (f12833g0) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f12833g0 = false;
            }
        }
    }
}
