package i2;

/* JADX INFO: loaded from: classes.dex */
public class i extends a {
    public d d = new d(10);

    public void a(h hVar) {
        this.d.a(hVar);
    }

    public g b(int i10) {
        return this.d.d(0);
    }

    public g c(long j10) {
        return this.d.c(j10);
    }

    @Override // i2.a, i2.g
    public final void dispose() {
        super.dispose();
        d dVar = this.d;
        if (dVar != null) {
            dVar.b();
            this.d = null;
        }
    }

    @Override // i2.a, i2.g
    public String getText() {
        int i10 = this.d.f12275a;
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(this.d.d(i11).getText());
        }
        return sb2.toString();
    }
}
