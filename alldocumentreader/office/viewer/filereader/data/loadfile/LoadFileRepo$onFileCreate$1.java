package alldocumentreader.office.viewer.filereader.data.loadfile;

import eh.d;
import fd.b;
import gh.c;
import java.io.File;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo$onFileCreate$1", f = "LoadFileRepo.kt", l = {453, 459}, m = "invokeSuspend")
public final class LoadFileRepo$onFileCreate$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$onFileCreate$1(n0 n0Var, String str, LoadFileRepo loadFileRepo, kotlin.coroutines.c<? super LoadFileRepo$onFileCreate$1> cVar) {
        super(2, cVar);
        this.$tempJob = n0Var;
        this.$filePath = str;
        this.this$0 = loadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LoadFileRepo$onFileCreate$1(this.$tempJob, this.$filePath, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LoadFileRepo$onFileCreate$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    rb.a.n0(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException(b.t("UGEFbBl0NyAXci9zJm1UJ3piEmYfclMgYWkFdilrHScTdwB0USA7b0JvP3Q6bmU=", "uL3i9Xvf"));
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
            File file = new File(this.$filePath);
            if (file.isFile() && file.exists()) {
                if (this.this$0.x(file) != null) {
                    LoadFileRepo loadFileRepo = this.this$0;
                    this.label = 2;
                    if (loadFileRepo.n(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return d.f10775a;
            }
            return d.f10775a;
        } catch (Throwable th2) {
            b.P(b.t("HmYcbwNjMg==", "j0D8l8GK"), th2);
        }
    }
}
