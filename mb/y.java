package mb;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f14559a;

    public y(z zVar) {
        this.f14559a = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.api.a.e eVar = this.f14559a.f14560a.f14456b;
        eVar.disconnect(eVar.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
