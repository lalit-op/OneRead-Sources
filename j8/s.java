package j8;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12972b = new w2.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12973c = new byte[4];

    public static ei.a b(List list, w2.e eVar) throws ZipException {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ei.e eVar2 = (ei.e) it.next();
            if (eVar2 != null) {
                long j10 = eVar2.f10802c;
                HeaderSignature headerSignature = HeaderSignature.AES_EXTRA_DATA_RECORD;
                if (j10 == headerSignature.getValue()) {
                    if (eVar2.f10803e == null) {
                        throw new ZipException("corrupt AES extra data records");
                    }
                    ei.a aVar = new ei.a();
                    aVar.f12388b = headerSignature;
                    aVar.f10776c = eVar2.d;
                    byte[] bArr = eVar2.f10803e;
                    eVar.getClass();
                    aVar.d = AesVersion.getFromVersionNumber(w2.e.j(0, bArr));
                    byte[] bArr2 = new byte[2];
                    System.arraycopy(bArr, 2, bArr2, 0, 2);
                    aVar.f10777e = new String(bArr2);
                    aVar.f10778f = AesKeyStrength.getAesKeyStrengthFromRawCode(bArr[4] & 255);
                    aVar.f10779g = CompressionMethod.getCompressionMethodFromCode(w2.e.j(5, bArr));
                    return aVar;
                }
            }
        }
        return null;
    }

    public static ei.j e(List list, w2.e eVar, long j10, long j11, long j12, int i10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ei.e eVar2 = (ei.e) it.next();
            if (eVar2 != null && HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue() == eVar2.f10802c) {
                ei.j jVar = new ei.j();
                byte[] bArr = eVar2.f10803e;
                int i11 = eVar2.d;
                if (i11 <= 0) {
                    return null;
                }
                int i12 = 0;
                if (i11 > 0 && j10 == 4294967295L) {
                    jVar.d = eVar.h(0, bArr);
                    i12 = 8;
                }
                if (i12 < eVar2.d && j11 == 4294967295L) {
                    jVar.f10819c = eVar.h(i12, bArr);
                    i12 += 8;
                }
                if (i12 < eVar2.d && j12 == 4294967295L) {
                    jVar.f10820e = eVar.h(i12, bArr);
                    i12 += 8;
                }
                if (i12 < eVar2.d && i10 == 65535) {
                    eVar.getClass();
                    jVar.f10821f = w2.e.e(i12, bArr);
                }
                return jVar;
            }
        }
        return null;
    }

    public static void f(RandomAccessFile randomAccessFile, long j10) throws IOException {
        if (randomAccessFile instanceof ci.g) {
            ((ci.g) randomAccessFile).f5159c.seek(j10);
        } else {
            randomAccessFile.seek(j10);
        }
    }

    public final ArrayList a(int i10, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < i10) {
            ei.e eVar = new ei.e();
            ((w2.e) this.f12972b).getClass();
            eVar.f10802c = w2.e.j(i11, bArr);
            int i12 = i11 + 2;
            ((w2.e) this.f12972b).getClass();
            int iJ = w2.e.j(i12, bArr);
            eVar.d = iJ;
            int i13 = i12 + 2;
            if (iJ > 0) {
                byte[] bArr2 = new byte[iJ];
                System.arraycopy(bArr, i13, bArr2, 0, iJ);
                eVar.f10803e = bArr2;
            }
            i11 = i13 + iJ;
            arrayList.add(eVar);
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    public final ei.k c(RandomAccessFile randomAccessFile, ae.b bVar) throws IOException {
        int iL;
        byte b10;
        t1.b bVar2;
        ArrayList arrayList;
        byte[] bArr;
        int i10;
        byte[] bArr2;
        ei.a aVarB;
        List<ei.e> listEmptyList;
        if (randomAccessFile.length() < 22) {
            throw new ZipException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
        }
        ei.k kVar = new ei.k();
        this.f12971a = kVar;
        try {
            kVar.f10824c = d(randomAccessFile, (w2.e) this.f12972b, bVar);
            ei.k kVar2 = (ei.k) this.f12971a;
            ei.d dVar = kVar2.f10824c;
            if (dVar.f10798f == 0) {
                return kVar2;
            }
            w2.e eVar = (w2.e) this.f12972b;
            long j10 = dVar.f10800h;
            ei.h hVar = new ei.h();
            f(randomAccessFile, (((j10 - 4) - 8) - 4) - 4);
            long jG = eVar.g(randomAccessFile);
            HeaderSignature headerSignature = HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_LOCATOR;
            byte b11 = 0;
            if (jG == headerSignature.getValue()) {
                ((ei.k) this.f12971a).f10829i = true;
                hVar.f12388b = headerSignature;
                hVar.f10809c = eVar.g(randomAccessFile);
                hVar.d = eVar.i(randomAccessFile);
                hVar.f10810e = eVar.g(randomAccessFile);
            } else {
                ((ei.k) this.f12971a).f10829i = false;
                hVar = null;
            }
            kVar2.d = hVar;
            ei.k kVar3 = (ei.k) this.f12971a;
            if (kVar3.f10829i) {
                w2.e eVar2 = (w2.e) this.f12972b;
                ei.h hVar2 = kVar3.d;
                if (hVar2 == null) {
                    throw new ZipException("invalid zip64 end of central directory locator");
                }
                long j11 = hVar2.d;
                if (j11 < 0) {
                    throw new ZipException("invalid offset for start of end of central directory record");
                }
                randomAccessFile.seek(j11);
                ei.i iVar = new ei.i();
                long jG2 = eVar2.g(randomAccessFile);
                HeaderSignature headerSignature2 = HeaderSignature.ZIP64_END_CENTRAL_DIRECTORY_RECORD;
                if (jG2 != headerSignature2.getValue()) {
                    throw new ZipException("invalid signature for zip64 end of central directory record");
                }
                iVar.f12388b = headerSignature2;
                iVar.f10811c = eVar2.i(randomAccessFile);
                iVar.d = eVar2.l(randomAccessFile);
                iVar.f10812e = eVar2.l(randomAccessFile);
                iVar.f10813f = eVar2.g(randomAccessFile);
                iVar.f10814g = eVar2.g(randomAccessFile);
                iVar.f10815h = eVar2.i(randomAccessFile);
                iVar.f10816i = eVar2.i(randomAccessFile);
                iVar.f10817j = eVar2.i(randomAccessFile);
                iVar.f10818k = eVar2.i(randomAccessFile);
                long j12 = iVar.f10811c - 44;
                if (j12 > 0) {
                    randomAccessFile.readFully(new byte[(int) j12]);
                }
                kVar3.f10825e = iVar;
                ei.k kVar4 = (ei.k) this.f12971a;
                ei.i iVar2 = kVar4.f10825e;
                if (iVar2 == null || iVar2.f10813f <= 0) {
                    kVar4.f10826f = false;
                } else {
                    kVar4.f10826f = true;
                }
            }
            ei.k kVar5 = (ei.k) this.f12971a;
            w2.e eVar3 = (w2.e) this.f12972b;
            Charset charset = (Charset) bVar.f269a;
            t1.b bVar3 = new t1.b(5);
            ArrayList arrayList2 = new ArrayList();
            Object obj = this.f12971a;
            ei.k kVar6 = (ei.k) obj;
            long j13 = kVar6.f10829i ? kVar6.f10825e.f10818k : kVar6.f10824c.f10799g;
            ei.k kVar7 = (ei.k) obj;
            long j14 = kVar7.f10829i ? kVar7.f10825e.f10816i : kVar7.f10824c.f10798f;
            randomAccessFile.seek(j13);
            int i11 = 2;
            byte[] bArr3 = new byte[2];
            byte[] bArr4 = new byte[4];
            int i12 = 0;
            while (i12 < j14) {
                ei.f fVar = new ei.f();
                long jG3 = eVar3.g(randomAccessFile);
                HeaderSignature headerSignature3 = HeaderSignature.CENTRAL_DIRECTORY;
                if (jG3 != headerSignature3.getValue()) {
                    throw new ZipException("Expected central directory entry not found (#" + (i12 + 1) + ")");
                }
                fVar.f12388b = headerSignature3;
                fVar.f10804u = eVar3.l(randomAccessFile);
                fVar.f10780c = eVar3.l(randomAccessFile);
                byte[] bArr5 = new byte[i11];
                randomAccessFile.readFully(bArr5);
                fVar.f10789m = rb.a.L(bArr5[b11], b11);
                fVar.f10791o = rb.a.L(bArr5[b11], 3);
                fVar.f10794r = rb.a.L(bArr5[1], 3);
                fVar.d = (byte[]) bArr5.clone();
                fVar.f10781e = CompressionMethod.getCompressionMethodFromCode(eVar3.l(randomAccessFile));
                fVar.f10782f = eVar3.g(randomAccessFile);
                byte[] bArr6 = bArr4;
                randomAccessFile.readFully(bArr6);
                byte[] bArr7 = bArr3;
                fVar.f10783g = eVar3.h(b11, bArr6);
                Arrays.fill((byte[]) eVar3.f17470c, b11);
                randomAccessFile.readFully((byte[]) eVar3.f17470c, b11, 4);
                fVar.f10784h = eVar3.h(b11, (byte[]) eVar3.f17470c);
                Arrays.fill((byte[]) eVar3.f17470c, b11);
                randomAccessFile.readFully((byte[]) eVar3.f17470c, b11, 4);
                fVar.f10785i = eVar3.h(b11, (byte[]) eVar3.f17470c);
                int iL2 = eVar3.l(randomAccessFile);
                fVar.f10786j = iL2;
                fVar.f10787k = eVar3.l(randomAccessFile);
                int iL3 = eVar3.l(randomAccessFile);
                fVar.f10805v = eVar3.l(randomAccessFile);
                randomAccessFile.readFully(bArr7);
                randomAccessFile.readFully(bArr6);
                fVar.f10806w = (byte[]) bArr6.clone();
                randomAccessFile.readFully(bArr6);
                int i13 = i12;
                fVar.x = eVar3.h(b11, bArr6);
                if (iL2 > 0) {
                    byte[] bArr8 = new byte[iL2];
                    randomAccessFile.readFully(bArr8);
                    fVar.f10788l = fd.b.s(bArr8, fVar.f10794r, charset);
                } else {
                    fVar.f10788l = null;
                }
                byte[] bArr9 = fVar.f10806w;
                String str = fVar.f10788l;
                byte b12 = bArr9[b11];
                fVar.t = (b12 != 0 && rb.a.L(b12, 4)) || ((b10 = bArr9[3]) != 0 && rb.a.L(b10, 6)) || (str != null && (str.endsWith(PackagingURIHelper.FORWARD_SLASH_STRING) || str.endsWith("\\")));
                int i14 = fVar.f10787k;
                if (i14 > 0) {
                    if (i14 < 4) {
                        if (i14 > 0) {
                            randomAccessFile.skipBytes(i14);
                        }
                        listEmptyList = null;
                    } else {
                        byte[] bArr10 = new byte[i14];
                        randomAccessFile.read(bArr10);
                        try {
                            listEmptyList = a(i14, bArr10);
                        } catch (Exception unused) {
                            listEmptyList = Collections.emptyList();
                        }
                    }
                    fVar.f10795s = listEmptyList;
                }
                List<ei.e> list = fVar.f10795s;
                if (list == null || list.size() <= 0) {
                    bVar2 = bVar3;
                    arrayList = arrayList2;
                    bArr = bArr6;
                    i10 = i13;
                    bArr2 = bArr7;
                } else {
                    bVar2 = bVar3;
                    arrayList = arrayList2;
                    bArr = bArr6;
                    bArr2 = bArr7;
                    i10 = i13;
                    ei.j jVarE = e(fVar.f10795s, eVar3, fVar.f10785i, fVar.f10784h, fVar.x, fVar.f10805v);
                    if (jVarE != null) {
                        fVar.f10792p = jVarE;
                        long j15 = jVarE.d;
                        if (j15 != -1) {
                            fVar.f10785i = j15;
                        }
                        long j16 = jVarE.f10819c;
                        if (j16 != -1) {
                            fVar.f10784h = j16;
                        }
                        long j17 = jVarE.f10820e;
                        if (j17 != -1) {
                            fVar.x = j17;
                        }
                        int i15 = jVarE.f10821f;
                        if (i15 != -1) {
                            fVar.f10805v = i15;
                        }
                    }
                }
                List<ei.e> list2 = fVar.f10795s;
                if (list2 != null && list2.size() > 0 && (aVarB = b(fVar.f10795s, eVar3)) != null) {
                    fVar.f10793q = aVarB;
                    fVar.f10790n = EncryptionMethod.AES;
                }
                if (iL3 > 0) {
                    byte[] bArr11 = new byte[iL3];
                    randomAccessFile.readFully(bArr11);
                    fVar.f10807y = fd.b.s(bArr11, fVar.f10794r, charset);
                }
                if (fVar.f10789m) {
                    fVar.f10790n = fVar.f10793q != null ? EncryptionMethod.AES : EncryptionMethod.ZIP_STANDARD;
                }
                ArrayList arrayList3 = arrayList;
                arrayList3.add(fVar);
                i12 = i10 + 1;
                arrayList2 = arrayList3;
                bVar3 = bVar2;
                bArr4 = bArr;
                bArr3 = bArr2;
                i11 = 2;
                b11 = 0;
            }
            t1.b bVar4 = bVar3;
            bVar4.f16148b = arrayList2;
            if (eVar3.g(randomAccessFile) == HeaderSignature.DIGITAL_SIGNATURE.getValue() && (iL = eVar3.l(randomAccessFile)) > 0) {
                byte[] bArr12 = new byte[iL];
                randomAccessFile.readFully(bArr12);
                new String(bArr12);
            }
            kVar5.f10823b = bVar4;
            return (ei.k) this.f12971a;
        } catch (ZipException e4) {
            throw e4;
        } catch (IOException e10) {
            e10.printStackTrace();
            throw new ZipException("Zip headers not found. Probably not a zip file or a corrupted zip file", e10);
        }
    }

    public final ei.d d(RandomAccessFile randomAccessFile, w2.e eVar, ae.b bVar) throws IOException {
        String strS;
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new ZipException("Zip file size less than size of zip headers. Probably not a zip file.");
        }
        long length2 = length - 22;
        f(randomAccessFile, length2);
        if (((w2.e) this.f12972b).g(randomAccessFile) != HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue()) {
            length2 = randomAccessFile.length() - 22;
            long length3 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L;
            while (true) {
                if (length3 <= 0 || length2 <= 0) {
                    throw new ZipException("Zip headers not found. Probably not a zip file");
                }
                length2--;
                f(randomAccessFile, length2);
                if (((w2.e) this.f12972b).g(randomAccessFile) == HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue()) {
                    break;
                }
                length3--;
            }
        }
        f(randomAccessFile, 4 + length2);
        ei.d dVar = new ei.d();
        dVar.f12388b = HeaderSignature.END_OF_CENTRAL_DIRECTORY;
        dVar.f10796c = eVar.l(randomAccessFile);
        dVar.d = eVar.l(randomAccessFile);
        dVar.f10797e = eVar.l(randomAccessFile);
        dVar.f10798f = eVar.l(randomAccessFile);
        eVar.g(randomAccessFile);
        dVar.f10800h = length2;
        randomAccessFile.readFully((byte[]) this.f12973c);
        dVar.f10799g = eVar.h(0, (byte[]) this.f12973c);
        int iL = eVar.l(randomAccessFile);
        Charset charset = (Charset) bVar.f269a;
        if (iL <= 0) {
            strS = null;
        } else {
            try {
                byte[] bArr = new byte[iL];
                randomAccessFile.readFully(bArr);
                if (charset == null) {
                    charset = gi.c.f11652c;
                }
                strS = fd.b.s(bArr, false, charset);
            } catch (IOException unused) {
                strS = null;
            }
        }
        if (strS != null) {
            dVar.f10801i = strS;
        }
        ((ei.k) this.f12971a).f10826f = dVar.f10796c > 0;
        return dVar;
    }
}
