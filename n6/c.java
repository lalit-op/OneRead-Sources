package n6;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import c6.u;
import di.g;
import ei.f;
import ei.h;
import ei.i;
import ei.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import w2.e;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f14795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14797c;

    public /* synthetic */ c() {
        this.f14795a = new e();
        this.f14796b = new byte[8];
        this.f14797c = new byte[4];
    }

    public /* synthetic */ c(u uVar) {
        this.f14795a = new b();
        this.f14797c = uVar;
    }

    public static i a(k kVar, int i10, long j10) {
        List list;
        i iVar = new i();
        iVar.f12388b = HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_RECORD;
        iVar.f10811c = 44L;
        t1.b bVar = kVar.f10823b;
        if (bVar != null && (list = (List) bVar.f16148b) != null && list.size() > 0) {
            f fVar = (f) ((List) kVar.f10823b.f16148b).get(0);
            iVar.d = fVar.f10804u;
            iVar.f10812e = fVar.f10780c;
        }
        ei.d dVar = kVar.f10824c;
        iVar.f10813f = dVar.f10796c;
        iVar.f10814g = dVar.d;
        long size = ((List) kVar.f10823b.f16148b).size();
        iVar.f10815h = kVar.f10826f ? b(kVar.f10824c.f10796c, (List) kVar.f10823b.f16148b) : size;
        iVar.f10816i = size;
        iVar.f10817j = i10;
        iVar.f10818k = j10;
        return iVar;
    }

    public static long b(int i10, List list) throws ZipException {
        if (list == null) {
            throw new ZipException("file headers are null, cannot calculate number of entries on this disk");
        }
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((f) it.next()).f10805v == i10) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(k kVar, OutputStream outputStream) {
        int iA;
        if (outputStream instanceof g) {
            g gVar = (g) outputStream;
            kVar.f10824c.f10799g = gVar.b();
            iA = gVar.a();
        } else {
            iA = 0;
        }
        if (kVar.f10829i) {
            if (kVar.f10825e == null) {
                kVar.f10825e = new i();
            }
            if (kVar.d == null) {
                kVar.d = new h();
            }
            kVar.f10825e.f10818k = kVar.f10824c.f10799g;
            h hVar = kVar.d;
            hVar.f10809c = iA;
            hVar.f10810e = iA + 1;
        }
        ei.d dVar = kVar.f10824c;
        dVar.f10796c = iA;
        dVar.d = iA;
    }

    public static void g(k kVar, int i10, long j10, ByteArrayOutputStream byteArrayOutputStream, e eVar, Charset charset) throws IOException {
        long jB;
        byte[] bArr = new byte[8];
        eVar.m(byteArrayOutputStream, (int) HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue());
        eVar.p(byteArrayOutputStream, kVar.f10824c.f10796c);
        eVar.p(byteArrayOutputStream, kVar.f10824c.d);
        long size = ((List) kVar.f10823b.f16148b).size();
        if (kVar.f10826f) {
            jB = b(kVar.f10824c.f10796c, (List) kVar.f10823b.f16148b);
        } else {
            jB = size;
        }
        if (jB > 65535) {
            jB = 65535;
        }
        eVar.p(byteArrayOutputStream, (int) jB);
        if (size > 65535) {
            size = 65535;
        }
        eVar.p(byteArrayOutputStream, (int) size);
        eVar.m(byteArrayOutputStream, i10);
        if (j10 > 4294967295L) {
            e.o(bArr, 4294967295L);
        } else {
            e.o(bArr, j10);
        }
        byteArrayOutputStream.write(bArr, 0, 4);
        String str = kVar.f10824c.f10801i;
        if (!rb.a.N(str)) {
            eVar.p(byteArrayOutputStream, 0);
            return;
        }
        byte[] bArrY = fd.b.y(str, charset);
        eVar.p(byteArrayOutputStream, bArrY.length);
        byteArrayOutputStream.write(bArrY);
    }

    public static void i(i iVar, ByteArrayOutputStream byteArrayOutputStream, e eVar) {
        eVar.m(byteArrayOutputStream, (int) ((HeaderSignature) iVar.f12388b).getValue());
        eVar.n(byteArrayOutputStream, iVar.f10811c);
        eVar.p(byteArrayOutputStream, iVar.d);
        eVar.p(byteArrayOutputStream, iVar.f10812e);
        eVar.m(byteArrayOutputStream, iVar.f10813f);
        eVar.m(byteArrayOutputStream, iVar.f10814g);
        eVar.n(byteArrayOutputStream, iVar.f10815h);
        eVar.n(byteArrayOutputStream, iVar.f10816i);
        eVar.n(byteArrayOutputStream, iVar.f10817j);
        eVar.n(byteArrayOutputStream, iVar.f10818k);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:5:0x0009, B:7:0x0012, B:9:0x0016, B:13:0x0021, B:17:0x0039, B:44:0x00d2, B:19:0x0048, B:21:0x004c, B:22:0x0053, B:24:0x0057, B:25:0x005e, B:27:0x006a, B:37:0x0087, B:39:0x008b, B:41:0x0098, B:43:0x00a6, B:40:0x0091, B:42:0x00a0, B:32:0x0078, B:34:0x007c, B:12:0x001d), top: B:54:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    public final void c(k kVar, OutputStream outputStream, Charset charset) throws IOException {
        long j10;
        boolean zH;
        i iVar;
        if (kVar == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            e(kVar, outputStream);
            if (!kVar.f10829i || (iVar = kVar.f10825e) == null) {
                j10 = kVar.f10824c.f10799g;
            } else {
                j10 = iVar.f10818k;
                if (j10 == -1) {
                    j10 = kVar.f10824c.f10799g;
                }
            }
            f(kVar, byteArrayOutputStream, (e) this.f14795a, charset);
            int size = byteArrayOutputStream.size();
            if (kVar.f10829i || j10 >= 4294967295L || ((List) kVar.f10823b.f16148b).size() >= 65535) {
                if (kVar.f10825e == null) {
                    kVar.f10825e = new i();
                }
                if (kVar.d == null) {
                    kVar.d = new h();
                }
                kVar.d.d = ((long) size) + j10;
                if (outputStream instanceof di.h) {
                    if (((di.h) outputStream).f10422b != -1) {
                        zH = true;
                    } else {
                        zH = false;
                    }
                } else if (outputStream instanceof di.d) {
                    zH = ((di.d) outputStream).h();
                } else {
                    zH = false;
                }
                if (zH) {
                    int iA = outputStream instanceof di.h ? ((di.h) outputStream).d : ((di.d) outputStream).a();
                    h hVar = kVar.d;
                    hVar.f10809c = iA;
                    hVar.f10810e = iA + 1;
                } else {
                    h hVar2 = kVar.d;
                    hVar2.f10809c = 0;
                    hVar2.f10810e = 1;
                }
                i iVarA = a(kVar, size, j10);
                kVar.f10825e = iVarA;
                i(iVarA, byteArrayOutputStream, (e) this.f14795a);
                h hVar3 = kVar.d;
                e eVar = (e) this.f14795a;
                eVar.m(byteArrayOutputStream, (int) HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR.getValue());
                eVar.m(byteArrayOutputStream, hVar3.f10809c);
                eVar.n(byteArrayOutputStream, hVar3.d);
                eVar.m(byteArrayOutputStream, hVar3.f10810e);
            }
            g(kVar, size, j10, byteArrayOutputStream, (e) this.f14795a, charset);
            j(kVar, outputStream, byteArrayOutputStream.toByteArray(), charset);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object obj, Object obj2) {
        b bVar = (b) this.f14795a;
        bVar.f14793a = obj;
        bVar.f14794b = obj2;
        return this.f14797c;
    }

    public final void f(k kVar, ByteArrayOutputStream byteArrayOutputStream, e eVar, Charset charset) throws ZipException {
        List list;
        t1.b bVar = kVar.f10823b;
        if (bVar == null || (list = (List) bVar.f16148b) == null || list.size() <= 0) {
            return;
        }
        for (f fVar : (List) kVar.f10823b.f16148b) {
            if (fVar == null) {
                throw new ZipException("input parameters is null, cannot write local file header");
            }
            try {
                byte[] bArr = {0, 0};
                boolean z10 = fVar.f10784h >= 4294967295L || fVar.f10785i >= 4294967295L || fVar.x >= 4294967295L || fVar.f10805v >= 65535;
                eVar.m(byteArrayOutputStream, (int) ((HeaderSignature) fVar.f12388b).getValue());
                eVar.p(byteArrayOutputStream, fVar.f10804u);
                eVar.p(byteArrayOutputStream, fVar.f10780c);
                byteArrayOutputStream.write(fVar.d);
                eVar.p(byteArrayOutputStream, fVar.f10781e.getCode());
                e.o((byte[]) this.f14796b, fVar.f10782f);
                byteArrayOutputStream.write((byte[]) this.f14796b, 0, 4);
                e.o((byte[]) this.f14796b, fVar.f10783g);
                byteArrayOutputStream.write((byte[]) this.f14796b, 0, 4);
                if (z10) {
                    e.o((byte[]) this.f14796b, 4294967295L);
                    byteArrayOutputStream.write((byte[]) this.f14796b, 0, 4);
                    byteArrayOutputStream.write((byte[]) this.f14796b, 0, 4);
                    kVar.f10829i = true;
                } else {
                    e.o((byte[]) this.f14796b, fVar.f10784h);
                    byteArrayOutputStream.write((byte[]) this.f14796b, 0, 4);
                    e.o((byte[]) this.f14796b, fVar.f10785i);
                    byteArrayOutputStream.write((byte[]) this.f14796b, 0, 4);
                }
                byte[] bArrY = new byte[0];
                if (rb.a.N(fVar.f10788l)) {
                    bArrY = fd.b.y(fVar.f10788l, charset);
                }
                eVar.p(byteArrayOutputStream, bArrY.length);
                byte[] bArr2 = new byte[4];
                if (z10) {
                    e.o((byte[]) this.f14796b, 4294967295L);
                    System.arraycopy((byte[]) this.f14796b, 0, bArr2, 0, 4);
                } else {
                    e.o((byte[]) this.f14796b, fVar.x);
                    System.arraycopy((byte[]) this.f14796b, 0, bArr2, 0, 4);
                }
                int i10 = z10 != 0 ? 32 : 0;
                if (fVar.f10793q != null) {
                    i10 += 11;
                }
                List<ei.e> list2 = fVar.f10795s;
                if (list2 != null) {
                    Iterator<ei.e> it = list2.iterator();
                    while (it.hasNext()) {
                        ei.e next = it.next();
                        Iterator<ei.e> it2 = it;
                        if (next.f10802c != HeaderSignature.AES_EXTRA_DATA_RECORD.getValue() && next.f10802c != HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                            i10 += next.d + 4;
                        }
                        it = it2;
                    }
                }
                eVar.p(byteArrayOutputStream, i10);
                String str = fVar.f10807y;
                byte[] bArrY2 = new byte[0];
                if (rb.a.N(str)) {
                    bArrY2 = fd.b.y(str, charset);
                }
                eVar.p(byteArrayOutputStream, bArrY2.length);
                if (z10 != 0) {
                    Object obj = this.f14797c;
                    byte[] bArr3 = (byte[]) obj;
                    bArr3[3] = (byte) 0;
                    bArr3[2] = (byte) 0;
                    bArr3[1] = (byte) FunctionEval.FunctionID.EXTERNAL_FUNC;
                    bArr3[0] = (byte) FunctionEval.FunctionID.EXTERNAL_FUNC;
                    byteArrayOutputStream.write((byte[]) obj, 0, 2);
                } else {
                    eVar.p(byteArrayOutputStream, fVar.f10805v);
                }
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(fVar.f10806w);
                byteArrayOutputStream.write(bArr2);
                if (bArrY.length > 0) {
                    byteArrayOutputStream.write(bArrY);
                }
                if (z10) {
                    kVar.f10829i = true;
                    eVar.p(byteArrayOutputStream, (int) HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue());
                    eVar.p(byteArrayOutputStream, 28);
                    eVar.n(byteArrayOutputStream, fVar.f10785i);
                    eVar.n(byteArrayOutputStream, fVar.f10784h);
                    eVar.n(byteArrayOutputStream, fVar.x);
                    eVar.m(byteArrayOutputStream, fVar.f10805v);
                }
                ei.a aVar = fVar.f10793q;
                if (aVar != null) {
                    eVar.p(byteArrayOutputStream, (int) ((HeaderSignature) aVar.f12388b).getValue());
                    eVar.p(byteArrayOutputStream, aVar.f10776c);
                    eVar.p(byteArrayOutputStream, aVar.d.getVersionNumber());
                    byteArrayOutputStream.write(aVar.f10777e.getBytes());
                    byteArrayOutputStream.write(new byte[]{(byte) aVar.f10778f.getRawCode()});
                    eVar.p(byteArrayOutputStream, aVar.f10779g.getCode());
                }
                h(fVar, byteArrayOutputStream);
                if (bArrY2.length > 0) {
                    byteArrayOutputStream.write(bArrY2);
                }
            } catch (Exception e4) {
                throw new ZipException(e4);
            }
        }
    }

    public final void h(f fVar, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byte[] bArr;
        List<ei.e> list = fVar.f10795s;
        if (list == null || list.size() == 0) {
            return;
        }
        for (ei.e eVar : fVar.f10795s) {
            if (eVar.f10802c != HeaderSignature.AES_EXTRA_DATA_RECORD.getValue() && eVar.f10802c != HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                ((e) this.f14795a).p(byteArrayOutputStream, (int) eVar.f10802c);
                ((e) this.f14795a).p(byteArrayOutputStream, eVar.d);
                if (eVar.d > 0 && (bArr = eVar.f10803e) != null) {
                    byteArrayOutputStream.write(bArr);
                }
            }
        }
    }

    public final void j(k kVar, OutputStream outputStream, byte[] bArr, Charset charset) throws IOException {
        if (bArr == null) {
            throw new ZipException("invalid buff to write as zip headers");
        }
        if (outputStream instanceof di.d) {
            di.d dVar = (di.d) outputStream;
            int length = bArr.length;
            boolean z10 = false;
            if (dVar.h()) {
                di.h hVar = (di.h) dVar.f10417a;
                if (length < 0) {
                    hVar.getClass();
                    throw new ZipException("negative buffersize for checkBufferSizeAndStartNextSplitFile");
                }
                long j10 = hVar.f10422b;
                if (!(j10 < 65536 || hVar.f10424e + ((long) length) <= j10)) {
                    try {
                        hVar.h();
                        hVar.f10424e = 0L;
                        z10 = true;
                    } catch (IOException e4) {
                        throw new ZipException(e4);
                    }
                }
            }
            if (z10) {
                c(kVar, outputStream, charset);
                return;
            }
        }
        outputStream.write(bArr);
    }
}
