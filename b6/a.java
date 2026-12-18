package b6;

import androidx.work.ListenableWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ed.a f4716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f4717b;

    public a(ConstraintTrackingWorker constraintTrackingWorker, ed.a aVar) {
        this.f4717b = constraintTrackingWorker;
        this.f4716a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4717b.f4505g) {
            if (this.f4717b.f4506h) {
                ConstraintTrackingWorker constraintTrackingWorker = this.f4717b;
                constraintTrackingWorker.getClass();
                constraintTrackingWorker.f4507i.i(new ListenableWorker.a.b());
            } else {
                this.f4717b.f4507i.k(this.f4716a);
            }
        }
    }
}
