package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import android.app.Activity;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$onFileRecycleConfirm$1", f = "RecentSelectActivity.kt", l = {251, 252}, m = "invokeSuspend")
public final class RecentSelectActivity$onFileRecycleConfirm$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ List<e0.d> $deleteFileModelList;
    final /* synthetic */ alldocumentreader.office.viewer.filereader.pages.dialog.i $dialog;
    Object L$0;
    int label;
    final /* synthetic */ RecentSelectActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSelectActivity$onFileRecycleConfirm$1(RecentSelectActivity recentSelectActivity, List<e0.d> list, alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, kotlin.coroutines.c<? super RecentSelectActivity$onFileRecycleConfirm$1> cVar) {
        super(2, cVar);
        this.this$0 = recentSelectActivity;
        this.$deleteFileModelList = list;
        this.$dialog = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecentSelectActivity$onFileRecycleConfirm$1(this.this$0, this.$deleteFileModelList, this.$dialog, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((RecentSelectActivity$onFileRecycleConfirm$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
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
                    throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggFGkFdjVrASdSdwd0DSA5byJvDXQ6bmU=", "3kZdAX0Q"));
                }
                list = (List) this.L$0;
                rb.a.n0(obj);
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(((Number) obj).intValue());
            fd.b.f11340n = false;
            this.$dialog.u0();
            if (!list.isEmpty()) {
                this.this$0.finish();
                this.this$0.f587z.postDelayed(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.pages.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Activity activity = defpackage.c.f4814j;
                        if (activity != null) {
                            String strT = fd.b.t("AmkhZTtkKGxVdChfMG8kZTlzPm81XxFpbg==", "CZldzBpu");
                            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                            n.l.d(activity, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$onFileRecycleConfirm$1$1$1$1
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
        RecentSelectActivity recentSelectActivity = this.this$0;
        List<e0.d> list2 = this.$deleteFileModelList;
        this.label = 1;
        obj = alldocumentreader.office.viewer.filereader.utils.e.h(recentSelectActivity, list2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        List list3 = (List) obj;
        LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
        RecentSelectActivity recentSelectActivity2 = this.this$0;
        this.L$0 = list3;
        this.label = 2;
        Object objE = loadFileDataUtil.e(recentSelectActivity2, this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        list = list3;
        obj = objE;
        alldocumentreader.office.viewer.filereader.data.b.x.a(this.this$0).n(((Number) obj).intValue());
        fd.b.f11340n = false;
        this.$dialog.u0();
        if (!list.isEmpty()) {
            this.this$0.finish();
            this.this$0.f587z.postDelayed(new Runnable() { // from class: alldocumentreader.office.viewer.filereader.pages.q
                @Override // java.lang.Runnable
                public final void run() {
                    final Activity activity = defpackage.c.f4814j;
                    if (activity != null) {
                        String strT = fd.b.t("AmkhZTtkKGxVdChfMG8kZTlzPm81XxFpbg==", "CZldzBpu");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                        n.l.d(activity, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$onFileRecycleConfirm$1$1$1$1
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
            n.l.c(this.this$0);
        }
        return eh.d.f10775a;
    }
}
