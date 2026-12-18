package alldocumentreader.office.viewer.filereader.splash;

import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity$mainSetContentName$2", f = "SplashActivity.kt", l = {}, m = "invokeSuspend")
final class SplashActivity$mainSetContentName$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ String $fileName;
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$mainSetContentName$2(SplashActivity splashActivity, String str, kotlin.coroutines.c<? super SplashActivity$mainSetContentName$2> cVar) {
        super(2, cVar);
        this.this$0 = splashActivity;
        this.$fileName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SplashActivity$mainSetContentName$2(this.this$0, this.$fileName, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((SplashActivity$mainSetContentName$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgX2kcdgZrVCdEdyR0DCAub0JvOHQ9bmU=", "Pdkzxri1"));
        }
        rb.a.n0(obj);
        SplashActivity splashActivity = this.this$0;
        String str = this.$fileName;
        int i10 = SplashActivity.D;
        splashActivity.Y(str);
        return d.f10775a;
    }
}
