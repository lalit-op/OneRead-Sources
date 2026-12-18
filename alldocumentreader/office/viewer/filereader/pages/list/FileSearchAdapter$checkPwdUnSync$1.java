package alldocumentreader.office.viewer.filereader.pages.list;

import android.content.Context;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.list.FileSearchAdapter$checkPwdUnSync$1", f = "FileSearchAdapter.kt", l = {ShapeTypes.FLOW_CHART_INTERNAL_STORAGE}, m = "invokeSuspend")
final class FileSearchAdapter$checkPwdUnSync$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ e0.d $data;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ m this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.list.FileSearchAdapter$checkPwdUnSync$1$1, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.pages.list.FileSearchAdapter$checkPwdUnSync$1$1", f = "FileSearchAdapter.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        final /* synthetic */ e0.d $data;
        int label;
        final /* synthetic */ m this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(m mVar, e0.d dVar, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = mVar;
            this.$data = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$data, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgEWkCditrHSdEdyR0DCAub0JvOHQ9bmU=", "vRoL6lDx"));
            }
            rb.a.n0(obj);
            alldocumentreader.office.viewer.filereader.process.b bVar = alldocumentreader.office.viewer.filereader.process.b.f926a;
            Context context = this.this$0.f858k;
            e0.d dVar = this.$data;
            bVar.getClass();
            alldocumentreader.office.viewer.filereader.process.b.a(context, dVar);
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSearchAdapter$checkPwdUnSync$1(m mVar, int i10, e0.d dVar, kotlin.coroutines.c<? super FileSearchAdapter$checkPwdUnSync$1> cVar) {
        super(2, cVar);
        this.this$0 = mVar;
        this.$position = i10;
        this.$data = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileSearchAdapter$checkPwdUnSync$1(this.this$0, this.$position, this.$data, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileSearchAdapter$checkPwdUnSync$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$data, null);
            this.label = 1;
            if (fd.b.W(aVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2Yscigga2krdixrPCdSdwd0DSA5byJvDXQ6bmU=", "LECY0CvE"));
            }
            rb.a.n0(obj);
        }
        m mVar = this.this$0;
        int i11 = this.$position;
        mVar.getClass();
        try {
            mVar.notifyItemChanged(i11, "payload");
        } catch (Exception e4) {
            fd.b.P(fd.b.t("FGwAdxVj", "dNBlU0Xc"), e4);
        }
        return eh.d.f10775a;
    }
}
