package y9;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.Collections;
import java.util.List;
import ka.n;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class l extends com.google.android.exoplayer2.f implements Handler.Callback {
    public long A;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f19092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f19093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f19094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final t1.b f19095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19098s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j0 f19099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g f19100v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i f19101w;
    public j x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j f19102y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f19103z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(d0.b bVar, Looper looper) {
        Handler handler;
        super(3);
        h.a aVar = h.f19089a;
        this.f19093n = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = z.f13456a;
            handler = new Handler(looper, this);
        }
        this.f19092m = handler;
        this.f19094o = aVar;
        this.f19095p = new t1.b(3);
        this.A = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.f
    public final void A() {
        this.f19099u = null;
        this.A = -9223372036854775807L;
        List<a> listEmptyList = Collections.emptyList();
        Handler handler = this.f19092m;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f19093n.onCues(listEmptyList);
        }
        L();
        g gVar = this.f19100v;
        gVar.getClass();
        gVar.release();
        this.f19100v = null;
        this.t = 0;
    }

    @Override // com.google.android.exoplayer2.f
    public final void C(long j10, boolean z10) {
        List<a> listEmptyList = Collections.emptyList();
        Handler handler = this.f19092m;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f19093n.onCues(listEmptyList);
        }
        this.f19096q = false;
        this.f19097r = false;
        this.A = -9223372036854775807L;
        if (this.t == 0) {
            L();
            g gVar = this.f19100v;
            gVar.getClass();
            gVar.flush();
            return;
        }
        L();
        g gVar2 = this.f19100v;
        gVar2.getClass();
        gVar2.release();
        this.f19100v = null;
        this.t = 0;
        K();
    }

    @Override // com.google.android.exoplayer2.f
    public final void G(j0[] j0VarArr, long j10, long j11) {
        this.f19099u = j0VarArr[0];
        if (this.f19100v != null) {
            this.t = 1;
        } else {
            K();
        }
    }

    public final long I() {
        if (this.f19103z == -1) {
            return Long.MAX_VALUE;
        }
        this.x.getClass();
        if (this.f19103z >= this.x.d()) {
            return Long.MAX_VALUE;
        }
        return this.x.b(this.f19103z);
    }

    public final void J(SubtitleDecoderException subtitleDecoderException) {
        String strValueOf = String.valueOf(this.f19099u);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Subtitle decoding failed. streamFormat=");
        sb2.append(strValueOf);
        ka.a.g("TextRenderer", sb2.toString(), subtitleDecoderException);
        List<a> listEmptyList = Collections.emptyList();
        Handler handler = this.f19092m;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f19093n.onCues(listEmptyList);
        }
        L();
        g gVar = this.f19100v;
        gVar.getClass();
        gVar.release();
        this.f19100v = null;
        this.t = 0;
        K();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void K() {
        g aVar;
        byte b10 = 1;
        this.f19098s = true;
        j0 j0Var = this.f19099u;
        j0Var.getClass();
        ((h.a) this.f19094o).getClass();
        String str = j0Var.f6183l;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (!str.equals("application/dvbsubs")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case -1248334819:
                    if (!str.equals("application/pgs")) {
                        b10 = -1;
                    }
                    break;
                case -1026075066:
                    if (!str.equals("application/x-mp4-vtt")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case -1004728940:
                    if (!str.equals("text/vtt")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case 691401887:
                    if (!str.equals("application/x-quicktime-tx3g")) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case 822864842:
                    if (!str.equals("text/x-ssa")) {
                        b10 = -1;
                    } else {
                        b10 = 5;
                    }
                    break;
                case 930165504:
                    if (!str.equals("application/x-mp4-cea-608")) {
                        b10 = -1;
                    } else {
                        b10 = 6;
                    }
                    break;
                case 1201784583:
                    if (!str.equals("text/x-exoplayer-cues")) {
                        b10 = -1;
                    } else {
                        b10 = 7;
                    }
                    break;
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                        b10 = -1;
                    } else {
                        b10 = 8;
                    }
                    break;
                case 1566016562:
                    if (!str.equals("application/cea-708")) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                case 1668750253:
                    if (!str.equals("application/x-subrip")) {
                        b10 = -1;
                    } else {
                        b10 = 10;
                    }
                    break;
                case 1693976202:
                    if (!str.equals("application/ttml+xml")) {
                        b10 = -1;
                    } else {
                        b10 = 11;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            int i10 = j0Var.D;
            List<byte[]> list = j0Var.f6185n;
            switch (b10) {
                case 0:
                    aVar = new aa.a(list);
                    break;
                case 1:
                    aVar = new ba.a();
                    break;
                case 2:
                    aVar = new ha.a();
                    break;
                case 3:
                    aVar = new ha.g();
                    break;
                case 4:
                    aVar = new ga.a(list);
                    break;
                case 5:
                    aVar = new da.a(list);
                    break;
                case 6:
                case 8:
                    aVar = new z9.a(i10, str);
                    break;
                case 7:
                    aVar = new c();
                    break;
                case 9:
                    aVar = new z9.c(i10, list);
                    break;
                case 10:
                    aVar = new ea.a();
                    break;
                case 11:
                    aVar = new fa.c();
                    break;
            }
            this.f19100v = aVar;
            return;
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final void L() {
        this.f19101w = null;
        this.f19103z = -1;
        j jVar = this.x;
        if (jVar != null) {
            jVar.h();
            this.x = null;
        }
        j jVar2 = this.f19102y;
        if (jVar2 != null) {
            jVar2.h();
            this.f19102y = null;
        }
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e1
    public final int b(j0 j0Var) {
        ((h.a) this.f19094o).getClass();
        String str = j0Var.f6183l;
        if ("text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str)) {
            return a.j.a(j0Var.E == 0 ? 4 : 2, 0, 0);
        }
        return n.j(j0Var.f6183l) ? a.j.a(1, 0, 0) : a.j.a(0, 0, 0);
    }

    @Override // com.google.android.exoplayer2.d1
    public final boolean c() {
        return this.f19097r;
    }

    @Override // com.google.android.exoplayer2.d1, com.google.android.exoplayer2.e1
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f19093n.onCues((List) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.d1
    public final void q(long j10, long j11) {
        boolean z10;
        t1.b bVar = this.f19095p;
        if (this.f6100k) {
            long j12 = this.A;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                L();
                this.f19097r = true;
            }
        }
        if (this.f19097r) {
            return;
        }
        if (this.f19102y == null) {
            g gVar = this.f19100v;
            gVar.getClass();
            gVar.a(j10);
            try {
                g gVar2 = this.f19100v;
                gVar2.getClass();
                this.f19102y = gVar2.b();
            } catch (SubtitleDecoderException e4) {
                J(e4);
                return;
            }
        }
        if (this.f6095f != 2) {
            return;
        }
        if (this.x != null) {
            long jI = I();
            z10 = false;
            while (jI <= j10) {
                this.f19103z++;
                jI = I();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        j jVar = this.f19102y;
        if (jVar != null) {
            if (jVar.f(4)) {
                if (!z10 && I() == Long.MAX_VALUE) {
                    if (this.t == 2) {
                        L();
                        g gVar3 = this.f19100v;
                        gVar3.getClass();
                        gVar3.release();
                        this.f19100v = null;
                        this.t = 0;
                        K();
                    } else {
                        L();
                        this.f19097r = true;
                    }
                }
            } else if (jVar.f17603b <= j10) {
                j jVar2 = this.x;
                if (jVar2 != null) {
                    jVar2.h();
                }
                this.f19103z = jVar.a(j10);
                this.x = jVar;
                this.f19102y = null;
                z10 = true;
            }
        }
        if (z10) {
            this.x.getClass();
            List<a> listC = this.x.c(j10);
            Handler handler = this.f19092m;
            if (handler != null) {
                handler.obtainMessage(0, listC).sendToTarget();
            } else {
                this.f19093n.onCues(listC);
            }
        }
        if (this.t == 2) {
            return;
        }
        while (!this.f19096q) {
            try {
                i iVarC = this.f19101w;
                if (iVarC == null) {
                    g gVar4 = this.f19100v;
                    gVar4.getClass();
                    iVarC = gVar4.c();
                    if (iVarC == null) {
                        return;
                    } else {
                        this.f19101w = iVarC;
                    }
                }
                if (this.t == 1) {
                    iVarC.f17580a = 4;
                    g gVar5 = this.f19100v;
                    gVar5.getClass();
                    gVar5.d(iVarC);
                    this.f19101w = null;
                    this.t = 2;
                    return;
                }
                int iH = H(bVar, iVarC, 0);
                if (iH == -4) {
                    if (iVarC.f(4)) {
                        this.f19096q = true;
                        this.f19098s = false;
                    } else {
                        j0 j0Var = (j0) bVar.f16149c;
                        if (j0Var == null) {
                            return;
                        }
                        iVarC.f19090i = j0Var.f6187p;
                        iVarC.k();
                        this.f19098s &= !iVarC.f(1);
                    }
                    if (!this.f19098s) {
                        g gVar6 = this.f19100v;
                        gVar6.getClass();
                        gVar6.d(iVarC);
                        this.f19101w = null;
                    }
                } else if (iH == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e10) {
                J(e10);
                return;
            }
        }
    }
}
