package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.g;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t0;
import lh.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e {
    private volatile d _immediate;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f13543c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f13545f;

    public d(Handler handler) {
        this(handler, null, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void W(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f13543c.post(runnable)) {
            return;
        }
        Z(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean X() {
        return (this.f13544e && kotlin.jvm.internal.f.a(Looper.myLooper(), this.f13543c.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.t0
    public final t0 Y() {
        return this.f13545f;
    }

    public final void Z(CoroutineContext coroutineContext, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        n0 n0Var = (n0) coroutineContext.get(n0.b.f13614a);
        if (n0Var != null) {
            n0Var.N(cancellationException);
        }
        a0.f13540b.W(coroutineContext, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f13543c == this.f13543c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f13543c);
    }

    @Override // kotlinx.coroutines.x
    public final void r(long j10, g gVar) {
        final c cVar = new c(gVar, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f13543c.postDelayed(cVar, j10)) {
            gVar.p(new l<Throwable, eh.d>() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
                    invoke2(th2);
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    this.this$0.f13543c.removeCallbacks(cVar);
                }
            });
        } else {
            Z(gVar.f13563e, cVar);
        }
    }

    @Override // kotlinx.coroutines.t0, kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        t0 t0VarY;
        String str;
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        t0 t0Var = i.f13595a;
        if (this == t0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                t0VarY = t0Var.Y();
            } catch (UnsupportedOperationException unused) {
                t0VarY = null;
            }
            str = this == t0VarY ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.d;
        if (string == null) {
            string = this.f13543c.toString();
        }
        return this.f13544e ? androidx.appcompat.widget.wps.fc.codec.a.h(string, ".immediate") : string;
    }

    public d(Handler handler, String str, boolean z10) {
        this.f13543c = handler;
        this.d = str;
        this.f13544e = z10;
        this._immediate = z10 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f13545f = dVar;
    }
}
