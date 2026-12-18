package n4;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static y a(Window window, View view) {
        if (Build.VERSION.SDK_INT < 30) {
            return new y(window, view);
        }
        WindowInsetsController insetsController = window.getInsetsController();
        if (insetsController != null) {
            return new y(insetsController);
        }
        return null;
    }
}
