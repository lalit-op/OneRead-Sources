package th;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f16381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f16382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16383c = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            x xVar = x.this;
            xVar.f16383c = false;
            xVar.f16382b.run();
        }
    }

    public x(View view, Runnable runnable) {
        this.f16381a = view;
        this.f16382b = runnable;
    }

    @SuppressLint({"NewApi"})
    public final void a() {
        if (this.f16383c) {
            return;
        }
        this.f16383c = true;
        this.f16381a.postOnAnimation(new a());
    }
}
