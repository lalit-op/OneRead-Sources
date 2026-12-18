package ci;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends b<ai.e> {
    public l(j jVar, ei.g gVar, char[] cArr, int i10) {
        super(jVar, gVar, cArr, i10);
    }

    @Override // ci.b
    public final ai.c b(ei.g gVar, char[] cArr) throws IOException {
        long j10 = gVar.f10783g;
        long j11 = gVar.f10782f;
        byte[] bArr = new byte[12];
        h(bArr);
        return new ai.e(j10, j11, bArr, cArr);
    }
}
