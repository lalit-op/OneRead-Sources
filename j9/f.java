package j9;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f13004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f13005c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f13009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f13010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f13011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f13012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IllegalStateException f13014m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13003a = new Object();
    public final i d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f13006e = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<MediaCodec.BufferInfo> f13007f = new ArrayDeque<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque<MediaFormat> f13008g = new ArrayDeque<>();

    public f(HandlerThread handlerThread) {
        this.f13004b = handlerThread;
    }

    public final void a(MediaCodec mediaCodec) {
        synchronized (this.f13003a) {
            this.f13012k++;
            Handler handler = this.f13005c;
            int i10 = z.f13456a;
            handler.post(new androidx.appcompat.app.d.a(3, this, mediaCodec));
        }
    }

    public final void b() {
        ArrayDeque<MediaFormat> arrayDeque = this.f13008g;
        if (!arrayDeque.isEmpty()) {
            this.f13010i = arrayDeque.getLast();
        }
        i iVar = this.d;
        iVar.f13021a = 0;
        iVar.f13022b = -1;
        iVar.f13023c = 0;
        i iVar2 = this.f13006e;
        iVar2.f13021a = 0;
        iVar2.f13022b = -1;
        iVar2.f13023c = 0;
        this.f13007f.clear();
        arrayDeque.clear();
        this.f13011j = null;
    }

    public final void c(IllegalStateException illegalStateException) {
        synchronized (this.f13003a) {
            this.f13014m = illegalStateException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f13003a) {
            this.f13011j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f13003a) {
            this.d.a(i10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f13003a) {
            MediaFormat mediaFormat = this.f13010i;
            if (mediaFormat != null) {
                this.f13006e.a(-2);
                this.f13008g.add(mediaFormat);
                this.f13010i = null;
            }
            this.f13006e.a(i10);
            this.f13007f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f13003a) {
            this.f13006e.a(-2);
            this.f13008g.add(mediaFormat);
            this.f13010i = null;
        }
    }
}
