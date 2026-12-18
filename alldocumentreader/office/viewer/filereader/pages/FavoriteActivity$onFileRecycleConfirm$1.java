package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$onFileRecycleConfirm$1", f = "FavoriteActivity.kt", l = {455, 456}, m = "invokeSuspend")
public final class FavoriteActivity$onFileRecycleConfirm$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ List<e0.d> $deleteFileModelList;
    final /* synthetic */ alldocumentreader.office.viewer.filereader.pages.dialog.i $dialog;
    Object L$0;
    int label;
    final /* synthetic */ FavoriteActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteActivity$onFileRecycleConfirm$1(FavoriteActivity favoriteActivity, List<e0.d> list, alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, kotlin.coroutines.c<? super FavoriteActivity$onFileRecycleConfirm$1> cVar) {
        super(2, cVar);
        this.this$0 = favoriteActivity;
        this.$deleteFileModelList = list;
        this.$dialog = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FavoriteActivity$onFileRecycleConfirm$1(this.this$0, this.$deleteFileModelList, this.$dialog, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FavoriteActivity$onFileRecycleConfirm$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<e0.d> list;
        alldocumentreader.office.viewer.filereader.pages.list.f fVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgUWkodiRrLydEdyR0DCAub0JvOHQ9bmU=", "yGIYvFKJ"));
                }
                list = (List) this.L$0;
                rb.a.n0(obj);
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(((Number) obj).intValue());
            fd.b.f11340n = false;
            this.$dialog.u0();
            if (!list.isEmpty()) {
                fVar = this.this$0.x;
                if (fVar != null) {
                    fVar.f837o = false;
                }
                if (fVar != null) {
                    fVar.l(list);
                }
                this.this$0.W(false);
                String strT = fd.b.t("AmkhZTtkKGxVdChfMG8kZTlzPm81XxFpbg==", "2iMywxX3");
                fd.b.t("G3QLbSxk", "0lx9qZJL");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                final FavoriteActivity favoriteActivity = this.this$0;
                n.l.d(favoriteActivity, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$onFileRecycleConfirm$1.1
                    {
                        super(0);
                    }

                    @Override // lh.a
                    public /* bridge */ /* synthetic */ eh.d invoke() {
                        invoke2();
                        return eh.d.f10775a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        int i11 = RecycleBinActivity.f588z;
                        RecycleBinActivity.a.a(favoriteActivity, 2);
                    }
                });
            } else {
                n.l.c(this.this$0);
            }
            return eh.d.f10775a;
        }
        rb.a.n0(obj);
        fd.b.f11340n = true;
        a0.a.f45b0 = true;
        a0.a.f51f0 = true;
        a0.a.f47d0 = true;
        a0.a.f53g0 = true;
        a0.a.f55h0 = true;
        FavoriteActivity favoriteActivity2 = this.this$0;
        List<e0.d> list2 = this.$deleteFileModelList;
        this.label = 1;
        obj = alldocumentreader.office.viewer.filereader.utils.e.h(favoriteActivity2, list2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        List<e0.d> list3 = (List) obj;
        LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
        FavoriteActivity favoriteActivity3 = this.this$0;
        this.L$0 = list3;
        this.label = 2;
        Object objE = loadFileDataUtil.e(favoriteActivity3, this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        list = list3;
        obj = objE;
        alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(((Number) obj).intValue());
        fd.b.f11340n = false;
        this.$dialog.u0();
        if (!list.isEmpty()) {
            fVar = this.this$0.x;
            if (fVar != null) {
                fVar.f837o = false;
            }
            if (fVar != null) {
                fVar.l(list);
            }
            this.this$0.W(false);
            String strT2 = fd.b.t("AmkhZTtkKGxVdChfMG8kZTlzPm81XxFpbg==", "2iMywxX3");
            fd.b.t("G3QLbSxk", "0lx9qZJL");
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT2);
            final FavoriteActivity favoriteActivity4 = this.this$0;
            n.l.d(favoriteActivity4, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$onFileRecycleConfirm$1.1
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    int i11 = RecycleBinActivity.f588z;
                    RecycleBinActivity.a.a(favoriteActivity4, 2);
                }
            });
        } else {
            n.l.c(this.this$0);
        }
        return eh.d.f10775a;
    }
}
