package a8;

import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f176b;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC0002b f178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f179c;
        public final int d = 148;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rect f180e = new Rect();

        public a(View view, c cVar) {
            this.f177a = view;
            this.f178b = cVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Rect rect = this.f180e;
            View view = this.f177a;
            try {
                boolean z10 = true;
                int iApplyDimension = (int) TypedValue.applyDimension(1, this.d, view.getResources().getDisplayMetrics());
                view.getWindowVisibleDisplayFrame(rect);
                if (view.getRootView().getHeight() - (rect.bottom - rect.top) < iApplyDimension) {
                    z10 = false;
                }
                if (z10 == this.f179c) {
                    return;
                }
                this.f179c = z10;
                this.f178b.a(z10);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a8.b$b, reason: collision with other inner class name */
    public interface InterfaceC0002b {
        void a(boolean z10);
    }
}
