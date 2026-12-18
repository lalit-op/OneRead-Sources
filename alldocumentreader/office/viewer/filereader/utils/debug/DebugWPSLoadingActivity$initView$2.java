package alldocumentreader.office.viewer.filereader.utils.debug;

import alldocumentreader.office.viewer.filereader.view.FakeLoadingProgressBar;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.utils.debug.DebugWPSLoadingActivity$initView$2", f = "DebugWPSLoadingActivity.kt", l = {47}, m = "invokeSuspend")
public final class DebugWPSLoadingActivity$initView$2 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DebugWPSLoadingActivity this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.utils.debug.DebugWPSLoadingActivity$initView$2$1, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.utils.debug.DebugWPSLoadingActivity$initView$2$1", f = "DebugWPSLoadingActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        int label;
        final /* synthetic */ DebugWPSLoadingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DebugWPSLoadingActivity debugWPSLoadingActivity, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = debugWPSLoadingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgS2kZdjVrDidEdyR0DCAub0JvOHQ9bmU=", "c2mMlwZk"));
            }
            rb.a.n0(obj);
            FakeLoadingProgressBar fakeLoadingProgressBar = this.this$0.f969e;
            if (fakeLoadingProgressBar != null) {
                fakeLoadingProgressBar.b(100);
            }
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugWPSLoadingActivity$initView$2(DebugWPSLoadingActivity debugWPSLoadingActivity, kotlin.coroutines.c<? super DebugWPSLoadingActivity$initView$2> cVar) {
        super(2, cVar);
        this.this$0 = debugWPSLoadingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        DebugWPSLoadingActivity$initView$2 debugWPSLoadingActivity$initView$2 = new DebugWPSLoadingActivity$initView$2(this.this$0, cVar);
        debugWPSLoadingActivity$initView$2.L$0 = obj;
        return debugWPSLoadingActivity$initView$2;
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((DebugWPSLoadingActivity$initView$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t tVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            t tVar2 = (t) this.L$0;
            this.L$0 = tVar2;
            this.label = 1;
            if (rb.a.v(13000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            tVar = tVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggRmlbdilrUydSdwd0DSA5byJvDXQ6bmU=", "a5F61dnl"));
            }
            tVar = (t) this.L$0;
            rb.a.n0(obj);
        }
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(tVar, kotlinx.coroutines.internal.i.f13595a, new AnonymousClass1(this.this$0, null), 2);
        return eh.d.f10775a;
    }
}
