package k4;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f13231c;
    public final /* synthetic */ int d;

    public f(String str, Context context, e eVar, int i10) {
        this.f13229a = str;
        this.f13230b = context;
        this.f13231c = eVar;
        this.d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        return j.a(this.f13229a, this.f13230b, this.f13231c, this.d);
    }
}
