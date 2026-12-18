package zh;

import ae.b;
import ei.f;
import ei.k;
import fi.e;
import fi.g;
import fi.h;
import j8.s;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n6.c;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f19967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f19968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19969c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f19971f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19972g = 4096;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f19973h = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f19970e = null;
    public final ProgressMonitor d = new ProgressMonitor();

    public a(File file) {
        this.f19967a = file;
    }

    public final void a(File file, ZipParameters zipParameters) throws ZipException {
        List listSingletonList = Collections.singletonList(file);
        if (listSingletonList == null || listSingletonList.size() == 0) {
            throw new ZipException("input file List is null or empty");
        }
        q();
        if (this.f19968b == null) {
            throw new ZipException("internal error: zip model is null");
        }
        if (this.f19967a.exists() && this.f19968b.f10826f) {
            throw new ZipException("Zip file already exists. Zip file format does not allow updating split/spanned files");
        }
        new e(this.f19968b, this.f19970e, this.f19971f, new g.a(null, this.d)).b(new e.a(listSingletonList, zipParameters, new b((String) null, this.f19972g)));
    }

    public final void b(String str) {
        fd.b bVar = new fd.b();
        if (!rb.a.N(str)) {
            throw new ZipException("output path is null or invalid");
        }
        File file = new File(str);
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new ZipException("output directory is not valid");
            }
        } else if (!file.mkdirs()) {
            throw new ZipException("Cannot create output directories");
        }
        if (this.f19968b == null) {
            q();
        }
        k kVar = this.f19968b;
        if (kVar == null) {
            throw new ZipException("Internal error occurred when extracting zip file");
        }
        new h(kVar, this.f19970e, bVar, new g.a(null, this.d)).b(new h.a(str, new b((String) null, this.f19972g)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.f19973h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InputStream) it.next()).close();
        }
        arrayList.clear();
    }

    public final RandomAccessFile h() throws IOException {
        File file = this.f19967a;
        if (!file.getName().endsWith(".zip.001")) {
            return new RandomAccessFile(file, RandomAccessFileMode.READ.getValue());
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf != -1) {
            name = name.substring(0, iLastIndexOf);
        }
        File[] fileArrListFiles = file.getParentFile().listFiles(new gi.a(name));
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        } else {
            Arrays.sort(fileArrListFiles);
        }
        ci.g gVar = new ci.g(file, RandomAccessFileMode.READ.getValue(), fileArrListFiles);
        gVar.a(gVar.f5158b.length - 1);
        return gVar;
    }

    public final boolean m() throws ZipException {
        if (this.f19968b == null) {
            q();
            if (this.f19968b == null) {
                throw new ZipException("Zip Model is null");
            }
        }
        t1.b bVar = this.f19968b.f10823b;
        if (bVar != null) {
            Object obj = bVar.f16148b;
            if (((List) obj) != null) {
                for (f fVar : (List) obj) {
                    if (fVar != null && fVar.f10789m) {
                        this.f19969c = true;
                        break;
                    }
                }
                return this.f19969c;
            }
        }
        throw new ZipException("invalid zip file");
    }

    public final void q() throws ZipException {
        if (this.f19968b != null) {
            return;
        }
        File file = this.f19967a;
        if (!file.exists()) {
            k kVar = new k();
            this.f19968b = kVar;
            kVar.f10828h = file;
            return;
        }
        if (!file.canRead()) {
            throw new ZipException("no read access for the input zip file");
        }
        try {
            RandomAccessFile randomAccessFileH = h();
            try {
                k kVarC = new s().c(randomAccessFileH, new b((String) null, this.f19972g));
                this.f19968b = kVarC;
                kVarC.f10828h = file;
                randomAccessFileH.close();
            } catch (Throwable th2) {
                try {
                    randomAccessFileH.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (ZipException e4) {
            throw e4;
        } catch (IOException e10) {
            throw new ZipException(e10);
        }
    }

    public final String toString() {
        return this.f19967a.toString();
    }
}
