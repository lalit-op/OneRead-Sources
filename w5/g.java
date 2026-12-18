package w5;

import android.content.Context;
import android.util.SparseArray;
import androidx.constraintlayout.solver.SolverVariable;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f17520e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17523c;
    public Object d;

    public g(int i10) {
        if (i10 != 2) {
            this.f17521a = new w3.a(0);
            this.f17522b = new w3.a(0);
            this.f17523c = new w3.a(0);
            this.d = new SolverVariable[32];
            return;
        }
        this.f17521a = new t3.b();
        this.f17522b = new SparseArray();
        this.f17523c = new t3.e();
        this.d = new t3.b();
    }

    public /* synthetic */ g(Context context, a6.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f17521a = new a(applicationContext, aVar);
        this.f17522b = new b(applicationContext, aVar);
        this.f17523c = new e(applicationContext, aVar);
        this.d = new f(applicationContext, aVar);
    }

    public static synchronized g a(Context context, a6.a aVar) {
        if (f17520e == null) {
            f17520e = new g(context, aVar);
        }
        return f17520e;
    }
}
