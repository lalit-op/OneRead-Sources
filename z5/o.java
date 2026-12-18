package z5;

import android.content.Context;
import androidx.work.WorkInfo$State;
import androidx.work.impl.utils.futures.AbstractFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.futures.a f19745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UUID f19746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p5.d f19747c;
    public final /* synthetic */ Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f19748e;

    public o(p pVar, androidx.work.impl.utils.futures.a aVar, UUID uuid, p5.d dVar, Context context) {
        this.f19748e = pVar;
        this.f19745a = aVar;
        this.f19746b = uuid;
        this.f19747c = dVar;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.f19745a.f4482a instanceof AbstractFuture.b)) {
                String string = this.f19746b.toString();
                WorkInfo$State workInfo$StateF = ((y5.r) this.f19748e.f19751c).f(string);
                if (workInfo$StateF == null || workInfo$StateF.isFinished()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                ((q5.c) this.f19748e.f19750b).g(string, this.f19747c);
                this.d.startService(androidx.work.impl.foreground.a.a(this.d, string, this.f19747c));
            }
            this.f19745a.i(null);
        } catch (Throwable th2) {
            this.f19745a.j(th2);
        }
    }
}
