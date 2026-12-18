package i2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f12266c = new b();

    @Override // i2.g
    public void dispose() {
        e eVar = this.f12266c;
        if (eVar != null) {
            b bVar = (b) eVar;
            bVar.f12268b = null;
            bVar.f12269c = null;
            this.f12266c = null;
        }
    }

    @Override // i2.g
    public String getText() {
        return null;
    }

    @Override // i2.g
    public short getType() {
        return (short) -1;
    }

    public final String toString() {
        return "[" + this.f12264a + ", " + this.f12265b + "]：" + getText();
    }
}
