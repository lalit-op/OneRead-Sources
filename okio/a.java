package okio;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b, Closeable, Flushable, WritableByteChannel, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public g f15097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15098b;

    @Override // okio.b
    public final boolean B(long j10) {
        return this.f15098b >= j10;
    }

    public final void D(long j10) throws EOFException {
        while (j10 > 0) {
            g gVar = this.f15097a;
            if (gVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, gVar.f15109c - gVar.f15108b);
            long j11 = iMin;
            this.f15098b -= j11;
            j10 -= j11;
            g gVar2 = this.f15097a;
            int i10 = gVar2.f15108b + iMin;
            gVar2.f15108b = i10;
            if (i10 == gVar2.f15109c) {
                this.f15097a = gVar2.a();
                h.a(gVar2);
            }
        }
    }

    public final g G(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException();
        }
        g gVar = this.f15097a;
        if (gVar == null) {
            g gVarB = h.b();
            this.f15097a = gVarB;
            gVarB.f15112g = gVarB;
            gVarB.f15111f = gVarB;
            return gVarB;
        }
        g gVar2 = gVar.f15112g;
        if (gVar2.f15109c + i10 <= 8192 && gVar2.f15110e) {
            return gVar2;
        }
        g gVarB2 = h.b();
        gVar2.b(gVarB2);
        return gVarB2;
    }

    public final void I(a aVar, long j10) {
        g gVarB;
        if (aVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (aVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        j.b(aVar.f15098b, 0L, j10);
        while (j10 > 0) {
            g gVar = aVar.f15097a;
            int i10 = gVar.f15109c - gVar.f15108b;
            if (j10 < i10) {
                g gVar2 = this.f15097a;
                g gVar3 = gVar2 != null ? gVar2.f15112g : null;
                if (gVar3 != null && gVar3.f15110e) {
                    if ((((long) gVar3.f15109c) + j10) - ((long) (gVar3.d ? 0 : gVar3.f15108b)) <= 8192) {
                        gVar.d(gVar3, (int) j10);
                        aVar.f15098b -= j10;
                        this.f15098b += j10;
                        return;
                    }
                }
                int i11 = (int) j10;
                if (i11 <= 0 || i11 > i10) {
                    throw new IllegalArgumentException();
                }
                if (i11 >= 1024) {
                    gVarB = gVar.c();
                } else {
                    gVarB = h.b();
                    System.arraycopy(gVar.f15107a, gVar.f15108b, gVarB.f15107a, 0, i11);
                }
                gVarB.f15109c = gVarB.f15108b + i11;
                gVar.f15108b += i11;
                gVar.f15112g.b(gVarB);
                aVar.f15097a = gVarB;
            }
            g gVar4 = aVar.f15097a;
            long j11 = gVar4.f15109c - gVar4.f15108b;
            aVar.f15097a = gVar4.a();
            g gVar5 = this.f15097a;
            if (gVar5 == null) {
                this.f15097a = gVar4;
                gVar4.f15112g = gVar4;
                gVar4.f15111f = gVar4;
            } else {
                gVar5.f15112g.b(gVar4);
                g gVar6 = gVar4.f15112g;
                if (gVar6 == gVar4) {
                    throw new IllegalStateException();
                }
                if (gVar6.f15110e) {
                    int i12 = gVar4.f15109c - gVar4.f15108b;
                    if (i12 <= (8192 - gVar6.f15109c) + (gVar6.d ? 0 : gVar6.f15108b)) {
                        gVar4.d(gVar6, i12);
                        gVar4.a();
                        h.a(gVar4);
                    }
                }
            }
            aVar.f15098b -= j11;
            this.f15098b += j11;
            j10 -= j11;
        }
    }

    public final void J(int i10) {
        g gVarG = G(1);
        int i11 = gVarG.f15109c;
        gVarG.f15109c = i11 + 1;
        gVarG.f15107a[i11] = (byte) i10;
        this.f15098b++;
    }

    @Override // okio.i
    public final long K(a aVar, long j10) {
        if (aVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        long j11 = this.f15098b;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        aVar.I(this, j10);
        return j10;
    }

    public final void M(int i10) {
        g gVarG = G(4);
        int i11 = gVarG.f15109c;
        int i12 = i11 + 1;
        byte b10 = (byte) ((i10 >>> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        byte[] bArr = gVarG.f15107a;
        bArr[i11] = b10;
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i10 >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[i14] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
        gVarG.f15109c = i14 + 1;
        this.f15098b += 4;
    }

    public final void N(int i10, int i11, String str) {
        char cCharAt;
        int i12;
        if (i10 < 0) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("beginIndex < 0: ", i10));
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.c("endIndex < beginIndex: ", i11, " < ", i10));
        }
        if (i11 > str.length()) {
            StringBuilder sbI = a.a.i("endIndex > string.length: ", i11, " > ");
            sbI.append(str.length());
            throw new IllegalArgumentException(sbI.toString());
        }
        while (i10 < i11) {
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 128) {
                g gVarG = G(1);
                int i13 = gVarG.f15109c - i10;
                int iMin = Math.min(i11, 8192 - i13);
                int i14 = i10 + 1;
                byte[] bArr = gVarG.f15107a;
                bArr[i10 + i13] = (byte) cCharAt2;
                while (true) {
                    i10 = i14;
                    if (i10 >= iMin || (cCharAt = str.charAt(i10)) >= 128) {
                        break;
                    }
                    i14 = i10 + 1;
                    bArr[i10 + i13] = (byte) cCharAt;
                }
                int i15 = gVarG.f15109c;
                int i16 = (i13 + i10) - i15;
                gVarG.f15109c = i15 + i16;
                this.f15098b += (long) i16;
            } else {
                if (cCharAt2 < 2048) {
                    i12 = (cCharAt2 >> 6) | 192;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    J((cCharAt2 >> '\f') | 224);
                    i12 = ((cCharAt2 >> 6) & 63) | 128;
                } else {
                    int i17 = i10 + 1;
                    char cCharAt3 = i17 < i11 ? str.charAt(i17) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        J(63);
                        i10 = i17;
                    } else {
                        int i18 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        J((i18 >> 18) | 240);
                        J(((i18 >> 12) & 63) | 128);
                        J(((i18 >> 6) & 63) | 128);
                        J((i18 & 63) | 128);
                        i10 += 2;
                    }
                }
                J(i12);
                J((cCharAt2 & '?') | 128);
                i10++;
            }
        }
    }

    @Override // okio.b
    public final int V(e eVar) {
        int iU = u(eVar, false);
        if (iU == -1) {
            return -1;
        }
        try {
            D(eVar.f15102a[iU].size());
            return iU;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final byte a(long j10) {
        int i10;
        j.b(this.f15098b, j10, 1L);
        long j11 = this.f15098b;
        if (j11 - j10 <= j10) {
            long j12 = j10 - j11;
            g gVar = this.f15097a;
            do {
                gVar = gVar.f15112g;
                int i11 = gVar.f15109c;
                i10 = gVar.f15108b;
                j12 += (long) (i11 - i10);
            } while (j12 < 0);
            return gVar.f15107a[i10 + ((int) j12)];
        }
        g gVar2 = this.f15097a;
        while (true) {
            int i12 = gVar2.f15109c;
            int i13 = gVar2.f15108b;
            long j13 = i12 - i13;
            if (j10 < j13) {
                return gVar2.f15107a[i13 + ((int) j10)];
            }
            j10 -= j13;
            gVar2 = gVar2.f15111f;
        }
    }

    public final long b(ByteString byteString, long j10) {
        int i10;
        long j11 = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        g gVar = this.f15097a;
        if (gVar == null) {
            return -1L;
        }
        long j12 = this.f15098b;
        if (j12 - j10 < j10) {
            while (j12 > j10) {
                gVar = gVar.f15112g;
                j12 -= (long) (gVar.f15109c - gVar.f15108b);
            }
        } else {
            while (true) {
                long j13 = ((long) (gVar.f15109c - gVar.f15108b)) + j11;
                if (j13 >= j10) {
                    break;
                }
                gVar = gVar.f15111f;
                j11 = j13;
            }
            j12 = j11;
        }
        if (byteString.size() == 2) {
            byte b10 = byteString.getByte(0);
            byte b11 = byteString.getByte(1);
            while (j12 < this.f15098b) {
                byte[] bArr = gVar.f15107a;
                i10 = (int) ((((long) gVar.f15108b) + j10) - j12);
                int i11 = gVar.f15109c;
                while (i10 < i11) {
                    byte b12 = bArr[i10];
                    if (b12 == b10 || b12 == b11) {
                        return ((long) (i10 - gVar.f15108b)) + j12;
                    }
                    i10++;
                }
                j12 += (long) (gVar.f15109c - gVar.f15108b);
                gVar = gVar.f15111f;
                j10 = j12;
            }
            return -1L;
        }
        byte[] bArrInternalArray = byteString.internalArray();
        while (j12 < this.f15098b) {
            byte[] bArr2 = gVar.f15107a;
            i10 = (int) ((((long) gVar.f15108b) + j10) - j12);
            int i12 = gVar.f15109c;
            while (i10 < i12) {
                byte b13 = bArr2[i10];
                for (byte b14 : bArrInternalArray) {
                    if (b13 == b14) {
                        return ((long) (i10 - gVar.f15108b)) + j12;
                    }
                }
                i10++;
            }
            j12 += (long) (gVar.f15109c - gVar.f15108b);
            gVar = gVar.f15111f;
            j10 = j12;
        }
        return -1L;
    }

    public final Object clone() {
        a aVar = new a();
        if (this.f15098b != 0) {
            g gVarC = this.f15097a.c();
            aVar.f15097a = gVarC;
            gVarC.f15112g = gVarC;
            gVarC.f15111f = gVarC;
            g gVar = this.f15097a;
            while (true) {
                gVar = gVar.f15111f;
                if (gVar == this.f15097a) {
                    break;
                }
                aVar.f15097a.f15112g.b(gVar.c());
            }
            aVar.f15098b = this.f15098b;
        }
        return aVar;
    }

    @Override // okio.i, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        long j10 = this.f15098b;
        if (j10 != aVar.f15098b) {
            return false;
        }
        long j11 = 0;
        if (j10 == 0) {
            return true;
        }
        g gVar = this.f15097a;
        g gVar2 = aVar.f15097a;
        int i10 = gVar.f15108b;
        int i11 = gVar2.f15108b;
        while (j11 < this.f15098b) {
            long jMin = Math.min(gVar.f15109c - i10, gVar2.f15109c - i11);
            int i12 = 0;
            while (i12 < jMin) {
                int i13 = i10 + 1;
                int i14 = i11 + 1;
                if (gVar.f15107a[i10] != gVar2.f15107a[i11]) {
                    return false;
                }
                i12++;
                i10 = i13;
                i11 = i14;
            }
            if (i10 == gVar.f15109c) {
                gVar = gVar.f15111f;
                i10 = gVar.f15108b;
            }
            if (i11 == gVar2.f15109c) {
                gVar2 = gVar2.f15111f;
                i11 = gVar2.f15108b;
            }
            j11 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public final void flush() {
    }

    public final byte h() {
        long j10 = this.f15098b;
        if (j10 == 0) {
            throw new IllegalStateException("size == 0");
        }
        g gVar = this.f15097a;
        int i10 = gVar.f15108b;
        int i11 = gVar.f15109c;
        int i12 = i10 + 1;
        byte b10 = gVar.f15107a[i10];
        this.f15098b = j10 - 1;
        if (i12 == i11) {
            this.f15097a = gVar.a();
            h.a(gVar);
        } else {
            gVar.f15108b = i12;
        }
        return b10;
    }

    public final int hashCode() {
        g gVar = this.f15097a;
        if (gVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = gVar.f15109c;
            for (int i12 = gVar.f15108b; i12 < i11; i12++) {
                i10 = (i10 * 31) + gVar.f15107a[i12];
            }
            gVar = gVar.f15111f;
        } while (gVar != this.f15097a);
        return i10;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final byte[] m(long j10) throws EOFException {
        int iMin;
        j.b(this.f15098b, 0L, j10);
        if (j10 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j10);
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i10 - i11;
            j.b(i10, i11, i12);
            g gVar = this.f15097a;
            if (gVar == null) {
                iMin = -1;
            } else {
                iMin = Math.min(i12, gVar.f15109c - gVar.f15108b);
                System.arraycopy(gVar.f15107a, gVar.f15108b, bArr, i11, iMin);
                int i13 = gVar.f15108b + iMin;
                gVar.f15108b = i13;
                this.f15098b -= (long) iMin;
                if (i13 == gVar.f15109c) {
                    this.f15097a = gVar.a();
                    h.a(gVar);
                }
            }
            if (iMin == -1) {
                throw new EOFException();
            }
            i11 += iMin;
        }
        return bArr;
    }

    @Override // okio.b
    public final long o(ByteString byteString) {
        return b(byteString, 0L);
    }

    public final String q(long j10, Charset charset) {
        j.b(this.f15098b, 0L, j10);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j10 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j10);
        }
        if (j10 == 0) {
            return "";
        }
        g gVar = this.f15097a;
        int i10 = gVar.f15108b;
        if (((long) i10) + j10 > gVar.f15109c) {
            return new String(m(j10), charset);
        }
        String str = new String(gVar.f15107a, i10, (int) j10, charset);
        int i11 = (int) (((long) gVar.f15108b) + j10);
        gVar.f15108b = i11;
        this.f15098b -= j10;
        if (i11 == gVar.f15109c) {
            this.f15097a = gVar.a();
            h.a(gVar);
        }
        return str;
    }

    public final String r(long j10) {
        return q(j10, j.f15115a);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        g gVar = this.f15097a;
        if (gVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), gVar.f15109c - gVar.f15108b);
        byteBuffer.put(gVar.f15107a, gVar.f15108b, iMin);
        int i10 = gVar.f15108b + iMin;
        gVar.f15108b = i10;
        this.f15098b -= (long) iMin;
        if (i10 == gVar.f15109c) {
            this.f15097a = gVar.a();
            h.a(gVar);
        }
        return iMin;
    }

    public final String toString() {
        long j10 = this.f15098b;
        if (j10 <= 2147483647L) {
            int i10 = (int) j10;
            return (i10 == 0 ? ByteString.EMPTY : new SegmentedByteString(this, i10)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f15098b);
    }

    public final int u(e eVar, boolean z10) {
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        g gVar;
        g gVar2 = this.f15097a;
        int i13 = -2;
        if (gVar2 == null) {
            if (z10) {
                return -2;
            }
            return eVar.indexOf(ByteString.EMPTY);
        }
        int i14 = gVar2.f15108b;
        int i15 = gVar2.f15109c;
        int[] iArr = eVar.f15103b;
        byte[] bArr2 = gVar2.f15107a;
        g gVar3 = gVar2;
        int i16 = 0;
        int i17 = -1;
        loop0: while (true) {
            int i18 = i16 + 1;
            int i19 = iArr[i16];
            int i20 = i18 + 1;
            int i21 = iArr[i18];
            if (i21 != -1) {
                i17 = i21;
            }
            if (gVar3 == null) {
                break;
            }
            if (i19 >= 0) {
                int i22 = i14 + 1;
                int i23 = bArr2[i14] & 255;
                int i24 = i20 + i19;
                while (i20 != i24) {
                    if (i23 == iArr[i20]) {
                        i10 = iArr[i20 + i19];
                        if (i22 == i15) {
                            gVar3 = gVar3.f15111f;
                            i11 = gVar3.f15108b;
                            i15 = gVar3.f15109c;
                            bArr2 = gVar3.f15107a;
                            if (gVar3 == gVar2) {
                                gVar3 = null;
                            }
                        } else {
                            i11 = i22;
                        }
                    } else {
                        i20++;
                    }
                }
                return i17;
            }
            int i25 = (i19 * (-1)) + i20;
            while (true) {
                int i26 = i14 + 1;
                int i27 = i20 + 1;
                if ((bArr2[i14] & 255) != iArr[i20]) {
                    return i17;
                }
                boolean z11 = i27 == i25;
                if (i26 == i15) {
                    g gVar4 = gVar3.f15111f;
                    i12 = gVar4.f15108b;
                    int i28 = gVar4.f15109c;
                    bArr = gVar4.f15107a;
                    if (gVar4 != gVar2) {
                        gVar = gVar4;
                        i15 = i28;
                    } else {
                        if (!z11) {
                            break loop0;
                        }
                        i15 = i28;
                        gVar = null;
                    }
                } else {
                    g gVar5 = gVar3;
                    bArr = bArr2;
                    i12 = i26;
                    gVar = gVar5;
                }
                if (z11) {
                    i10 = iArr[i27];
                    i11 = i12;
                    bArr2 = bArr;
                    gVar3 = gVar;
                    break;
                }
                i14 = i12;
                bArr2 = bArr;
                i20 = i27;
                gVar3 = gVar;
            }
            if (i10 >= 0) {
                return i10;
            }
            i16 = -i10;
            i14 = i11;
            i13 = -2;
        }
        return z10 ? i13 : i17;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            g gVarG = G(1);
            int iMin = Math.min(i10, 8192 - gVarG.f15109c);
            byteBuffer.get(gVarG.f15107a, gVarG.f15109c, iMin);
            i10 -= iMin;
            gVarG.f15109c += iMin;
        }
        this.f15098b += (long) iRemaining;
        return iRemaining;
    }
}
