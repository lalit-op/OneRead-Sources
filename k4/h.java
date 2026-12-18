package k4;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f13235c;
    public final /* synthetic */ int d;

    public h(String str, Context context, e eVar, int i10) {
        this.f13233a = str;
        this.f13234b = context;
        this.f13235c = eVar;
        this.d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        try {
            return j.a(this.f13233a, this.f13234b, this.f13235c, this.d);
        } catch (Throwable unused) {
            return new j.a(-3);
        }
    }
}
