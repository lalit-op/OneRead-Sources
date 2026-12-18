package sg;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements cd.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f16087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f16088b;

    public d(g gVar, a aVar) {
        this.f16088b = gVar;
        this.f16087a = aVar;
    }

    @Override // cd.g
    public final void onConsentFormLoadSuccess(cd.b bVar) {
        this.f16088b.f16092b = bVar;
        a aVar = this.f16087a;
        if (aVar != null) {
            aVar.b();
        }
    }
}
