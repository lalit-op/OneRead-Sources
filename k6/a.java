package k6;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f6.a.InterfaceC0111a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.model.layer.a f13336a;

    public a(com.airbnb.lottie.model.layer.a aVar) {
        this.f13336a = aVar;
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        com.airbnb.lottie.model.layer.a aVar = this.f13336a;
        boolean z10 = aVar.f5301p.k() == 1.0f;
        if (z10 != aVar.f5306v) {
            aVar.f5306v = z10;
            aVar.f5298m.invalidateSelf();
        }
    }
}
