package ma;

import a.j;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.j0;
import java.nio.ByteBuffer;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.google.android.exoplayer2.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DecoderInputBuffer f14411m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q f14412n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f14413o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f14414p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f14415q;

    public b() {
        super(6);
        this.f14411m = new DecoderInputBuffer(1);
        this.f14412n = new q();
    }

    @Override // com.google.android.exoplayer2.f
    public final void A() {
        a aVar = this.f14414p;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void C(long j10, boolean z10) {
        this.f14415q = Long.MIN_VALUE;
        a aVar = this.f14414p;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void G(j0[] j0VarArr, long j10, long j11) {
        this.f14413o = j11;
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e1
    public final int b(j0 j0Var) {
        return "application/x-camera-motion".equals(j0Var.f6183l) ? j.a(4, 0, 0) : j.a(0, 0, 0);
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean c() {
        return i();
    }

    @Override // com.google.android.exoplayer2.d1, com.google.android.exoplayer2.e1
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.d1
    public final void q(long j10, long j11) {
        float[] fArr;
        while (!i() && this.f14415q < 100000 + j10) {
            DecoderInputBuffer decoderInputBuffer = this.f14411m;
            decoderInputBuffer.h();
            t1.b bVar = this.f6092b;
            bVar.c();
            if (H(bVar, decoderInputBuffer, 0) != -4 || decoderInputBuffer.f(4)) {
                return;
            }
            this.f14415q = decoderInputBuffer.f5992e;
            if (this.f14414p != null && !decoderInputBuffer.g()) {
                decoderInputBuffer.k();
                ByteBuffer byteBuffer = decoderInputBuffer.f5991c;
                int i10 = z.f13456a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    q qVar = this.f14412n;
                    qVar.z(iLimit, bArrArray);
                    qVar.B(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i11 = 0; i11 < 3; i11++) {
                        fArr2[i11] = Float.intBitsToFloat(qVar.e());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.f14414p.b(this.f14415q - this.f14413o, fArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.a1.b
    public final void r(int i10, Object obj) {
        if (i10 == 8) {
            this.f14414p = (a) obj;
        }
    }
}
