package i2;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {
    public d d = new d(10);

    public final void a(a aVar) {
        this.d.a(aVar);
    }

    public final g b(long j10) {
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
    public final String getText() {
        int i10 = this.d.f12275a;
        String string = "";
        for (int i11 = 0; i11 < i10; i11++) {
            StringBuilder sbH = a.a.h(string);
            sbH.append(this.d.d(i11).getText());
            string = sbH.toString();
        }
        return string;
    }

    @Override // i2.a, i2.g
    public final short getType() {
        return (short) 0;
    }
}
