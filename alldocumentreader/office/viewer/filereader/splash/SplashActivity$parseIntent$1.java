package alldocumentreader.office.viewer.filereader.splash;

import android.content.Intent;
import android.net.Uri;
import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity$parseIntent$1", f = "SplashActivity.kt", l = {238}, m = "invokeSuspend")
public final class SplashActivity$parseIntent$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ Intent $intent;
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$parseIntent$1(SplashActivity splashActivity, Intent intent, kotlin.coroutines.c<? super SplashActivity$parseIntent$1> cVar) {
        super(2, cVar);
        this.this$0 = splashActivity;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SplashActivity$parseIntent$1(this.this$0, this.$intent, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((SplashActivity$parseIntent$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Uri uri;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            SplashActivity splashActivity = this.this$0;
            Uri uri2 = splashActivity.f934i;
            uri = null;
            if (uri2 != null) {
                Intent intent = this.$intent;
                this.label = 1;
                obj = b.W(a0.f13540b, new SplashActivity$handleThirdPart$2(splashActivity, uri2, intent, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (uri != null) {
                this.this$0.f934i = uri;
            }
            return d.f10775a;
        }
        if (i10 != 1) {
            throw new IllegalStateException(b.t("UGEVbHB0XSAXci9zJm1UJ3piEmYfclMgYWkFdilrHScTdxB0OCBRb0JvP3Q6bmU=", "AK3yP2M7"));
        }
        rb.a.n0(obj);
        uri = (Uri) obj;
        if (uri != null) {
            this.this$0.f934i = uri;
        }
        return d.f10775a;
    }
}
