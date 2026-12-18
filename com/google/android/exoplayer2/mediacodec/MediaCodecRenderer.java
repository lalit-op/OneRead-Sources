package com.google.android.exoplayer2.mediacodec;

import a.j;
import a.m;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.j0;
import j9.g;
import j9.h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ka.o;
import ka.v;
import ka.z;
import u8.x;
import v8.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaCodecRenderer extends com.google.android.exoplayer2.f {
    public static final byte[] L0 = {0, 0, 1, 103, Field.SECTIONPAGES, -64, 11, -38, Field.PAGEREF, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, Field.GLOSSARY, -65, Field.NUMCHARS, Field.EQ, -61, Field.FILLIN, Field.ADDRESSBLOCK, 120};
    public j0 A;
    public long A0;
    public j0 B;
    public long B0;
    public DrmSession C;
    public boolean C0;
    public DrmSession D;
    public boolean D0;
    public MediaCrypto E;
    public boolean E0;
    public boolean F;
    public boolean F0;
    public final long G;
    public ExoPlaybackException G0;
    public float H;
    public w8.e H0;
    public float I;
    public long I0;
    public c J;
    public long J0;
    public j0 K;
    public int K0;
    public MediaFormat L;
    public boolean M;
    public float N;
    public ArrayDeque<d> O;
    public DecoderInitializationException P;
    public d X;
    public int Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f6277a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f6278b0;
    public boolean c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f6279d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f6280e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f6281f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f6282g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f6283h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f6284i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public h f6285j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f6286k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f6287l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c.b f6288m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f6289m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f6290n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ByteBuffer f6291n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6292o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f6293o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f6294p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f6295p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final DecoderInputBuffer f6296q;
    public boolean q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final DecoderInputBuffer f6297r;
    public boolean r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final DecoderInputBuffer f6298s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f6299s0;
    public final g t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f6300t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v<j0> f6301u;
    public int u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList<Long> f6302v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f6303v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final MediaCodec.BufferInfo f6304w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f6305w0;
    public final long[] x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f6306x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long[] f6307y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f6308y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long[] f6309z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f6310z0;

    public static final class a {
        public static void a(c.a aVar, x xVar) {
            x.a aVar2 = xVar.f16519a;
            aVar2.getClass();
            LogSessionId logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            LogSessionId logSessionId2 = aVar2.f16521a;
            if (logSessionId2.equals(logSessionId)) {
                return;
            }
            aVar.f6328b.setString("log-session-id", logSessionId2.getStringId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCodecRenderer(int i10, b bVar, float f10) {
        super(i10);
        androidx.appcompat.widget.wps.fc.codec.a aVar = e.R;
        this.f6288m = bVar;
        this.f6290n = aVar;
        this.f6292o = false;
        this.f6294p = f10;
        this.f6296q = new DecoderInputBuffer(0);
        this.f6297r = new DecoderInputBuffer(0);
        this.f6298s = new DecoderInputBuffer(2);
        g gVar = new g();
        this.t = gVar;
        this.f6301u = new v<>();
        this.f6302v = new ArrayList<>();
        this.f6304w = new MediaCodec.BufferInfo();
        this.H = 1.0f;
        this.I = 1.0f;
        this.G = -9223372036854775807L;
        this.x = new long[10];
        this.f6307y = new long[10];
        this.f6309z = new long[10];
        this.I0 = -9223372036854775807L;
        this.J0 = -9223372036854775807L;
        gVar.j(0);
        gVar.f5991c.order(ByteOrder.nativeOrder());
        this.N = -1.0f;
        this.Y = 0;
        this.u0 = 0;
        this.f6287l0 = -1;
        this.f6289m0 = -1;
        this.f6286k0 = -9223372036854775807L;
        this.A0 = -9223372036854775807L;
        this.B0 = -9223372036854775807L;
        this.f6303v0 = 0;
        this.f6305w0 = 0;
    }

    @Override // com.google.android.exoplayer2.f
    public void A() {
        this.A = null;
        this.I0 = -9223372036854775807L;
        this.J0 = -9223372036854775807L;
        this.K0 = 0;
        Q();
    }

    @Override // com.google.android.exoplayer2.f
    public void C(long j10, boolean z10) {
        int i10;
        this.C0 = false;
        this.D0 = false;
        this.F0 = false;
        if (this.q0) {
            this.t.h();
            this.f6298s.h();
            this.r0 = false;
        } else if (Q()) {
            Z();
        }
        v<j0> vVar = this.f6301u;
        synchronized (vVar) {
            i10 = vVar.d;
        }
        if (i10 > 0) {
            this.E0 = true;
        }
        this.f6301u.b();
        int i11 = this.K0;
        if (i11 != 0) {
            this.J0 = this.f6307y[i11 - 1];
            this.I0 = this.x[i11 - 1];
            this.K0 = 0;
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void G(j0[] j0VarArr, long j10, long j11) {
        if (this.J0 == -9223372036854775807L) {
            ka.a.e(this.I0 == -9223372036854775807L);
            this.I0 = j10;
            this.J0 = j11;
            return;
        }
        int i10 = this.K0;
        long[] jArr = this.f6307y;
        if (i10 == jArr.length) {
            long j12 = jArr[i10 - 1];
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Too many stream changes, so dropping offset: ");
            sb2.append(j12);
            Log.w("MediaCodecRenderer", sb2.toString());
        } else {
            this.K0 = i10 + 1;
        }
        int i11 = this.K0;
        int i12 = i11 - 1;
        this.x[i12] = j10;
        jArr[i12] = j11;
        this.f6309z[i11 - 1] = this.A0;
    }

    public final boolean I(long j10, long j11) throws ExoPlaybackException {
        g gVar;
        ka.a.e(!this.D0);
        g gVar2 = this.t;
        int i10 = gVar2.f13016j;
        if (!(i10 > 0)) {
            gVar = gVar2;
        } else {
            if (!k0(j10, j11, null, gVar2.f5991c, this.f6289m0, 0, i10, gVar2.f5992e, gVar2.g(), gVar2.f(4), this.B)) {
                return false;
            }
            gVar = gVar2;
            g0(gVar.f13015i);
            gVar.h();
        }
        if (this.C0) {
            this.D0 = true;
            return false;
        }
        boolean z10 = this.r0;
        DecoderInputBuffer decoderInputBuffer = this.f6298s;
        if (z10) {
            ka.a.e(gVar.l(decoderInputBuffer));
            this.r0 = false;
        }
        if (this.f6299s0) {
            if (gVar.f13016j > 0) {
                return true;
            }
            L();
            this.f6299s0 = false;
            Z();
            if (!this.q0) {
                return false;
            }
        }
        ka.a.e(!this.C0);
        t1.b bVar = this.f6092b;
        bVar.c();
        decoderInputBuffer.h();
        while (true) {
            decoderInputBuffer.h();
            int iH = H(bVar, decoderInputBuffer, 0);
            if (iH == -5) {
                e0(bVar);
                break;
            }
            if (iH != -4) {
                if (iH == -3) {
                    break;
                }
                throw new IllegalStateException();
            }
            if (decoderInputBuffer.f(4)) {
                this.C0 = true;
                break;
            }
            if (this.E0) {
                j0 j0Var = this.A;
                j0Var.getClass();
                this.B = j0Var;
                f0(j0Var, null);
                this.E0 = false;
            }
            decoderInputBuffer.k();
            if (!gVar.l(decoderInputBuffer)) {
                this.r0 = true;
                break;
            }
        }
        if (gVar.f13016j > 0) {
            gVar.k();
        }
        return (gVar.f13016j > 0) || this.C0 || this.f6299s0;
    }

    public abstract w8.g J(d dVar, j0 j0Var, j0 j0Var2);

    public MediaCodecDecoderException K(IllegalStateException illegalStateException, d dVar) {
        return new MediaCodecDecoderException(illegalStateException, dVar);
    }

    public final void L() {
        this.f6299s0 = false;
        this.t.h();
        this.f6298s.h();
        this.r0 = false;
        this.q0 = false;
    }

    @TargetApi(23)
    public final boolean M() throws ExoPlaybackException {
        if (this.f6306x0) {
            this.f6303v0 = 1;
            if (this.f6277a0 || this.c0) {
                this.f6305w0 = 3;
                return false;
            }
            this.f6305w0 = 2;
        } else {
            v0();
        }
        return true;
    }

    public final boolean N(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        boolean z11;
        MediaCodec.BufferInfo bufferInfo;
        boolean zK0;
        int iF;
        boolean z12;
        boolean z13 = this.f6289m0 >= 0;
        MediaCodec.BufferInfo bufferInfo2 = this.f6304w;
        if (!z13) {
            if (this.f6279d0 && this.f6308y0) {
                try {
                    iF = this.J.f(bufferInfo2);
                } catch (IllegalStateException unused) {
                    j0();
                    if (this.D0) {
                        m0();
                    }
                    return false;
                }
            } else {
                iF = this.J.f(bufferInfo2);
            }
            if (iF < 0) {
                if (iF != -2) {
                    if (this.f6284i0 && (this.C0 || this.f6303v0 == 2)) {
                        j0();
                    }
                    return false;
                }
                this.f6310z0 = true;
                MediaFormat mediaFormatB = this.J.b();
                if (this.Y != 0 && mediaFormatB.getInteger("width") == 32 && mediaFormatB.getInteger("height") == 32) {
                    this.f6283h0 = true;
                } else {
                    if (this.f6281f0) {
                        mediaFormatB.setInteger("channel-count", 1);
                    }
                    this.L = mediaFormatB;
                    this.M = true;
                }
                return true;
            }
            if (this.f6283h0) {
                this.f6283h0 = false;
                this.J.h(iF, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                j0();
                return false;
            }
            this.f6289m0 = iF;
            ByteBuffer byteBufferL = this.J.l(iF);
            this.f6291n0 = byteBufferL;
            if (byteBufferL != null) {
                byteBufferL.position(bufferInfo2.offset);
                this.f6291n0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f6280e0 && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j12 = this.A0;
                if (j12 != -9223372036854775807L) {
                    bufferInfo2.presentationTimeUs = j12;
                }
            }
            long j13 = bufferInfo2.presentationTimeUs;
            ArrayList<Long> arrayList = this.f6302v;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z12 = false;
                    break;
                }
                if (arrayList.get(i10).longValue() == j13) {
                    arrayList.remove(i10);
                    z12 = true;
                    break;
                }
                i10++;
            }
            this.f6293o0 = z12;
            long j14 = this.B0;
            long j15 = bufferInfo2.presentationTimeUs;
            this.f6295p0 = j14 == j15;
            w0(j15);
        }
        if (this.f6279d0 && this.f6308y0) {
            try {
                z10 = false;
                z11 = true;
                try {
                    zK0 = k0(j10, j11, this.J, this.f6291n0, this.f6289m0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f6293o0, this.f6295p0, this.B);
                    bufferInfo = bufferInfo2;
                } catch (IllegalStateException unused2) {
                    j0();
                    if (this.D0) {
                        m0();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = true;
            bufferInfo = bufferInfo2;
            zK0 = k0(j10, j11, this.J, this.f6291n0, this.f6289m0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f6293o0, this.f6295p0, this.B);
        }
        if (zK0) {
            g0(bufferInfo.presentationTimeUs);
            boolean z14 = (bufferInfo.flags & 4) != 0;
            this.f6289m0 = -1;
            this.f6291n0 = null;
            if (!z14) {
                return z11;
            }
            j0();
        }
        return z10;
    }

    public final boolean O() throws ExoPlaybackException {
        c cVar = this.J;
        if (cVar == null || this.f6303v0 == 2 || this.C0) {
            return false;
        }
        int i10 = this.f6287l0;
        DecoderInputBuffer decoderInputBuffer = this.f6297r;
        if (i10 < 0) {
            int iE = cVar.e();
            this.f6287l0 = iE;
            if (iE < 0) {
                return false;
            }
            decoderInputBuffer.f5991c = this.J.j(iE);
            decoderInputBuffer.h();
        }
        if (this.f6303v0 == 1) {
            if (!this.f6284i0) {
                this.f6308y0 = true;
                this.J.n(this.f6287l0, 0, 0L, 4);
                this.f6287l0 = -1;
                decoderInputBuffer.f5991c = null;
            }
            this.f6303v0 = 2;
            return false;
        }
        if (this.f6282g0) {
            this.f6282g0 = false;
            decoderInputBuffer.f5991c.put(L0);
            this.J.n(this.f6287l0, 38, 0L, 0);
            this.f6287l0 = -1;
            decoderInputBuffer.f5991c = null;
            this.f6306x0 = true;
            return true;
        }
        if (this.u0 == 1) {
            for (int i11 = 0; i11 < this.K.f6185n.size(); i11++) {
                decoderInputBuffer.f5991c.put(this.K.f6185n.get(i11));
            }
            this.u0 = 2;
        }
        int iPosition = decoderInputBuffer.f5991c.position();
        t1.b bVar = this.f6092b;
        bVar.c();
        try {
            int iH = H(bVar, decoderInputBuffer, 0);
            if (i()) {
                this.B0 = this.A0;
            }
            if (iH == -3) {
                return false;
            }
            if (iH == -5) {
                if (this.u0 == 2) {
                    decoderInputBuffer.h();
                    this.u0 = 1;
                }
                e0(bVar);
                return true;
            }
            if (decoderInputBuffer.f(4)) {
                if (this.u0 == 2) {
                    decoderInputBuffer.h();
                    this.u0 = 1;
                }
                this.C0 = true;
                if (!this.f6306x0) {
                    j0();
                    return false;
                }
                try {
                    if (!this.f6284i0) {
                        this.f6308y0 = true;
                        this.J.n(this.f6287l0, 0, 0L, 4);
                        this.f6287l0 = -1;
                        decoderInputBuffer.f5991c = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e4) {
                    throw y(this.A, e4, false, z.q(e4.getErrorCode()));
                }
            }
            if (!this.f6306x0 && !decoderInputBuffer.f(1)) {
                decoderInputBuffer.h();
                if (this.u0 == 2) {
                    this.u0 = 1;
                }
                return true;
            }
            boolean zF = decoderInputBuffer.f(1073741824);
            w8.c cVar2 = decoderInputBuffer.f5990b;
            if (zF) {
                if (iPosition == 0) {
                    cVar2.getClass();
                } else {
                    if (cVar2.d == null) {
                        int[] iArr = new int[1];
                        cVar2.d = iArr;
                        cVar2.f17588i.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = cVar2.d;
                    iArr2[0] = iArr2[0] + iPosition;
                }
            }
            if (this.Z && !zF) {
                ByteBuffer byteBuffer = decoderInputBuffer.f5991c;
                byte[] bArr = o.f13407a;
                int iPosition2 = byteBuffer.position();
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int i14 = i12 + 1;
                    if (i14 >= iPosition2) {
                        byteBuffer.clear();
                        break;
                    }
                    int i15 = byteBuffer.get(i12) & 255;
                    if (i13 == 3) {
                        if (i15 == 1 && (byteBuffer.get(i14) & 31) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            byteBufferDuplicate.position(i12 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer.position(0);
                            byteBuffer.put(byteBufferDuplicate);
                            break;
                        }
                    } else if (i15 == 0) {
                        i13++;
                    }
                    if (i15 != 0) {
                        i13 = 0;
                    }
                    i12 = i14;
                }
                if (decoderInputBuffer.f5991c.position() == 0) {
                    return true;
                }
                this.Z = false;
            }
            long j10 = decoderInputBuffer.f5992e;
            h hVar = this.f6285j0;
            if (hVar != null) {
                j0 j0Var = this.A;
                if (hVar.f13019b == 0) {
                    hVar.f13018a = j10;
                }
                if (!hVar.f13020c) {
                    ByteBuffer byteBuffer2 = decoderInputBuffer.f5991c;
                    byteBuffer2.getClass();
                    int i16 = 0;
                    int i17 = 0;
                    for (int i18 = 4; i16 < i18; i18 = 4) {
                        i17 = (i17 << 8) | (byteBuffer2.get(i16) & 255);
                        i16++;
                    }
                    int iB = n.b(i17);
                    if (iB == -1) {
                        hVar.f13020c = true;
                        hVar.f13019b = 0L;
                        hVar.f13018a = decoderInputBuffer.f5992e;
                        Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                        j10 = decoderInputBuffer.f5992e;
                    } else {
                        long jMax = Math.max(0L, ((hVar.f13019b - 529) * 1000000) / j0Var.f6195z) + hVar.f13018a;
                        hVar.f13019b += (long) iB;
                        j10 = jMax;
                    }
                }
                long j11 = this.A0;
                h hVar2 = this.f6285j0;
                j0 j0Var2 = this.A;
                hVar2.getClass();
                this.A0 = Math.max(j11, Math.max(0L, ((hVar2.f13019b - 529) * 1000000) / j0Var2.f6195z) + hVar2.f13018a);
            } else {
                zF = zF;
            }
            if (decoderInputBuffer.g()) {
                this.f6302v.add(Long.valueOf(j10));
            }
            if (this.E0) {
                this.f6301u.a(j10, this.A);
                this.E0 = false;
            }
            this.A0 = Math.max(this.A0, j10);
            decoderInputBuffer.k();
            if (decoderInputBuffer.f(268435456)) {
                X(decoderInputBuffer);
            }
            i0(decoderInputBuffer);
            try {
                if (zF) {
                    this.J.m(this.f6287l0, cVar2, j10);
                } else {
                    this.J.n(this.f6287l0, decoderInputBuffer.f5991c.limit(), j10, 0);
                }
                this.f6287l0 = -1;
                decoderInputBuffer.f5991c = null;
                this.f6306x0 = true;
                this.u0 = 0;
                this.H0.f17594c++;
                return true;
            } catch (MediaCodec.CryptoException e10) {
                throw y(this.A, e10, false, z.q(e10.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e11) {
            b0(e11);
            l0(0);
            P();
            return true;
        }
    }

    public final void P() {
        try {
            this.J.flush();
        } finally {
            o0();
        }
    }

    public final boolean Q() {
        if (this.J == null) {
            return false;
        }
        if (this.f6305w0 == 3 || this.f6277a0 || ((this.f6278b0 && !this.f6310z0) || (this.c0 && this.f6308y0))) {
            m0();
            return true;
        }
        P();
        return false;
    }

    public final List<d> R(boolean z10) {
        j0 j0Var = this.A;
        e eVar = this.f6290n;
        ArrayList arrayListU = U(eVar, j0Var, z10);
        if (arrayListU.isEmpty() && z10) {
            arrayListU = U(eVar, this.A, false);
            if (!arrayListU.isEmpty()) {
                String str = this.A.f6183l;
                String strValueOf = String.valueOf(arrayListU);
                StringBuilder sbF = a.a.f(strValueOf.length() + j.f(str, 99), "Drm session requires secure decoder for ", str, ", but no secure decoder available. Trying to proceed with ", strValueOf);
                sbF.append(".");
                Log.w("MediaCodecRenderer", sbF.toString());
            }
        }
        return arrayListU;
    }

    public boolean S() {
        return false;
    }

    public abstract float T(float f10, j0[] j0VarArr);

    public abstract ArrayList U(e eVar, j0 j0Var, boolean z10);

    public final x8.e V(DrmSession drmSession) throws ExoPlaybackException {
        w8.b bVarG = drmSession.g();
        if (bVarG == null || (bVarG instanceof x8.e)) {
            return (x8.e) bVarG;
        }
        String strValueOf = String.valueOf(bVarG);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 43);
        sb2.append("Expecting FrameworkCryptoConfig but found: ");
        sb2.append(strValueOf);
        throw y(this.A, new IllegalArgumentException(sb2.toString()), false, 6001);
    }

    public abstract c.a W(d dVar, j0 j0Var, MediaCrypto mediaCrypto, float f10);

    public void X(DecoderInputBuffer decoderInputBuffer) {
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b  */
    public final void Y(d dVar, MediaCrypto mediaCrypto) {
        float fT;
        int i10;
        boolean z10;
        boolean z11;
        String str = dVar.f6331a;
        int i11 = z.f13456a;
        if (i11 < 23) {
            fT = -1.0f;
        } else {
            float f10 = this.I;
            j0[] j0VarArr = this.f6097h;
            j0VarArr.getClass();
            fT = T(f10, j0VarArr);
        }
        float f11 = fT > this.f6294p ? fT : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c.a aVarW = W(dVar, this.A, mediaCrypto, f11);
        if (i11 >= 31) {
            x xVar = this.f6094e;
            xVar.getClass();
            a.a(aVarW, xVar);
        }
        try {
            String strValueOf = String.valueOf(str);
            m.l(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            this.J = this.f6288m.a(aVarW);
            m.B();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.X = dVar;
            this.N = f11;
            this.K = this.A;
            if (i11 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = z.d;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i10 = 2;
                } else if (i11 < 24) {
                    i10 = 0;
                } else {
                    i10 = 0;
                }
            } else if (i11 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i10 = 0;
            } else {
                String str3 = z.f13457b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            }
            this.Y = i10;
            this.Z = i11 < 21 && this.K.f6185n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.f6277a0 = i11 < 18 || (i11 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i11 == 19 && z.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            this.f6278b0 = i11 == 29 && "c2.android.aac.decoder".equals(str);
            if (i11 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
                if (i11 <= 19) {
                    String str4 = z.f13457b;
                    z10 = ("hb2000".equals(str4) || "stvm8".equals(str4)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str));
                }
            }
            this.c0 = z10;
            this.f6279d0 = i11 == 21 && "OMX.google.aac.decoder".equals(str);
            if (i11 < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(z.f13458c)) {
                String str5 = z.f13457b;
                if (str5.startsWith("baffin") || str5.startsWith("grand") || str5.startsWith("fortuna") || str5.startsWith("gprimelte") || str5.startsWith("j2y18lte") || str5.startsWith("ms01")) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            this.f6280e0 = z11;
            this.f6281f0 = i11 <= 18 && this.K.f6194y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
            String str6 = dVar.f6331a;
            this.f6284i0 = ((i11 <= 25 && "OMX.rk.video_decoder.avc".equals(str6)) || ((i11 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str6)) || ((i11 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str6) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str6))) || ("Amazon".equals(z.f13458c) && "AFTS".equals(z.d) && dVar.f6335f)))) || S();
            this.J.a();
            if ("c2.android.mp3.decoder".equals(str6)) {
                this.f6285j0 = new h();
            }
            if (this.f6095f == 2) {
                this.f6286k0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.H0.f17592a++;
            c0(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th2) {
            m.B();
            throw th2;
        }
    }

    public final void Z() throws ExoPlaybackException {
        j0 j0Var;
        if (this.J != null || this.q0 || (j0Var = this.A) == null) {
            return;
        }
        if (this.D == null && s0(j0Var)) {
            j0 j0Var2 = this.A;
            L();
            String str = j0Var2.f6183l;
            boolean zEquals = "audio/mp4a-latm".equals(str);
            g gVar = this.t;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                gVar.getClass();
                gVar.f13017k = 32;
            } else {
                gVar.getClass();
                gVar.f13017k = 1;
            }
            this.q0 = true;
            return;
        }
        q0(this.D);
        String str2 = this.A.f6183l;
        DrmSession drmSession = this.C;
        if (drmSession != null) {
            if (this.E == null) {
                x8.e eVarV = V(drmSession);
                if (eVarV != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(eVarV.f18735a, eVarV.f18736b);
                        this.E = mediaCrypto;
                        this.F = !eVarV.f18737c && mediaCrypto.requiresSecureDecoderComponent(str2);
                    } catch (MediaCryptoException e4) {
                        throw y(this.A, e4, false, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
                    }
                } else if (this.C.a() == null) {
                    return;
                }
            }
            if (x8.e.d) {
                int state = this.C.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException drmSessionExceptionA = this.C.a();
                    drmSessionExceptionA.getClass();
                    throw y(this.A, drmSessionExceptionA, false, drmSessionExceptionA.errorCode);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            a0(this.E, this.F);
        } catch (DecoderInitializationException e10) {
            throw y(this.A, e10, false, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.d1
    public boolean a() {
        boolean zA;
        if (this.A == null) {
            return false;
        }
        if (i()) {
            zA = this.f6100k;
        } else {
            u9.z zVar = this.f6096g;
            zVar.getClass();
            zA = zVar.a();
        }
        if (!zA) {
            if (!(this.f6289m0 >= 0) && (this.f6286k0 == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.f6286k0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0049 A[SYNTHETIC] */
    public final void a0(MediaCrypto mediaCrypto, boolean z10) throws DecoderInitializationException {
        DecoderInitializationException decoderInitializationException;
        DecoderInitializationException decoderInitializationException2;
        if (this.O == null) {
            try {
                List<d> listR = R(z10);
                ArrayDeque<d> arrayDeque = new ArrayDeque<>();
                this.O = arrayDeque;
                if (this.f6292o) {
                    arrayDeque.addAll(listR);
                } else if (!listR.isEmpty()) {
                    this.O.add(listR.get(0));
                }
                this.P = null;
            } catch (MediaCodecUtil.DecoderQueryException e4) {
                throw new DecoderInitializationException(this.A, e4, z10, -49998);
            }
        }
        if (this.O.isEmpty()) {
            throw new DecoderInitializationException(this.A, (Throwable) null, z10, -49999);
        }
        d dVarPeekFirst = this.O.peekFirst();
        while (this.J == null) {
            d dVarPeekFirst2 = this.O.peekFirst();
            if (!r0(dVarPeekFirst2)) {
                return;
            }
            try {
                Y(dVarPeekFirst2, mediaCrypto);
            } catch (Exception e10) {
                if (dVarPeekFirst2 != dVarPeekFirst) {
                    throw e10;
                }
                try {
                    Log.w("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    Y(dVarPeekFirst2, mediaCrypto);
                } catch (Exception e11) {
                    String strValueOf = String.valueOf(dVarPeekFirst2);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                    sb2.append("Failed to initialize decoder: ");
                    sb2.append(strValueOf);
                    ka.a.i("MediaCodecRenderer", sb2.toString(), e11);
                    this.O.removeFirst();
                    decoderInitializationException = new DecoderInitializationException(this.A, e11, z10, dVarPeekFirst2);
                    b0(decoderInitializationException);
                    decoderInitializationException2 = this.P;
                    if (decoderInitializationException2 == null) {
                        this.P = decoderInitializationException;
                    } else {
                        this.P = DecoderInitializationException.access$000(decoderInitializationException2, decoderInitializationException);
                    }
                    if (!this.O.isEmpty()) {
                        throw this.P;
                    }
                }
                String strValueOf2 = String.valueOf(dVarPeekFirst2);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 30);
                sb3.append("Failed to initialize decoder: ");
                sb3.append(strValueOf2);
                ka.a.i("MediaCodecRenderer", sb3.toString(), e11);
                this.O.removeFirst();
                decoderInitializationException = new DecoderInitializationException(this.A, e11, z10, dVarPeekFirst2);
                b0(decoderInitializationException);
                decoderInitializationException2 = this.P;
                if (decoderInitializationException2 == null) {
                    this.P = decoderInitializationException;
                } else {
                    this.P = DecoderInitializationException.access$000(decoderInitializationException2, decoderInitializationException);
                }
                if (!this.O.isEmpty()) {
                    throw this.P;
                }
            }
        }
        this.O = null;
    }

    @Override // com.google.android.exoplayer2.e1
    public final int b(j0 j0Var) throws ExoPlaybackException {
        try {
            return t0(this.f6290n, j0Var);
        } catch (MediaCodecUtil.DecoderQueryException e4) {
            throw z(e4, j0Var);
        }
    }

    public abstract void b0(Exception exc);

    @Override // com.google.android.exoplayer2.d1
    public boolean c() {
        return this.D0;
    }

    public abstract void c0(String str, long j10, long j11);

    public abstract void d0(String str);

    /* JADX WARN: Code duplicated, block: B:115:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:99:0x010f  */
    public w8.g e0(t1.b bVar) {
        boolean z10;
        int i10;
        x8.e eVarV;
        boolean z11 = true;
        this.E0 = true;
        j0 j0Var = (j0) bVar.f16149c;
        j0Var.getClass();
        String str = j0Var.f6183l;
        if (str == null) {
            throw y(j0Var, new IllegalArgumentException(), false, PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        DrmSession drmSession = (DrmSession) bVar.f16148b;
        DrmSession drmSession2 = this.D;
        if (drmSession2 != drmSession) {
            if (drmSession != null) {
                drmSession.b(null);
            }
            if (drmSession2 != null) {
                drmSession2.c(null);
            }
        }
        this.D = drmSession;
        this.A = j0Var;
        if (this.q0) {
            this.f6299s0 = true;
            return null;
        }
        c cVar = this.J;
        if (cVar == null) {
            this.O = null;
            Z();
            return null;
        }
        d dVar = this.X;
        j0 j0Var2 = this.K;
        DrmSession drmSession3 = this.C;
        if (drmSession3 != drmSession) {
            if (drmSession != null && drmSession3 != null && z.f13456a >= 23) {
                UUID uuid = i.f6154e;
                if (!uuid.equals(drmSession3.d()) && !uuid.equals(drmSession.d()) && (eVarV = V(drmSession)) != null) {
                    z10 = !dVar.f6335f && (eVarV.f18737c ? false : drmSession.f(str));
                }
            }
        }
        if (z10) {
            if (this.f6306x0) {
                this.f6303v0 = 1;
                this.f6305w0 = 3;
            } else {
                m0();
                Z();
            }
            return new w8.g(dVar.f6331a, j0Var2, j0Var, 0, 128);
        }
        boolean z12 = this.D != this.C;
        ka.a.e(!z12 || z.f13456a >= 23);
        w8.g gVarJ = J(dVar, j0Var2, j0Var);
        int i11 = gVarJ.d;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (u0(j0Var)) {
                        this.K = j0Var;
                        if (z12 && !M()) {
                            i10 = 2;
                        }
                    } else {
                        i10 = 16;
                    }
                } else if (u0(j0Var)) {
                    this.f6300t0 = true;
                    this.u0 = 1;
                    int i12 = this.Y;
                    if (i12 != 2) {
                        if (i12 != 1) {
                            z11 = false;
                        } else if (j0Var.f6188q != j0Var2.f6188q || j0Var.f6189r != j0Var2.f6189r) {
                            z11 = false;
                        }
                    }
                    this.f6282g0 = z11;
                    this.K = j0Var;
                    if (z12 && !M()) {
                        i10 = 2;
                    }
                } else {
                    i10 = 16;
                }
            } else if (u0(j0Var)) {
                this.K = j0Var;
                if (!z12) {
                    if (this.f6306x0) {
                        this.f6303v0 = 1;
                        if (this.f6277a0 || this.c0) {
                            this.f6305w0 = 3;
                            z11 = false;
                        } else {
                            this.f6305w0 = 1;
                        }
                    }
                    if (!z11) {
                        i10 = 2;
                    }
                } else if (!M()) {
                    i10 = 2;
                }
            } else {
                i10 = 16;
            }
            return (gVarJ.d != 0 || (this.J == cVar && this.f6305w0 != 3)) ? gVarJ : new w8.g(dVar.f6331a, j0Var2, j0Var, 0, i10);
        }
        if (this.f6306x0) {
            this.f6303v0 = 1;
            this.f6305w0 = 3;
        } else {
            m0();
            Z();
        }
        i10 = 0;
        if (gVarJ.d != 0) {
        }
    }

    public abstract void f0(j0 j0Var, MediaFormat mediaFormat);

    public void g0(long j10) {
        while (true) {
            int i10 = this.K0;
            if (i10 == 0) {
                return;
            }
            long[] jArr = this.f6309z;
            if (j10 < jArr[0]) {
                return;
            }
            long[] jArr2 = this.x;
            this.I0 = jArr2[0];
            long[] jArr3 = this.f6307y;
            this.J0 = jArr3[0];
            int i11 = i10 - 1;
            this.K0 = i11;
            System.arraycopy(jArr2, 1, jArr2, 0, i11);
            System.arraycopy(jArr3, 1, jArr3, 0, this.K0);
            System.arraycopy(jArr, 1, jArr, 0, this.K0);
            h0();
        }
    }

    public abstract void h0();

    public abstract void i0(DecoderInputBuffer decoderInputBuffer);

    @TargetApi(23)
    public final void j0() throws ExoPlaybackException {
        int i10 = this.f6305w0;
        if (i10 == 1) {
            P();
            return;
        }
        if (i10 == 2) {
            P();
            v0();
        } else if (i10 != 3) {
            this.D0 = true;
            n0();
        } else {
            m0();
            Z();
        }
    }

    public abstract boolean k0(long j10, long j11, c cVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, j0 j0Var);

    public final boolean l0(int i10) throws ExoPlaybackException {
        t1.b bVar = this.f6092b;
        bVar.c();
        DecoderInputBuffer decoderInputBuffer = this.f6296q;
        decoderInputBuffer.h();
        int iH = H(bVar, decoderInputBuffer, i10 | 4);
        if (iH == -5) {
            e0(bVar);
            return true;
        }
        if (iH != -4 || !decoderInputBuffer.f(4)) {
            return false;
        }
        this.C0 = true;
        j0();
        return false;
    }

    public final void m0() {
        try {
            c cVar = this.J;
            if (cVar != null) {
                cVar.release();
                this.H0.f17593b++;
                d0(this.X.f6331a);
            }
            this.J = null;
            try {
                MediaCrypto mediaCrypto = this.E;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.E = null;
                q0(null);
                p0();
            }
        } catch (Throwable th2) {
            this.J = null;
            try {
                MediaCrypto mediaCrypto2 = this.E;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.E = null;
                q0(null);
                p0();
            }
        }
    }

    public void n0() {
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.d1
    public void o(float f10, float f11) throws ExoPlaybackException {
        this.H = f10;
        this.I = f11;
        u0(this.K);
    }

    public void o0() {
        this.f6287l0 = -1;
        this.f6297r.f5991c = null;
        this.f6289m0 = -1;
        this.f6291n0 = null;
        this.f6286k0 = -9223372036854775807L;
        this.f6308y0 = false;
        this.f6306x0 = false;
        this.f6282g0 = false;
        this.f6283h0 = false;
        this.f6293o0 = false;
        this.f6295p0 = false;
        this.f6302v.clear();
        this.A0 = -9223372036854775807L;
        this.B0 = -9223372036854775807L;
        h hVar = this.f6285j0;
        if (hVar != null) {
            hVar.f13018a = 0L;
            hVar.f13019b = 0L;
            hVar.f13020c = false;
        }
        this.f6303v0 = 0;
        this.f6305w0 = 0;
        this.u0 = this.f6300t0 ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.e1
    public final int p() {
        return 8;
    }

    public final void p0() {
        o0();
        this.G0 = null;
        this.f6285j0 = null;
        this.O = null;
        this.X = null;
        this.K = null;
        this.L = null;
        this.M = false;
        this.f6310z0 = false;
        this.N = -1.0f;
        this.Y = 0;
        this.Z = false;
        this.f6277a0 = false;
        this.f6278b0 = false;
        this.c0 = false;
        this.f6279d0 = false;
        this.f6280e0 = false;
        this.f6281f0 = false;
        this.f6284i0 = false;
        this.f6300t0 = false;
        this.u0 = 0;
        this.F = false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009d A[Catch: IllegalStateException -> 0x009f, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x009f, blocks: (B:8:0x000f, B:10:0x0013, B:12:0x0017, B:14:0x001b, B:17:0x0023, B:19:0x002a, B:20:0x002f, B:48:0x0080, B:50:0x009a, B:51:0x009c, B:52:0x009d, B:23:0x0036, B:25:0x003a, B:26:0x0043, B:28:0x004e, B:30:0x0054, B:37:0x0064, B:39:0x006a, B:41:0x0070, B:49:0x0084), top: B:82:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    @Override // com.google.android.exoplayer2.d1
    public final void q(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        boolean z11 = false;
        if (this.F0) {
            this.F0 = false;
            j0();
        }
        ExoPlaybackException exoPlaybackException = this.G0;
        if (exoPlaybackException != null) {
            this.G0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.D0) {
                n0();
                return;
            }
            if (this.A != null || l0(2)) {
                Z();
                if (!this.q0) {
                    if (this.J != null) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        m.l("drainAndFeed");
                        while (N(j10, j11)) {
                            long j12 = this.G;
                            if (!(j12 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j12)) {
                                break;
                            }
                        }
                        while (O()) {
                            long j13 = this.G;
                            if (!(j13 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j13)) {
                                break;
                            }
                        }
                    } else {
                        w8.e eVar = this.H0;
                        int i10 = eVar.d;
                        u9.z zVar = this.f6096g;
                        zVar.getClass();
                        eVar.d = i10 + zVar.e(j10 - this.f6098i);
                        l0(1);
                    }
                    synchronized (this.H0) {
                    }
                }
                m.l("bypassRender");
                while (I(j10, j11)) {
                }
                m.B();
                synchronized (this.H0) {
                }
            }
        } catch (IllegalStateException e4) {
            int i11 = z.f13456a;
            if (i11 < 21 || !(e4 instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e4.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            if (!z10) {
                throw e4;
            }
            b0(e4);
            if (i11 >= 21) {
                if (e4 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e4).isRecoverable() : false) {
                    z11 = true;
                }
            }
            if (z11) {
                m0();
            }
            throw y(this.A, K(e4, this.X), z11, PlaybackException.ERROR_CODE_DECODING_FAILED);
        }
    }

    public final void q0(DrmSession drmSession) {
        DrmSession drmSession2 = this.C;
        if (drmSession2 != drmSession) {
            if (drmSession != null) {
                drmSession.b(null);
            }
            if (drmSession2 != null) {
                drmSession2.c(null);
            }
        }
        this.C = drmSession;
    }

    public boolean r0(d dVar) {
        return true;
    }

    public boolean s0(j0 j0Var) {
        return false;
    }

    public abstract int t0(e eVar, j0 j0Var);

    public final boolean u0(j0 j0Var) throws ExoPlaybackException {
        if (z.f13456a >= 23 && this.J != null && this.f6305w0 != 3 && this.f6095f != 0) {
            float f10 = this.I;
            j0[] j0VarArr = this.f6097h;
            j0VarArr.getClass();
            float fT = T(f10, j0VarArr);
            float f11 = this.N;
            if (f11 == fT) {
                return true;
            }
            if (fT == -1.0f) {
                if (this.f6306x0) {
                    this.f6303v0 = 1;
                    this.f6305w0 = 3;
                    return false;
                }
                m0();
                Z();
                return false;
            }
            if (f11 == -1.0f && fT <= this.f6294p) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fT);
            this.J.c(bundle);
            this.N = fT;
        }
        return true;
    }

    public final void v0() throws ExoPlaybackException {
        try {
            this.E.setMediaDrmSession(V(this.D).f18736b);
            q0(this.D);
            this.f6303v0 = 0;
            this.f6305w0 = 0;
        } catch (MediaCryptoException e4) {
            throw y(this.A, e4, false, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    public final void w0(long j10) {
        boolean z10;
        j0 j0VarF;
        j0 j0VarE = this.f6301u.e(j10);
        if (j0VarE == null && this.M) {
            v<j0> vVar = this.f6301u;
            synchronized (vVar) {
                j0VarF = vVar.d == 0 ? null : vVar.f();
            }
            j0VarE = j0VarF;
        }
        if (j0VarE != null) {
            this.B = j0VarE;
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || (this.M && this.B != null)) {
            f0(this.B, this.L);
            this.M = false;
        }
    }

    public static class DecoderInitializationException extends Exception {
        public final d codecInfo;
        public final String diagnosticInfo;
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(j0 j0Var, Throwable th2, boolean z10, int i10) {
            String strValueOf = String.valueOf(j0Var);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
            sb2.append("Decoder init failed: [");
            sb2.append(i10);
            sb2.append("], ");
            sb2.append(strValueOf);
            String string = sb2.toString();
            String str = j0Var.f6183l;
            String str2 = i10 < 0 ? "neg_" : "";
            int iAbs = Math.abs(i10);
            StringBuilder sb3 = new StringBuilder(str2.length() + 71);
            sb3.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb3.append(str2);
            sb3.append(iAbs);
            this(string, th2, str, z10, null, sb3.toString(), null);
        }

        public DecoderInitializationException(String str, Throwable th2, String str2, boolean z10, d dVar, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th2);
            this.mimeType = str2;
            this.secureDecoderRequired = z10;
            this.codecInfo = dVar;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }

        public static DecoderInitializationException access$000(DecoderInitializationException decoderInitializationException, DecoderInitializationException decoderInitializationException2) {
            return new DecoderInitializationException(decoderInitializationException.getMessage(), decoderInitializationException.getCause(), decoderInitializationException.mimeType, decoderInitializationException.secureDecoderRequired, decoderInitializationException.codecInfo, decoderInitializationException.diagnosticInfo, decoderInitializationException2);
        }

        public DecoderInitializationException(j0 j0Var, Throwable th2, boolean z10, d dVar) {
            String str = dVar.f6331a;
            String strValueOf = String.valueOf(j0Var);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + j.f(str, 23));
            sb2.append("Decoder init failed: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(strValueOf);
            this(sb2.toString(), th2, j0Var.f6183l, z10, dVar, (z.f13456a < 21 || !(th2 instanceof MediaCodec.CodecException)) ? null : ((MediaCodec.CodecException) th2).getDiagnosticInfo(), null);
        }
    }
}
