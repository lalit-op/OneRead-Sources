package alldocumentreader.office.viewer.filereader.pages;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity$initView$4$onPageSelected$1", f = "DirectoriesActivity.kt", l = {101}, m = "invokeSuspend")
public final class DirectoriesActivity$initView$4$onPageSelected$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ DirectoriesActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectoriesActivity$initView$4$onPageSelected$1(DirectoriesActivity directoriesActivity, kotlin.coroutines.c<? super DirectoriesActivity$initView$4$onPageSelected$1> cVar) {
        super(2, cVar);
        this.this$0 = directoriesActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DirectoriesActivity$initView$4$onPageSelected$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((DirectoriesActivity$initView$4$onPageSelected$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        v6.a aVar;
        String strT;
        String str;
        String str2;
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
                throw new IllegalStateException(fd.b.t("N2EnbEd0HSAXci9zJm1UJ3piEmYfclMgYWkFdilrHSd0dyJ0DyARb0JvP3Q6bmU=", "HuTKgrt8"));
            }
            rb.a.n0(obj);
        }
        DirectoriesActivity.M(this.this$0);
        int i12 = this.this$0.f515m;
        if (i12 != 1) {
            if (i12 == 2) {
                aVar = v6.a.f17007a;
                strT = fd.b.t("JGlfZVVkIXJVYz5vIWlUcw==", "A3B3uHqP");
                str = "FmkcZQZ0NXI5ZQtfMmwEZFxjbWMvaS5r";
                str2 = "iJMIj0Mc";
            }
            return eh.d.f10775a;
        }
        aVar = v6.a.f17007a;
        strT = fd.b.t("M2kPZWhkKHJVYz5vIWlUcw==", "x3UcHAYh");
        str = "AGk/ZQd0InJZZT5fJ3QlcgdnM18hbBpjaw==";
        str2 = "b46QyJpO";
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", aVar, strT, fd.b.t(str, str2));
        return eh.d.f10775a;
    }
}
