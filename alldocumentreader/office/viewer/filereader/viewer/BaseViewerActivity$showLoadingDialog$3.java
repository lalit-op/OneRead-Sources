package alldocumentreader.office.viewer.filereader.viewer;

import alldocumentreader.office.viewer.filereader.R;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$showLoadingDialog$3", f = "BaseViewerActivity.kt", l = {811}, m = "invokeSuspend")
public final class BaseViewerActivity$showLoadingDialog$3 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseViewerActivity this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$showLoadingDialog$3$1, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$showLoadingDialog$3$1", f = "BaseViewerActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        int label;
        final /* synthetic */ BaseViewerActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseViewerActivity baseViewerActivity, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = baseViewerActivity;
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
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggT2kLdgVrAydSdwd0DSA5byJvDXQ6bmU=", "hejfgaAM"));
            }
            rb.a.n0(obj);
            BaseViewerActivity baseViewerActivity = this.this$0;
            AppCompatTextView appCompatTextView = baseViewerActivity.f1206w;
            if (appCompatTextView != null) {
                appCompatTextView.setText(baseViewerActivity.getResources().getString(R.string.reader_a_few_seconds));
            }
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewerActivity$showLoadingDialog$3(BaseViewerActivity baseViewerActivity, kotlin.coroutines.c<? super BaseViewerActivity$showLoadingDialog$3> cVar) {
        super(2, cVar);
        this.this$0 = baseViewerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        BaseViewerActivity$showLoadingDialog$3 baseViewerActivity$showLoadingDialog$3 = new BaseViewerActivity$showLoadingDialog$3(this.this$0, cVar);
        baseViewerActivity$showLoadingDialog$3.L$0 = obj;
        return baseViewerActivity$showLoadingDialog$3;
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((BaseViewerActivity$showLoadingDialog$3) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t tVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            t tVar2 = (t) this.L$0;
            long j10 = this.this$0.t;
            this.L$0 = tVar2;
            this.label = 1;
            if (rb.a.v(j10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            tVar = tVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgVGkqdgVrHydEdyR0DCAub0JvOHQ9bmU=", "2b6PsDjz"));
            }
            tVar = (t) this.L$0;
            rb.a.n0(obj);
        }
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(tVar, i.f13595a, new AnonymousClass1(this.this$0, null), 2);
        return eh.d.f10775a;
    }
}
