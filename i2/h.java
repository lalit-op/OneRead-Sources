package i2;

/* JADX INFO: loaded from: classes.dex */
public class h extends a {
    public String d;

    public h(String str) {
        this.d = str;
    }

    public final void a(String str) {
        this.d = str;
        this.f12265b = this.f12264a + ((long) str.length());
    }

    @Override // i2.a, i2.g
    public void dispose() {
        super.dispose();
        this.d = null;
    }

    @Override // i2.a, i2.g
    public String getText() {
        return this.d;
    }

    @Override // i2.a, i2.g
    public final short getType() {
        return (short) 1;
    }
}
