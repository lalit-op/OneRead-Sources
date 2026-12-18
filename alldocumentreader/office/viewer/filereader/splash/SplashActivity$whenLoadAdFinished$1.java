package alldocumentreader.office.viewer.filereader.splash;

import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity$whenLoadAdFinished$1", f = "SplashActivity.kt", l = {440, 441}, m = "invokeSuspend")
public final class SplashActivity$whenLoadAdFinished$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$whenLoadAdFinished$1(SplashActivity splashActivity, kotlin.coroutines.c<? super SplashActivity$whenLoadAdFinished$1> cVar) {
        super(2, cVar);
        this.this$0 = splashActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SplashActivity$whenLoadAdFinished$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((SplashActivity$whenLoadAdFinished$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgaWk6dllrUydEdyR0DCAub0JvOHQ9bmU=", "mFEvNT66"));
                }
                rb.a.n0(obj);
            }
            return d.f10775a;
        }
        rb.a.n0(obj);
        SplashActivity splashActivity = this.this$0;
        int i11 = SplashActivity.D;
        splashActivity.getClass();
        long jT = SplashActivity.T() + ((long) 10);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        long j11 = jT - (jCurrentTimeMillis - this.this$0.f936k);
        if (j11 > 0) {
            this.label = 1;
            if (rb.a.v(j11, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        SplashActivity splashActivity2 = this.this$0;
        this.label = 2;
        if (SplashActivity.P(splashActivity2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return d.f10775a;
    }
}
