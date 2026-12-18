package c6;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Callable<q<e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f4926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f4927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4928c;
    public final /* synthetic */ String d;

    public i(WeakReference weakReference, Context context, int i10, String str) {
        this.f4926a = weakReference;
        this.f4927b = context;
        this.f4928c = i10;
        this.d = str;
    }

    @Override // java.util.concurrent.Callable
    public final q<e> call() {
        Context context = (Context) this.f4926a.get();
        if (context == null) {
            context = this.f4927b;
        }
        return f.e(this.f4928c, this.d, context);
    }
}
