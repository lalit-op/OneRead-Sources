package di;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.headers.VersionMadeBy;
import net.lingala.zip4j.headers.VersionNeededToExtract;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f10430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ei.k f10431c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ei.f f10432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ei.g f10433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a0.a f10434g = new a0.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n6.c f10435h = new n6.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CRC32 f10436i = new CRC32();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w2.e f10437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ae.b f10439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10441n;

    public k(h hVar, char[] cArr, ae.b bVar, ei.k kVar) {
        w2.e eVar = new w2.e();
        this.f10437j = eVar;
        this.f10438k = 0L;
        this.f10441n = true;
        if (bVar.f270b < 512) {
            throw new IllegalArgumentException("Buffer size cannot be less than 512 bytes");
        }
        d dVar = new d(hVar);
        this.f10429a = dVar;
        this.f10430b = cArr;
        this.f10439l = bVar;
        kVar = kVar == null ? new ei.k() : kVar;
        if (dVar.h()) {
            kVar.f10826f = true;
            kVar.f10827g = dVar.h() ? ((h) dVar.f10417a).f10422b : 0L;
        }
        this.f10431c = kVar;
        this.f10440m = false;
        if (dVar.h()) {
            eVar.m(dVar, (int) HeaderSignature.SPLIT_ZIP.getValue());
        }
    }

    public final ei.f a() throws IOException {
        this.d.a();
        long j10 = this.d.f10416a.f10414a.f10426a;
        ei.f fVar = this.f10432e;
        fVar.f10784h = j10;
        ei.g gVar = this.f10433f;
        gVar.f10784h = j10;
        long j11 = this.f10438k;
        fVar.f10785i = j11;
        gVar.f10785i = j11;
        boolean zEquals = !(fVar.f10789m && fVar.f10790n.equals(EncryptionMethod.AES)) ? true : fVar.f10793q.d.equals(AesVersion.ONE);
        CRC32 crc32 = this.f10436i;
        if (zEquals) {
            this.f10432e.f10783g = crc32.getValue();
            this.f10433f.f10783g = crc32.getValue();
        }
        ei.k kVar = this.f10431c;
        kVar.f10822a.add(this.f10433f);
        ((List) kVar.f10823b.f16148b).add(this.f10432e);
        ei.g gVar2 = this.f10433f;
        if (gVar2.f10791o) {
            n6.c cVar = this.f10435h;
            cVar.getClass();
            d dVar = this.f10429a;
            if (dVar == null) {
                throw new ZipException("input parameters is null, cannot write extended local header");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ((w2.e) cVar.f14795a).m(byteArrayOutputStream, (int) HeaderSignature.EXTRA_DATA_RECORD.getValue());
                w2.e eVar = (w2.e) cVar.f14795a;
                byte[] bArr = (byte[]) cVar.f14796b;
                long j12 = gVar2.f10783g;
                eVar.getClass();
                w2.e.o(bArr, j12);
                byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                if (gVar2.f10808u) {
                    ((w2.e) cVar.f14795a).n(byteArrayOutputStream, gVar2.f10784h);
                    ((w2.e) cVar.f14795a).n(byteArrayOutputStream, gVar2.f10785i);
                } else {
                    w2.e eVar2 = (w2.e) cVar.f14795a;
                    byte[] bArr2 = (byte[]) cVar.f14796b;
                    long j13 = gVar2.f10784h;
                    eVar2.getClass();
                    w2.e.o(bArr2, j13);
                    byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                    w2.e eVar3 = (w2.e) cVar.f14795a;
                    byte[] bArr3 = (byte[]) cVar.f14796b;
                    long j14 = gVar2.f10785i;
                    eVar3.getClass();
                    w2.e.o(bArr3, j14);
                    byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                }
                dVar.write(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        this.f10438k = 0L;
        crc32.reset();
        this.d.close();
        this.f10441n = true;
        return this.f10432e;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02f0 A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0319 A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0353 A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0363  */
    /* JADX WARN: Code duplicated, block: B:148:0x0366  */
    /* JADX WARN: Code duplicated, block: B:151:0x036b A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0377 A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x037c A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03a9 A[Catch: all -> 0x0472, TryCatch #0 {all -> 0x0472, blocks: (B:131:0x0278, B:133:0x02e0, B:140:0x02f0, B:142:0x0349, B:144:0x0353, B:145:0x0359, B:149:0x0367, B:151:0x036b, B:152:0x036d, B:154:0x0377, B:156:0x037c, B:157:0x03a5, B:159:0x03a9, B:160:0x03f5, B:141:0x0319), top: B:198:0x0278 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0408  */
    /* JADX WARN: Code duplicated, block: B:164:0x040e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0432  */
    /* JADX WARN: Code duplicated, block: B:178:0x043c  */
    public final void b(ZipParameters zipParameters) throws IOException {
        CompressionMethod compressionMethod;
        boolean z10;
        int i10;
        byte[] bArrY;
        int i11;
        ei.a aVar;
        j jVar;
        char[] cArr;
        b lVar;
        b fVar;
        c iVar;
        int i12;
        int i13;
        int i14;
        CompressionMethod compressionMethod2 = zipParameters.f14894a;
        CompressionMethod compressionMethod3 = CompressionMethod.STORE;
        if (compressionMethod2 == compressionMethod3 && zipParameters.f14903k < 0 && !gi.b.k(zipParameters.f14901i) && zipParameters.f14904l) {
            throw new IllegalArgumentException("uncompressed size should be set for zip entries of compression type store");
        }
        ZipParameters zipParameters2 = new ZipParameters(zipParameters);
        if (gi.b.k(zipParameters.f14901i)) {
            zipParameters2.f14904l = false;
            zipParameters2.f14894a = compressionMethod3;
            zipParameters2.f14896c = false;
        }
        a0.a aVar2 = this.f10434g;
        d dVar = this.f10429a;
        boolean zH = dVar.h();
        int iA = dVar.a();
        ae.b bVar = this.f10439l;
        Charset charset = (Charset) bVar.f269a;
        aVar2.getClass();
        ei.f fVar2 = new ei.f();
        fVar2.f12388b = HeaderSignature.CENTRAL_DIRECTORY;
        byte[] bArr = {VersionMadeBy.SPECIFICATION_VERSION.getCode(), VersionMadeBy.UNIX.getCode()};
        if (gi.b.j() && !zipParameters2.f14909q) {
            bArr[1] = VersionMadeBy.WINDOWS.getCode();
        }
        this.f10437j.getClass();
        fVar2.f10804u = w2.e.j(0, bArr);
        VersionNeededToExtract versionNeededToExtract = VersionNeededToExtract.DEFAULT;
        CompressionMethod compressionMethod4 = zipParameters2.f14894a;
        CompressionMethod compressionMethod5 = CompressionMethod.DEFLATE;
        if (compressionMethod4 == compressionMethod5) {
            versionNeededToExtract = VersionNeededToExtract.DEFLATE_COMPRESSED;
        }
        VersionNeededToExtract versionNeededToExtract2 = zipParameters2.f14903k > 4294967295L ? VersionNeededToExtract.ZIP_64_FORMAT : versionNeededToExtract;
        if (zipParameters2.f14896c && zipParameters2.d.equals(EncryptionMethod.AES)) {
            versionNeededToExtract2 = VersionNeededToExtract.AES_ENCRYPTED;
        }
        fVar2.f10780c = versionNeededToExtract2.getCode();
        if (zipParameters2.f14896c && zipParameters2.d == EncryptionMethod.AES) {
            fVar2.f10781e = CompressionMethod.AES_INTERNAL_ONLY;
            ei.a aVar3 = new ei.a();
            AesVersion aesVersion = zipParameters2.f14898f;
            if (aesVersion != null) {
                aVar3.d = aesVersion;
            }
            AesKeyStrength aesKeyStrength = zipParameters2.f14897e;
            AesKeyStrength aesKeyStrength2 = AesKeyStrength.KEY_STRENGTH_128;
            if (aesKeyStrength != aesKeyStrength2 && aesKeyStrength != (aesKeyStrength2 = AesKeyStrength.KEY_STRENGTH_192) && aesKeyStrength != (aesKeyStrength2 = AesKeyStrength.KEY_STRENGTH_256)) {
                throw new ZipException("invalid AES key strength");
            }
            aVar3.f10778f = aesKeyStrength2;
            aVar3.f10779g = zipParameters2.f14894a;
            fVar2.f10793q = aVar3;
            fVar2.f10787k += 11;
        } else {
            fVar2.f10781e = zipParameters2.f14894a;
        }
        if (zipParameters2.f14896c) {
            EncryptionMethod encryptionMethod = zipParameters2.d;
            if (encryptionMethod == null || encryptionMethod == EncryptionMethod.NONE) {
                throw new ZipException("Encryption method has to be set when encryptFiles flag is set in zip parameters");
            }
            fVar2.f10789m = true;
            fVar2.f10790n = encryptionMethod;
        }
        String str = zipParameters2.f14901i;
        if (!rb.a.N(str)) {
            throw new ZipException("fileNameInZip is null or empty");
        }
        fVar2.f10788l = str;
        fVar2.f10786j = fd.b.y(str, charset).length;
        if (!zH) {
            iA = 0;
        }
        fVar2.f10805v = iA;
        long jCurrentTimeMillis = zipParameters2.f14902j;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        fVar2.f10782f = rb.a.x(jCurrentTimeMillis);
        boolean zK = gi.b.k(str);
        fVar2.t = zK;
        byte[] bArr2 = new byte[4];
        if (gi.b.i() || gi.b.g()) {
            if (zK) {
                System.arraycopy(gi.b.f11649b, 0, bArr2, 0, 4);
            } else {
                System.arraycopy(gi.b.f11648a, 0, bArr2, 0, 4);
            }
        } else if (gi.b.j() && zK) {
            bArr2[0] = (byte) (bArr2[0] | 16);
        }
        fVar2.f10806w = bArr2;
        fVar2.f10785i = (zipParameters2.f14904l && zipParameters2.f14903k == -1) ? 0L : zipParameters2.f14903k;
        if (zipParameters2.f14896c && zipParameters2.d == EncryptionMethod.ZIP_STANDARD) {
            fVar2.f10783g = zipParameters2.f14899g;
        }
        byte[] bArr3 = new byte[2];
        byte b10 = fVar2.f10789m ? (byte) 1 : (byte) 0;
        boolean zEquals = compressionMethod5.equals(zipParameters2.f14894a);
        CompressionLevel compressionLevel = zipParameters2.f14895b;
        if (zEquals) {
            if (CompressionLevel.NORMAL.equals(compressionLevel)) {
                i14 = b10 & (-3);
            } else if (CompressionLevel.MAXIMUM.equals(compressionLevel)) {
                i14 = b10 | 2;
            } else {
                if (CompressionLevel.FAST.equals(compressionLevel)) {
                    i12 = b10 & (-3);
                } else if (CompressionLevel.FASTEST.equals(compressionLevel) || CompressionLevel.ULTRA.equals(compressionLevel)) {
                    i12 = b10 | 2;
                }
                i13 = ((byte) i12) | 4;
                b10 = (byte) i13;
            }
            i13 = ((byte) i14) & (-5);
            b10 = (byte) i13;
        }
        if (zipParameters2.f14904l) {
            b10 = (byte) (b10 | 8);
        }
        bArr3[0] = b10;
        if (charset == null || gi.c.f11651b.equals(charset)) {
            bArr3[1] = (byte) (bArr3[1] | 8);
        }
        fVar2.d = bArr3;
        fVar2.f10791o = zipParameters2.f14904l;
        fVar2.f10807y = zipParameters2.f14907o;
        this.f10432e = fVar2;
        OutputStream outputStream = dVar.f10417a;
        fVar2.x = outputStream instanceof h ? ((h) outputStream).b() : dVar.f10418b;
        ei.f fVar3 = this.f10432e;
        ei.g gVar = new ei.g();
        gVar.f12388b = HeaderSignature.LOCAL_FILE_HEADER;
        gVar.f10780c = fVar3.f10780c;
        gVar.f10781e = fVar3.f10781e;
        gVar.f10782f = fVar3.f10782f;
        gVar.f10785i = fVar3.f10785i;
        gVar.f10786j = fVar3.f10786j;
        gVar.f10788l = fVar3.f10788l;
        gVar.f10789m = fVar3.f10789m;
        gVar.f10790n = fVar3.f10790n;
        gVar.f10793q = fVar3.f10793q;
        gVar.f10783g = fVar3.f10783g;
        gVar.f10784h = fVar3.f10784h;
        gVar.d = (byte[]) fVar3.d.clone();
        gVar.f10791o = fVar3.f10791o;
        gVar.f10787k = fVar3.f10787k;
        this.f10433f = gVar;
        ei.k kVar = this.f10431c;
        Charset charset2 = (Charset) bVar.f269a;
        n6.c cVar = this.f10435h;
        cVar.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ((w2.e) cVar.f14795a).m(byteArrayOutputStream, (int) ((HeaderSignature) gVar.f12388b).getValue());
            ((w2.e) cVar.f14795a).p(byteArrayOutputStream, gVar.f10780c);
            byteArrayOutputStream.write(gVar.d);
            ((w2.e) cVar.f14795a).p(byteArrayOutputStream, gVar.f10781e.getCode());
            w2.e eVar = (w2.e) cVar.f14795a;
            byte[] bArr4 = (byte[]) cVar.f14796b;
            long j10 = gVar.f10782f;
            eVar.getClass();
            w2.e.o(bArr4, j10);
            byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
            w2.e eVar2 = (w2.e) cVar.f14795a;
            byte[] bArr5 = (byte[]) cVar.f14796b;
            long j11 = gVar.f10783g;
            eVar2.getClass();
            w2.e.o(bArr5, j11);
            byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
            long j12 = gVar.f10784h;
            if (j12 < 4294967295L) {
                compressionMethod = compressionMethod5;
                if (gVar.f10785i < 4294967295L) {
                    z10 = false;
                }
                if (z10) {
                    w2.e eVar3 = (w2.e) cVar.f14795a;
                    byte[] bArr6 = (byte[]) cVar.f14796b;
                    eVar3.getClass();
                    w2.e.o(bArr6, 4294967295L);
                    byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                    byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                    kVar.f10829i = true;
                    gVar.f10808u = true;
                    i10 = 0;
                } else {
                    w2.e eVar4 = (w2.e) cVar.f14795a;
                    byte[] bArr7 = (byte[]) cVar.f14796b;
                    eVar4.getClass();
                    w2.e.o(bArr7, j12);
                    byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                    w2.e eVar5 = (w2.e) cVar.f14795a;
                    byte[] bArr8 = (byte[]) cVar.f14796b;
                    long j13 = gVar.f10785i;
                    eVar5.getClass();
                    w2.e.o(bArr8, j13);
                    i10 = 0;
                    byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                    gVar.f10808u = false;
                }
                bArrY = new byte[i10];
                if (rb.a.N(gVar.f10788l)) {
                    bArrY = fd.b.y(gVar.f10788l, charset2);
                }
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, bArrY.length);
                if (z10) {
                    i11 = 20;
                } else {
                    i11 = 0;
                }
                if (gVar.f10793q != null) {
                    i11 += 11;
                }
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, i11);
                if (bArrY.length > 0) {
                    byteArrayOutputStream.write(bArrY);
                }
                if (z10) {
                    ((w2.e) cVar.f14795a).p(byteArrayOutputStream, (int) HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                    ((w2.e) cVar.f14795a).p(byteArrayOutputStream, 16);
                    ((w2.e) cVar.f14795a).n(byteArrayOutputStream, gVar.f10785i);
                    ((w2.e) cVar.f14795a).n(byteArrayOutputStream, gVar.f10784h);
                }
                aVar = gVar.f10793q;
                if (aVar != null) {
                    ((w2.e) cVar.f14795a).p(byteArrayOutputStream, (int) ((HeaderSignature) aVar.f12388b).getValue());
                    ((w2.e) cVar.f14795a).p(byteArrayOutputStream, aVar.f10776c);
                    ((w2.e) cVar.f14795a).p(byteArrayOutputStream, aVar.d.getVersionNumber());
                    byteArrayOutputStream.write(aVar.f10777e.getBytes());
                    byteArrayOutputStream.write(new byte[]{(byte) aVar.f10778f.getRawCode()});
                    ((w2.e) cVar.f14795a).p(byteArrayOutputStream, aVar.f10779g.getCode());
                }
                dVar.write(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
                jVar = new j(dVar);
                if (!zipParameters2.f14896c) {
                    cArr = this.f10430b;
                    if (cArr != null || cArr.length == 0) {
                        throw new ZipException("password not set");
                    }
                    EncryptionMethod encryptionMethod2 = zipParameters2.d;
                    if (encryptionMethod2 == EncryptionMethod.AES) {
                        lVar = new a(jVar, zipParameters2, cArr);
                    } else {
                        if (encryptionMethod2 != EncryptionMethod.ZIP_STANDARD) {
                            EncryptionMethod encryptionMethod3 = EncryptionMethod.ZIP_STANDARD_VARIANT_STRONG;
                            if (encryptionMethod2 != encryptionMethod3) {
                                throw new ZipException("Invalid encryption method");
                            }
                            throw new ZipException(encryptionMethod3 + " encryption method is not supported");
                        }
                        lVar = new l(jVar, zipParameters2, cArr);
                    }
                    fVar = lVar;
                } else {
                    fVar = new f(jVar, zipParameters2);
                }
                if (zipParameters2.f14894a == compressionMethod) {
                    iVar = new e(fVar, compressionLevel, bVar.f270b);
                } else {
                    iVar = new i(fVar);
                }
                this.d = iVar;
                this.f10441n = false;
            }
            compressionMethod = compressionMethod5;
            z10 = true;
            if (z10) {
                w2.e eVar6 = (w2.e) cVar.f14795a;
                byte[] bArr9 = (byte[]) cVar.f14796b;
                eVar6.getClass();
                w2.e.o(bArr9, 4294967295L);
                byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                kVar.f10829i = true;
                gVar.f10808u = true;
                i10 = 0;
            } else {
                w2.e eVar7 = (w2.e) cVar.f14795a;
                byte[] bArr10 = (byte[]) cVar.f14796b;
                eVar7.getClass();
                w2.e.o(bArr10, j12);
                byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                w2.e eVar8 = (w2.e) cVar.f14795a;
                byte[] bArr11 = (byte[]) cVar.f14796b;
                long j14 = gVar.f10785i;
                eVar8.getClass();
                w2.e.o(bArr11, j14);
                i10 = 0;
                byteArrayOutputStream.write((byte[]) cVar.f14796b, 0, 4);
                gVar.f10808u = false;
            }
            bArrY = new byte[i10];
            if (rb.a.N(gVar.f10788l)) {
                bArrY = fd.b.y(gVar.f10788l, charset2);
            }
            ((w2.e) cVar.f14795a).p(byteArrayOutputStream, bArrY.length);
            if (z10) {
                i11 = 20;
            } else {
                i11 = 0;
            }
            if (gVar.f10793q != null) {
                i11 += 11;
            }
            ((w2.e) cVar.f14795a).p(byteArrayOutputStream, i11);
            if (bArrY.length > 0) {
                byteArrayOutputStream.write(bArrY);
            }
            if (z10) {
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, (int) HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, 16);
                ((w2.e) cVar.f14795a).n(byteArrayOutputStream, gVar.f10785i);
                ((w2.e) cVar.f14795a).n(byteArrayOutputStream, gVar.f10784h);
            }
            aVar = gVar.f10793q;
            if (aVar != null) {
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, (int) ((HeaderSignature) aVar.f12388b).getValue());
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, aVar.f10776c);
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, aVar.d.getVersionNumber());
                byteArrayOutputStream.write(aVar.f10777e.getBytes());
                byteArrayOutputStream.write(new byte[]{(byte) aVar.f10778f.getRawCode()});
                ((w2.e) cVar.f14795a).p(byteArrayOutputStream, aVar.f10779g.getCode());
            }
            dVar.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
            jVar = new j(dVar);
            if (!zipParameters2.f14896c) {
                cArr = this.f10430b;
                if (cArr != null) {
                }
                throw new ZipException("password not set");
            }
            fVar = new f(jVar, zipParameters2);
            if (zipParameters2.f14894a == compressionMethod) {
                iVar = new e(fVar, compressionLevel, bVar.f270b);
            } else {
                iVar = new i(fVar);
            }
            this.d = iVar;
            this.f10441n = false;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.f10441n) {
            a();
        }
        ei.k kVar = this.f10431c;
        ei.d dVar = kVar.f10824c;
        d dVar2 = this.f10429a;
        OutputStream outputStream = dVar2.f10417a;
        dVar.f10799g = outputStream instanceof h ? ((h) outputStream).b() : dVar2.f10418b;
        this.f10435h.c(kVar, dVar2, (Charset) this.f10439l.f269a);
        dVar2.close();
        this.f10440m = true;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f10440m) {
            throw new IOException("Stream is closed");
        }
        this.f10436i.update(bArr, i10, i11);
        this.d.write(bArr, i10, i11);
        this.f10438k += (long) i11;
    }
}
