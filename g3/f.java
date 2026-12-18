package g3;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f11445c;

    public f(int[] iArr, int i10) {
        super(i10);
        this.f11445c = iArr;
    }

    @Override // g3.c
    public final c b(int i10, e eVar, int i11) {
        return new f(eVar.h(i11), i10);
    }

    public final String toString() {
        return "UNDEFINED TAG: " + this.f11437a + " length: " + this.f11445c.length;
    }
}
