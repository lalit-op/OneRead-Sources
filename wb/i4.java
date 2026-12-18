package wb;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18046c;
    public final /* synthetic */ k4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(k4 k4Var, Runnable runnable, boolean z10, String str) {
        super(runnable, null);
        this.d = k4Var;
        long andIncrement = k4.f18092k.getAndIncrement();
        this.f18044a = andIncrement;
        this.f18046c = str;
        this.f18045b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            i3 i3Var = k4Var.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i4 i4Var = (i4) obj;
        boolean z10 = i4Var.f18045b;
        boolean z11 = this.f18045b;
        if (z11 != z10) {
            return !z11 ? 1 : -1;
        }
        long j10 = i4Var.f18044a;
        long j11 = this.f18044a;
        if (j11 < j10) {
            return -1;
        }
        if (j11 > j10) {
            return 1;
        }
        i3 i3Var = this.d.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18036g.b(Long.valueOf(j11), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        i3 i3Var = this.d.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18035f.b(th2, this.f18046c);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(k4 k4Var, Callable callable, boolean z10) {
        super(callable);
        this.d = k4Var;
        long andIncrement = k4.f18092k.getAndIncrement();
        this.f18044a = andIncrement;
        this.f18046c = "Task exception on worker thread";
        this.f18045b = z10;
        if (andIncrement == Long.MAX_VALUE) {
            i3 i3Var = k4Var.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Tasks index overflow");
        }
    }
}
