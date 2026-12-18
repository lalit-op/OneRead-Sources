package j5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class u extends t {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static boolean f12834h0 = true;

    @Override // rb.a
    @SuppressLint({"NewApi"})
    public void i0(int i10, View view) {
        if (Build.VERSION.SDK_INT == 28) {
            super.i0(i10, view);
        } else if (f12834h0) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f12834h0 = false;
            }
        }
    }
}
