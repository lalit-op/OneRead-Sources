package le;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;
import qd.r;
import qd.s;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements qd.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f13961b;

    public /* synthetic */ d(r rVar, int i10) {
        this.f13960a = i10;
        this.f13961b = rVar;
    }

    @Override // qd.f
    public final Object g(s sVar) {
        int i10 = this.f13960a;
        r rVar = this.f13961b;
        switch (i10) {
            case 0:
                return new e((Context) sVar.a(Context.class), ((fd.e) sVar.a(fd.e.class)).c(), sVar.h(f.class), sVar.d(se.g.class), (Executor) sVar.b(rVar));
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(rVar, sVar);
        }
    }
}
