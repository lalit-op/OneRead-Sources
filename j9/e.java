package j9;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayDeque<a> f12991g = new ArrayDeque<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f12992h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f12993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f12994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f12995c;
    public final AtomicReference<RuntimeException> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ka.e f12996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12997f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13000c;
        public final MediaCodec.CryptoInfo d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f13001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13002f;
    }

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ka.e eVar = new ka.e();
        this.f12993a = mediaCodec;
        this.f12994b = handlerThread;
        this.f12996e = eVar;
        this.d = new AtomicReference<>();
    }

    public static void c(a aVar) {
        ArrayDeque<a> arrayDeque = f12991g;
        synchronized (arrayDeque) {
            arrayDeque.add(aVar);
        }
    }

    public final void a() {
        if (this.f12997f) {
            try {
                d dVar = this.f12995c;
                dVar.getClass();
                dVar.removeCallbacksAndMessages(null);
                ka.e eVar = this.f12996e;
                synchronized (eVar) {
                    eVar.f13382a = false;
                }
                d dVar2 = this.f12995c;
                dVar2.getClass();
                dVar2.obtainMessage(2).sendToTarget();
                eVar.a();
            } catch (InterruptedException e4) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e4);
            }
        }
    }

    public final void b(int i10, w8.c cVar, long j10) {
        a aVar;
        RuntimeException andSet = this.d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
        ArrayDeque<a> arrayDeque = f12991g;
        synchronized (arrayDeque) {
            aVar = arrayDeque.isEmpty() ? new a() : arrayDeque.removeFirst();
        }
        aVar.f12998a = i10;
        aVar.f12999b = 0;
        aVar.f13000c = 0;
        aVar.f13001e = j10;
        aVar.f13002f = 0;
        int i11 = cVar.f17585f;
        MediaCodec.CryptoInfo cryptoInfo = aVar.d;
        cryptoInfo.numSubSamples = i11;
        int[] iArr = cVar.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = cVar.f17584e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = cVar.f17582b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = cVar.f17581a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = cVar.f17583c;
        if (z.f13456a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f17586g, cVar.f17587h));
        }
        this.f12995c.obtainMessage(1, aVar).sendToTarget();
    }
}
