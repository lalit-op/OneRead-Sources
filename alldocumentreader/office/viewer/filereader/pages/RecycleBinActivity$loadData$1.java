package alldocumentreader.office.viewer.filereader.pages;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$loadData$1", f = "RecycleBinActivity.kt", l = {198, 212}, m = "invokeSuspend")
public final class RecycleBinActivity$loadData$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RecycleBinActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecycleBinActivity$loadData$1(RecycleBinActivity recycleBinActivity, kotlin.coroutines.c<? super RecycleBinActivity$loadData$1> cVar) {
        super(2, cVar);
        this.this$0 = recycleBinActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecycleBinActivity$loadData$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((RecycleBinActivity$loadData$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        SwipeRefreshLayout swipeRefreshLayout;
        View view;
        RecycleBinActivity recycleBinActivity;
        AppCompatImageView appCompatImageView;
        RecycleBinActivity recycleBinActivity2;
        View view2;
        RecycleBinActivity recycleBinActivity3;
        alldocumentreader.office.viewer.filereader.pages.list.p pVar;
        int i10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                rb.a.n0(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException(fd.b.t("EGEBbGV0HiAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdTdwR0LSASb0JvP3Q6bmU=", "1GsmEqI4"));
                }
                arrayList2 = (ArrayList) this.L$0;
                rb.a.n0(obj);
            }
            arrayList = arrayList2;
            swipeRefreshLayout = this.this$0.f596k;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
            this.this$0.f605u.clear();
            this.this$0.f605u.addAll(arrayList);
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(arrayList.size());
            this.this$0.N(false);
            view = this.this$0.f591f;
            if (view != null) {
                view.setVisibility(8);
            }
            recycleBinActivity = this.this$0;
            appCompatImageView = recycleBinActivity.d;
            if (appCompatImageView != null) {
                if (recycleBinActivity.f605u.isEmpty()) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
                appCompatImageView.setVisibility(i10);
            }
            recycleBinActivity2 = this.this$0;
            view2 = recycleBinActivity2.f595j;
            if (view2 != null) {
                view2.setVisibility(recycleBinActivity2.f605u.isEmpty() ? 0 : 8);
            }
            recycleBinActivity3 = this.this$0;
            pVar = recycleBinActivity3.f606v;
            if (pVar != null) {
                ArrayList<e0.d> arrayList3 = recycleBinActivity3.f605u;
                kotlin.jvm.internal.f.f(arrayList3, fd.b.t("FmEaYSlpKXQ=", "anxcJNZK"));
                pVar.f879l = arrayList3;
                pVar.f883p = !arrayList3.isEmpty();
                pVar.b();
            }
            return eh.d.f10775a;
        }
        rb.a.n0(obj);
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        RecycleBinActivity$loadData$1$recycleData$1 recycleBinActivity$loadData$1$recycleData$1 = new RecycleBinActivity$loadData$1$recycleData$1(this.this$0, null);
        this.label = 1;
        obj = fd.b.W(aVar, recycleBinActivity$loadData$1$recycleData$1, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList = new ArrayList();
        for (e0.d dVar : (List) obj) {
            kotlin.jvm.internal.f.f(dVar, "<this>");
            int iC = 30 - dVar.c();
            if (iC < 0) {
                iC = 0;
            }
            if (iC == 0) {
                arrayList4.add(dVar);
            } else {
                arrayList.add(dVar);
            }
        }
        if (!arrayList4.isEmpty()) {
            a0.a.f45b0 = true;
            RecycleBinActivity recycleBinActivity4 = this.this$0;
            this.L$0 = arrayList;
            this.label = 2;
            if (alldocumentreader.office.viewer.filereader.utils.e.e(recycleBinActivity4, arrayList4, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        swipeRefreshLayout = this.this$0.f596k;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        this.this$0.f605u.clear();
        this.this$0.f605u.addAll(arrayList);
        alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(arrayList.size());
        this.this$0.N(false);
        view = this.this$0.f591f;
        if (view != null) {
            view.setVisibility(8);
        }
        recycleBinActivity = this.this$0;
        appCompatImageView = recycleBinActivity.d;
        if (appCompatImageView != null) {
            if (recycleBinActivity.f605u.isEmpty()) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            appCompatImageView.setVisibility(i10);
        }
        recycleBinActivity2 = this.this$0;
        view2 = recycleBinActivity2.f595j;
        if (view2 != null) {
            view2.setVisibility(recycleBinActivity2.f605u.isEmpty() ? 0 : 8);
        }
        recycleBinActivity3 = this.this$0;
        pVar = recycleBinActivity3.f606v;
        if (pVar != null) {
            ArrayList<e0.d> arrayList5 = recycleBinActivity3.f605u;
            kotlin.jvm.internal.f.f(arrayList5, fd.b.t("FmEaYSlpKXQ=", "anxcJNZK"));
            pVar.f879l = arrayList5;
            pVar.f883p = !arrayList5.isEmpty();
            pVar.b();
        }
        return eh.d.f10775a;
    }
}
