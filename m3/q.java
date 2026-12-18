package m3;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j2.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j2.e f14340p;

    public q(i2.g gVar) {
        this.f12659a = gVar;
    }

    @Override // j2.a, j2.e
    public final void dispose() {
        super.dispose();
        this.f14340p = null;
    }

    @Override // j2.a, j2.e
    public final androidx.appcompat.widget.wps.system.g getControl() {
        j2.e eVar = this.f14340p;
        if (eVar != null) {
            return eVar.getControl();
        }
        return null;
    }

    @Override // j2.a, j2.e
    public final i2.f getDocument() {
        j2.e eVar = this.f14340p;
        if (eVar != null) {
            return eVar.getDocument();
        }
        return null;
    }

    @Override // j2.e
    public final short getType() {
        return (short) 12;
    }

    @Override // j2.a, j2.e
    public final g2.d k() {
        j2.e eVar = this.f14340p;
        if (eVar != null) {
            return eVar.k();
        }
        return null;
    }
}
