package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5925l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f5926m = z.f13460f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5927n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5928o;

    @Override // com.google.android.exoplayer2.audio.c, com.google.android.exoplayer2.audio.AudioProcessor
    public final ByteBuffer b() {
        int i10;
        if (super.c() && (i10 = this.f5927n) > 0) {
            k(i10).put(this.f5926m, 0, this.f5927n).flip();
            this.f5927n = 0;
        }
        return super.b();
    }

    @Override // com.google.android.exoplayer2.audio.c, com.google.android.exoplayer2.audio.AudioProcessor
    public final boolean c() {
        return super.c() && this.f5927n == 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void d(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f5925l);
        this.f5928o += (long) (iMin / this.f5833b.d);
        this.f5925l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f5925l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f5927n + i11) - this.f5926m.length;
        ByteBuffer byteBufferK = k(length);
        int iH = z.h(length, 0, this.f5927n);
        byteBufferK.put(this.f5926m, 0, iH);
        int iH2 = z.h(length - iH, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iH2);
        byteBufferK.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iH2;
        int i13 = this.f5927n - iH;
        this.f5927n = i13;
        byte[] bArr = this.f5926m;
        System.arraycopy(bArr, iH, bArr, 0, i13);
        byteBuffer.get(this.f5926m, this.f5927n, i12);
        this.f5927n += i12;
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f5807c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f5924k = true;
        return (this.f5922i == 0 && this.f5923j == 0) ? AudioProcessor.a.f5804e : aVar;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void h() {
        if (this.f5924k) {
            this.f5924k = false;
            int i10 = this.f5923j;
            int i11 = this.f5833b.d;
            this.f5926m = new byte[i10 * i11];
            this.f5925l = this.f5922i * i11;
        }
        this.f5927n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void i() {
        if (this.f5924k) {
            int i10 = this.f5927n;
            if (i10 > 0) {
                this.f5928o += (long) (i10 / this.f5833b.d);
            }
            this.f5927n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void j() {
        this.f5926m = z.f13460f;
    }
}
