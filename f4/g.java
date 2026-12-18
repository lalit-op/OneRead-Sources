package f4;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Typeface f11035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f.c f11036b;

    public g(f.c cVar, Typeface typeface) {
        this.f11036b = cVar;
        this.f11035a = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11036b.d(this.f11035a);
    }
}
