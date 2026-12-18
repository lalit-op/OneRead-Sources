package w8;

import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import w8.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class h<I extends DecoderInputBuffer, O extends f, E extends DecoderException> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f17608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17609b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<I> f17610c = new ArrayDeque<>();
    public final ArrayDeque<O> d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I[] f17611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O[] f17612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I f17615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SubtitleDecoderException f17616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17618l;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f17619a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y9.e eVar) {
            super("ExoPlayer:SimpleDecoder");
            this.f17619a = eVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            h hVar = this.f17619a;
            hVar.getClass();
            do {
                try {
                } catch (InterruptedException e4) {
                    throw new IllegalStateException(e4);
                }
            } while (hVar.g());
        }
    }

    public h(I[] iArr, O[] oArr) {
        this.f17611e = iArr;
        this.f17613g = iArr.length;
        for (int i10 = 0; i10 < this.f17613g; i10++) {
            this.f17611e[i10] = new y9.i();
        }
        this.f17612f = oArr;
        this.f17614h = oArr.length;
        for (int i11 = 0; i11 < this.f17614h; i11++) {
            this.f17612f[i11] = new y9.d((y9.e) this);
        }
        a aVar = new a((y9.e) this);
        this.f17608a = aVar;
        aVar.start();
    }

    @Override // w8.d
    public final Object b() {
        synchronized (this.f17609b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f17616j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return this.d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w8.d
    public final Object c() {
        I i10;
        synchronized (this.f17609b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f17616j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                ka.a.e(this.f17615i == null);
                int i11 = this.f17613g;
                if (i11 == 0) {
                    i10 = null;
                } else {
                    I[] iArr = this.f17611e;
                    int i12 = i11 - 1;
                    this.f17613g = i12;
                    i10 = iArr[i12];
                }
                this.f17615i = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    @Override // w8.d
    public final void d(y9.i iVar) {
        synchronized (this.f17609b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f17616j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                boolean z10 = true;
                ka.a.c(iVar == this.f17615i);
                this.f17610c.addLast(iVar);
                if (this.f17610c.isEmpty() || this.f17614h <= 0) {
                    z10 = false;
                }
                if (z10) {
                    this.f17609b.notify();
                }
                this.f17615i = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract SubtitleDecoderException e(Throwable th2);

    public abstract SubtitleDecoderException f(DecoderInputBuffer decoderInputBuffer, f fVar, boolean z10);

    @Override // w8.d
    public final void flush() {
        synchronized (this.f17609b) {
            this.f17617k = true;
            I i10 = this.f17615i;
            if (i10 != null) {
                i10.h();
                int i11 = this.f17613g;
                this.f17613g = i11 + 1;
                this.f17611e[i11] = i10;
                this.f17615i = null;
            }
            while (!this.f17610c.isEmpty()) {
                I iRemoveFirst = this.f17610c.removeFirst();
                iRemoveFirst.h();
                int i12 = this.f17613g;
                this.f17613g = i12 + 1;
                this.f17611e[i12] = iRemoveFirst;
            }
            while (!this.d.isEmpty()) {
                this.d.removeFirst().h();
            }
        }
    }

    public final boolean g() {
        SubtitleDecoderException subtitleDecoderExceptionE;
        synchronized (this.f17609b) {
            while (!this.f17618l) {
                try {
                    if (!this.f17610c.isEmpty() && this.f17614h > 0) {
                        break;
                    }
                    this.f17609b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f17618l) {
                return false;
            }
            I iRemoveFirst = this.f17610c.removeFirst();
            O[] oArr = this.f17612f;
            int i10 = this.f17614h - 1;
            this.f17614h = i10;
            O o6 = oArr[i10];
            boolean z10 = this.f17617k;
            this.f17617k = false;
            if (iRemoveFirst.f(4)) {
                o6.e(4);
            } else {
                if (iRemoveFirst.g()) {
                    o6.e(Integer.MIN_VALUE);
                }
                try {
                    subtitleDecoderExceptionE = f(iRemoveFirst, o6, z10);
                } catch (OutOfMemoryError | RuntimeException e4) {
                    subtitleDecoderExceptionE = e(e4);
                }
                if (subtitleDecoderExceptionE != null) {
                    synchronized (this.f17609b) {
                        this.f17616j = subtitleDecoderExceptionE;
                    }
                    return false;
                }
            }
            synchronized (this.f17609b) {
                if (this.f17617k || o6.g()) {
                    o6.h();
                } else {
                    this.d.addLast(o6);
                }
                iRemoveFirst.h();
                int i11 = this.f17613g;
                this.f17613g = i11 + 1;
                this.f17611e[i11] = iRemoveFirst;
            }
            return true;
        }
    }

    @Override // w8.d
    public final void release() {
        synchronized (this.f17609b) {
            this.f17618l = true;
            this.f17609b.notify();
        }
        try {
            this.f17608a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
