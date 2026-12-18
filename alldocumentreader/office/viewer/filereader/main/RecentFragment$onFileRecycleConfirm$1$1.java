package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.main.RecentFragment$onFileRecycleConfirm$1$1", f = "RecentFragment.kt", l = {267, 268}, m = "invokeSuspend")
public final class RecentFragment$onFileRecycleConfirm$1$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ f8.a $act;
    final /* synthetic */ List<e0.d> $deleteFileModelList;
    final /* synthetic */ alldocumentreader.office.viewer.filereader.pages.dialog.i $dialog;
    Object L$0;
    int label;
    final /* synthetic */ RecentFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentFragment$onFileRecycleConfirm$1$1(f8.a aVar, List<e0.d> list, alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, RecentFragment recentFragment, kotlin.coroutines.c<? super RecentFragment$onFileRecycleConfirm$1$1> cVar) {
        super(2, cVar);
        this.$act = aVar;
        this.$deleteFileModelList = list;
        this.$dialog = iVar;
        this.this$0 = recentFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecentFragment$onFileRecycleConfirm$1$1(this.$act, this.$deleteFileModelList, this.$dialog, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((RecentFragment$onFileRecycleConfirm$1$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<e0.d> list;
        g.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgdmkZdlxrNSdEdyR0DCAub0JvOHQ9bmU=", "8ipPQw3P"));
                }
                list = (List) this.L$0;
                rb.a.n0(obj);
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.$act).n(((Number) obj).intValue());
            fd.b.f11340n = false;
            this.$dialog.u0();
            if (!list.isEmpty()) {
                aVar = this.this$0.f434k0;
                if (aVar != null) {
                    aVar.l(list);
                }
                this.this$0.y0();
                String strT = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80Xy9pbg==", "hvYT2X59");
                fd.b.t("G3QLbSxk", "0lx9qZJL");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                final f8.a aVar2 = this.$act;
                n.l.d(aVar2, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$onFileRecycleConfirm$1$1.1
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
                        RecycleBinActivity.a.a(aVar2, 2);
                    }
                });
            } else {
                n.l.c(this.$act);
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
        f8.a aVar3 = this.$act;
        List<e0.d> list2 = this.$deleteFileModelList;
        this.label = 1;
        obj = alldocumentreader.office.viewer.filereader.utils.e.h(aVar3, list2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        List<e0.d> list3 = (List) obj;
        LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
        f8.a aVar4 = this.$act;
        this.L$0 = list3;
        this.label = 2;
        Object objE = loadFileDataUtil.e(aVar4, this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        list = list3;
        obj = objE;
        alldocumentreader.office.viewer.filereader.data.b.x.a(this.$act).n(((Number) obj).intValue());
        fd.b.f11340n = false;
        this.$dialog.u0();
        if (!list.isEmpty()) {
            aVar = this.this$0.f434k0;
            if (aVar != null) {
                aVar.l(list);
            }
            this.this$0.y0();
            String strT2 = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80Xy9pbg==", "hvYT2X59");
            fd.b.t("G3QLbSxk", "0lx9qZJL");
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT2);
            final f8.a aVar5 = this.$act;
            n.l.d(aVar5, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$onFileRecycleConfirm$1$1.1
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
                    RecycleBinActivity.a.a(aVar5, 2);
                }
            });
        } else {
            n.l.c(this.$act);
        }
        return eh.d.f10775a;
    }
}
