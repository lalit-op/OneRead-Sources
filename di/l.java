package di;

import java.io.IOException;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends b<a5.l> {
    public l(j jVar, ZipParameters zipParameters, char[] cArr) {
        super(jVar, zipParameters, cArr);
    }

    @Override // di.b
    public final ai.d b(ZipParameters zipParameters, char[] cArr) throws IOException {
        a5.l lVar = new a5.l(cArr, zipParameters.f14904l ? (rb.a.x(zipParameters.f14902j) & 65535) << 16 : zipParameters.f14899g);
        byte[] bArr = (byte[]) lVar.f129b;
        j jVar = this.f10414a;
        jVar.getClass();
        jVar.write(bArr, 0, bArr.length);
        return lVar;
    }

    @Override // di.b, java.io.OutputStream
    public final void write(int i10) throws IOException {
        super.write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // di.b, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        super.write(bArr, i10, i11);
    }

    @Override // di.b, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        super.write(bArr, 0, bArr.length);
    }
}
