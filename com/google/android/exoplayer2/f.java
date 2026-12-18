package com.google.android.exoplayer2;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements d1, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6091a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f1 f6093c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u8.x f6094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u9.z f6096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j0[] f6097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6098i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6101l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t1.b f6092b = new t1.b(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6099j = Long.MIN_VALUE;

    public f(int i10) {
        this.f6091a = i10;
    }

    public abstract void A();

    public void B(boolean z10, boolean z11) {
    }

    public abstract void C(long j10, boolean z10);

    public void D() {
    }

    public void E() {
    }

    public void F() {
    }

    public abstract void G(j0[] j0VarArr, long j10, long j11);

    public final int H(t1.b bVar, DecoderInputBuffer decoderInputBuffer, int i10) {
        u9.z zVar = this.f6096g;
        zVar.getClass();
        int iB = zVar.b(bVar, decoderInputBuffer, i10);
        if (iB == -4) {
            if (decoderInputBuffer.f(4)) {
                this.f6099j = Long.MIN_VALUE;
                return this.f6100k ? -4 : -3;
            }
            long j10 = decoderInputBuffer.f5992e + this.f6098i;
            decoderInputBuffer.f5992e = j10;
            this.f6099j = Math.max(this.f6099j, j10);
        } else if (iB == -5) {
            j0 j0Var = (j0) bVar.f16149c;
            j0Var.getClass();
            if (j0Var.f6187p != Long.MAX_VALUE) {
                j0.a aVarA = j0Var.a();
                aVarA.f6209o = j0Var.f6187p + this.f6098i;
                bVar.f16149c = aVarA.a();
            }
        }
        return iB;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void d() {
        ka.a.e(this.f6095f == 1);
        this.f6092b.c();
        this.f6095f = 0;
        this.f6096g = null;
        this.f6097h = null;
        this.f6100k = false;
        A();
    }

    @Override // com.google.android.exoplayer2.d1
    public final u9.z e() {
        return this.f6096g;
    }

    @Override // com.google.android.exoplayer2.d1
    public final int getState() {
        return this.f6095f;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void h(f1 f1Var, j0[] j0VarArr, u9.z zVar, long j10, boolean z10, boolean z11, long j11, long j12) {
        ka.a.e(this.f6095f == 0);
        this.f6093c = f1Var;
        this.f6095f = 1;
        B(z10, z11);
        k(j0VarArr, zVar, j11, j12);
        this.f6100k = false;
        this.f6099j = j10;
        C(j10, z10);
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean i() {
        return this.f6099j == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void j(int i10, u8.x xVar) {
        this.d = i10;
        this.f6094e = xVar;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void k(j0[] j0VarArr, u9.z zVar, long j10, long j11) {
        ka.a.e(!this.f6100k);
        this.f6096g = zVar;
        if (this.f6099j == Long.MIN_VALUE) {
            this.f6099j = j10;
        }
        this.f6097h = j0VarArr;
        this.f6098i = j11;
        G(j0VarArr, j10, j11);
    }

    @Override // com.google.android.exoplayer2.d1
    public final void l() {
        this.f6100k = true;
    }

    @Override // com.google.android.exoplayer2.d1
    public final f m() {
        return this;
    }

    @Override // com.google.android.exoplayer2.d1
    public /* synthetic */ void o(float f10, float f11) {
    }

    @Override // com.google.android.exoplayer2.e1
    public int p() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.a1.b
    public void r(int i10, Object obj) {
    }

    @Override // com.google.android.exoplayer2.d1
    public final void reset() {
        ka.a.e(this.f6095f == 0);
        this.f6092b.c();
        D();
    }

    @Override // com.google.android.exoplayer2.d1
    public final void s() {
        u9.z zVar = this.f6096g;
        zVar.getClass();
        zVar.d();
    }

    @Override // com.google.android.exoplayer2.d1
    public final void start() {
        ka.a.e(this.f6095f == 1);
        this.f6095f = 2;
        E();
    }

    @Override // com.google.android.exoplayer2.d1
    public final void stop() {
        ka.a.e(this.f6095f == 2);
        this.f6095f = 1;
        F();
    }

    @Override // com.google.android.exoplayer2.d1
    public final long t() {
        return this.f6099j;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void u(long j10) {
        this.f6100k = false;
        this.f6099j = j10;
        C(j10, false);
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean v() {
        return this.f6100k;
    }

    @Override // com.google.android.exoplayer2.d1
    public ka.m w() {
        return null;
    }

    @Override // com.google.android.exoplayer2.d1
    public final int x() {
        return this.f6091a;
    }

    public final ExoPlaybackException y(j0 j0Var, Exception exc, boolean z10, int i10) {
        int i11;
        if (j0Var == null || this.f6101l) {
            i11 = 4;
        } else {
            this.f6101l = true;
            try {
                int iB = b(j0Var) & 7;
                this.f6101l = false;
                i11 = iB;
            } catch (ExoPlaybackException unused) {
                this.f6101l = false;
                i11 = 4;
            } catch (Throwable th2) {
                this.f6101l = false;
                throw th2;
            }
        }
        return ExoPlaybackException.createForRenderer(exc, getName(), this.d, j0Var, i11, z10, i10);
    }

    public final ExoPlaybackException z(MediaCodecUtil.DecoderQueryException decoderQueryException, j0 j0Var) {
        return y(j0Var, decoderQueryException, false, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
    }
}
