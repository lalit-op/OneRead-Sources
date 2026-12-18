package fi;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import ci.l;
import ei.j;
import ei.k;
import j8.s;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T> extends g<T> {
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final fd.b f11375e;

    public b(k kVar, fd.b bVar, g.a aVar) {
        super(aVar);
        this.d = kVar;
        this.f11375e = bVar;
    }

    @Override // fi.g
    public final ProgressMonitor.Task d() {
        return ProgressMonitor.Task.EXTRACT_ENTRY;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:215:0x0449  */
    public final void f(ci.k kVar, ei.f fVar, String str, ProgressMonitor progressMonitor, byte[] bArr) throws Exception {
        List<ei.e> listEmptyList;
        ei.a aVarB;
        j jVarE;
        int saltLength;
        long j10;
        ci.b lVar;
        ei.g gVar;
        String strH = str;
        byte[] bArr2 = fVar.f10806w;
        if ((bArr2 == null || bArr2.length < 4) ? false : rb.a.L(bArr2[3], 5)) {
            this.f11375e.getClass();
        }
        String str2 = gi.c.f11650a;
        if (!strH.endsWith(str2)) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, str2);
        }
        String str3 = fVar.f10788l;
        if (rb.a.N(null)) {
            str3 = null;
        }
        File file = new File(alldocumentreader.office.viewer.filereader.utils.d.d(strH, str2, str3));
        file.getAbsolutePath();
        progressMonitor.getClass();
        if (!file.getCanonicalPath().startsWith(new File(strH).getCanonicalPath() + File.separator)) {
            throw new ZipException("illegal file name that breaks out of the target directory: " + fVar.f10788l);
        }
        if (rb.a.L(fVar.d[0], 6)) {
            throw new ZipException(alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("Entry with name "), fVar.f10788l, " is encrypted with Strong Encryption. Zip4j does not support Strong Encryption, as this is patented."));
        }
        PushbackInputStream pushbackInputStream = kVar.f5169a;
        ae.b bVar = kVar.f5175h;
        Charset charset = (Charset) bVar.f269a;
        s sVar = kVar.f5171c;
        sVar.getClass();
        ei.g gVar2 = new ei.g();
        byte[] bArr3 = new byte[4];
        int iF = ((w2.e) sVar.f12972b).f(pushbackInputStream);
        if (iF == HeaderSignature.TEMPORARY_SPANNING_MARKER.getValue()) {
            iF = ((w2.e) sVar.f12972b).f(pushbackInputStream);
        }
        long j11 = iF;
        HeaderSignature headerSignature = HeaderSignature.LOCAL_FILE_HEADER;
        long j12 = -1;
        if (j11 != headerSignature.getValue()) {
            gVar2 = null;
        } else {
            gVar2.f12388b = headerSignature;
            gVar2.f10780c = ((w2.e) sVar.f12972b).k(pushbackInputStream);
            byte[] bArr4 = new byte[2];
            if (rb.a.c0(pushbackInputStream, bArr4) != 2) {
                throw new ZipException("Could not read enough bytes for generalPurposeFlags");
            }
            gVar2.f10789m = rb.a.L(bArr4[0], 0);
            gVar2.f10791o = rb.a.L(bArr4[0], 3);
            gVar2.f10794r = rb.a.L(bArr4[1], 3);
            gVar2.d = (byte[]) bArr4.clone();
            gVar2.f10781e = CompressionMethod.getCompressionMethodFromCode(((w2.e) sVar.f12972b).k(pushbackInputStream));
            gVar2.f10782f = ((w2.e) sVar.f12972b).f(pushbackInputStream);
            rb.a.c0(pushbackInputStream, bArr3);
            gVar2.f10783g = ((w2.e) sVar.f12972b).h(0, bArr3);
            w2.e eVar = (w2.e) sVar.f12972b;
            Arrays.fill((byte[]) eVar.f17470c, (byte) 0);
            w2.e.d(pushbackInputStream, (byte[]) eVar.f17470c, 4);
            gVar2.f10784h = eVar.h(0, (byte[]) eVar.f17470c);
            w2.e eVar2 = (w2.e) sVar.f12972b;
            Arrays.fill((byte[]) eVar2.f17470c, (byte) 0);
            w2.e.d(pushbackInputStream, (byte[]) eVar2.f17470c, 4);
            gVar2.f10785i = eVar2.h(0, (byte[]) eVar2.f17470c);
            int iK = ((w2.e) sVar.f12972b).k(pushbackInputStream);
            gVar2.f10786j = iK;
            gVar2.f10787k = ((w2.e) sVar.f12972b).k(pushbackInputStream);
            if (iK > 0) {
                byte[] bArr5 = new byte[iK];
                rb.a.c0(pushbackInputStream, bArr5);
                String strS = fd.b.s(bArr5, gVar2.f10794r, charset);
                gVar2.f10788l = strS;
                gVar2.t = strS.endsWith(PackagingURIHelper.FORWARD_SLASH_STRING) || strS.endsWith("\\");
                listEmptyList = null;
            } else {
                listEmptyList = null;
                gVar2.f10788l = null;
            }
            int i10 = gVar2.f10787k;
            if (i10 > 0) {
                if (i10 >= 4) {
                    byte[] bArr6 = new byte[i10];
                    rb.a.c0(pushbackInputStream, bArr6);
                    try {
                        listEmptyList = sVar.a(i10, bArr6);
                    } catch (Exception unused) {
                        listEmptyList = Collections.emptyList();
                    }
                } else if (i10 > 0) {
                    pushbackInputStream.skip(i10);
                }
                gVar2.f10795s = listEmptyList;
            }
            w2.e eVar3 = (w2.e) sVar.f12972b;
            List<ei.e> list = gVar2.f10795s;
            if (list != null && list.size() > 0 && (jVarE = s.e(gVar2.f10795s, eVar3, gVar2.f10785i, gVar2.f10784h, 0L, 0)) != null) {
                gVar2.f10792p = jVarE;
                long j13 = jVarE.d;
                if (j13 != -1) {
                    gVar2.f10785i = j13;
                }
                long j14 = jVarE.f10819c;
                if (j14 != -1) {
                    gVar2.f10784h = j14;
                }
            }
            w2.e eVar4 = (w2.e) sVar.f12972b;
            List<ei.e> list2 = gVar2.f10795s;
            if (list2 != null && list2.size() > 0 && (aVarB = s.b(gVar2.f10795s, eVar4)) != null) {
                gVar2.f10793q = aVarB;
                gVar2.f10790n = EncryptionMethod.AES;
            }
            if (gVar2.f10789m && gVar2.f10790n != EncryptionMethod.AES) {
                gVar2.f10790n = rb.a.L(gVar2.d[0], 6) ? EncryptionMethod.ZIP_STANDARD_VARIANT_STRONG : EncryptionMethod.ZIP_STANDARD;
            }
        }
        kVar.f5172e = gVar2;
        if (gVar2 == null) {
            gVar = null;
        } else {
            String str4 = gVar2.f10788l;
            if (!(str4.endsWith(PackagingURIHelper.FORWARD_SLASH_STRING) || str4.endsWith("\\")) && gVar2.f10781e == CompressionMethod.STORE && gVar2.f10785i < 0) {
                throw new IOException(alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("Invalid local file header for: "), gVar2.f10788l, ". Uncompressed size has to be set for entry of compression type store which is not a directory"));
            }
            kVar.f5173f.reset();
            ei.g gVar3 = kVar.f5172e;
            gVar3.f10783g = fVar.f10783g;
            gVar3.f10784h = fVar.f10784h;
            gVar3.f10785i = fVar.f10785i;
            gVar3.t = fVar.t;
            kVar.f5174g = true;
            if (rb.a.C(gVar3).equals(CompressionMethod.STORE)) {
                j10 = gVar3.f10785i;
            } else {
                if (!gVar3.f10791o || kVar.f5174g) {
                    long j15 = gVar3.f10784h;
                    if (gVar3.f10789m) {
                        saltLength = 12;
                        if (gVar3.f10790n.equals(EncryptionMethod.AES)) {
                            saltLength = 12 + gVar3.f10793q.f10778f.getSaltLength();
                        } else if (!gVar3.f10790n.equals(EncryptionMethod.ZIP_STANDARD)) {
                            saltLength = 0;
                        }
                    } else {
                        saltLength = 0;
                    }
                    j12 = j15 - ((long) saltLength);
                }
                j10 = j12;
            }
            ci.j jVar = new ci.j(pushbackInputStream, j10);
            boolean z10 = gVar3.f10789m;
            int i11 = bVar.f270b;
            if (z10) {
                EncryptionMethod encryptionMethod = gVar3.f10790n;
                if (encryptionMethod == EncryptionMethod.AES) {
                    lVar = new ci.a(jVar, gVar3, kVar.d, i11);
                } else {
                    if (encryptionMethod != EncryptionMethod.ZIP_STANDARD) {
                        throw new ZipException(String.format("Entry [%s] Strong Encryption not supported", gVar3.f10788l), ZipException.Type.UNSUPPORTED_ENCRYPTION);
                    }
                    lVar = new l(jVar, gVar3, kVar.d, i11);
                }
            } else {
                lVar = new ci.e(jVar, gVar3, kVar.d, i11);
            }
            kVar.f5170b = rb.a.C(gVar3) == CompressionMethod.DEFLATE ? new ci.d(lVar, i11) : new ci.i(lVar);
            kVar.f5177j = false;
            gVar = kVar.f5172e;
        }
        if (gVar == null) {
            throw new ZipException("Could not read corresponding local file header for file header: " + fVar.f10788l);
        }
        if (!fVar.f10788l.equals(gVar.f10788l)) {
            throw new ZipException("File header and local file header mismatch");
        }
        if (!fVar.t) {
            byte[] bArr7 = fVar.f10806w;
            if ((bArr7 == null || bArr7.length < 4) ? false : rb.a.L(bArr7[3], 5)) {
                int i12 = (int) fVar.f10785i;
                byte[] bArr8 = new byte[i12];
                if (kVar.read(bArr8, 0, i12) != i12) {
                    throw new ZipException("Could not read complete entry");
                }
                progressMonitor.a(i12);
                String str5 = new String(bArr8);
                if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                    throw new ZipException("Could not create parent directories");
                }
                try {
                    Files.createSymbolicLink(file.toPath(), Paths.get(str5, new String[0]), new FileAttribute[0]);
                } catch (NoSuchMethodError unused2) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(str5.getBytes());
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                }
            } else {
                if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                    throw new ZipException("Unable to create parent directories: " + file.getParentFile());
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    while (true) {
                        try {
                            int i13 = kVar.read(bArr, 0, bArr.length);
                            if (i13 == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, i13);
                            progressMonitor.a(i13);
                            e();
                        } catch (Throwable th4) {
                            try {
                                fileOutputStream2.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    fileOutputStream2.close();
                } catch (Exception e4) {
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e4;
                }
            }
        } else if (!file.exists() && !file.mkdirs()) {
            throw new ZipException("Could not create directory: " + file);
        }
        try {
            Path path = file.toPath();
            gi.b.m(path, fVar.f10806w);
            long j16 = fVar.f10782f;
            if (j16 <= 0 || !Files.exists(path, new LinkOption[0])) {
                return;
            }
            try {
                Files.setLastModifiedTime(path, FileTime.fromMillis(rb.a.w(j16)));
            } catch (Exception unused3) {
            }
        } catch (NoSuchMethodError unused4) {
            file.setLastModified(rb.a.w(fVar.f10782f));
        }
    }
}
