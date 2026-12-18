package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p5.h;
import q5.j;
import u5.c;
import u5.d;
import y5.p;
import y5.r;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f4503k = h.e("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WorkerParameters f4504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f4506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.a<ListenableWorker.a> f4507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ListenableWorker f4508j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            Object obj = constraintTrackingWorker.getInputData().f4399a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            String str = obj instanceof String ? (String) obj : null;
            if (TextUtils.isEmpty(str)) {
                h.c().b(ConstraintTrackingWorker.f4503k, "No worker to delegate to.", new Throwable[0]);
            } else {
                ListenableWorker listenableWorkerA = constraintTrackingWorker.getWorkerFactory().a(constraintTrackingWorker.getApplicationContext(), str, constraintTrackingWorker.f4504f);
                constraintTrackingWorker.f4508j = listenableWorkerA;
                if (listenableWorkerA == null) {
                    h.c().a(ConstraintTrackingWorker.f4503k, "No worker to delegate to.", new Throwable[0]);
                } else {
                    p pVarI = ((r) j.c(constraintTrackingWorker.getApplicationContext()).f15430c.q()).i(constraintTrackingWorker.getId().toString());
                    if (pVarI != null) {
                        d dVar = new d(constraintTrackingWorker.getApplicationContext(), constraintTrackingWorker.getTaskExecutor(), constraintTrackingWorker);
                        dVar.c(Collections.singletonList(pVarI));
                        if (!dVar.a(constraintTrackingWorker.getId().toString())) {
                            h.c().a(ConstraintTrackingWorker.f4503k, String.format("Constraints not met for delegate %s. Requesting retry.", str), new Throwable[0]);
                            constraintTrackingWorker.f4507i.i(new ListenableWorker.a.b());
                            return;
                        }
                        h.c().a(ConstraintTrackingWorker.f4503k, String.format("Constraints met for delegate %s", str), new Throwable[0]);
                        try {
                            ed.a<ListenableWorker.a> aVarStartWork = constraintTrackingWorker.f4508j.startWork();
                            aVarStartWork.a(new b6.a(constraintTrackingWorker, aVarStartWork), constraintTrackingWorker.getBackgroundExecutor());
                            return;
                        } catch (Throwable th2) {
                            h hVarC = h.c();
                            String str2 = ConstraintTrackingWorker.f4503k;
                            hVarC.a(str2, String.format("Delegated worker %s threw exception in startWork.", str), th2);
                            synchronized (constraintTrackingWorker.f4505g) {
                                if (constraintTrackingWorker.f4506h) {
                                    h.c().a(str2, "Constraints were unmet, Retrying.", new Throwable[0]);
                                    constraintTrackingWorker.f4507i.i(new ListenableWorker.a.b());
                                } else {
                                    constraintTrackingWorker.a();
                                }
                                return;
                            }
                        }
                    }
                }
            }
            constraintTrackingWorker.a();
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f4504f = workerParameters;
        this.f4505g = new Object();
        this.f4506h = false;
        this.f4507i = new androidx.work.impl.utils.futures.a<>();
    }

    public final void a() {
        this.f4507i.i(new ListenableWorker.a.C0031a());
    }

    @Override // u5.c
    public final void e(ArrayList arrayList) {
        h.c().a(f4503k, String.format("Constraints changed for %s", arrayList), new Throwable[0]);
        synchronized (this.f4505g) {
            this.f4506h = true;
        }
    }

    @Override // u5.c
    public final void f(List<String> list) {
    }

    @Override // androidx.work.ListenableWorker
    public final a6.a getTaskExecutor() {
        return j.c(getApplicationContext()).d;
    }

    @Override // androidx.work.ListenableWorker
    public final boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f4508j;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f4508j;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f4508j.stop();
    }

    @Override // androidx.work.ListenableWorker
    public final ed.a<ListenableWorker.a> startWork() {
        getBackgroundExecutor().execute(new a());
        return this.f4507i;
    }
}
