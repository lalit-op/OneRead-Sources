package alldocumentreader.office.viewer.filereader.viewer.pdf;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1384a;

    public j0(Context context) {
        this.f1384a = context;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Context context = this.f1384a;
        if (context != null) {
            a8.g.a(context).f187c.execute(runnable);
        }
    }
}
