package fi;

import i6.k;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends fi.a<a> {

    public static class a extends k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<File> f11376c;
        public final ZipParameters d;

        public a(List<File> list, ZipParameters zipParameters, ae.b bVar) {
            super(bVar, 4);
            this.f11376c = list;
            this.d = zipParameters;
        }
    }

    public e(ei.k kVar, char[] cArr, n6.c cVar, g.a aVar) {
        super(kVar, cArr, cVar, aVar);
    }

    @Override // fi.g
    public final long a(k kVar) throws ZipException {
        a aVar = (a) kVar;
        long length = 0;
        for (File file : aVar.f11376c) {
            if (file.exists()) {
                ZipParameters zipParameters = aVar.d;
                length += (zipParameters.f14896c && zipParameters.d == EncryptionMethod.ZIP_STANDARD) ? file.length() * 2 : file.length();
                String strD = gi.b.d(file, zipParameters);
                ei.k kVar2 = this.d;
                ei.f fVarA = fd.b.A(kVar2, strD);
                if (fVarA != null) {
                    length += kVar2.f10828h.length() - fVarA.f10784h;
                }
            }
        }
        return length;
    }

    @Override // fi.g
    public final void c(Object obj, ProgressMonitor progressMonitor) throws IOException {
        String string;
        a aVar = (a) obj;
        ZipParameters zipParameters = aVar.d;
        if (zipParameters == null) {
            throw new ZipException("cannot validate zip parameters");
        }
        CompressionMethod compressionMethod = zipParameters.f14894a;
        if (compressionMethod != CompressionMethod.STORE && compressionMethod != CompressionMethod.DEFLATE) {
            throw new ZipException("unsupported compression type");
        }
        boolean z10 = zipParameters.f14896c;
        char[] cArr = this.f11373e;
        if (!z10) {
            zipParameters.d = EncryptionMethod.NONE;
        } else {
            if (zipParameters.d == EncryptionMethod.NONE) {
                throw new ZipException("Encryption method has to be set, when encrypt files flag is set");
            }
            if (cArr == null || cArr.length <= 0) {
                throw new ZipException("input password is empty or null");
            }
        }
        ae.b bVar = (ae.b) aVar.f12388b;
        List<File> list = aVar.f11376c;
        for (File file : list) {
            if (gi.b.h(file)) {
                ZipParameters.SymbolicLinkAction symbolicLinkAction = ZipParameters.SymbolicLinkAction.INCLUDE_LINK_AND_LINKED_FILE;
                ZipParameters.SymbolicLinkAction symbolicLinkAction2 = zipParameters.f14908p;
                if (symbolicLinkAction2.equals(symbolicLinkAction) || symbolicLinkAction2.equals(ZipParameters.SymbolicLinkAction.INCLUDE_LINKED_FILE_ONLY)) {
                    if (!file.exists()) {
                        StringBuilder sb2 = new StringBuilder("Symlink target '");
                        try {
                            string = Files.readSymbolicLink(file.toPath()).toString();
                        } catch (Error | Exception unused) {
                            string = "";
                        }
                        sb2.append(string);
                        sb2.append("' does not exist for link '");
                        sb2.append(file);
                        sb2.append("'");
                        throw new ZipException(sb2.toString());
                    }
                }
            } else if (!file.exists()) {
                throw new ZipException("File does not exist: " + file);
            }
        }
        byte[] bArr = new byte[bVar.f270b];
        ArrayList<File> arrayList = new ArrayList(list);
        ei.k kVar = this.d;
        if (kVar.f10828h.exists()) {
            for (File file2 : list) {
                if (!rb.a.N(file2.getName())) {
                    arrayList.remove(file2);
                }
                ei.f fVarA = fd.b.A(kVar, gi.b.d(file2, zipParameters));
                if (fVarA != null) {
                    if (zipParameters.f14905m) {
                        progressMonitor.getClass();
                        new i(kVar, this.f11374f, new g.a(null, progressMonitor)).b(new i.a(Collections.singletonList(fVarA.f10788l), bVar));
                        e();
                    } else {
                        arrayList.remove(file2);
                    }
                }
            }
        }
        di.h hVar = new di.h(kVar.f10828h, kVar.f10827g);
        try {
            if (kVar.f10828h.exists()) {
                hVar.f10421a.seek(kVar.f10829i ? kVar.f10825e.f10818k : kVar.f10824c.f10799g);
            }
            di.k kVar2 = new di.k(hVar, cArr, bVar, kVar);
            try {
                for (File file3 : arrayList) {
                    e();
                    ZipParameters zipParametersG = fi.a.g(zipParameters, file3, progressMonitor);
                    ZipParameters.SymbolicLinkAction symbolicLinkAction3 = zipParametersG.f14908p;
                    file3.getAbsolutePath();
                    progressMonitor.getClass();
                    if (gi.b.h(file3)) {
                        ZipParameters.SymbolicLinkAction symbolicLinkAction4 = ZipParameters.SymbolicLinkAction.INCLUDE_LINK_ONLY;
                        if (symbolicLinkAction4.equals(symbolicLinkAction3) || ZipParameters.SymbolicLinkAction.INCLUDE_LINK_AND_LINKED_FILE.equals(symbolicLinkAction3)) {
                            f(file3, kVar2, zipParametersG, hVar);
                            if (symbolicLinkAction4.equals(symbolicLinkAction3)) {
                            }
                        }
                    }
                    kVar2.b(zipParametersG);
                    if (file3.exists() && !file3.isDirectory()) {
                        FileInputStream fileInputStream = new FileInputStream(file3);
                        while (true) {
                            try {
                                int i10 = fileInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                kVar2.write(bArr, 0, i10);
                                progressMonitor.a(i10);
                                e();
                            } catch (Throwable th2) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                            try {
                                kVar2.close();
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                            }
                            throw th;
                        }
                        fileInputStream.close();
                    }
                    h(kVar2, hVar, file3, false);
                }
                kVar2.close();
                hVar.close();
            } catch (Throwable th5) {
                kVar2.close();
                throw th5;
            }
        } catch (Throwable th6) {
            try {
                hVar.close();
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
            }
            throw th6;
        }
    }

    @Override // fi.g
    public final ProgressMonitor.Task d() {
        return ProgressMonitor.Task.ADD_ENTRY;
    }
}
