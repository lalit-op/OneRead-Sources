package ci;

import j8.s;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PushbackInputStream f5169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f5170b;
    public char[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ei.g f5172e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ae.b f5175h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5171c = new s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CRC32 f5173f = new CRC32();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5174g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5176i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5177j = false;

    public k(h hVar, char[] cArr, ae.b bVar) {
        if (bVar.f270b < 512) {
            throw new IllegalArgumentException("Buffer size cannot be less than 512 bytes");
        }
        this.f5169a = new PushbackInputStream(hVar, bVar.f270b);
        this.d = cArr;
        this.f5175h = bVar;
    }

    public final void a() throws IOException {
        boolean z10;
        long jF;
        long jF2;
        c cVar = this.f5170b;
        PushbackInputStream pushbackInputStream = this.f5169a;
        cVar.b(pushbackInputStream);
        this.f5170b.a(pushbackInputStream);
        ei.g gVar = this.f5172e;
        boolean z11 = false;
        if (gVar.f10791o && !this.f5174g) {
            List<ei.e> list = gVar.f10795s;
            if (list != null) {
                Iterator<ei.e> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    } else if (it.next().f10802c == HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            s sVar = this.f5171c;
            sVar.getClass();
            byte[] bArr = new byte[4];
            rb.a.c0(pushbackInputStream, bArr);
            long jH = ((w2.e) sVar.f12972b).h(0, bArr);
            if (jH == HeaderSignature.EXTRA_DATA_RECORD.getValue()) {
                rb.a.c0(pushbackInputStream, bArr);
                jH = ((w2.e) sVar.f12972b).h(0, bArr);
            }
            if (z10) {
                w2.e eVar = (w2.e) sVar.f12972b;
                byte[] bArr2 = (byte[]) eVar.f17470c;
                w2.e.d(pushbackInputStream, bArr2, bArr2.length);
                jF = eVar.h(0, (byte[]) eVar.f17470c);
                w2.e eVar2 = (w2.e) sVar.f12972b;
                byte[] bArr3 = (byte[]) eVar2.f17470c;
                w2.e.d(pushbackInputStream, bArr3, bArr3.length);
                jF2 = eVar2.h(0, (byte[]) eVar2.f17470c);
            } else {
                jF = ((w2.e) sVar.f12972b).f(pushbackInputStream);
                jF2 = ((w2.e) sVar.f12972b).f(pushbackInputStream);
            }
            ei.g gVar2 = this.f5172e;
            gVar2.f10784h = jF;
            gVar2.f10785i = jF2;
            gVar2.f10783g = jH;
        }
        ei.g gVar3 = this.f5172e;
        EncryptionMethod encryptionMethod = gVar3.f10790n;
        EncryptionMethod encryptionMethod2 = EncryptionMethod.AES;
        CRC32 crc32 = this.f5173f;
        if ((encryptionMethod == encryptionMethod2 && gVar3.f10793q.d.equals(AesVersion.TWO)) || this.f5172e.f10783g == crc32.getValue()) {
            this.f5172e = null;
            crc32.reset();
            this.f5177j = true;
            return;
        }
        ZipException.Type type = ZipException.Type.CHECKSUM_MISMATCH;
        ei.g gVar4 = this.f5172e;
        if (gVar4.f10789m && EncryptionMethod.ZIP_STANDARD.equals(gVar4.f10790n)) {
            z11 = true;
        }
        if (z11) {
            type = ZipException.Type.WRONG_PASSWORD;
        }
        throw new ZipException("Reached end of entry, but crc verification failed for " + this.f5172e.f10788l, type);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (this.f5176i) {
            throw new IOException("Stream closed");
        }
        return !this.f5177j ? 1 : 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f5176i) {
            return;
        }
        c cVar = this.f5170b;
        if (cVar != null) {
            cVar.close();
        }
        this.f5176i = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f5176i) {
            throw new IOException("Stream closed");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Negative read length");
        }
        boolean z10 = false;
        if (i11 == 0) {
            return 0;
        }
        if (this.f5172e == null) {
            return -1;
        }
        try {
            int i12 = this.f5170b.read(bArr, i10, i11);
            if (i12 == -1) {
                a();
            } else {
                this.f5173f.update(bArr, i10, i12);
            }
            return i12;
        } catch (IOException e4) {
            ei.g gVar = this.f5172e;
            if (gVar.f10789m && EncryptionMethod.ZIP_STANDARD.equals(gVar.f10790n)) {
                z10 = true;
            }
            if (z10) {
                throw new ZipException(e4.getMessage(), e4.getCause(), ZipException.Type.WRONG_PASSWORD);
            }
            throw e4;
        }
    }
}
