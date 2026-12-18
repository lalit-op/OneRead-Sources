package alldocumentreader.office.viewer.filereader.process;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import eh.d;
import gh.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t;
import kotlinx.coroutines.t0;
import lh.l;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$afterDeleteFile$2", f = "ProcessFileUtil.kt", l = {482, 488, 509}, m = "invokeSuspend")
public final class ProcessFileUtil$afterDeleteFile$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ f8.a $activity;
    final /* synthetic */ l<List<e0.d>, d> $callback;
    final /* synthetic */ List<e0.d> $fileModelList;
    final /* synthetic */ boolean $isFinishPage;
    int label;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$afterDeleteFile$2$1, reason: invalid class name */
    @c(c = "alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$afterDeleteFile$2$1", f = "ProcessFileUtil.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
        final /* synthetic */ f8.a $activity;
        final /* synthetic */ List<e0.d> $fileModelList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f8.a aVar, List<e0.d> list, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$activity = aVar;
            this.$fileModelList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.$activity, this.$fileModelList, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggRmkJdj5rBCdSdwd0DSA5byJvDXQ6bmU=", "agQaCypy"));
            }
            rb.a.n0(obj);
            try {
                LoadFileRepo.f404m.a(this.$activity).A(this.$fileModelList);
                DBDataRepo.a aVar = DBDataRepo.f1654l;
                aVar.a(this.$activity).o(this.$fileModelList);
                aVar.a(this.$activity).q(this.$fileModelList);
                aVar.a(this.$activity).r(this.$fileModelList);
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("AmYbYQFmLXgjYQ==", "y9cSdgaR"), th2);
            }
            try {
                Iterator<e0.d> it = this.$fileModelList.iterator();
                while (it.hasNext()) {
                    a0.a.t(this.$activity, it.next().i());
                }
            } catch (Throwable th3) {
                fd.b.P(fd.b.t("FGY4YQBmOmk=", "rUMj2dmK"), th3);
            }
            return d.f10775a;
        }
    }

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$afterDeleteFile$2$2, reason: invalid class name */
    @c(c = "alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$afterDeleteFile$2$2", f = "ProcessFileUtil.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
        final /* synthetic */ f8.a $activity;
        final /* synthetic */ l<List<e0.d>, d> $callback;
        final /* synthetic */ List<e0.d> $fileModelList;
        final /* synthetic */ boolean $isFinishPage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(l<? super List<e0.d>, d> lVar, List<e0.d> list, boolean z10, f8.a aVar, kotlin.coroutines.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$callback = lVar;
            this.$fileModelList = list;
            this.$isFinishPage = z10;
            this.$activity = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass2(this.$callback, this.$fileModelList, this.$isFinishPage, this.$activity, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
            return ((AnonymousClass2) create(tVar, cVar)).invokeSuspend(d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgFmk+djhrNydEdyR0DCAub0JvOHQ9bmU=", "GJNc1PWR"));
            }
            rb.a.n0(obj);
            try {
                this.$callback.invoke(new ArrayList(this.$fileModelList));
                if (this.$isFinishPage) {
                    this.$activity.finish();
                }
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("AmYbYQFmLW0=", "W25Ir9DL"), th2);
            }
            return d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProcessFileUtil$afterDeleteFile$2(f8.a aVar, List<e0.d> list, l<? super List<e0.d>, d> lVar, boolean z10, kotlin.coroutines.c<? super ProcessFileUtil$afterDeleteFile$2> cVar) {
        super(2, cVar);
        this.$activity = aVar;
        this.$fileModelList = list;
        this.$callback = lVar;
        this.$isFinishPage = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ProcessFileUtil$afterDeleteFile$2(this.$activity, this.$fileModelList, this.$callback, this.$isFinishPage, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((ProcessFileUtil$afterDeleteFile$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:7:0x000f, B:11:0x0022, B:27:0x0074, B:12:0x0026, B:20:0x004a, B:22:0x0052, B:24:0x005f, B:15:0x002d, B:17:0x003d), top: B:34:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:7:0x000f, B:11:0x0022, B:27:0x0074, B:12:0x0026, B:20:0x004a, B:22:0x0052, B:24:0x005f, B:15:0x002d, B:17:0x003d), top: B:34:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x008f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.scheduling.a aVar;
        AnonymousClass1 anonymousClass1;
        t0 t0Var;
        AnonymousClass2 anonymousClass2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        boolean zBooleanValue = true;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    rb.a.n0(obj);
                } else if (i10 == 2) {
                    rb.a.n0(obj);
                    kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                    t0Var = i.f13595a;
                    anonymousClass2 = new AnonymousClass2(this.$callback, this.$fileModelList, this.$isFinishPage, this.$activity, null);
                    this.label = 3;
                    if (fd.b.W(t0Var, anonymousClass2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgamkodihrBidEdyR0DCAub0JvOHQ9bmU=", "1NWvMFGc"));
                    }
                    rb.a.n0(obj);
                }
                return d.f10775a;
            }
            rb.a.n0(obj);
            a0.a.f45b0 = true;
            a0.a.f51f0 = true;
            a0.a.f47d0 = true;
            a0.a.f53g0 = true;
            a0.a.f55h0 = true;
            f8.a aVar2 = this.$activity;
            if (aVar2 instanceof BaseSdPermissionActivity2) {
                List<e0.d> list = this.$fileModelList;
                this.label = 1;
                obj = ProcessFileUtil.a((BaseSdPermissionActivity2) aVar2, list, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (!zBooleanValue) {
                this.$callback.invoke(new ArrayList());
                return d.f10775a;
            }
            aVar = a0.f13540b;
            anonymousClass1 = new AnonymousClass1(this.$activity, this.$fileModelList, null);
            this.label = 2;
            if (fd.b.W(aVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
            t0Var = i.f13595a;
            anonymousClass2 = new AnonymousClass2(this.$callback, this.$fileModelList, this.$isFinishPage, this.$activity, null);
            this.label = 3;
            if (fd.b.W(t0Var, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return d.f10775a;
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                this.$callback.invoke(new ArrayList());
                return d.f10775a;
            }
            aVar = a0.f13540b;
            anonymousClass1 = new AnonymousClass1(this.$activity, this.$fileModelList, null);
            this.label = 2;
            if (fd.b.W(aVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            kotlinx.coroutines.scheduling.b bVar3 = a0.f13539a;
            t0Var = i.f13595a;
            anonymousClass2 = new AnonymousClass2(this.$callback, this.$fileModelList, this.$isFinishPage, this.$activity, null);
            this.label = 3;
            if (fd.b.W(t0Var, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return d.f10775a;
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("AmYbYQFmbQ==", "5fFL7FuP"), th2);
        }
    }
}
