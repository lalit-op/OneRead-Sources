package alldocumentreader.office.viewer.filereader.data.loadfile;

import androidx.appcompat.app.b.DBDataRepo;
import eh.d;
import fd.b;
import gh.c;
import java.io.File;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo$onFileChanged$1", f = "LoadFileRepo.kt", l = {579, 599}, m = "invokeSuspend")
public final class LoadFileRepo$onFileChanged$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$onFileChanged$1(n0 n0Var, String str, LoadFileRepo loadFileRepo, kotlin.coroutines.c<? super LoadFileRepo$onFileChanged$1> cVar) {
        super(2, cVar);
        this.$tempJob = n0Var;
        this.$filePath = str;
        this.this$0 = loadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LoadFileRepo$onFileChanged$1(this.$tempJob, this.$filePath, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LoadFileRepo$onFileChanged$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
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
                        throw new IllegalStateException(b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggHmlbdj1rLidSdwd0DSA5byJvDXQ6bmU=", "95RKwz49"));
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
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            File file = new File(this.$filePath);
            if (file.isFile() && file.exists()) {
                List<e0.d> list = this.this$0.f407i;
                f.e(list, b.t("FGkCZShvPmU8TBFzdA==", "gY4qe5OX"));
                LoadFileRepo loadFileRepo = this.this$0;
                synchronized (list) {
                    int size = loadFileRepo.f407i.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (i11 < loadFileRepo.f407i.size() && loadFileRepo.f407i.get(i11) != null && f.a(loadFileRepo.f407i.get(i11).f10476g, file.getPath())) {
                            e0.d dVarA = e0.d.a.a(file);
                            e0.d dVar = loadFileRepo.f407i.get(i11);
                            dVar.a(dVarA);
                            DBDataRepo.a aVar = DBDataRepo.f1654l;
                            DBDataRepo dBDataRepoA = aVar.a(loadFileRepo.f406h);
                            b.t("K2VdZBxwU2FEZQxpP2V8bz5lbA==", "jxE8I7lK");
                            dVar.f10472b = dBDataRepoA.j(dVar);
                            dVar.f10473c = aVar.a(loadFileRepo.f406h).l(dVar);
                            ref$BooleanRef.element = true;
                            a0.a.v(b.t("BWEaYw1pNGdwdQhkMnQNIA==", "QBFXZr1a") + dVar);
                            break;
                        }
                    }
                    d dVar2 = d.f10775a;
                }
                if (ref$BooleanRef.element) {
                    LoadFileRepo loadFileRepo2 = this.this$0;
                    this.label = 2;
                    if (loadFileRepo2.n(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return d.f10775a;
            }
            return d.f10775a;
        } catch (Throwable th2) {
            b.P(b.t("IWY/byd1Mg==", "mvMMA7q6"), th2);
        }
    }
}
