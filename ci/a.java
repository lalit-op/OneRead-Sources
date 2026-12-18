package ci;

import java.io.IOException;
import java.io.PushbackInputStream;
import java.util.Arrays;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b<ai.a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f5140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f5141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5147m;

    public a(j jVar, ei.g gVar, char[] cArr, int i10) {
        super(jVar, gVar, cArr, i10);
        this.f5140f = new byte[1];
        this.f5141g = new byte[16];
        this.f5142h = 0;
        this.f5143i = 0;
        this.f5144j = 0;
        this.f5145k = 0;
        this.f5146l = 0;
        this.f5147m = 0;
    }

    @Override // ci.b
    public final void a(PushbackInputStream pushbackInputStream) throws IOException {
        byte[] bArr = new byte[10];
        if (rb.a.c0(pushbackInputStream, bArr) != 10) {
            throw new ZipException("Invalid AES Mac bytes. Could not read sufficient data");
        }
        ei.g gVar = this.f5151e;
        if (gVar.f10791o && CompressionMethod.DEFLATE.equals(rb.a.C(gVar))) {
            return;
        }
        byte[] bArr2 = new byte[10];
        System.arraycopy(((ai.a) this.f5149b).f282b.a(), 0, bArr2, 0, 10);
        if (!Arrays.equals(bArr, bArr2)) {
            throw new IOException("Reached end of data for this entry, but aes verification failed");
        }
    }

    @Override // ci.b
    public final ai.c b(ei.g gVar, char[] cArr) throws IOException {
        ei.a aVar = gVar.f10793q;
        if (aVar == null) {
            throw new IOException("invalid aes extra data record");
        }
        byte[] bArr = new byte[aVar.f10778f.getSaltLength()];
        h(bArr);
        byte[] bArr2 = new byte[2];
        h(bArr2);
        return new ai.a(aVar, bArr, bArr2, cArr);
    }

    public final void m(int i10, byte[] bArr) {
        int i11 = this.f5144j;
        int i12 = this.f5143i;
        if (i11 >= i12) {
            i11 = i12;
        }
        this.f5147m = i11;
        System.arraycopy(this.f5141g, this.f5142h, bArr, i10, i11);
        int i13 = this.f5147m;
        int i14 = this.f5142h + i13;
        this.f5142h = i14;
        if (i14 >= 15) {
            this.f5142h = 15;
        }
        int i15 = this.f5143i - i13;
        this.f5143i = i15;
        if (i15 <= 0) {
            this.f5143i = 0;
        }
        this.f5146l += i13;
        this.f5144j -= i13;
        this.f5145k += i13;
    }

    @Override // ci.b, java.io.InputStream
    public final int read() {
        byte[] bArr = this.f5140f;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // ci.b, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // ci.b, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        this.f5144j = i11;
        this.f5145k = i10;
        this.f5146l = 0;
        if (this.f5143i != 0) {
            m(i10, bArr);
            int i12 = this.f5146l;
            if (i12 == i11) {
                return i12;
            }
        }
        if (this.f5144j < 16) {
            byte[] bArr2 = this.f5141g;
            int i13 = super.read(bArr2, 0, bArr2.length);
            this.f5142h = 0;
            if (i13 == -1) {
                this.f5143i = 0;
                int i14 = this.f5146l;
                if (i14 > 0) {
                    return i14;
                }
                return -1;
            }
            this.f5143i = i13;
            m(this.f5145k, bArr);
            int i15 = this.f5146l;
            if (i15 == i11) {
                return i15;
            }
        }
        int i16 = this.f5145k;
        int i17 = this.f5144j;
        int i18 = super.read(bArr, i16, i17 - (i17 % 16));
        if (i18 != -1) {
            return i18 + this.f5146l;
        }
        int i19 = this.f5146l;
        if (i19 > 0) {
            return i19;
        }
        return -1;
    }
}
