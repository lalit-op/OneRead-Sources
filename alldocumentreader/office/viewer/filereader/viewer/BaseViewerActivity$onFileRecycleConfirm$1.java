package alldocumentreader.office.viewer.filereader.viewer;

import a.j;
import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.i;
import alldocumentreader.office.viewer.filereader.utils.e;
import android.app.Activity;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;
import n.l;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$onFileRecycleConfirm$1", f = "BaseViewerActivity.kt", l = {679, 680}, m = "invokeSuspend")
public final class BaseViewerActivity$onFileRecycleConfirm$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ List<e0.d> $deleteFileModelList;
    final /* synthetic */ i $dialog;
    Object L$0;
    int label;
    final /* synthetic */ BaseViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewerActivity$onFileRecycleConfirm$1(BaseViewerActivity baseViewerActivity, List<e0.d> list, i iVar, kotlin.coroutines.c<? super BaseViewerActivity$onFileRecycleConfirm$1> cVar) {
        super(2, cVar);
        this.this$0 = baseViewerActivity;
        this.$deleteFileModelList = list;
        this.$dialog = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseViewerActivity$onFileRecycleConfirm$1(this.this$0, this.$deleteFileModelList, this.$dialog, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((BaseViewerActivity$onFileRecycleConfirm$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ad  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(fd.b.t("OmEkbBl0KCAXci9zJm1UJ3piEmYfclMgYWkFdilrHSd5dyF0USAkb0JvP3Q6bmU=", "vHYH9GhR"));
                }
                list = (List) this.L$0;
                rb.a.n0(obj);
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(((Number) obj).intValue());
            fd.b.f11340n = false;
            this.$dialog.u0();
            if (!list.isEmpty()) {
                if (f.a(this.this$0.P, fd.b.t("UXJWbShyA2NJYyZl", "Z879wfHH"))) {
                    MainActivity.a aVar = MainActivity.L;
                    BaseViewerActivity baseViewerActivity = this.this$0;
                    aVar.getClass();
                    MainActivity.a.a(baseViewerActivity);
                } else {
                    this.this$0.d0();
                    this.this$0.finish();
                }
                this.this$0.A.postDelayed(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.viewer.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Activity activity = defpackage.c.f4814j;
                        if (activity != null) {
                            String strT = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80Xy9pbg==", "sln10Ej6");
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                            l.d(activity, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$onFileRecycleConfirm$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                    RecycleBinActivity.a.a(activity, 2);
                                }
                            });
                        }
                    }
                }, 300L);
            } else {
                l.c(this.this$0);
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
        BaseViewerActivity baseViewerActivity2 = this.this$0;
        List<e0.d> list2 = this.$deleteFileModelList;
        this.label = 1;
        obj = e.h(baseViewerActivity2, list2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        List list3 = (List) obj;
        LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
        BaseViewerActivity baseViewerActivity3 = this.this$0;
        this.L$0 = list3;
        this.label = 2;
        Object objE = loadFileDataUtil.e(baseViewerActivity3, this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        list = list3;
        obj = objE;
        alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(((Number) obj).intValue());
        fd.b.f11340n = false;
        this.$dialog.u0();
        if (!list.isEmpty()) {
            if (f.a(this.this$0.P, fd.b.t("UXJWbShyA2NJYyZl", "Z879wfHH"))) {
                MainActivity.a aVar2 = MainActivity.L;
                BaseViewerActivity baseViewerActivity4 = this.this$0;
                aVar2.getClass();
                MainActivity.a.a(baseViewerActivity4);
            } else {
                this.this$0.d0();
                this.this$0.finish();
            }
            this.this$0.A.postDelayed(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.viewer.b
                @Override // java.lang.Runnable
                public final void run() {
                    final Activity activity = defpackage.c.f4814j;
                    if (activity != null) {
                        String strT = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80Xy9pbg==", "sln10Ej6");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                        l.d(activity, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.BaseViewerActivity$onFileRecycleConfirm$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                RecycleBinActivity.a.a(activity, 2);
                            }
                        });
                    }
                }
            }, 300L);
        } else {
            l.c(this.this$0);
        }
        return eh.d.f10775a;
    }
}
