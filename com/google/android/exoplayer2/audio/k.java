package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import v8.o;

/* JADX INFO: loaded from: classes.dex */
public final class k implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5909c = 1.0f;
    public float d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AudioProcessor.a f5910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AudioProcessor.a f5911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AudioProcessor.a f5912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioProcessor.a f5913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f5915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f5916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShortBuffer f5917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteBuffer f5918m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f5919n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5920o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5921p;

    public k() {
        AudioProcessor.a aVar = AudioProcessor.a.f5804e;
        this.f5910e = aVar;
        this.f5911f = aVar;
        this.f5912g = aVar;
        this.f5913h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f5803a;
        this.f5916k = byteBuffer;
        this.f5917l = byteBuffer.asShortBuffer();
        this.f5918m = byteBuffer;
        this.f5908b = -1;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final boolean a() {
        return this.f5911f.f5805a != -1 && (Math.abs(this.f5909c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f5911f.f5805a != this.f5910e.f5805a);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final ByteBuffer b() {
        o oVar = this.f5915j;
        if (oVar != null) {
            int i10 = oVar.f17085m;
            int i11 = oVar.f17075b;
            int i12 = i10 * i11 * 2;
            if (i12 > 0) {
                if (this.f5916k.capacity() < i12) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i12).order(ByteOrder.nativeOrder());
                    this.f5916k = byteBufferOrder;
                    this.f5917l = byteBufferOrder.asShortBuffer();
                } else {
                    this.f5916k.clear();
                    this.f5917l.clear();
                }
                ShortBuffer shortBuffer = this.f5917l;
                int iMin = Math.min(shortBuffer.remaining() / i11, oVar.f17085m);
                int i13 = iMin * i11;
                shortBuffer.put(oVar.f17084l, 0, i13);
                int i14 = oVar.f17085m - iMin;
                oVar.f17085m = i14;
                short[] sArr = oVar.f17084l;
                System.arraycopy(sArr, i13, sArr, 0, i14 * i11);
                this.f5920o += (long) i12;
                this.f5916k.limit(i12);
                this.f5918m = this.f5916k;
            }
        }
        ByteBuffer byteBuffer = this.f5918m;
        this.f5918m = AudioProcessor.f5803a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final boolean c() {
        o oVar;
        return this.f5921p && ((oVar = this.f5915j) == null || (oVar.f17085m * oVar.f17075b) * 2 == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            o oVar = this.f5915j;
            oVar.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f5919n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i10 = oVar.f17075b;
            int i11 = iRemaining2 / i10;
            short[] sArrC = oVar.c(oVar.f17082j, oVar.f17083k, i11);
            oVar.f17082j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, oVar.f17083k * i10, ((i11 * i10) * 2) / 2);
            oVar.f17083k += i11;
            oVar.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final AudioProcessor.a e(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f5807c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i10 = this.f5908b;
        if (i10 == -1) {
            i10 = aVar.f5805a;
        }
        this.f5910e = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i10, aVar.f5806b, 2);
        this.f5911f = aVar2;
        this.f5914i = true;
        return aVar2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void f() {
        o oVar = this.f5915j;
        if (oVar != null) {
            int i10 = oVar.f17083k;
            float f10 = oVar.f17076c;
            float f11 = oVar.d;
            int i11 = oVar.f17085m + ((int) ((((i10 / (f10 / f11)) + oVar.f17087o) / (oVar.f17077e * f11)) + 0.5f));
            short[] sArr = oVar.f17082j;
            int i12 = oVar.f17080h * 2;
            oVar.f17082j = oVar.c(sArr, i10, i12 + i10);
            int i13 = 0;
            while (true) {
                int i14 = oVar.f17075b;
                if (i13 >= i12 * i14) {
                    break;
                }
                oVar.f17082j[(i14 * i10) + i13] = 0;
                i13++;
            }
            oVar.f17083k = i12 + oVar.f17083k;
            oVar.f();
            if (oVar.f17085m > i11) {
                oVar.f17085m = i11;
            }
            oVar.f17083k = 0;
            oVar.f17090r = 0;
            oVar.f17087o = 0;
        }
        this.f5921p = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        if (a()) {
            AudioProcessor.a aVar = this.f5910e;
            this.f5912g = aVar;
            AudioProcessor.a aVar2 = this.f5911f;
            this.f5913h = aVar2;
            if (this.f5914i) {
                this.f5915j = new o(aVar.f5805a, aVar.f5806b, this.f5909c, this.d, aVar2.f5805a);
            } else {
                o oVar = this.f5915j;
                if (oVar != null) {
                    oVar.f17083k = 0;
                    oVar.f17085m = 0;
                    oVar.f17087o = 0;
                    oVar.f17088p = 0;
                    oVar.f17089q = 0;
                    oVar.f17090r = 0;
                    oVar.f17091s = 0;
                    oVar.t = 0;
                    oVar.f17092u = 0;
                    oVar.f17093v = 0;
                }
            }
        }
        this.f5918m = AudioProcessor.f5803a;
        this.f5919n = 0L;
        this.f5920o = 0L;
        this.f5921p = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        this.f5909c = 1.0f;
        this.d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f5804e;
        this.f5910e = aVar;
        this.f5911f = aVar;
        this.f5912g = aVar;
        this.f5913h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f5803a;
        this.f5916k = byteBuffer;
        this.f5917l = byteBuffer.asShortBuffer();
        this.f5918m = byteBuffer;
        this.f5908b = -1;
        this.f5914i = false;
        this.f5915j = null;
        this.f5919n = 0L;
        this.f5920o = 0L;
        this.f5921p = false;
    }
}
