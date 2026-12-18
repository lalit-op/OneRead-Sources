package di;

import java.io.IOException;
import java.util.zip.Deflater;
import net.lingala.zip4j.model.enums.CompressionLevel;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f10419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Deflater f10420c;

    public e(b bVar, CompressionLevel compressionLevel, int i10) {
        super(bVar);
        this.f10420c = new Deflater(compressionLevel.getLevel(), true);
        this.f10419b = new byte[i10];
    }

    @Override // di.c
    public final void a() throws IOException {
        Deflater deflater = this.f10420c;
        if (!deflater.finished()) {
            deflater.finish();
            while (!deflater.finished()) {
                byte[] bArr = this.f10419b;
                int iDeflate = deflater.deflate(bArr, 0, bArr.length);
                if (iDeflate > 0) {
                    super.write(bArr, 0, iDeflate);
                }
            }
        }
        deflater.end();
        super.a();
    }

    @Override // di.c, java.io.OutputStream
    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // di.c, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // di.c, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        Deflater deflater = this.f10420c;
        deflater.setInput(bArr, i10, i11);
        while (!deflater.needsInput()) {
            byte[] bArr2 = this.f10419b;
            int iDeflate = deflater.deflate(bArr2, 0, bArr2.length);
            if (iDeflate > 0) {
                super.write(bArr2, 0, iDeflate);
            }
        }
    }
}
