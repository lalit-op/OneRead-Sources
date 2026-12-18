package ya;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.google.android.gms.internal.ads.zzcaa;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f19233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f19234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19235c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f19237f;

    public w0(Activity activity, View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f19234b = activity;
        this.f19233a = view;
        this.f19237f = onGlobalLayoutListener;
    }

    public final void a() {
        View decorView;
        if (this.f19235c) {
            return;
        }
        Activity activity = this.f19234b;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f19237f;
        if (activity != null) {
            Window window = activity.getWindow();
            ViewTreeObserver viewTreeObserver = null;
            if (window != null && (decorView = window.getDecorView()) != null) {
                viewTreeObserver = decorView.getViewTreeObserver();
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        }
        zzcaa zzcaaVar = va.q.B.A;
        zzcaa.zza(this.f19233a, onGlobalLayoutListener);
        this.f19235c = true;
    }
}
