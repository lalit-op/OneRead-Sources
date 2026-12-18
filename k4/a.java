package k4;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0.a f13218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f13219b;

    public a(a0.a aVar, Typeface typeface) {
        this.f13218a = aVar;
        this.f13219b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f4.f.c cVar = ((g4.d.a) this.f13218a).I0;
        if (cVar != null) {
            cVar.d(this.f13219b);
        }
    }
}
