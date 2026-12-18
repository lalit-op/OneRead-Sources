package wa;

/* JADX INFO: loaded from: classes.dex */
public final class v3 extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oa.b f17808a;

    public v3(oa.b bVar) {
        this.f17808a = bVar;
    }

    @Override // wa.a0
    public final void zzc() {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdClicked();
        }
    }

    @Override // wa.a0
    public final void zzd() {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdClosed();
        }
    }

    @Override // wa.a0
    public final void zze(int i10) {
    }

    @Override // wa.a0
    public final void zzf(r2 r2Var) {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdFailedToLoad(r2Var.t());
        }
    }

    @Override // wa.a0
    public final void zzg() {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdImpression();
        }
    }

    @Override // wa.a0
    public final void zzh() {
    }

    @Override // wa.a0
    public final void zzi() {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdLoaded();
        }
    }

    @Override // wa.a0
    public final void zzj() {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdOpened();
        }
    }

    @Override // wa.a0
    public final void zzk() {
        oa.b bVar = this.f17808a;
        if (bVar != null) {
            bVar.onAdSwipeGestureClicked();
        }
    }
}
