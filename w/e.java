package w;

import android.content.Context;
import android.content.res.Resources;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class e extends v.a {
    public e(Context context) {
        super(context);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        float fMin;
        float f10;
        Window window = getWindow();
        if (this.f16788e.getResources().getConfiguration().orientation == 2) {
            fMin = Math.max(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels);
            f10 = 0.46f;
        } else {
            fMin = Math.min(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels);
            f10 = 1.0f;
        }
        int i10 = (int) (fMin * f10);
        if (window != null) {
            window.setLayout(i10, -2);
            window.setGravity(80);
        }
    }
}
