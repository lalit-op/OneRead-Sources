package alldocumentreader.office.viewer.filereader.pages;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$loadData$1", f = "RecentSelectActivity.kt", l = {ShapeTypes.LEFT_RIGHT_RIBBON}, m = "invokeSuspend")
final class RecentSelectActivity$loadData$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ RecentSelectActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSelectActivity$loadData$1(RecentSelectActivity recentSelectActivity, kotlin.coroutines.c<? super RecentSelectActivity$loadData$1> cVar) {
        super(2, cVar);
        this.this$0 = recentSelectActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecentSelectActivity$loadData$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((RecentSelectActivity$loadData$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        boolean z10 = true;
        if (i10 == 0) {
            rb.a.n0(obj);
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            RecentSelectActivity$loadData$1$list$1 recentSelectActivity$loadData$1$list$1 = new RecentSelectActivity$loadData$1$list$1(this.this$0, null);
            this.label = 1;
            obj = fd.b.W(aVar, recentSelectActivity$loadData$1$list$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2Ysciggf2k9dlZrUydSdwd0DSA5byJvDXQ6bmU=", "XS96VcNz"));
            }
            rb.a.n0(obj);
        }
        ArrayList<e0.d> arrayList = (ArrayList) obj;
        String str = this.this$0.A;
        if (str != null && str.length() != 0) {
            z10 = false;
        }
        if (z10) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((e0.d) it.next()).d = false;
            }
        } else {
            RecentSelectActivity recentSelectActivity = this.this$0;
            for (e0.d dVar : arrayList) {
                dVar.d = kotlin.jvm.internal.f.a(dVar.f10476g, recentSelectActivity.A);
            }
        }
        this.this$0.f585w.clear();
        this.this$0.f585w.addAll(arrayList);
        RecentSelectActivity recentSelectActivity2 = this.this$0;
        g.a aVar2 = recentSelectActivity2.f584v;
        if (aVar2 != null) {
            aVar2.p(recentSelectActivity2.f585w);
        }
        this.this$0.T();
        return eh.d.f10775a;
    }
}
