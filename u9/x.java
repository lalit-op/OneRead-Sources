package u9;

import android.media.MediaCodec;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ja.b f16685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.q f16687c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f16688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f16689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16690g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ja.a f16693c;
        public a d;

        public a(long j10, int i10) {
            ka.a.e(this.f16693c == null);
            this.f16691a = j10;
            this.f16692b = j10 + ((long) i10);
        }
    }

    public x(ja.b bVar) {
        this.f16685a = bVar;
        int i10 = ((ja.k) bVar).f13059b;
        this.f16686b = i10;
        this.f16687c = new ka.q(32);
        a aVar = new a(0L, i10);
        this.d = aVar;
        this.f16688e = aVar;
        this.f16689f = aVar;
    }

    public static a d(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        while (j10 >= aVar.f16692b) {
            aVar = aVar.d;
        }
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVar.f16692b - j10));
            ja.a aVar2 = aVar.f16693c;
            byteBuffer.put(aVar2.f13028a, ((int) (j10 - aVar.f16691a)) + aVar2.f13029b, iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVar.f16692b) {
                aVar = aVar.d;
            }
        }
        return aVar;
    }

    public static a e(a aVar, long j10, byte[] bArr, int i10) {
        while (j10 >= aVar.f16692b) {
            aVar = aVar.d;
        }
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVar.f16692b - j10));
            ja.a aVar2 = aVar.f16693c;
            System.arraycopy(aVar2.f13028a, ((int) (j10 - aVar.f16691a)) + aVar2.f13029b, bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVar.f16692b) {
                aVar = aVar.d;
            }
        }
        return aVar;
    }

    public static a f(a aVar, DecoderInputBuffer decoderInputBuffer, y.a aVar2, ka.q qVar) {
        long j10;
        ByteBuffer byteBuffer;
        if (decoderInputBuffer.f(1073741824)) {
            long j11 = aVar2.f16718b;
            int iW = 1;
            qVar.y(1);
            a aVarE = e(aVar, j11, qVar.f13436a, 1);
            long j12 = j11 + 1;
            byte b10 = qVar.f13436a[0];
            boolean z10 = (b10 & 128) != 0;
            int i10 = b10 & 127;
            w8.c cVar = decoderInputBuffer.f5990b;
            byte[] bArr = cVar.f17581a;
            if (bArr == null) {
                cVar.f17581a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            aVar = e(aVarE, j12, cVar.f17581a, i10);
            long j13 = j12 + ((long) i10);
            if (z10) {
                qVar.y(2);
                aVar = e(aVar, j13, qVar.f13436a, 2);
                j13 += 2;
                iW = qVar.w();
            }
            int[] iArr = cVar.d;
            if (iArr == null || iArr.length < iW) {
                iArr = new int[iW];
            }
            int[] iArr2 = cVar.f17584e;
            if (iArr2 == null || iArr2.length < iW) {
                iArr2 = new int[iW];
            }
            if (z10) {
                int i11 = iW * 6;
                qVar.y(i11);
                aVar = e(aVar, j13, qVar.f13436a, i11);
                j13 += (long) i11;
                qVar.B(0);
                for (int i12 = 0; i12 < iW; i12++) {
                    iArr[i12] = qVar.w();
                    iArr2[i12] = qVar.u();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = aVar2.f16717a - ((int) (j13 - aVar2.f16718b));
            }
            y8.w.a aVar3 = aVar2.f16719c;
            int i13 = ka.z.f13456a;
            byte[] bArr2 = aVar3.f19031b;
            byte[] bArr3 = cVar.f17581a;
            cVar.f17585f = iW;
            cVar.d = iArr;
            cVar.f17584e = iArr2;
            cVar.f17582b = bArr2;
            cVar.f17581a = bArr3;
            int i14 = aVar3.f19030a;
            cVar.f17583c = i14;
            int i15 = aVar3.f19032c;
            cVar.f17586g = i15;
            int i16 = aVar3.d;
            cVar.f17587h = i16;
            MediaCodec.CryptoInfo cryptoInfo = cVar.f17588i;
            cryptoInfo.numSubSamples = iW;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i14;
            if (ka.z.f13456a >= 24) {
                w8.c.a aVar4 = cVar.f17589j;
                aVar4.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = aVar4.f17591b;
                pattern.set(i15, i16);
                aVar4.f17590a.setPattern(pattern);
            }
            long j14 = aVar2.f16718b;
            int i17 = (int) (j13 - j14);
            aVar2.f16718b = j14 + ((long) i17);
            aVar2.f16717a -= i17;
        }
        if (decoderInputBuffer.f(268435456)) {
            qVar.y(4);
            a aVarE2 = e(aVar, aVar2.f16718b, qVar.f13436a, 4);
            int iU = qVar.u();
            aVar2.f16718b += 4;
            aVar2.f16717a -= 4;
            decoderInputBuffer.j(iU);
            aVar = d(aVarE2, aVar2.f16718b, decoderInputBuffer.f5991c, iU);
            aVar2.f16718b += (long) iU;
            int i18 = aVar2.f16717a - iU;
            aVar2.f16717a = i18;
            ByteBuffer byteBuffer2 = decoderInputBuffer.f5993f;
            if (byteBuffer2 == null || byteBuffer2.capacity() < i18) {
                decoderInputBuffer.f5993f = ByteBuffer.allocate(i18);
            } else {
                decoderInputBuffer.f5993f.clear();
            }
            j10 = aVar2.f16718b;
            byteBuffer = decoderInputBuffer.f5993f;
        } else {
            decoderInputBuffer.j(aVar2.f16717a);
            j10 = aVar2.f16718b;
            byteBuffer = decoderInputBuffer.f5991c;
        }
        return d(aVar, j10, byteBuffer, aVar2.f16717a);
    }

    public final void a(a aVar) {
        if (aVar.f16693c == null) {
            return;
        }
        ja.k kVar = (ja.k) this.f16685a;
        synchronized (kVar) {
            a aVar2 = aVar;
            while (aVar2 != null) {
                ja.a[] aVarArr = kVar.f13062f;
                int i10 = kVar.f13061e;
                kVar.f13061e = i10 + 1;
                ja.a aVar3 = aVar2.f16693c;
                aVar3.getClass();
                aVarArr[i10] = aVar3;
                kVar.d--;
                aVar2 = aVar2.d;
                if (aVar2 == null || aVar2.f16693c == null) {
                    aVar2 = null;
                }
            }
            kVar.notifyAll();
        }
        aVar.f16693c = null;
        aVar.d = null;
    }

    public final void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.d;
            if (j10 < aVar.f16692b) {
                break;
            }
            ja.b bVar = this.f16685a;
            ja.a aVar2 = aVar.f16693c;
            ja.k kVar = (ja.k) bVar;
            synchronized (kVar) {
                ja.a[] aVarArr = kVar.f13062f;
                int i10 = kVar.f13061e;
                kVar.f13061e = i10 + 1;
                aVarArr[i10] = aVar2;
                kVar.d--;
                kVar.notifyAll();
            }
            a aVar3 = this.d;
            aVar3.f16693c = null;
            a aVar4 = aVar3.d;
            aVar3.d = null;
            this.d = aVar4;
        }
        if (this.f16688e.f16691a < aVar.f16691a) {
            this.f16688e = aVar;
        }
    }

    public final int c(int i10) {
        ja.a aVar;
        a aVar2 = this.f16689f;
        if (aVar2.f16693c == null) {
            ja.k kVar = (ja.k) this.f16685a;
            synchronized (kVar) {
                int i11 = kVar.d + 1;
                kVar.d = i11;
                int i12 = kVar.f13061e;
                if (i12 > 0) {
                    ja.a[] aVarArr = kVar.f13062f;
                    int i13 = i12 - 1;
                    kVar.f13061e = i13;
                    aVar = aVarArr[i13];
                    aVar.getClass();
                    kVar.f13062f[kVar.f13061e] = null;
                } else {
                    ja.a aVar3 = new ja.a(new byte[kVar.f13059b], 0);
                    ja.a[] aVarArr2 = kVar.f13062f;
                    if (i11 > aVarArr2.length) {
                        kVar.f13062f = (ja.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                    }
                    aVar = aVar3;
                }
            }
            a aVar4 = new a(this.f16689f.f16692b, this.f16686b);
            aVar2.f16693c = aVar;
            aVar2.d = aVar4;
        }
        return Math.min(i10, (int) (this.f16689f.f16692b - this.f16690g));
    }
}
