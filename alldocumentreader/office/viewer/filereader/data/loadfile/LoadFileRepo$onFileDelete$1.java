package alldocumentreader.office.viewer.filereader.data.loadfile;

import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo$onFileDelete$1", f = "LoadFileRepo.kt", l = {541, 546}, m = "invokeSuspend")
public final class LoadFileRepo$onFileDelete$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$onFileDelete$1(n0 n0Var, LoadFileRepo loadFileRepo, String str, kotlin.coroutines.c<? super LoadFileRepo$onFileDelete$1> cVar) {
        super(2, cVar);
        this.$tempJob = n0Var;
        this.this$0 = loadFileRepo;
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LoadFileRepo$onFileDelete$1(this.$tempJob, this.this$0, this.$filePath, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LoadFileRepo$onFileDelete$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        boolean z10 = true;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    rb.a.n0(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgaGlfdhdrCSdEdyR0DCAub0JvOHQ9bmU=", "jvngO1xl"));
                    }
                    rb.a.n0(obj);
                }
                return d.f10775a;
            }
            rb.a.n0(obj);
            n0 n0Var = this.$tempJob;
            if (n0Var != null) {
                this.label = 1;
                if (n0Var.m(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (this.this$0.B(this.$filePath) == null) {
                z10 = false;
            }
            if (z10) {
                a0.a.v(b.t("RWEcYxkgKmVcIA==", "8j2hqNKO") + this.$filePath);
                LoadFileRepo loadFileRepo = this.this$0;
                this.label = 2;
                if (loadFileRepo.n(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                a0.a.v(b.t("BWEaYw0gPmU8IBZvJyAGZVZkEnUzZCx0KiA=", "Ol5IBZSQ") + this.$filePath);
            }
        } catch (Throwable th2) {
            b.P(b.t("CGY/bwJkMg==", "RdEJoJNy"), th2);
        }
        return d.f10775a;
    }
}
