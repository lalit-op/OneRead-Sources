package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5897i = 150000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5898j = 20000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final short f5899k = 1024;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5900l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5901m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f5902n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f5903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5904p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5906r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5907s;
    public long t;

    public j() {
        byte[] bArr = z.f13460f;
        this.f5902n = bArr;
        this.f5903o = bArr;
    }

    @Override // com.google.android.exoplayer2.audio.c, com.google.android.exoplayer2.audio.AudioProcessor
    public final boolean a() {
        return this.f5901m;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void d(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f5837g.hasRemaining()) {
            int i10 = this.f5904p;
            if (i10 == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f5902n.length));
                int iLimit2 = byteBuffer.limit();
                while (true) {
                    iLimit2 -= 2;
                    if (iLimit2 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else if (Math.abs((int) byteBuffer.getShort(iLimit2)) > this.f5899k) {
                        int i11 = this.f5900l;
                        iPosition = ((iLimit2 / i11) * i11) + i11;
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f5904p = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    k(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.f5907s = true;
                    }
                }
                byteBuffer.limit(iLimit);
            } else if (i10 == 1) {
                int iLimit3 = byteBuffer.limit();
                int iL = l(byteBuffer);
                int iPosition2 = iL - byteBuffer.position();
                byte[] bArr = this.f5902n;
                int length = bArr.length;
                int i12 = this.f5905q;
                int i13 = length - i12;
                if (iL >= iLimit3 || iPosition2 >= i13) {
                    int iMin = Math.min(iPosition2, i13);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.f5902n, this.f5905q, iMin);
                    int i14 = this.f5905q + iMin;
                    this.f5905q = i14;
                    byte[] bArr2 = this.f5902n;
                    if (i14 == bArr2.length) {
                        if (this.f5907s) {
                            m(this.f5906r, bArr2);
                            this.t += (long) ((this.f5905q - (this.f5906r * 2)) / this.f5900l);
                        } else {
                            this.t += (long) ((i14 - this.f5906r) / this.f5900l);
                        }
                        n(byteBuffer, this.f5902n, this.f5905q);
                        this.f5905q = 0;
                        this.f5904p = 2;
                    }
                    byteBuffer.limit(iLimit3);
                } else {
                    m(i12, bArr);
                    this.f5905q = 0;
                    this.f5904p = 0;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                int iLimit4 = byteBuffer.limit();
                int iL2 = l(byteBuffer);
                byteBuffer.limit(iL2);
                this.t += (long) (byteBuffer.remaining() / this.f5900l);
                n(byteBuffer, this.f5903o, this.f5906r);
                if (iL2 < iLimit4) {
                    m(this.f5906r, this.f5903o);
                    this.f5904p = 0;
                    byteBuffer.limit(iLimit4);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f5807c == 2) {
            return this.f5901m ? aVar : AudioProcessor.a.f5804e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void h() {
        if (this.f5901m) {
            AudioProcessor.a aVar = this.f5833b;
            int i10 = aVar.d;
            this.f5900l = i10;
            int i11 = aVar.f5805a;
            int i12 = ((int) ((this.f5897i * ((long) i11)) / 1000000)) * i10;
            if (this.f5902n.length != i12) {
                this.f5902n = new byte[i12];
            }
            int i13 = ((int) ((this.f5898j * ((long) i11)) / 1000000)) * i10;
            this.f5906r = i13;
            if (this.f5903o.length != i13) {
                this.f5903o = new byte[i13];
            }
        }
        this.f5904p = 0;
        this.t = 0L;
        this.f5905q = 0;
        this.f5907s = false;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void i() {
        int i10 = this.f5905q;
        if (i10 > 0) {
            m(i10, this.f5902n);
        }
        if (this.f5907s) {
            return;
        }
        this.t += (long) (this.f5906r / this.f5900l);
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void j() {
        this.f5901m = false;
        this.f5906r = 0;
        byte[] bArr = z.f13460f;
        this.f5902n = bArr;
        this.f5903o = bArr;
    }

    public final int l(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f5899k) {
                int i10 = this.f5900l;
                return (iPosition / i10) * i10;
            }
        }
        return byteBuffer.limit();
    }

    public final void m(int i10, byte[] bArr) {
        k(i10).put(bArr, 0, i10).flip();
        if (i10 > 0) {
            this.f5907s = true;
        }
    }

    public final void n(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int iMin = Math.min(byteBuffer.remaining(), this.f5906r);
        int i11 = this.f5906r - iMin;
        System.arraycopy(bArr, i10 - i11, this.f5903o, 0, i11);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f5903o, i11, iMin);
    }
}
