package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$loadData$1$list$1", f = "RecentSelectActivity.kt", l = {}, m = "invokeSuspend")
public final class RecentSelectActivity$loadData$1$list$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super ArrayList<e0.d>>, Object> {
    int label;
    final /* synthetic */ RecentSelectActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSelectActivity$loadData$1$list$1(RecentSelectActivity recentSelectActivity, kotlin.coroutines.c<? super RecentSelectActivity$loadData$1$list$1> cVar) {
        super(2, cVar);
        this.this$0 = recentSelectActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecentSelectActivity$loadData$1$list$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super ArrayList<e0.d>> cVar) {
        return ((RecentSelectActivity$loadData$1$list$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgTmkMdhZrNydEdyR0DCAub0JvOHQ9bmU=", "DxEpibyR"));
        }
        rb.a.n0(obj);
        ArrayList arrayList = new ArrayList(LoadFileDataUtil.c(this.this$0));
        try {
            fh.d.Z(arrayList, new e.a(0));
        } catch (Throwable th2) {
            fd.b.P("fmusbotd", th2);
        }
        return arrayList;
    }
}
