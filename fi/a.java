package fi;

import a.j;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import ei.k;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends g<T> {
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char[] f11373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n6.c f11374f;

    public a(k kVar, char[] cArr, n6.c cVar, g.a aVar) {
        super(aVar);
        this.d = kVar;
        this.f11373e = cArr;
        this.f11374f = cVar;
    }

    public static ZipParameters g(ZipParameters zipParameters, File file, ProgressMonitor progressMonitor) throws IOException {
        ZipParameters zipParameters2 = new ZipParameters(zipParameters);
        long jX = rb.a.x(file.lastModified());
        if (jX > 0) {
            zipParameters2.f14902j = jX;
        }
        if (file.isDirectory()) {
            zipParameters2.f14903k = 0L;
        } else {
            zipParameters2.f14903k = file.length();
        }
        zipParameters2.f14904l = false;
        long jLastModified = file.lastModified();
        if (jLastModified > 0) {
            zipParameters2.f14902j = jLastModified;
        }
        if (!rb.a.N(zipParameters.f14901i)) {
            zipParameters2.f14901i = gi.b.d(file, zipParameters);
        }
        if (file.isDirectory()) {
            zipParameters2.f14894a = CompressionMethod.STORE;
            zipParameters2.d = EncryptionMethod.NONE;
            zipParameters2.f14896c = false;
        } else {
            if (zipParameters2.f14896c && zipParameters2.d == EncryptionMethod.ZIP_STANDARD) {
                progressMonitor.getClass();
                if (!file.exists() || !file.canRead()) {
                    throw new ZipException("input file is null or does not exist or cannot read. Cannot calculate CRC for the file");
                }
                byte[] bArr = new byte[16384];
                CRC32 crc32 = new CRC32();
                FileInputStream fileInputStream = new FileInputStream(file);
                while (true) {
                    try {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        crc32.update(bArr, 0, i10);
                        progressMonitor.a(i10);
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                long value = crc32.getValue();
                fileInputStream.close();
                zipParameters2.f14899g = value;
            }
            if (file.length() == 0) {
                zipParameters2.f14894a = CompressionMethod.STORE;
            }
        }
        return zipParameters2;
    }

    public final void f(File file, di.k kVar, ZipParameters zipParameters, di.h hVar) throws IOException {
        String string;
        ZipParameters zipParameters2 = new ZipParameters(zipParameters);
        String str = zipParameters.f14901i;
        String name = file.getName();
        if (str.contains(PackagingURIHelper.FORWARD_SLASH_STRING)) {
            name = str.substring(0, str.lastIndexOf(PackagingURIHelper.FORWARD_SLASH_STRING) + 1) + name;
        }
        zipParameters2.f14901i = name;
        zipParameters2.f14896c = false;
        zipParameters2.f14894a = CompressionMethod.STORE;
        kVar.b(zipParameters2);
        try {
            string = Files.readSymbolicLink(file.toPath()).toString();
        } catch (Error | Exception unused) {
            string = "";
        }
        kVar.write(string.getBytes());
        h(kVar, hVar, file, true);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:41:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x0150  */
    /* JADX WARN: Code duplicated, block: B:46:0x0154  */
    /* JADX WARN: Code duplicated, block: B:48:0x015a  */
    public final void h(di.k kVar, di.h hVar, File file, boolean z10) throws IOException {
        byte[] bArrC;
        n6.c cVar;
        k kVar2;
        boolean z11;
        di.h hVar2;
        long jB;
        long j10;
        w2.e eVar;
        byte[] bArr;
        int i10;
        String parent;
        String strF;
        String string;
        StringBuilder sbK;
        String str;
        ei.f fVarA = kVar.a();
        try {
            if (Files.isSymbolicLink(file.toPath()) || file.exists()) {
                Path path = file.toPath();
                if (gi.b.j()) {
                    bArrC = gi.b.e(path);
                } else if (gi.b.g() || gi.b.i()) {
                    bArrC = gi.b.c(path);
                }
                if (!z10) {
                    bArrC[3] = (byte) (bArrC[3] & (-33));
                }
                fVarA.f10806w = bArrC;
                cVar = this.f11374f;
                cVar.getClass();
                kVar2 = this.d;
                if (kVar2 != null) {
                    throw new ZipException("invalid input parameters, cannot update local file header");
                }
                if (fVarA.f10805v != hVar.d) {
                    parent = kVar2.f10828h.getParent();
                    strF = gi.b.f(kVar2.f10828h.getName());
                    if (parent != null) {
                        StringBuilder sbH = a.a.h(parent);
                        sbH.append(System.getProperty("file.separator"));
                        string = sbH.toString();
                    } else {
                        string = "";
                    }
                    if (fVarA.f10805v < 9) {
                        sbK = a.a.k(string, strF);
                        str = ".z0";
                    } else {
                        sbK = a.a.k(string, strF);
                        str = ".z";
                    }
                    sbK.append(str);
                    z11 = true;
                    sbK.append(fVarA.f10805v + 1);
                    hVar2 = new di.h(new File(sbK.toString()));
                } else {
                    z11 = false;
                    hVar2 = hVar;
                }
                jB = hVar2.b();
                hVar2.f10421a.seek(fVarA.x + 14);
                w2.e eVar2 = (w2.e) cVar.f14795a;
                byte[] bArr2 = (byte[]) cVar.f14796b;
                long j11 = fVarA.f10783g;
                eVar2.getClass();
                w2.e.o(bArr2, j11);
                hVar2.write((byte[]) cVar.f14796b, 0, 4);
                j10 = fVarA.f10785i;
                eVar = (w2.e) cVar.f14795a;
                bArr = (byte[]) cVar.f14796b;
                if (j10 >= 4294967295L) {
                    eVar.getClass();
                    w2.e.o(bArr, 4294967295L);
                    hVar2.write((byte[]) cVar.f14796b, 0, 4);
                    hVar2.write((byte[]) cVar.f14796b, 0, 4);
                    i10 = fVarA.f10786j + 4 + 2 + 2;
                    if (hVar2.f10421a.skipBytes(i10) == i10) {
                        throw new ZipException(j.h("Unable to skip ", i10, " bytes to update LFH"));
                    }
                    ((w2.e) cVar.f14795a).n(hVar2, fVarA.f10785i);
                    ((w2.e) cVar.f14795a).n(hVar2, fVarA.f10784h);
                } else {
                    long j12 = fVarA.f10784h;
                    eVar.getClass();
                    w2.e.o(bArr, j12);
                    hVar2.write((byte[]) cVar.f14796b, 0, 4);
                    w2.e eVar3 = (w2.e) cVar.f14795a;
                    byte[] bArr3 = (byte[]) cVar.f14796b;
                    long j13 = fVarA.f10785i;
                    eVar3.getClass();
                    w2.e.o(bArr3, j13);
                    hVar2.write((byte[]) cVar.f14796b, 0, 4);
                }
                if (z11) {
                    hVar2.close();
                } else {
                    hVar.f10421a.seek(jB);
                }
            }
            bArrC = new byte[4];
        } catch (NoSuchMethodError unused) {
            bArrC = new byte[4];
        }
        if (!z10) {
            bArrC[3] = (byte) (bArrC[3] & (-33));
        }
        fVarA.f10806w = bArrC;
        cVar = this.f11374f;
        cVar.getClass();
        kVar2 = this.d;
        if (kVar2 != null) {
            throw new ZipException("invalid input parameters, cannot update local file header");
        }
        if (fVarA.f10805v != hVar.d) {
            parent = kVar2.f10828h.getParent();
            strF = gi.b.f(kVar2.f10828h.getName());
            if (parent != null) {
                StringBuilder sbH2 = a.a.h(parent);
                sbH2.append(System.getProperty("file.separator"));
                string = sbH2.toString();
            } else {
                string = "";
            }
            if (fVarA.f10805v < 9) {
                sbK = a.a.k(string, strF);
                str = ".z0";
            } else {
                sbK = a.a.k(string, strF);
                str = ".z";
            }
            sbK.append(str);
            z11 = true;
            sbK.append(fVarA.f10805v + 1);
            hVar2 = new di.h(new File(sbK.toString()));
        } else {
            z11 = false;
            hVar2 = hVar;
        }
        jB = hVar2.b();
        hVar2.f10421a.seek(fVarA.x + 14);
        w2.e eVar4 = (w2.e) cVar.f14795a;
        byte[] bArr4 = (byte[]) cVar.f14796b;
        long j14 = fVarA.f10783g;
        eVar4.getClass();
        w2.e.o(bArr4, j14);
        hVar2.write((byte[]) cVar.f14796b, 0, 4);
        j10 = fVarA.f10785i;
        eVar = (w2.e) cVar.f14795a;
        bArr = (byte[]) cVar.f14796b;
        if (j10 >= 4294967295L) {
            eVar.getClass();
            w2.e.o(bArr, 4294967295L);
            hVar2.write((byte[]) cVar.f14796b, 0, 4);
            hVar2.write((byte[]) cVar.f14796b, 0, 4);
            i10 = fVarA.f10786j + 4 + 2 + 2;
            if (hVar2.f10421a.skipBytes(i10) == i10) {
                throw new ZipException(j.h("Unable to skip ", i10, " bytes to update LFH"));
            }
            ((w2.e) cVar.f14795a).n(hVar2, fVarA.f10785i);
            ((w2.e) cVar.f14795a).n(hVar2, fVarA.f10784h);
        } else {
            long j15 = fVarA.f10784h;
            eVar.getClass();
            w2.e.o(bArr, j15);
            hVar2.write((byte[]) cVar.f14796b, 0, 4);
            w2.e eVar5 = (w2.e) cVar.f14795a;
            byte[] bArr5 = (byte[]) cVar.f14796b;
            long j16 = fVarA.f10785i;
            eVar5.getClass();
            w2.e.o(bArr5, j16);
            hVar2.write((byte[]) cVar.f14796b, 0, 4);
        }
        if (z11) {
            hVar2.close();
        } else {
            hVar.f10421a.seek(jB);
        }
    }
}
