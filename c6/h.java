package c6;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Callable<q<e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f4923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4925c;

    public h(Context context, String str, String str2) {
        this.f4923a = context;
        this.f4924b = str;
        this.f4925c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final q<e> call() {
        return f.b(this.f4923a, this.f4924b, this.f4925c);
    }
}
