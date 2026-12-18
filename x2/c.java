package x2;

import androidx.appcompat.widget.wps.system.l;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Timer f18698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f18699c;

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            try {
                Timer timer = cVar.f18698b;
                a aVar = cVar.new a();
                cVar.getClass();
                timer.schedule(aVar, 1000);
                cVar.f18699c.a();
            } catch (Exception unused) {
            }
        }
    }

    public c(l lVar) {
        this.f18699c = lVar;
    }
}
