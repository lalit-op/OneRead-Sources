package rd;

import com.google.android.exoplayer2.j0;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import java.util.concurrent.ScheduledExecutorService;
import qd.o;
import qd.s;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements qd.f, ka.l.a {
    public /* synthetic */ l() {
    }

    public /* synthetic */ l(u8.b.a aVar, j0 j0Var, w8.g gVar) {
    }

    @Override // qd.f
    public Object g(s sVar) {
        o<ScheduledExecutorService> oVar = ExecutorsRegistrar.f8389a;
        return UiExecutor.INSTANCE;
    }

    @Override // ka.l.a
    public void invoke(Object obj) {
        u8.b bVar = (u8.b) obj;
        bVar.r();
        bVar.p();
        bVar.w();
    }
}
