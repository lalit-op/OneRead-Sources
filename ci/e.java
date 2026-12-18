package ci;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends b {

    public static class a implements ai.c {
        @Override // ai.c
        public final int a(int i10, int i11, byte[] bArr) {
            return i11;
        }
    }

    public e(j jVar, ei.g gVar, char[] cArr, int i10) {
        super(jVar, gVar, cArr, i10);
    }

    @Override // ci.b
    public final ai.c b(ei.g gVar, char[] cArr) {
        return new a();
    }
}
