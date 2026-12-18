package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f5839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f5840j;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void d(ByteBuffer byteBuffer) {
        int[] iArr = this.f5840j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.f5833b.d) * this.f5834c.d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f5833b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f5839i;
        if (iArr == null) {
            return AudioProcessor.a.f5804e;
        }
        if (aVar.f5807c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int length = iArr.length;
        int i10 = aVar.f5806b;
        boolean z10 = i10 != length;
        int i11 = 0;
        while (i11 < iArr.length) {
            int i12 = iArr[i11];
            if (i12 >= i10) {
                throw new AudioProcessor.UnhandledAudioFormatException(aVar);
            }
            z10 |= i12 != i11;
            i11++;
        }
        return z10 ? new AudioProcessor.a(aVar.f5805a, iArr.length, 2) : AudioProcessor.a.f5804e;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void h() {
        this.f5840j = this.f5839i;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public final void j() {
        this.f5840j = null;
        this.f5839i = null;
    }
}
