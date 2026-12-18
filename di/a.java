package di;

import java.io.IOException;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b<ai.b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f10413c;
    public int d;

    public a(j jVar, ZipParameters zipParameters, char[] cArr) {
        super(jVar, zipParameters, cArr);
        this.f10413c = new byte[16];
        this.d = 0;
    }

    @Override // di.b
    public final void a() throws IOException {
        int i10 = this.d;
        if (i10 != 0) {
            super.write(this.f10413c, 0, i10);
            this.d = 0;
        }
        byte[] bArr = new byte[10];
        System.arraycopy(((ai.b) this.f10415b).f286b.a(), 0, bArr, 0, 10);
        j jVar = this.f10414a;
        jVar.getClass();
        jVar.write(bArr, 0, 10);
        super.a();
    }

    @Override // di.b
    public final ai.d b(ZipParameters zipParameters, char[] cArr) throws IOException {
        ai.b bVar = new ai.b(cArr, zipParameters.f14897e);
        byte[] bArr = bVar.f293j;
        j jVar = this.f10414a;
        jVar.getClass();
        jVar.write(bArr, 0, bArr.length);
        byte[] bArr2 = bVar.f292i;
        jVar.getClass();
        jVar.write(bArr2, 0, bArr2.length);
        return bVar;
    }

    @Override // di.b, java.io.OutputStream
    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // di.b, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // di.b, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.d;
        int i14 = 16 - i13;
        byte[] bArr2 = this.f10413c;
        if (i11 < i14) {
            System.arraycopy(bArr, i10, bArr2, i13, i11);
            this.d += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i13, 16 - i13);
        super.write(bArr2, 0, bArr2.length);
        int i15 = 16 - this.d;
        int i16 = i11 - i15;
        this.d = 0;
        if (i16 != 0 && (i12 = i16 % 16) != 0) {
            System.arraycopy(bArr, (i16 + i15) - i12, bArr2, 0, i12);
            this.d = i12;
            i16 -= i12;
        }
        super.write(bArr, i15, i16);
    }
}
