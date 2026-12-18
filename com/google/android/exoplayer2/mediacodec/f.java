package com.google.android.exoplayer2.mediacodec;

import a.m;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import java.io.IOException;
import java.nio.ByteBuffer;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f6338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer[] f6339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f6340c;

    public static class a implements c.b {
        public static MediaCodec b(c.a aVar) throws IOException {
            aVar.f6327a.getClass();
            String str = aVar.f6327a.f6331a;
            String strValueOf = String.valueOf(str);
            m.l(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            m.B();
            return mediaCodecCreateByCodecName;
        }
    }

    public f(MediaCodec mediaCodec) {
        this.f6338a = mediaCodec;
        if (z.f13456a < 21) {
            this.f6339b = mediaCodec.getInputBuffers();
            this.f6340c = mediaCodec.getOutputBuffers();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void a() {
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final MediaFormat b() {
        return this.f6338a.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void c(Bundle bundle) {
        this.f6338a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void d(int i10, long j10) {
        this.f6338a.releaseOutputBuffer(i10, j10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final int e() {
        return this.f6338a.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final int f(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = this.f6338a;
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && z.f13456a < 21) {
                this.f6340c = mediaCodec.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void flush() {
        this.f6338a.flush();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j9.k] */
    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void g(final c.InterfaceC0061c interfaceC0061c, Handler handler) {
        this.f6338a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: j9.k
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                com.google.android.exoplayer2.mediacodec.f fVar = this.f13026a;
                com.google.android.exoplayer2.mediacodec.c.InterfaceC0061c interfaceC0061c2 = interfaceC0061c;
                fVar.getClass();
                la.g.b bVar = (la.g.b) interfaceC0061c2;
                bVar.getClass();
                if (z.f13456a < 30) {
                    Handler handler2 = bVar.f13861a;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j10 >> 32), (int) j10));
                    return;
                }
                la.g gVar = bVar.f13862b;
                if (bVar != gVar.f13856t1) {
                    return;
                }
                if (j10 == Long.MAX_VALUE) {
                    gVar.F0 = true;
                    return;
                }
                try {
                    gVar.w0(j10);
                    gVar.F0();
                    gVar.H0.f17595e++;
                    gVar.E0();
                    gVar.g0(j10);
                } catch (ExoPlaybackException e4) {
                    gVar.G0 = e4;
                }
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void h(int i10, boolean z10) {
        this.f6338a.releaseOutputBuffer(i10, z10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void i(int i10) {
        this.f6338a.setVideoScalingMode(i10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final ByteBuffer j(int i10) {
        return z.f13456a >= 21 ? this.f6338a.getInputBuffer(i10) : this.f6339b[i10];
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void k(Surface surface) {
        this.f6338a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final ByteBuffer l(int i10) {
        return z.f13456a >= 21 ? this.f6338a.getOutputBuffer(i10) : this.f6340c[i10];
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void m(int i10, w8.c cVar, long j10) {
        this.f6338a.queueSecureInputBuffer(i10, 0, cVar.f17588i, j10, 0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void n(int i10, int i11, long j10, int i12) {
        this.f6338a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void release() {
        this.f6339b = null;
        this.f6340c = null;
        this.f6338a.release();
    }
}
