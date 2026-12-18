package wa;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oa.s.a f17792a;

    public s3(oa.s.a aVar) {
        this.f17792a = aVar;
    }

    @Override // wa.k2
    public final void zze() {
        this.f17792a.onVideoEnd();
    }

    @Override // wa.k2
    public final void zzf(boolean z10) {
        this.f17792a.onVideoMute(z10);
    }

    @Override // wa.k2
    public final void zzg() {
        this.f17792a.onVideoPause();
    }

    @Override // wa.k2
    public final void zzh() {
        this.f17792a.onVideoPlay();
    }

    @Override // wa.k2
    public final void zzi() {
        this.f17792a.onVideoStart();
    }
}
