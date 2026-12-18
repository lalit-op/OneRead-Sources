package i2;

/* JADX INFO: loaded from: classes.dex */
public class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f12277a;

    @Override // i2.f
    public g a(long j10) {
        return null;
    }

    @Override // i2.f
    public final String b(long j10, long j11) {
        if (j11 - j10 == 0 || (j10 & (-1152921504606846976L)) != ((-1152921504606846976L) & j11)) {
            return "";
        }
        g gVarG = g(j10);
        String text = gVarG.getText();
        a aVar = (a) gVarG;
        long j12 = aVar.f12264a;
        String strSubstring = text.substring((int) (j10 - j12), (int) (j11 >= aVar.f12265b ? text.length() : j11 - j12));
        long j13 = aVar.f12265b;
        while (j13 < j11) {
            g gVarG2 = g(j13);
            String text2 = gVarG2.getText();
            a aVar2 = (a) gVarG2;
            String strSubstring2 = text2.substring(0, (int) (j11 >= aVar2.f12265b ? text2.length() : j11 - aVar2.f12264a));
            j13 = aVar2.f12265b;
            strSubstring = strSubstring2;
        }
        return strSubstring;
    }

    @Override // i2.f
    public void c(g gVar, long j10) {
        this.f12277a.a((a) gVar);
    }

    @Override // i2.f
    public g d(int i10) {
        return this.f12277a.d.d(i10);
    }

    @Override // i2.f
    public void dispose() {
        k kVar = this.f12277a;
        if (kVar != null) {
            kVar.dispose();
            this.f12277a = null;
        }
    }

    @Override // i2.f
    public final long e() {
        return k() + 0;
    }

    @Override // i2.f
    public int f(long j10) {
        return this.f12277a.d.f12275a;
    }

    @Override // i2.f
    public final g g(long j10) {
        g gVarI = i(j10);
        if (gVarI != null) {
            return ((i) gVarI).c(j10);
        }
        return null;
    }

    @Override // i2.f
    public void h(k kVar) {
        this.f12277a = kVar;
    }

    @Override // i2.f
    public g i(long j10) {
        return this.f12277a.d.c(j10);
    }

    @Override // i2.f
    public g j() {
        return this.f12277a;
    }

    public long k() {
        k kVar = this.f12277a;
        return kVar.f12265b - kVar.f12264a;
    }
}
