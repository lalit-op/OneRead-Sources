package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hssf.record.BOFRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.d1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.y0;
import com.google.common.primitives.Ints;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import ka.n;
import ka.z;
import u8.x;
import v8.o;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AudioSink {
    public int A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;
    public float J;
    public AudioProcessor[] K;
    public ByteBuffer[] L;
    public ByteBuffer M;
    public int N;
    public ByteBuffer O;
    public byte[] P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int W;
    public v8.k X;
    public boolean Y;
    public long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v8.e f5841a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f5842a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5843b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f5844b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5845c;
    public final com.google.android.exoplayer2.audio.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f5846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AudioProcessor[] f5847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AudioProcessor[] f5848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConditionVariable f5849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.b f5850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayDeque<h> f5851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f5854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i<AudioSink.InitializationException> f5855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i<AudioSink.WriteException> f5856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.f f5857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public x f5858q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AudioSink.a f5859r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f5860s;
    public f t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AudioTrack f5861u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v8.d f5862v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public h f5863w;
    public h x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public y0 f5864y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ByteBuffer f5865z;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AudioTrack f5866a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AudioTrack audioTrack) {
            super("ExoPlayer:AudioTrackReleaseThread");
            this.f5866a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            AudioTrack audioTrack = this.f5866a;
            try {
                audioTrack.flush();
                audioTrack.release();
            } finally {
                eVar.f5849h.open();
            }
        }
    }

    public static final class b {
        public static void a(AudioTrack audioTrack, x xVar) {
            x.a aVar = xVar.f16519a;
            aVar.getClass();
            LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            LogSessionId logSessionId2 = aVar.f16521a;
            if (logSessionId2.equals(logSessionId)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionId2);
        }
    }

    public interface c {
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.google.android.exoplayer2.audio.f f5868a = new com.google.android.exoplayer2.audio.f(new com.google.android.exoplayer2.audio.f.a());
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.e$e, reason: collision with other inner class name */
    public static final class C0056e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f5870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5871c;
        public boolean d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public v8.e f5869a = v8.e.f17033c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5872e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.google.android.exoplayer2.audio.f f5873f = d.f5868a;
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0 f5874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5876c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f5877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f5878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f5879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f5880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AudioProcessor[] f5881i;

        public f(j0 j0Var, int i10, int i11, int i12, int i13, int i14, int i15, int i16, AudioProcessor[] audioProcessorArr) {
            this.f5874a = j0Var;
            this.f5875b = i10;
            this.f5876c = i11;
            this.d = i12;
            this.f5877e = i13;
            this.f5878f = i14;
            this.f5879g = i15;
            this.f5880h = i16;
            this.f5881i = audioProcessorArr;
        }

        public static AudioAttributes c(v8.d dVar, boolean z10) {
            return z10 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : dVar.a();
        }

        public final AudioTrack a(boolean z10, v8.d dVar, int i10) throws AudioSink.InitializationException {
            int i11 = this.f5876c;
            try {
                AudioTrack audioTrackB = b(z10, dVar, i10);
                int state = audioTrackB.getState();
                if (state == 1) {
                    return audioTrackB;
                }
                try {
                    audioTrackB.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f5877e, this.f5878f, this.f5880h, this.f5874a, i11 == 1, null);
            } catch (IllegalArgumentException | UnsupportedOperationException e4) {
                throw new AudioSink.InitializationException(0, this.f5877e, this.f5878f, this.f5880h, this.f5874a, i11 == 1, e4);
            }
        }

        public final AudioTrack b(boolean z10, v8.d dVar, int i10) {
            int i11 = z.f13456a;
            int i12 = this.f5879g;
            int i13 = this.f5878f;
            int i14 = this.f5877e;
            if (i11 >= 29) {
                return new AudioTrack.Builder().setAudioAttributes(c(dVar, z10)).setAudioFormat(e.w(i14, i13, i12)).setTransferMode(1).setBufferSizeInBytes(this.f5880h).setSessionId(i10).setOffloadedPlayback(this.f5876c == 1).build();
            }
            if (i11 >= 21) {
                return new AudioTrack(c(dVar, z10), e.w(i14, i13, i12), this.f5880h, 1, i10);
            }
            int iV = z.v(dVar.f17030c);
            int i15 = this.f5877e;
            int i16 = this.f5878f;
            int i17 = this.f5879g;
            int i18 = this.f5880h;
            return i10 == 0 ? new AudioTrack(iV, i15, i16, i17, i18, 1) : new AudioTrack(iV, i15, i16, i17, i18, 1, i10);
        }
    }

    public static class g implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioProcessor[] f5882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.exoplayer2.audio.j f5883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.android.exoplayer2.audio.k f5884c;

        public g(AudioProcessor... audioProcessorArr) {
            com.google.android.exoplayer2.audio.j jVar = new com.google.android.exoplayer2.audio.j();
            com.google.android.exoplayer2.audio.k kVar = new com.google.android.exoplayer2.audio.k();
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f5882a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f5883b = jVar;
            this.f5884c = kVar;
            audioProcessorArr2[audioProcessorArr.length] = jVar;
            audioProcessorArr2[audioProcessorArr.length + 1] = kVar;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y0 f5885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5887c;
        public final long d;

        public h(y0 y0Var, boolean z10, long j10, long j11) {
            this.f5885a = y0Var;
            this.f5886b = z10;
            this.f5887c = j10;
            this.d = j11;
        }
    }

    public static final class i<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f5888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5889b;

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public final void a(T t) throws T {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f5888a == null) {
                this.f5888a = t;
                this.f5889b = 100 + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f5889b) {
                T t10 = this.f5888a;
                if (t10 != t) {
                    t10.addSuppressed(t);
                }
                T t11 = this.f5888a;
                this.f5888a = null;
                throw t11;
            }
        }
    }

    public final class j implements com.google.android.exoplayer2.audio.b.a {
        public j() {
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public final void a(final long j10) {
            final com.google.android.exoplayer2.audio.a.C0055a c0055a;
            Handler handler;
            AudioSink.a aVar = e.this.f5859r;
            if (aVar == null || (handler = (c0055a = com.google.android.exoplayer2.audio.h.this.N0).f5808a) == null) {
                return;
            }
            handler.post(new Runnable() { // from class: v8.f
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.exoplayer2.audio.a.C0055a c0055a2 = c0055a;
                    c0055a2.getClass();
                    int i10 = z.f13456a;
                    c0055a2.f5809b.l(j10);
                }
            });
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public final void b(final int i10, final long j10) {
            e eVar = e.this;
            if (eVar.f5859r != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - eVar.Z;
                final com.google.android.exoplayer2.audio.a.C0055a c0055a = com.google.android.exoplayer2.audio.h.this.N0;
                Handler handler = c0055a.f5808a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: v8.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = i10;
                            long j11 = j10;
                            long j12 = jElapsedRealtime;
                            com.google.android.exoplayer2.audio.a aVar = c0055a.f5809b;
                            int i12 = z.f13456a;
                            aVar.s(i11, j11, j12);
                        }
                    });
                }
            }
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public final void c(long j10) {
            StringBuilder sb2 = new StringBuilder(61);
            sb2.append("Ignoring impossibly large audio latency: ");
            sb2.append(j10);
            Log.w("DefaultAudioSink", sb2.toString());
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public final void d(long j10, long j11, long j12, long j13) {
            e eVar = e.this;
            long jZ = eVar.z();
            long jA = eVar.A();
            StringBuilder sb2 = new StringBuilder(ShapeTypes.CORNER_TABS);
            sb2.append("Spurious audio timestamp (frame position mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            sb2.append(jZ);
            sb2.append(", ");
            sb2.append(jA);
            Log.w("DefaultAudioSink", sb2.toString());
        }

        @Override // com.google.android.exoplayer2.audio.b.a
        public final void e(long j10, long j11, long j12, long j13) {
            e eVar = e.this;
            long jZ = eVar.z();
            long jA = eVar.A();
            StringBuilder sb2 = new StringBuilder(ShapeTypes.MATH_EQUAL);
            sb2.append("Spurious audio timestamp (system clock mismatch): ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j11);
            sb2.append(", ");
            sb2.append(j12);
            sb2.append(", ");
            sb2.append(j13);
            sb2.append(", ");
            sb2.append(jZ);
            sb2.append(", ");
            sb2.append(jA);
            Log.w("DefaultAudioSink", sb2.toString());
        }
    }

    public final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f5891a = new Handler();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f5892b = new a();

        public class a extends AudioTrack.StreamEventCallback {
            public a() {
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onDataRequest(AudioTrack audioTrack, int i10) {
                d1.a aVar;
                ka.a.e(audioTrack == e.this.f5861u);
                e eVar = e.this;
                AudioSink.a aVar2 = eVar.f5859r;
                if (aVar2 == null || !eVar.U || (aVar = com.google.android.exoplayer2.audio.h.this.W0) == null) {
                    return;
                }
                aVar.a();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onTearDown(AudioTrack audioTrack) {
                d1.a aVar;
                ka.a.e(audioTrack == e.this.f5861u);
                e eVar = e.this;
                AudioSink.a aVar2 = eVar.f5859r;
                if (aVar2 == null || !eVar.U || (aVar = com.google.android.exoplayer2.audio.h.this.W0) == null) {
                    return;
                }
                aVar.a();
            }
        }

        public k() {
        }
    }

    public e(C0056e c0056e) {
        this.f5841a = c0056e.f5869a;
        g gVar = c0056e.f5870b;
        this.f5843b = gVar;
        int i10 = z.f13456a;
        this.f5845c = i10 >= 21 && c0056e.f5871c;
        this.f5852k = i10 >= 23 && c0056e.d;
        this.f5853l = i10 >= 29 ? c0056e.f5872e : 0;
        this.f5857p = c0056e.f5873f;
        this.f5849h = new ConditionVariable(true);
        this.f5850i = new com.google.android.exoplayer2.audio.b(new j());
        com.google.android.exoplayer2.audio.d dVar = new com.google.android.exoplayer2.audio.d();
        this.d = dVar;
        l lVar = new l();
        this.f5846e = lVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new com.google.android.exoplayer2.audio.i(), dVar, lVar);
        Collections.addAll(arrayList, gVar.f5882a);
        this.f5847f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f5848g = new AudioProcessor[]{new com.google.android.exoplayer2.audio.g()};
        this.J = 1.0f;
        this.f5862v = v8.d.f17027g;
        this.W = 0;
        this.X = new v8.k();
        y0 y0Var = y0.d;
        this.x = new h(y0Var, false, 0L, 0L);
        this.f5864y = y0Var;
        this.R = -1;
        this.K = new AudioProcessor[0];
        this.L = new ByteBuffer[0];
        this.f5851j = new ArrayDeque<>();
        this.f5855n = new i<>();
        this.f5856o = new i<>();
    }

    public static boolean D(AudioTrack audioTrack) {
        return z.f13456a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public static AudioFormat w(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x004e  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    public static Pair<Integer, Integer> x(j0 j0Var, v8.e eVar) {
        boolean z10;
        String str = j0Var.f6183l;
        str.getClass();
        int iC = n.c(str, j0Var.f6180i);
        int i10 = 0;
        int i11 = 6;
        if (!(iC == 5 || iC == 6 || iC == 18 || iC == 17 || iC == 7 || iC == 8 || iC == 14)) {
            return null;
        }
        if (iC == 18) {
            if (!(Arrays.binarySearch(eVar.f17035a, 18) >= 0)) {
                iC = 6;
            } else if (iC == 8) {
                if (Arrays.binarySearch(eVar.f17035a, 8) >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    iC = 7;
                }
            }
        } else if (iC == 8) {
            if (Arrays.binarySearch(eVar.f17035a, 8) >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                iC = 7;
            }
        }
        if (!(Arrays.binarySearch(eVar.f17035a, iC) >= 0)) {
            return null;
        }
        if (iC != 18) {
            int i12 = eVar.f17036b;
            i10 = j0Var.f6194y;
            if (i10 > i12) {
                return null;
            }
        } else if (z.f13456a >= 29) {
            int i13 = j0Var.f6195z;
            if (i13 == -1) {
                i13 = 48000;
            }
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
            for (int i14 = 8; i14 > 0; i14--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(18).setSampleRate(i13).setChannelMask(z.n(i14)).build(), audioAttributesBuild)) {
                    i10 = i14;
                    break;
                }
            }
            if (i10 == 0) {
                Log.w("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                return null;
            }
        } else {
            i10 = 6;
        }
        int i15 = z.f13456a;
        if (i15 > 28) {
            i11 = i10;
        } else if (i10 == 7) {
            i11 = 8;
        } else if (i10 != 3 && i10 != 4 && i10 != 5) {
            i11 = i10;
        }
        if (i15 <= 26 && "fugu".equals(z.f13457b) && i11 == 1) {
            i11 = 2;
        }
        int iN = z.n(i11);
        if (iN == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(iN));
    }

    public final long A() {
        f fVar = this.t;
        return fVar.f5876c == 0 ? this.D / ((long) fVar.d) : this.E;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v6, types: [v8.l] */
    public final void B() throws AudioSink.InitializationException {
        AudioTrack audioTrackA;
        x xVar;
        this.f5849h.block();
        try {
            f fVar = this.t;
            fVar.getClass();
            try {
                audioTrackA = fVar.a(this.Y, this.f5862v, this.W);
                this.f5861u = audioTrackA;
                if (D(audioTrackA)) {
                    AudioTrack audioTrack = this.f5861u;
                    if (this.f5854m == null) {
                        this.f5854m = new k();
                    }
                    k kVar = this.f5854m;
                    final Handler handler = kVar.f5891a;
                    Objects.requireNonNull(handler);
                    audioTrack.registerStreamEventCallback(new Executor() { // from class: v8.l
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            handler.post(runnable);
                        }
                    }, kVar.f5892b);
                    if (this.f5853l != 3) {
                        AudioTrack audioTrack2 = this.f5861u;
                        j0 j0Var = this.t.f5874a;
                        audioTrack2.setOffloadDelayPadding(j0Var.B, j0Var.C);
                    }
                }
                if (z.f13456a >= 31 && (xVar = this.f5858q) != null) {
                    b.a(this.f5861u, xVar);
                }
                this.W = this.f5861u.getAudioSessionId();
                com.google.android.exoplayer2.audio.b bVar = this.f5850i;
                AudioTrack audioTrack3 = this.f5861u;
                f fVar2 = this.t;
                bVar.c(audioTrack3, fVar2.f5876c == 2, fVar2.f5879g, fVar2.d, fVar2.f5880h);
                J();
                int i10 = this.X.f17056a;
                if (i10 != 0) {
                    this.f5861u.attachAuxEffect(i10);
                    this.f5861u.setAuxEffectSendLevel(this.X.f17057b);
                }
                this.H = true;
            } catch (AudioSink.InitializationException e4) {
                AudioSink.a aVar = this.f5859r;
                if (aVar != null) {
                    ((com.google.android.exoplayer2.audio.h.a) aVar).a(e4);
                }
                throw e4;
            }
        } catch (AudioSink.InitializationException e10) {
            f fVar3 = this.t;
            if (fVar3.f5880h > 1000000) {
                f fVar4 = new f(fVar3.f5874a, fVar3.f5875b, fVar3.f5876c, fVar3.d, fVar3.f5877e, fVar3.f5878f, fVar3.f5879g, PlaybackException.CUSTOM_ERROR_CODE_BASE, fVar3.f5881i);
                try {
                    try {
                        audioTrackA = fVar4.a(this.Y, this.f5862v, this.W);
                        this.t = fVar4;
                    } catch (AudioSink.InitializationException e11) {
                        e10.addSuppressed(e11);
                        if (!(this.t.f5876c == 1)) {
                            throw e10;
                        }
                        this.f5842a0 = true;
                        throw e10;
                    }
                } catch (AudioSink.InitializationException e12) {
                    AudioSink.a aVar2 = this.f5859r;
                    if (aVar2 != null) {
                        ((com.google.android.exoplayer2.audio.h.a) aVar2).a(e12);
                    }
                    throw e12;
                }
            }
            if (!(this.t.f5876c == 1)) {
                throw e10;
            }
            this.f5842a0 = true;
            throw e10;
        }
    }

    public final boolean C() {
        return this.f5861u != null;
    }

    public final void E() {
        if (this.T) {
            return;
        }
        this.T = true;
        long jA = A();
        com.google.android.exoplayer2.audio.b bVar = this.f5850i;
        bVar.f5832z = bVar.a();
        bVar.x = SystemClock.elapsedRealtime() * 1000;
        bVar.A = jA;
        this.f5861u.stop();
        this.A = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    public final void F(long j10) throws AudioSink.WriteException, T {
        ByteBuffer byteBuffer;
        int length = this.K.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.L[i10 - 1];
            } else {
                byteBuffer = this.M;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f5803a;
                }
            }
            if (i10 == length) {
                M(byteBuffer, j10);
            } else {
                AudioProcessor audioProcessor = this.K[i10];
                if (i10 > this.R) {
                    audioProcessor.d(byteBuffer);
                }
                ByteBuffer byteBufferB = audioProcessor.b();
                this.L[i10] = byteBufferB;
                if (byteBufferB.hasRemaining()) {
                    i10++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i10--;
            }
        }
    }

    public final void G() {
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        int i10 = 0;
        this.f5844b0 = false;
        this.F = 0;
        this.x = new h(y().f5885a, y().f5886b, 0L, 0L);
        this.I = 0L;
        this.f5863w = null;
        this.f5851j.clear();
        this.M = null;
        this.N = 0;
        this.O = null;
        this.T = false;
        this.S = false;
        this.R = -1;
        this.f5865z = null;
        this.A = 0;
        this.f5846e.f5928o = 0L;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.K;
            if (i10 >= audioProcessorArr.length) {
                return;
            }
            AudioProcessor audioProcessor = audioProcessorArr[i10];
            audioProcessor.flush();
            this.L[i10] = audioProcessor.b();
            i10++;
        }
    }

    public final void H(y0 y0Var, boolean z10) {
        h hVarY = y();
        if (y0Var.equals(hVarY.f5885a) && z10 == hVarY.f5886b) {
            return;
        }
        h hVar = new h(y0Var, z10, -9223372036854775807L, -9223372036854775807L);
        if (C()) {
            this.f5863w = hVar;
        } else {
            this.x = hVar;
        }
    }

    public final void I(y0 y0Var) {
        if (C()) {
            try {
                this.f5861u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(y0Var.f6923a).setPitch(y0Var.f6924b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e4) {
                ka.a.i("DefaultAudioSink", "Failed to set playback params", e4);
            }
            y0Var = new y0(this.f5861u.getPlaybackParams().getSpeed(), this.f5861u.getPlaybackParams().getPitch());
            float f10 = y0Var.f6923a;
            com.google.android.exoplayer2.audio.b bVar = this.f5850i;
            bVar.f5818j = f10;
            v8.j jVar = bVar.f5814f;
            if (jVar != null) {
                jVar.a();
            }
        }
        this.f5864y = y0Var;
    }

    public final void J() {
        if (C()) {
            if (z.f13456a >= 21) {
                this.f5861u.setVolume(this.J);
                return;
            }
            AudioTrack audioTrack = this.f5861u;
            float f10 = this.J;
            audioTrack.setStereoVolume(f10, f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public final boolean K() {
        boolean z10;
        if (this.Y || !"audio/raw".equals(this.t.f5874a.f6183l)) {
            return false;
        }
        int i10 = this.t.f5874a.A;
        if (this.f5845c) {
            int i11 = z.f13456a;
            if (i10 == 536870912 || i10 == 805306368 || i10 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return !z10;
    }

    public final boolean L(j0 j0Var, v8.d dVar) {
        int i10;
        int iN;
        int playbackOffloadSupport;
        int i11 = z.f13456a;
        if (i11 < 29 || (i10 = this.f5853l) == 0) {
            return false;
        }
        String str = j0Var.f6183l;
        str.getClass();
        int iC = n.c(str, j0Var.f6180i);
        if (iC == 0 || (iN = z.n(j0Var.f6194y)) == 0) {
            return false;
        }
        AudioFormat audioFormatW = w(j0Var.f6195z, iN, iC);
        AudioAttributes audioAttributesA = dVar.a();
        if (i11 >= 31) {
            playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatW, audioAttributesA);
        } else if (AudioManager.isOffloadedPlaybackSupported(audioFormatW, audioAttributesA)) {
            playbackOffloadSupport = (i11 == 30 && z.d.startsWith("Pixel")) ? 2 : 1;
        } else {
            playbackOffloadSupport = 0;
        }
        if (playbackOffloadSupport == 0) {
            return false;
        }
        if (playbackOffloadSupport == 1) {
            return ((j0Var.B != 0 || j0Var.C != 0) && (i10 == 1)) ? false : true;
        }
        if (playbackOffloadSupport == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec  */
    public final void M(ByteBuffer byteBuffer, long j10) throws AudioSink.WriteException, T {
        int iWrite;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.O;
            if (byteBuffer2 != null) {
                ka.a.c(byteBuffer2 == byteBuffer);
            } else {
                this.O = byteBuffer;
                if (z.f13456a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.Q = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            int i10 = z.f13456a;
            com.google.android.exoplayer2.audio.b bVar = this.f5850i;
            if (i10 < 21) {
                int iA = bVar.f5813e - ((int) (this.D - (bVar.a() * ((long) bVar.d))));
                if (iA > 0) {
                    iWrite = this.f5861u.write(this.P, this.Q, Math.min(iRemaining2, iA));
                    if (iWrite > 0) {
                        this.Q += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
            } else if (this.Y) {
                ka.a.e(j10 != -9223372036854775807L);
                AudioTrack audioTrack = this.f5861u;
                if (i10 >= 26) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining2, 1, j10 * 1000);
                } else {
                    if (this.f5865z == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.f5865z = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.f5865z.putInt(1431633921);
                    }
                    if (this.A == 0) {
                        this.f5865z.putInt(4, iRemaining2);
                        this.f5865z.putLong(8, j10 * 1000);
                        this.f5865z.position(0);
                        this.A = iRemaining2;
                    }
                    int iRemaining3 = this.f5865z.remaining();
                    if (iRemaining3 <= 0) {
                        iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                        if (iWrite < 0) {
                            this.A = 0;
                        } else {
                            this.A -= iWrite;
                        }
                    } else {
                        int iWrite2 = audioTrack.write(this.f5865z, iRemaining3, 1);
                        if (iWrite2 < 0) {
                            this.A = 0;
                            iWrite = iWrite2;
                        } else if (iWrite2 < iRemaining3) {
                            iWrite = 0;
                        } else {
                            iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                            if (iWrite < 0) {
                                this.A = 0;
                            } else {
                                this.A -= iWrite;
                            }
                        }
                    }
                }
            } else {
                iWrite = this.f5861u.write(byteBuffer, iRemaining2, 1);
            }
            this.Z = SystemClock.elapsedRealtime();
            i<AudioSink.WriteException> iVar = this.f5856o;
            if (iWrite < 0) {
                boolean z10 = (i10 >= 24 && iWrite == -6) || iWrite == -32;
                if (z10) {
                    if (this.t.f5876c == 1) {
                        this.f5842a0 = true;
                    }
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(iWrite, this.t.f5874a, z10);
                AudioSink.a aVar = this.f5859r;
                if (aVar != null) {
                    ((com.google.android.exoplayer2.audio.h.a) aVar).a(writeException);
                }
                if (writeException.isRecoverable) {
                    throw writeException;
                }
                iVar.a(writeException);
                return;
            }
            iVar.f5888a = null;
            if (D(this.f5861u)) {
                long j11 = this.E;
                if (j11 > 0) {
                    this.f5844b0 = false;
                }
                if (this.U && this.f5859r != null && iWrite < iRemaining2 && !this.f5844b0) {
                    long jH = z.H(((j11 - bVar.a()) * 1000000) / ((long) bVar.f5815g));
                    d1.a aVar2 = com.google.android.exoplayer2.audio.h.this.W0;
                    if (aVar2 != null) {
                        aVar2.b(jH);
                    }
                }
            }
            int i11 = this.t.f5876c;
            if (i11 == 0) {
                this.D += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i11 != 0) {
                    ka.a.e(byteBuffer == this.M);
                    this.E += (long) (this.F * this.N);
                }
                this.O = null;
            }
        }
    }

    public final void a(long j10) {
        y0 y0Var;
        final boolean z10;
        final com.google.android.exoplayer2.audio.a.C0055a c0055a;
        Handler handler;
        boolean zK = K();
        c cVar = this.f5843b;
        if (zK) {
            y0Var = y().f5885a;
            g gVar = (g) cVar;
            gVar.getClass();
            float f10 = y0Var.f6923a;
            com.google.android.exoplayer2.audio.k kVar = gVar.f5884c;
            if (kVar.f5909c != f10) {
                kVar.f5909c = f10;
                kVar.f5914i = true;
            }
            float f11 = kVar.d;
            float f12 = y0Var.f6924b;
            if (f11 != f12) {
                kVar.d = f12;
                kVar.f5914i = true;
            }
        } else {
            y0Var = y0.d;
        }
        y0 y0Var2 = y0Var;
        int i10 = 0;
        if (K()) {
            z10 = y().f5886b;
            ((g) cVar).f5883b.f5901m = z10;
        } else {
            z10 = false;
        }
        this.f5851j.add(new h(y0Var2, z10, Math.max(0L, j10), (A() * 1000000) / ((long) this.t.f5877e)));
        AudioProcessor[] audioProcessorArr = this.t.f5881i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.a()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.K = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.L = new ByteBuffer[size];
        while (true) {
            AudioProcessor[] audioProcessorArr2 = this.K;
            if (i10 >= audioProcessorArr2.length) {
                break;
            }
            AudioProcessor audioProcessor2 = audioProcessorArr2[i10];
            audioProcessor2.flush();
            this.L[i10] = audioProcessor2.b();
            i10++;
        }
        AudioSink.a aVar = this.f5859r;
        if (aVar == null || (handler = (c0055a = com.google.android.exoplayer2.audio.h.this.N0).f5808a) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: v8.h
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.exoplayer2.audio.a.C0055a c0055a2 = c0055a;
                c0055a2.getClass();
                int i11 = z.f13456a;
                c0055a2.f5809b.onSkipSilenceEnabledChanged(z10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final boolean b(j0 j0Var) {
        return u(j0Var) != 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final boolean c() {
        return !C() || (this.S && !j());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void d() {
        boolean z10 = false;
        this.U = false;
        if (C()) {
            com.google.android.exoplayer2.audio.b bVar = this.f5850i;
            bVar.f5820l = 0L;
            bVar.f5830w = 0;
            bVar.f5829v = 0;
            bVar.f5821m = 0L;
            bVar.C = 0L;
            bVar.F = 0L;
            bVar.f5819k = false;
            if (bVar.x == -9223372036854775807L) {
                v8.j jVar = bVar.f5814f;
                jVar.getClass();
                jVar.a();
                z10 = true;
            }
            if (z10) {
                this.f5861u.pause();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final boolean e() {
        /*
            r9 = this;
            int r0 = r9.R
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.R = r2
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.R
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.f()
        L1f:
            r9.F(r7)
            boolean r0 = r4.c()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.R
            int r0 = r0 + r1
            r9.R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            r9.M(r0, r7)
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.R = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.e.e():boolean");
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final y0 f() {
        return this.f5852k ? this.f5864y : y().f5885a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void flush() {
        if (C()) {
            G();
            com.google.android.exoplayer2.audio.b bVar = this.f5850i;
            AudioTrack audioTrack = bVar.f5812c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f5861u.pause();
            }
            if (D(this.f5861u)) {
                k kVar = this.f5854m;
                kVar.getClass();
                this.f5861u.unregisterStreamEventCallback(kVar.f5892b);
                kVar.f5891a.removeCallbacksAndMessages(null);
            }
            AudioTrack audioTrack2 = this.f5861u;
            this.f5861u = null;
            if (z.f13456a < 21 && !this.V) {
                this.W = 0;
            }
            f fVar = this.f5860s;
            if (fVar != null) {
                this.t = fVar;
                this.f5860s = null;
            }
            bVar.f5820l = 0L;
            bVar.f5830w = 0;
            bVar.f5829v = 0;
            bVar.f5821m = 0L;
            bVar.C = 0L;
            bVar.F = 0L;
            bVar.f5819k = false;
            bVar.f5812c = null;
            bVar.f5814f = null;
            this.f5849h.close();
            new a(audioTrack2).start();
        }
        this.f5856o.f5888a = null;
        this.f5855n.f5888a = null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void g(y0 y0Var) {
        y0 y0Var2 = new y0(z.g(y0Var.f6923a, 0.1f, 8.0f), z.g(y0Var.f6924b, 0.1f, 8.0f));
        if (!this.f5852k || z.f13456a < 23) {
            H(y0Var2, y().f5886b);
        } else {
            I(y0Var2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void h(v8.k kVar) {
        if (this.X.equals(kVar)) {
            return;
        }
        int i10 = kVar.f17056a;
        AudioTrack audioTrack = this.f5861u;
        if (audioTrack != null) {
            if (this.X.f17056a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f5861u.setAuxEffectSendLevel(kVar.f17057b);
            }
        }
        this.X = kVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void i() {
        if (!this.S && C() && e()) {
            E();
            this.S = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final boolean j() {
        return C() && this.f5850i.b(A());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void k(int i10) {
        if (this.W != i10) {
            this.W = i10;
            this.V = i10 != 0;
            flush();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void l(j0 j0Var, int[] iArr) throws AudioSink.ConfigurationException {
        int iIntValue;
        int iIntValue2;
        int i10;
        AudioProcessor[] audioProcessorArr;
        int i11;
        int i12;
        int iT;
        int i13;
        int iT2;
        int iH;
        boolean z10;
        int[] iArr2;
        boolean zEquals = "audio/raw".equals(j0Var.f6183l);
        int i14 = j0Var.f6195z;
        int i15 = j0Var.f6194y;
        if (zEquals) {
            int i16 = j0Var.A;
            ka.a.c(z.y(i16));
            iT = z.t(i16, i15);
            if (!this.f5845c) {
                z10 = false;
            } else if (i16 == 536870912 || i16 == 805306368 || i16 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            AudioProcessor[] audioProcessorArr2 = z10 ? this.f5848g : this.f5847f;
            int i17 = j0Var.B;
            l lVar = this.f5846e;
            lVar.f5922i = i17;
            lVar.f5923j = j0Var.C;
            if (z.f13456a < 21 && i15 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i18 = 0; i18 < 6; i18++) {
                    iArr2[i18] = i18;
                }
            } else {
                iArr2 = iArr;
            }
            this.d.f5839i = iArr2;
            AudioProcessor.a aVar = new AudioProcessor.a(i14, i15, i16);
            for (AudioProcessor audioProcessor : audioProcessorArr2) {
                try {
                    AudioProcessor.a aVarE = audioProcessor.e(aVar);
                    if (audioProcessor.a()) {
                        aVar = aVarE;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e4) {
                    throw new AudioSink.ConfigurationException(e4, j0Var);
                }
            }
            int i19 = aVar.f5807c;
            int i20 = aVar.f5806b;
            int iN = z.n(i20);
            iT2 = z.t(i19, i20);
            int i21 = aVar.f5805a;
            audioProcessorArr = audioProcessorArr2;
            i10 = 0;
            i12 = i19;
            i11 = iN;
            i13 = i21;
        } else {
            AudioProcessor[] audioProcessorArr3 = new AudioProcessor[0];
            if (L(j0Var, this.f5862v)) {
                String str = j0Var.f6183l;
                str.getClass();
                iIntValue = n.c(str, j0Var.f6180i);
                iIntValue2 = z.n(i15);
                i10 = 1;
            } else {
                Pair<Integer, Integer> pairX = x(j0Var, this.f5841a);
                if (pairX == null) {
                    String strValueOf = String.valueOf(j0Var);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                    sb2.append("Unable to configure passthrough for: ");
                    sb2.append(strValueOf);
                    throw new AudioSink.ConfigurationException(sb2.toString(), j0Var);
                }
                iIntValue = ((Integer) pairX.first).intValue();
                iIntValue2 = ((Integer) pairX.second).intValue();
                i10 = 2;
            }
            audioProcessorArr = audioProcessorArr3;
            i11 = iIntValue2;
            i12 = iIntValue;
            iT = -1;
            i13 = i14;
            iT2 = -1;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i13, i11, i12);
        ka.a.e(minBufferSize != -2);
        double d10 = this.f5852k ? 8.0d : 1.0d;
        this.f5857p.getClass();
        if (i10 == 0) {
            long j10 = i13;
            long j11 = iT2;
            iH = z.h(minBufferSize * 4, Ints.H(((((long) 250000) * j10) * j11) / 1000000), Ints.H(((((long) 750000) * j10) * j11) / 1000000));
        } else if (i10 == 1) {
            iH = Ints.H((((long) 50000000) * ((long) com.google.android.exoplayer2.audio.f.a(i12))) / 1000000);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            iH = Ints.H((((long) (i12 == 5 ? 500000 : 250000)) * ((long) com.google.android.exoplayer2.audio.f.a(i12))) / 1000000);
        }
        int iMax = (((Math.max(minBufferSize, (int) (((double) iH) * d10)) + iT2) - 1) / iT2) * iT2;
        if (i12 == 0) {
            String strValueOf2 = String.valueOf(j0Var);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 48);
            sb3.append("Invalid output encoding (mode=");
            sb3.append(i10);
            sb3.append(") for: ");
            sb3.append(strValueOf2);
            throw new AudioSink.ConfigurationException(sb3.toString(), j0Var);
        }
        if (i11 != 0) {
            this.f5842a0 = false;
            f fVar = new f(j0Var, iT, i10, iT2, i13, i11, i12, iMax, audioProcessorArr);
            if (C()) {
                this.f5860s = fVar;
                return;
            } else {
                this.t = fVar;
                return;
            }
        }
        String strValueOf3 = String.valueOf(j0Var);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 54);
        sb4.append("Invalid output channel config (mode=");
        sb4.append(i10);
        sb4.append(") for: ");
        sb4.append(strValueOf3);
        throw new AudioSink.ConfigurationException(sb4.toString(), j0Var);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0139  */
    /* JADX WARN: Code duplicated, block: B:78:0x0143  */
    /* JADX WARN: Code duplicated, block: B:80:0x0156  */
    /* JADX WARN: Code duplicated, block: B:82:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x0167  */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final long m(boolean z10) {
        com.google.android.exoplayer2.audio.b.a aVar;
        boolean z11;
        long jA;
        ArrayDeque<h> arrayDeque;
        long jR;
        long jE;
        long j10;
        long j11;
        boolean timestamp;
        Method method;
        long j12;
        long j13;
        int i10;
        if (!C() || this.H) {
            return Long.MIN_VALUE;
        }
        com.google.android.exoplayer2.audio.b bVar = this.f5850i;
        AudioTrack audioTrack = bVar.f5812c;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        com.google.android.exoplayer2.audio.b.a aVar2 = bVar.f5810a;
        if (playState == 3) {
            long jA2 = (bVar.a() * 1000000) / ((long) bVar.f5815g);
            if (jA2 == 0) {
                aVar = aVar2;
            } else {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - bVar.f5821m >= 30000) {
                    int i11 = bVar.f5829v;
                    long[] jArr = bVar.f5811b;
                    jArr[i11] = jA2 - jNanoTime;
                    bVar.f5829v = (i11 + 1) % 10;
                    int i12 = bVar.f5830w;
                    if (i12 < 10) {
                        bVar.f5830w = i12 + 1;
                    }
                    bVar.f5821m = jNanoTime;
                    bVar.f5820l = 0L;
                    int i13 = 0;
                    while (true) {
                        int i14 = bVar.f5830w;
                        if (i13 >= i14) {
                            break;
                        }
                        bVar.f5820l = (jArr[i13] / ((long) i14)) + bVar.f5820l;
                        i13++;
                        aVar2 = aVar2;
                    }
                }
                com.google.android.exoplayer2.audio.b.a aVar3 = aVar2;
                if (bVar.f5816h) {
                    aVar = aVar3;
                } else {
                    v8.j jVar = bVar.f5814f;
                    jVar.getClass();
                    v8.j.a aVar4 = jVar.f17047a;
                    if (aVar4 == null || jNanoTime - jVar.f17050e < jVar.d) {
                        aVar3 = aVar3;
                    } else {
                        jVar.f17050e = jNanoTime;
                        AudioTrack audioTrack2 = aVar4.f17052a;
                        AudioTimestamp audioTimestamp = aVar4.f17053b;
                        timestamp = audioTrack2.getTimestamp(audioTimestamp);
                        if (timestamp) {
                            long j14 = audioTimestamp.framePosition;
                            if (aVar4.d > j14) {
                                aVar4.f17054c++;
                            }
                            aVar4.d = j14;
                            aVar4.f17055e = j14 + (aVar4.f17054c << 32);
                        }
                        int i15 = jVar.f17048b;
                        if (i15 != 0) {
                            if (i15 != 1) {
                                if (i15 != 2) {
                                    if (i15 != 3) {
                                        if (i15 != 4) {
                                            throw new IllegalStateException();
                                        }
                                    } else if (timestamp) {
                                        jVar.a();
                                    }
                                } else if (!timestamp) {
                                    jVar.a();
                                }
                            } else if (!timestamp) {
                                jVar.a();
                            } else if (aVar4.f17055e > jVar.f17051f) {
                                i10 = 2;
                                jVar.b(i10);
                            }
                        } else if (timestamp) {
                            if (audioTimestamp.nanoTime / 1000 >= jVar.f17049c) {
                                jVar.f17051f = aVar4.f17055e;
                                jVar.b(1);
                            }
                        } else if (jNanoTime - jVar.f17049c > 500000) {
                            i10 = 3;
                            jVar.b(i10);
                        }
                        if (timestamp) {
                            if (aVar4 != null) {
                                j12 = aVar4.f17053b.nanoTime / 1000;
                            } else {
                                j12 = -9223372036854775807L;
                            }
                            if (aVar4 != null) {
                                j13 = aVar4.f17055e;
                            } else {
                                j13 = -1;
                            }
                            if (Math.abs(j12 - jNanoTime) > 5000000) {
                                bVar.f5810a.e(j13, j12, jNanoTime, jA2);
                            } else if (Math.abs(((j13 * 1000000) / ((long) bVar.f5815g)) - jA2) > 5000000) {
                                bVar.f5810a.d(j13, j12, jNanoTime, jA2);
                            } else if (jVar.f17048b == 4) {
                                jVar.a();
                            }
                            jVar.b(4);
                        }
                        if (bVar.f5825q || (method = bVar.f5822n) == null || jNanoTime - bVar.f5826r < 500000) {
                            aVar = aVar3;
                        } else {
                            try {
                                AudioTrack audioTrack3 = bVar.f5812c;
                                audioTrack3.getClass();
                                z11 = false;
                                try {
                                    Integer num = (Integer) method.invoke(audioTrack3, new Object[0]);
                                    int i16 = z.f13456a;
                                    long jIntValue = (((long) num.intValue()) * 1000) - bVar.f5817i;
                                    bVar.f5823o = jIntValue;
                                    long jMax = Math.max(jIntValue, 0L);
                                    bVar.f5823o = jMax;
                                    if (jMax > 5000000) {
                                        aVar = aVar3;
                                        try {
                                            aVar.c(jMax);
                                            bVar.f5823o = 0L;
                                        } catch (Exception unused) {
                                            bVar.f5822n = null;
                                        }
                                    } else {
                                        aVar = aVar3;
                                    }
                                } catch (Exception unused2) {
                                    aVar = aVar3;
                                }
                            } catch (Exception unused3) {
                                aVar = aVar3;
                                z11 = false;
                            }
                            bVar.f5826r = jNanoTime;
                        }
                    }
                    timestamp = false;
                    if (timestamp) {
                        if (aVar4 != null) {
                            j12 = aVar4.f17053b.nanoTime / 1000;
                        } else {
                            j12 = -9223372036854775807L;
                        }
                        if (aVar4 != null) {
                            j13 = aVar4.f17055e;
                        } else {
                            j13 = -1;
                        }
                        if (Math.abs(j12 - jNanoTime) > 5000000) {
                            bVar.f5810a.e(j13, j12, jNanoTime, jA2);
                        } else if (Math.abs(((j13 * 1000000) / ((long) bVar.f5815g)) - jA2) > 5000000) {
                            bVar.f5810a.d(j13, j12, jNanoTime, jA2);
                        } else if (jVar.f17048b == 4) {
                            jVar.a();
                        }
                        jVar.b(4);
                    }
                    if (bVar.f5825q) {
                    }
                    aVar = aVar3;
                }
            }
            z11 = false;
        } else {
            aVar = aVar2;
            z11 = false;
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        v8.j jVar2 = bVar.f5814f;
        jVar2.getClass();
        if (jVar2.f17048b == 2) {
            z11 = true;
        }
        if (z11) {
            v8.j.a aVar5 = jVar2.f17047a;
            jA = z.r(jNanoTime2 - (aVar5 != null ? aVar5.f17053b.nanoTime / 1000 : -9223372036854775807L), bVar.f5818j) + (((aVar5 != null ? aVar5.f17055e : -1L) * 1000000) / ((long) bVar.f5815g));
        } else {
            jA = bVar.f5830w == 0 ? (bVar.a() * 1000000) / ((long) bVar.f5815g) : bVar.f5820l + jNanoTime2;
            if (!z10) {
                jA = Math.max(0L, jA - bVar.f5823o);
            }
        }
        if (bVar.D != z11) {
            bVar.F = bVar.C;
            bVar.E = bVar.B;
        }
        long j15 = jNanoTime2 - bVar.F;
        com.google.android.exoplayer2.audio.b.a aVar6 = aVar;
        if (j15 < 1000000) {
            long jR2 = z.r(j15, bVar.f5818j) + bVar.E;
            long j16 = (j15 * 1000) / 1000000;
            jA = (((1000 - j16) * jR2) + (jA * j16)) / 1000;
        }
        if (!bVar.f5819k) {
            long j17 = bVar.B;
            if (jA > j17) {
                bVar.f5819k = true;
                aVar6.a(System.currentTimeMillis() - z.H(z.u(z.H(jA - j17), bVar.f5818j)));
            }
        }
        bVar.C = jNanoTime2;
        bVar.B = jA;
        bVar.D = z11;
        long jMin = Math.min(jA, (A() * 1000000) / ((long) this.t.f5877e));
        while (true) {
            arrayDeque = this.f5851j;
            if (arrayDeque.isEmpty() || jMin < arrayDeque.getFirst().d) {
                break;
            }
            this.x = arrayDeque.remove();
        }
        h hVar = this.x;
        long j18 = jMin - hVar.d;
        boolean zEquals = hVar.f5885a.equals(y0.d);
        c cVar = this.f5843b;
        if (zEquals) {
            jR = this.x.f5887c + j18;
        } else if (arrayDeque.isEmpty()) {
            com.google.android.exoplayer2.audio.k kVar = ((g) cVar).f5884c;
            if (kVar.f5920o >= 1024) {
                long j19 = kVar.f5919n;
                o oVar = kVar.f5915j;
                oVar.getClass();
                long j20 = j19 - ((long) ((oVar.f17083k * oVar.f17075b) * 2));
                int i17 = kVar.f5913h.f5805a;
                int i18 = kVar.f5912g.f5805a;
                if (i17 == i18) {
                    j10 = j20;
                    j11 = kVar.f5920o;
                } else {
                    j10 = j20 * ((long) i17);
                    j11 = kVar.f5920o * ((long) i18);
                }
                jE = z.E(j18, j10, j11);
            } else {
                jE = (long) (((double) kVar.f5909c) * j18);
            }
            jR = jE + this.x.f5887c;
        } else {
            h first = arrayDeque.getFirst();
            jR = first.f5887c - z.r(first.d - jMin, this.x.f5885a.f6923a);
        }
        return ((((g) cVar).f5883b.t * 1000000) / ((long) this.t.f5877e)) + jR;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void n() {
        if (this.Y) {
            this.Y = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void o() {
        this.G = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void p(v8.d dVar) {
        if (this.f5862v.equals(dVar)) {
            return;
        }
        this.f5862v = dVar;
        if (this.Y) {
            return;
        }
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void q() {
        ka.a.e(z.f13456a >= 21);
        ka.a.e(this.V);
        if (this.Y) {
            return;
        }
        this.Y = true;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void r(x xVar) {
        this.f5858q = xVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void reset() {
        flush();
        for (AudioProcessor audioProcessor : this.f5847f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f5848g) {
            audioProcessor2.reset();
        }
        this.U = false;
        this.f5842a0 = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void s() {
        this.U = true;
        if (C()) {
            v8.j jVar = this.f5850i.f5814f;
            jVar.getClass();
            jVar.a();
            this.f5861u.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void setVolume(float f10) {
        if (this.J != f10) {
            this.J = f10;
            J();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: T */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec  */
    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final boolean t(ByteBuffer byteBuffer, long j10, int i10) throws AudioSink.WriteException, T, AudioSink.InitializationException {
        boolean z10;
        boolean z11;
        int iB;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ByteBuffer byteBuffer2 = this.M;
        int i16 = 1;
        int i17 = 0;
        ka.a.c(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f5860s != null) {
            if (!e()) {
                return false;
            }
            f fVar = this.f5860s;
            f fVar2 = this.t;
            fVar.getClass();
            if (fVar2.f5876c == fVar.f5876c && fVar2.f5879g == fVar.f5879g && fVar2.f5877e == fVar.f5877e && fVar2.f5878f == fVar.f5878f && fVar2.d == fVar.d) {
                this.t = this.f5860s;
                this.f5860s = null;
                if (D(this.f5861u) && this.f5853l != 3) {
                    this.f5861u.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f5861u;
                    j0 j0Var = this.t.f5874a;
                    audioTrack.setOffloadDelayPadding(j0Var.B, j0Var.C);
                    this.f5844b0 = true;
                }
            } else {
                E();
                if (j()) {
                    return false;
                }
                flush();
            }
            a(j10);
        }
        boolean zC = C();
        i<AudioSink.InitializationException> iVar = this.f5855n;
        if (!zC) {
            try {
                B();
            } catch (AudioSink.InitializationException e4) {
                if (e4.isRecoverable) {
                    throw e4;
                }
                iVar.a(e4);
                return false;
            }
        }
        iVar.f5888a = null;
        if (this.H) {
            this.I = Math.max(0L, j10);
            this.G = false;
            this.H = false;
            if (this.f5852k && z.f13456a >= 23) {
                I(this.f5864y);
            }
            a(j10);
            if (this.U) {
                s();
            }
        }
        long jA = A();
        com.google.android.exoplayer2.audio.b bVar = this.f5850i;
        AudioTrack audioTrack2 = bVar.f5812c;
        audioTrack2.getClass();
        int playState = audioTrack2.getPlayState();
        if (bVar.f5816h) {
            if (playState == 2) {
                bVar.f5824p = false;
            } else if (playState != 1 || bVar.a() != 0) {
                z10 = bVar.f5824p;
                boolean zB = bVar.b(jA);
                bVar.f5824p = zB;
                if (z10) {
                    bVar.f5810a.b(bVar.f5813e, z.H(bVar.f5817i));
                }
                z11 = true;
            }
            z11 = false;
        } else {
            z10 = bVar.f5824p;
            boolean zB2 = bVar.b(jA);
            bVar.f5824p = zB2;
            if (z10 && !zB2 && playState != 1) {
                bVar.f5810a.b(bVar.f5813e, z.H(bVar.f5817i));
            }
            z11 = true;
        }
        if (!z11) {
            return false;
        }
        if (this.M == null) {
            ka.a.c(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            f fVar3 = this.t;
            if (fVar3.f5876c != 0 && this.F == 0) {
                int i18 = fVar3.f5879g;
                switch (i18) {
                    case 5:
                    case 6:
                    case 18:
                        iB = !(((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) ? BOFRecord.VERSION : v8.b.f17018a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                        break;
                    case 7:
                    case 8:
                        int iPosition = byteBuffer.position();
                        byte b10 = byteBuffer.get(iPosition);
                        if (b10 != -2) {
                            if (b10 == -1) {
                                i11 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                i14 = iPosition + 7;
                            } else if (b10 != 31) {
                                i11 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                i12 = iPosition + 5;
                            } else {
                                i11 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                i14 = iPosition + 6;
                            }
                            i13 = byteBuffer.get(i14) & 60;
                            iB = (((i13 >> 2) | i11) + 1) * 32;
                        } else {
                            i11 = (byteBuffer.get(iPosition + 5) & 1) << 6;
                            i12 = iPosition + 4;
                        }
                        i13 = byteBuffer.get(i12) & 252;
                        iB = (((i13 >> 2) | i11) + 1) * 32;
                        break;
                    case 9:
                        int iPosition2 = byteBuffer.position();
                        int i19 = z.f13456a;
                        int iReverseBytes = byteBuffer.getInt(iPosition2);
                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                        }
                        iB = v8.n.b(iReverseBytes);
                        if (iB == -1) {
                            throw new IllegalArgumentException();
                        }
                        break;
                    case 10:
                    case 16:
                        iB = 1024;
                        break;
                    case 11:
                    case 12:
                        iB = 2048;
                        break;
                    case 13:
                    default:
                        throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.a(38, "Unexpected audio encoding: ", i18));
                    case 14:
                        int iPosition3 = byteBuffer.position();
                        int iLimit = byteBuffer.limit() - 10;
                        int i20 = iPosition3;
                        while (true) {
                            if (i20 <= iLimit) {
                                int i21 = z.f13456a;
                                int iReverseBytes2 = byteBuffer.getInt(i20 + 4);
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                }
                                if ((iReverseBytes2 & (-2)) == -126718022) {
                                    i15 = i20 - iPosition3;
                                } else {
                                    i20++;
                                }
                            } else {
                                i15 = -1;
                            }
                        }
                        if (i15 != -1) {
                            iB = (40 << ((byteBuffer.get((byteBuffer.position() + i15) + ((byteBuffer.get((byteBuffer.position() + i15) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        } else {
                            iB = 0;
                        }
                        break;
                    case 15:
                        iB = 512;
                        break;
                    case 17:
                        byte[] bArr = new byte[16];
                        int iPosition4 = byteBuffer.position();
                        byteBuffer.get(bArr);
                        byteBuffer.position(iPosition4);
                        iB = v8.c.b(new i9.b(bArr, i16, i17)).f17026c;
                        break;
                }
                this.F = iB;
                if (iB == 0) {
                    return true;
                }
            }
            if (this.f5863w != null) {
                if (!e()) {
                    return false;
                }
                a(j10);
                this.f5863w = null;
            }
            long jZ = (((z() - this.f5846e.f5928o) * 1000000) / ((long) this.t.f5874a.f6195z)) + this.I;
            if (!this.G && Math.abs(jZ - j10) > 200000) {
                ((com.google.android.exoplayer2.audio.h.a) this.f5859r).a(new AudioSink.UnexpectedDiscontinuityException(j10, jZ));
                this.G = true;
            }
            if (this.G) {
                if (!e()) {
                    return false;
                }
                long j11 = j10 - jZ;
                this.I += j11;
                this.G = false;
                a(j10);
                AudioSink.a aVar = this.f5859r;
                if (aVar != null && j11 != 0) {
                    com.google.android.exoplayer2.audio.h.this.U0 = true;
                }
            }
            if (this.t.f5876c == 0) {
                this.B += (long) byteBuffer.remaining();
            } else {
                this.C += (long) (this.F * i10);
            }
            this.M = byteBuffer;
            this.N = i10;
        }
        F(j10);
        if (!this.M.hasRemaining()) {
            this.M = null;
            this.N = 0;
            return true;
        }
        if (!(bVar.f5831y != -9223372036854775807L && A() > 0 && SystemClock.elapsedRealtime() - bVar.f5831y >= 200)) {
            return false;
        }
        Log.w("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final int u(j0 j0Var) {
        if (!"audio/raw".equals(j0Var.f6183l)) {
            if (this.f5842a0 || !L(j0Var, this.f5862v)) {
                return x(j0Var, this.f5841a) != null ? 2 : 0;
            }
            return 2;
        }
        int i10 = j0Var.A;
        if (z.y(i10)) {
            return (i10 == 2 || (this.f5845c && i10 == 4)) ? 2 : 1;
        }
        a.a.m(33, "Invalid PCM encoding: ", i10, "DefaultAudioSink");
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public final void v(boolean z10) {
        H(y().f5885a, z10);
    }

    public final h y() {
        h hVar = this.f5863w;
        if (hVar != null) {
            return hVar;
        }
        ArrayDeque<h> arrayDeque = this.f5851j;
        return !arrayDeque.isEmpty() ? arrayDeque.getLast() : this.x;
    }

    public final long z() {
        f fVar = this.t;
        return fVar.f5876c == 0 ? this.B / ((long) fVar.f5875b) : this.C;
    }
}
