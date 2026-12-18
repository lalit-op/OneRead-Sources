package d4;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f10168a;

    public b(Activity activity) {
        this.f10168a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.f10168a;
        if (activity.isFinishing() || d.a(activity)) {
            return;
        }
        activity.recreate();
    }
}
