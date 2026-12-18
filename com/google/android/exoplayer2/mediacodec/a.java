package com.google.android.exoplayer2.mediacodec;

import a.m;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.common.base.l;
import j9.i;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f6319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j9.f f6320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j9.e f6321c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6324g = 0;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.a$a, reason: collision with other inner class name */
    public static final class C0060a implements c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<HandlerThread> f6325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l<HandlerThread> f6326b;

        public C0060a(final int i10) {
            l<HandlerThread> lVar = new l() { // from class: j9.b
                @Override // com.google.common.base.l
                public final Object get() {
                    return new HandlerThread(com.google.android.exoplayer2.mediacodec.a.p(i10, "ExoPlayer:MediaCodecAsyncAdapter:"));
                }
            };
            l<HandlerThread> lVar2 = new l() { // from class: j9.c
                @Override // com.google.common.base.l
                public final Object get() {
                    return new HandlerThread(com.google.android.exoplayer2.mediacodec.a.p(i10, "ExoPlayer:MediaCodecQueueingThread:"));
                }
            };
            this.f6325a = lVar;
            this.f6326b = lVar2;
        }

        @Override // com.google.android.exoplayer2.mediacodec.c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a a(c.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            String str = aVar.f6327a.f6331a;
            a aVar2 = null;
            try {
                String strValueOf = String.valueOf(str);
                m.l(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    a aVar3 = new a(mediaCodecCreateByCodecName, this.f6325a.get(), this.f6326b.get(), false, true);
                    try {
                        m.B();
                        a.o(aVar3, aVar.f6328b, aVar.d, aVar.f6330e);
                        return aVar3;
                    } catch (Exception e4) {
                        e = e4;
                        aVar2 = aVar3;
                        if (aVar2 != null) {
                            aVar2.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                e = e11;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    public a(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10, boolean z11) {
        this.f6319a = mediaCodec;
        this.f6320b = new j9.f(handlerThread);
        this.f6321c = new j9.e(mediaCodec, handlerThread2);
        this.d = z10;
        this.f6322e = z11;
    }

    public static void o(a aVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        j9.f fVar = aVar.f6320b;
        ka.a.e(fVar.f13005c == null);
        HandlerThread handlerThread = fVar.f13004b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = aVar.f6319a;
        mediaCodec.setCallback(fVar, handler);
        fVar.f13005c = handler;
        m.l("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        m.B();
        j9.e eVar = aVar.f6321c;
        if (!eVar.f12997f) {
            HandlerThread handlerThread2 = eVar.f12994b;
            handlerThread2.start();
            eVar.f12995c = new j9.d(eVar, handlerThread2.getLooper());
            eVar.f12997f = true;
        }
        m.l("startCodec");
        mediaCodec.start();
        m.B();
        aVar.f6324g = 1;
    }

    public static String p(int i10, String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            str2 = "Audio";
        } else if (i10 == 2) {
            str2 = "Video";
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            str2 = ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void a() {
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final MediaFormat b() {
        MediaFormat mediaFormat;
        j9.f fVar = this.f6320b;
        synchronized (fVar.f13003a) {
            mediaFormat = fVar.f13009h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void c(Bundle bundle) {
        q();
        this.f6319a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void d(int i10, long j10) {
        this.f6319a.releaseOutputBuffer(i10, j10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final int e() {
        int i10;
        j9.f fVar = this.f6320b;
        synchronized (fVar.f13003a) {
            i10 = -1;
            if (!(fVar.f13012k > 0 || fVar.f13013l)) {
                IllegalStateException illegalStateException = fVar.f13014m;
                if (illegalStateException != null) {
                    fVar.f13014m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = fVar.f13011j;
                if (codecException != null) {
                    fVar.f13011j = null;
                    throw codecException;
                }
                i iVar = fVar.d;
                int i11 = iVar.f13023c;
                if (!(i11 == 0)) {
                    if (i11 == 0) {
                        throw new NoSuchElementException();
                    }
                    int[] iArr = iVar.d;
                    int i12 = iVar.f13021a;
                    int i13 = iArr[i12];
                    iVar.f13021a = (i12 + 1) & iVar.f13024e;
                    iVar.f13023c = i11 - 1;
                    i10 = i13;
                }
            }
        }
        return i10;
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final int f(MediaCodec.BufferInfo bufferInfo) {
        int i10;
        j9.f fVar = this.f6320b;
        synchronized (fVar.f13003a) {
            i10 = -1;
            if (!(fVar.f13012k > 0 || fVar.f13013l)) {
                IllegalStateException illegalStateException = fVar.f13014m;
                if (illegalStateException != null) {
                    fVar.f13014m = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = fVar.f13011j;
                if (codecException != null) {
                    fVar.f13011j = null;
                    throw codecException;
                }
                i iVar = fVar.f13006e;
                int i11 = iVar.f13023c;
                if (!(i11 == 0)) {
                    if (i11 == 0) {
                        throw new NoSuchElementException();
                    }
                    int[] iArr = iVar.d;
                    int i12 = iVar.f13021a;
                    int i13 = iArr[i12];
                    iVar.f13021a = (i12 + 1) & iVar.f13024e;
                    iVar.f13023c = i11 - 1;
                    if (i13 >= 0) {
                        ka.a.f(fVar.f13009h);
                        MediaCodec.BufferInfo bufferInfoRemove = fVar.f13007f.remove();
                        bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                    } else if (i13 == -2) {
                        fVar.f13009h = fVar.f13008g.remove();
                    }
                    i10 = i13;
                }
            }
        }
        return i10;
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void flush() {
        this.f6321c.a();
        MediaCodec mediaCodec = this.f6319a;
        mediaCodec.flush();
        boolean z10 = this.f6322e;
        j9.f fVar = this.f6320b;
        if (z10) {
            fVar.a(null);
            mediaCodec.start();
            return;
        }
        synchronized (fVar.f13003a) {
            fVar.f13012k++;
            Handler handler = fVar.f13005c;
            int i10 = z.f13456a;
            handler.post(new androidx.appcompat.app.d.a(3, fVar, mediaCodec));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j9.a] */
    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void g(final c.InterfaceC0061c interfaceC0061c, Handler handler) {
        q();
        this.f6319a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: j9.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                com.google.android.exoplayer2.mediacodec.a aVar = this.f12986a;
                com.google.android.exoplayer2.mediacodec.c.InterfaceC0061c interfaceC0061c2 = interfaceC0061c;
                aVar.getClass();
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
        this.f6319a.releaseOutputBuffer(i10, z10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void i(int i10) {
        q();
        this.f6319a.setVideoScalingMode(i10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final ByteBuffer j(int i10) {
        return this.f6319a.getInputBuffer(i10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void k(Surface surface) {
        q();
        this.f6319a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final ByteBuffer l(int i10) {
        return this.f6319a.getOutputBuffer(i10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void m(int i10, w8.c cVar, long j10) {
        this.f6321c.b(i10, cVar, j10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void n(int i10, int i11, long j10, int i12) {
        j9.e.a aVar;
        j9.e eVar = this.f6321c;
        RuntimeException andSet = eVar.d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
        ArrayDeque<j9.e.a> arrayDeque = j9.e.f12991g;
        synchronized (arrayDeque) {
            aVar = arrayDeque.isEmpty() ? new j9.e.a() : arrayDeque.removeFirst();
        }
        aVar.f12998a = i10;
        aVar.f12999b = 0;
        aVar.f13000c = i11;
        aVar.f13001e = j10;
        aVar.f13002f = i12;
        j9.d dVar = eVar.f12995c;
        int i13 = z.f13456a;
        dVar.obtainMessage(0, aVar).sendToTarget();
    }

    public final void q() {
        if (this.d) {
            try {
                j9.e eVar = this.f6321c;
                ka.e eVar2 = eVar.f12996e;
                synchronized (eVar2) {
                    eVar2.f13382a = false;
                }
                j9.d dVar = eVar.f12995c;
                dVar.getClass();
                dVar.obtainMessage(2).sendToTarget();
                eVar2.a();
            } catch (InterruptedException e4) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e4);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.c
    public final void release() {
        try {
            if (this.f6324g == 1) {
                j9.e eVar = this.f6321c;
                if (eVar.f12997f) {
                    eVar.a();
                    eVar.f12994b.quit();
                }
                eVar.f12997f = false;
                j9.f fVar = this.f6320b;
                synchronized (fVar.f13003a) {
                    fVar.f13013l = true;
                    fVar.f13004b.quit();
                    fVar.b();
                }
            }
            this.f6324g = 2;
            if (this.f6323f) {
                return;
            }
            this.f6319a.release();
            this.f6323f = true;
        } catch (Throwable th2) {
            if (!this.f6323f) {
                this.f6319a.release();
                this.f6323f = true;
            }
            throw th2;
        }
    }
}
