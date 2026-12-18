package k9;

import a.j;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.j0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.exoplayer2.f implements Handler.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f13369m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f13370n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f13371o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f13372p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f13373q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13375s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f13376u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f13377v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d0.b bVar, Looper looper) {
        Handler handler;
        super(5);
        c.a aVar = c.f13367a;
        this.f13370n = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = z.f13456a;
            handler = new Handler(looper, this);
        }
        this.f13371o = handler;
        this.f13369m = aVar;
        this.f13372p = new d();
        this.f13376u = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.f
    public final void A() {
        this.f13377v = null;
        this.f13376u = -9223372036854775807L;
        this.f13373q = null;
    }

    @Override // com.google.android.exoplayer2.f
    public final void C(long j10, boolean z10) {
        this.f13377v = null;
        this.f13376u = -9223372036854775807L;
        this.f13374r = false;
        this.f13375s = false;
    }

    @Override // com.google.android.exoplayer2.f
    public final void G(j0[] j0VarArr, long j10, long j11) {
        this.f13373q = this.f13369m.a(j0VarArr[0]);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    public final void I(a aVar, ArrayList arrayList) {
        int i10 = 0;
        while (true) {
            a.b[] bVarArr = aVar.f13366a;
            if (i10 >= bVarArr.length) {
                return;
            }
            j0 j0VarF = bVarArr[i10].f();
            if (j0VarF != null) {
                c cVar = this.f13369m;
                if (cVar.b(j0VarF)) {
                    androidx.appcompat.widget.wps.system.b bVarA = cVar.a(j0VarF);
                    byte[] bArrQ = bVarArr[i10].q();
                    bArrQ.getClass();
                    d dVar = this.f13372p;
                    dVar.h();
                    dVar.j(bArrQ.length);
                    ByteBuffer byteBuffer = dVar.f5991c;
                    int i11 = z.f13456a;
                    byteBuffer.put(bArrQ);
                    dVar.k();
                    a aVarE = bVarA.e(dVar);
                    if (aVarE != null) {
                        I(aVarE, arrayList);
                    }
                } else {
                    arrayList.add(bVarArr[i10]);
                }
            } else {
                arrayList.add(bVarArr[i10]);
            }
            i10++;
        }
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e1
    public final int b(j0 j0Var) {
        if (this.f13369m.b(j0Var)) {
            return j.a(j0Var.E == 0 ? 4 : 2, 0, 0);
        }
        return j.a(0, 0, 0);
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean c() {
        return this.f13375s;
    }

    @Override // com.google.android.exoplayer2.d1, com.google.android.exoplayer2.e1
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f13370n.onMetadata((a) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void q(long j10, long j11) {
        boolean z10 = true;
        while (z10) {
            if (!this.f13374r && this.f13377v == null) {
                d dVar = this.f13372p;
                dVar.h();
                t1.b bVar = this.f6092b;
                bVar.c();
                int iH = H(bVar, dVar, 0);
                if (iH == -4) {
                    if (dVar.f(4)) {
                        this.f13374r = true;
                    } else {
                        dVar.f13368i = this.t;
                        dVar.k();
                        b bVar2 = this.f13373q;
                        int i10 = z.f13456a;
                        a aVarE = bVar2.e(dVar);
                        if (aVarE != null) {
                            ArrayList arrayList = new ArrayList(aVarE.f13366a.length);
                            I(aVarE, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f13377v = new a(arrayList);
                                this.f13376u = dVar.f5992e;
                            }
                        }
                    }
                } else if (iH == -5) {
                    j0 j0Var = (j0) bVar.f16149c;
                    j0Var.getClass();
                    this.t = j0Var.f6187p;
                }
            }
            a aVar = this.f13377v;
            if (aVar == null || this.f13376u > j10) {
                z10 = false;
            } else {
                Handler handler = this.f13371o;
                if (handler != null) {
                    handler.obtainMessage(0, aVar).sendToTarget();
                } else {
                    this.f13370n.onMetadata(aVar);
                }
                this.f13377v = null;
                this.f13376u = -9223372036854775807L;
                z10 = true;
            }
            if (this.f13374r && this.f13377v == null) {
                this.f13375s = true;
            }
        }
    }
}
