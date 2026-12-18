package lb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Callable f13918e;

    public /* synthetic */ d0(n nVar) {
        super(false, null, null);
        this.f13918e = nVar;
    }

    @Override // lb.e0
    public final String a() {
        try {
            return (String) this.f13918e.call();
        } catch (Exception e4) {
            throw new RuntimeException(e4);
        }
    }
}
