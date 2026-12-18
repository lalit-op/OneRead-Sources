package alldocumentreader.office.viewer.filereader.pages;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity$loadFileNeedUpdate$1", f = "DirectoriesActivity.kt", l = {ShapeTypes.FLOW_CHART_PREPARATION}, m = "invokeSuspend")
public final class DirectoriesActivity$loadFileNeedUpdate$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ DirectoriesActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectoriesActivity$loadFileNeedUpdate$1(DirectoriesActivity directoriesActivity, kotlin.coroutines.c<? super DirectoriesActivity$loadFileNeedUpdate$1> cVar) {
        super(2, cVar);
        this.this$0 = directoriesActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DirectoriesActivity$loadFileNeedUpdate$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((DirectoriesActivity$loadFileNeedUpdate$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            DirectoriesActivity directoriesActivity = this.this$0;
            int i11 = directoriesActivity.f515m;
            this.label = 1;
            Object objW = fd.b.W(a0.f13540b, new DirectoriesActivity$getDataList$2(i11, directoriesActivity, null), this);
            if (objW != obj2) {
                objW = eh.d.f10775a;
            }
            if (objW == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgRWkbdh9rJydEdyR0DCAub0JvOHQ9bmU=", "tdAcbupB"));
            }
            rb.a.n0(obj);
        }
        DirectoriesActivity.M(this.this$0);
        return eh.d.f10775a;
    }
}
