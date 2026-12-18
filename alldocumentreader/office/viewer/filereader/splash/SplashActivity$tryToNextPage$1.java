package alldocumentreader.office.viewer.filereader.splash;

import gh.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity", f = "SplashActivity.kt", l = {519}, m = "tryToNextPage")
final class SplashActivity$tryToNextPage$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$tryToNextPage$1(SplashActivity splashActivity, kotlin.coroutines.c<? super SplashActivity$tryToNextPage$1> cVar) {
        super(cVar);
        this.this$0 = splashActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SplashActivity.P(this.this$0, this);
    }
}
