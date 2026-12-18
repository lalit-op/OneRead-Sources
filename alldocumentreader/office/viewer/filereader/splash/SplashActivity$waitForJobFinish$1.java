package alldocumentreader.office.viewer.filereader.splash;

import gh.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity", f = "SplashActivity.kt", l = {527, 530, 531}, m = "waitForJobFinish")
public final class SplashActivity$waitForJobFinish$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$waitForJobFinish$1(SplashActivity splashActivity, kotlin.coroutines.c<? super SplashActivity$waitForJobFinish$1> cVar) {
        super(cVar);
        this.this$0 = splashActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        SplashActivity splashActivity = this.this$0;
        int i10 = SplashActivity.D;
        return splashActivity.Z(this);
    }
}
