package di;

import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b<a> {

    public static class a implements ai.d {
        @Override // ai.d
        public final int b(int i10, int i11, byte[] bArr) {
            return i11;
        }
    }

    public f(j jVar, ZipParameters zipParameters) {
        super(jVar, zipParameters, null);
    }

    @Override // di.b
    public final ai.d b(ZipParameters zipParameters, char[] cArr) {
        return new a();
    }
}
