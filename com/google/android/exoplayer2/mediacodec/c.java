package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.j0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f6327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f6328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j0 f6329c;
        public final Surface d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f6330e;

        public a(d dVar, MediaFormat mediaFormat, j0 j0Var, Surface surface, MediaCrypto mediaCrypto) {
            this.f6327a = dVar;
            this.f6328b = mediaFormat;
            this.f6329c = j0Var;
            this.d = surface;
            this.f6330e = mediaCrypto;
        }
    }

    public interface b {
        c a(a aVar);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.c$c, reason: collision with other inner class name */
    public interface InterfaceC0061c {
    }

    void a();

    MediaFormat b();

    void c(Bundle bundle);

    void d(int i10, long j10);

    int e();

    int f(MediaCodec.BufferInfo bufferInfo);

    void flush();

    void g(InterfaceC0061c interfaceC0061c, Handler handler);

    void h(int i10, boolean z10);

    void i(int i10);

    ByteBuffer j(int i10);

    void k(Surface surface);

    ByteBuffer l(int i10);

    void m(int i10, w8.c cVar, long j10);

    void n(int i10, int i11, long j10, int i12);

    void release();
}
