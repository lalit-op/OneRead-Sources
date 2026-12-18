package wa;

/* JADX INFO: loaded from: classes.dex */
public final class v extends a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oa.i f17806a;

    public v(oa.i iVar) {
        this.f17806a = iVar;
    }

    @Override // wa.b1
    public final void zzb() {
        oa.i iVar = this.f17806a;
        if (iVar != null) {
            iVar.onAdClicked();
        }
    }

    @Override // wa.b1
    public final void zzc() {
        oa.i iVar = this.f17806a;
        if (iVar != null) {
            iVar.onAdDismissedFullScreenContent();
        }
    }

    @Override // wa.b1
    public final void zzd(r2 r2Var) {
        oa.i iVar = this.f17806a;
        if (iVar != null) {
            iVar.onAdFailedToShowFullScreenContent(r2Var.s());
        }
    }

    @Override // wa.b1
    public final void zze() {
        oa.i iVar = this.f17806a;
        if (iVar != null) {
            iVar.onAdImpression();
        }
    }

    @Override // wa.b1
    public final void zzf() {
        oa.i iVar = this.f17806a;
        if (iVar != null) {
            iVar.onAdShowedFullScreenContent();
        }
    }
}
