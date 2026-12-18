package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import h9.c0;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import ka.q;
import ka.w;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w9.d {
    public static final AtomicInteger L = new AtomicInteger();
    public final boolean A;
    public final boolean B;
    public j C;
    public m D;
    public int E;
    public boolean F;
    public volatile boolean G;
    public boolean H;
    public ImmutableList<Integer> I;
    public boolean J;
    public boolean K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6564k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f6566m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f6567n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ja.h f6569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ja.j f6570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final j f6571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f6572s;
    public final boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final w f6573u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final h f6574v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<j0> f6575w;
    public final com.google.android.exoplayer2.drm.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p9.g f6576y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final q f6577z;

    public i(h hVar, ja.h hVar2, ja.j jVar, j0 j0Var, boolean z10, ja.h hVar3, ja.j jVar2, boolean z11, Uri uri, List<j0> list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, w wVar, com.google.android.exoplayer2.drm.b bVar, j jVar3, p9.g gVar, q qVar, boolean z15, x xVar) {
        super(hVar2, jVar, j0Var, i10, obj, j10, j11, j12);
        this.A = z10;
        this.f6568o = i11;
        this.K = z12;
        this.f6565l = i12;
        this.f6570q = jVar2;
        this.f6569p = hVar3;
        this.F = jVar2 != null;
        this.B = z11;
        this.f6566m = uri;
        this.f6572s = z14;
        this.f6573u = wVar;
        this.t = z13;
        this.f6574v = hVar;
        this.f6575w = list;
        this.x = bVar;
        this.f6571r = jVar3;
        this.f6576y = gVar;
        this.f6577z = qVar;
        this.f6567n = z15;
        this.I = ImmutableList.of();
        this.f6564k = L.getAndIncrement();
    }

    public static byte[] c(String str) {
        if (a0.a.Q(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public final void a() {
        this.G = true;
    }

    @RequiresNonNull({"output"})
    public final void b(ja.h hVar, ja.j jVar, boolean z10, boolean z11) {
        ja.j jVar2;
        boolean z12;
        long j10;
        long j11;
        int i10 = this.E;
        if (z10) {
            z12 = i10 != 0;
            jVar2 = jVar;
        } else {
            long j12 = i10;
            long j13 = jVar.f13054g;
            long j14 = j13 != -1 ? j13 - j12 : -1L;
            jVar2 = (j12 == 0 && j13 == j14) ? jVar : new ja.j(jVar.f13049a, jVar.f13050b, jVar.f13051c, jVar.d, jVar.f13052e, jVar.f13053f + j12, j14, jVar.f13055h, jVar.f13056i, jVar.f13057j);
            z12 = false;
        }
        try {
            y8.e eVarE = e(hVar, jVar2, z11);
            if (z12) {
                eVarE.j(this.E);
            }
            while (!this.G) {
                try {
                    try {
                        if (!(((b) this.C).f6529a.b(eVarE, b.d) == 0)) {
                            break;
                        }
                    } catch (EOFException e4) {
                        if ((this.d.f6176e & 16384) == 0) {
                            throw e4;
                        }
                        ((b) this.C).f6529a.f(0L, 0L);
                        j10 = eVarE.d;
                        j11 = jVar.f13053f;
                    }
                } catch (Throwable th2) {
                    this.E = (int) (eVarE.d - jVar.f13053f);
                    throw th2;
                }
            }
            j10 = eVarE.d;
            j11 = jVar.f13053f;
            this.E = (int) (j10 - j11);
            a.m.t(hVar);
        } catch (Throwable th3) {
            a.m.t(hVar);
            throw th3;
        }
    }

    public final int d(int i10) {
        ka.a.e(!this.f6567n);
        if (i10 >= this.I.size()) {
            return 0;
        }
        return this.I.get(i10).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    @EnsuresNonNull({"extractor"})
    @RequiresNonNull({"output"})
    public final y8.e e(ja.h hVar, ja.j jVar, boolean z10) throws InterruptedIOException {
        long jK;
        long j10;
        long j11;
        b bVar;
        b bVar2;
        y8.h aVar;
        boolean zE;
        boolean z11;
        List<j0> listSingletonList;
        int i10;
        y8.h dVar;
        long jM = hVar.m(jVar);
        int i11 = 1;
        int i12 = 0;
        if (z10) {
            try {
                w wVar = this.f6573u;
                boolean z12 = this.f6572s;
                long j12 = this.f17627g;
                synchronized (wVar) {
                    ka.a.e(wVar.f13452a == 9223372036854775806L);
                    if (wVar.f13453b == -9223372036854775807L) {
                        if (z12) {
                            wVar.d.set(Long.valueOf(j12));
                        } else {
                            while (wVar.f13453b == -9223372036854775807L) {
                                wVar.wait();
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        }
        y8.e eVar = new y8.e(hVar, jVar.f13053f, jM);
        if (this.C == null) {
            q qVar = this.f6577z;
            eVar.f18992f = 0;
            try {
                qVar.y(10);
                eVar.e(qVar.f13436a, 0, 10, false);
                if (qVar.t() != 4801587) {
                    jK = -9223372036854775807L;
                    break;
                }
                qVar.C(3);
                int iQ = qVar.q();
                int i13 = iQ + 10;
                byte[] bArr = qVar.f13436a;
                if (i13 > bArr.length) {
                    qVar.y(i13);
                    System.arraycopy(bArr, 0, qVar.f13436a, 0, 10);
                }
                eVar.e(qVar.f13436a, 10, iQ, false);
                k9.a aVarG = this.f6576y.G(iQ, qVar.f13436a);
                if (aVarG == null) {
                    jK = -9223372036854775807L;
                    break;
                }
                k9.a.b[] bVarArr = aVarG.f13366a;
                int length = bVarArr.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        jK = -9223372036854775807L;
                        break;
                    }
                    k9.a.b bVar3 = bVarArr[i14];
                    if (bVar3 instanceof p9.k) {
                        p9.k kVar = (p9.k) bVar3;
                        if ("com.apple.streaming.transportStreamTimestamp".equals(kVar.f15323b)) {
                            System.arraycopy(kVar.f15324c, 0, qVar.f13436a, 0, 8);
                            qVar.B(0);
                            qVar.A(8);
                            jK = qVar.k() & 8589934591L;
                            break;
                        }
                    }
                    i14++;
                }
            } catch (EOFException unused2) {
            }
            eVar.f18992f = 0;
            j jVar2 = this.f6571r;
            if (jVar2 != null) {
                b bVar4 = (b) jVar2;
                y8.h hVar2 = bVar4.f6529a;
                ka.a.e(!((hVar2 instanceof c0) || (hVar2 instanceof f9.e)));
                y8.h hVar3 = bVar4.f6529a;
                boolean z13 = hVar3 instanceof o;
                w wVar2 = bVar4.f6531c;
                j0 j0Var = bVar4.f6530b;
                if (z13) {
                    dVar = new o(j0Var.f6175c, wVar2);
                } else if (hVar3 instanceof h9.e) {
                    dVar = new h9.e(0);
                } else if (hVar3 instanceof h9.a) {
                    dVar = new h9.a();
                } else if (hVar3 instanceof h9.c) {
                    dVar = new h9.c();
                } else {
                    if (!(hVar3 instanceof e9.d)) {
                        String simpleName = hVar3.getClass().getSimpleName();
                        throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
                    }
                    dVar = new e9.d();
                }
                bVar2 = new b(dVar, j0Var, wVar2);
                j10 = jK;
                j11 = 0;
            } else {
                h hVar4 = this.f6574v;
                Uri uri = jVar.f13049a;
                j0 j0Var2 = this.d;
                List<j0> list = this.f6575w;
                w wVar3 = this.f6573u;
                Map<String, List<String>> mapH = hVar.h();
                ((d) hVar4).getClass();
                int iA0 = a.m.a0(j0Var2.f6183l);
                int iB0 = a.m.b0(mapH);
                int iC0 = a.m.c0(uri);
                ArrayList arrayList = new ArrayList(7);
                d.a(iA0, arrayList);
                d.a(iB0, arrayList);
                d.a(iC0, arrayList);
                int[] iArr = d.f6533b;
                int i15 = 0;
                for (int i16 = 7; i15 < i16; i16 = 7) {
                    d.a(iArr[i15], arrayList);
                    i15++;
                }
                eVar.f18992f = 0;
                int i17 = 0;
                y8.h hVar5 = null;
                while (true) {
                    if (i17 >= arrayList.size()) {
                        j10 = jK;
                        j11 = 0;
                        hVar5.getClass();
                        bVar = new b(hVar5, j0Var2, wVar3);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i17)).intValue();
                    if (iIntValue == 0) {
                        j10 = jK;
                        arrayList = arrayList;
                        j11 = 0;
                        aVar = new h9.a();
                    } else if (iIntValue == i11) {
                        j10 = jK;
                        arrayList = arrayList;
                        j11 = 0;
                        aVar = new h9.c();
                    } else if (iIntValue == 2) {
                        j10 = jK;
                        arrayList = arrayList;
                        j11 = 0;
                        aVar = new h9.e(0);
                    } else if (iIntValue != 7) {
                        if (iIntValue == 8) {
                            j10 = jK;
                            arrayList = arrayList;
                            k9.a aVar2 = j0Var2.f6181j;
                            if (aVar2 == null) {
                                z11 = false;
                                break;
                            }
                            int i18 = 0;
                            while (true) {
                                k9.a.b[] bVarArr2 = aVar2.f13366a;
                                if (i18 >= bVarArr2.length) {
                                    z11 = false;
                                    break;
                                }
                                k9.a.b bVar5 = bVarArr2[i18];
                                if (bVar5 instanceof n) {
                                    z11 = !((n) bVar5).f6639c.isEmpty();
                                    break;
                                }
                                i18++;
                            }
                            aVar = new f9.e(z11 ? 4 : 0, wVar3, list != null ? list : Collections.emptyList());
                        } else if (iIntValue == 11) {
                            if (list != null) {
                                i10 = 48;
                                listSingletonList = list;
                            } else {
                                j0.a aVar3 = new j0.a();
                                aVar3.f6205k = "application/cea-608";
                                listSingletonList = Collections.singletonList(new j0(aVar3));
                                i10 = 16;
                            }
                            String str = j0Var2.f6180i;
                            if (TextUtils.isEmpty(str)) {
                                j10 = jK;
                            } else {
                                j10 = jK;
                                if (!(ka.n.b(str, "audio/mp4a-latm") != null)) {
                                    i10 |= 2;
                                }
                                if (!(ka.n.b(str, "video/avc") != null)) {
                                    i10 |= 4;
                                }
                            }
                            aVar = new c0(2, wVar3, new h9.g(i10, listSingletonList));
                        } else if (iIntValue != 13) {
                            j10 = jK;
                            arrayList = arrayList;
                            aVar = null;
                        } else {
                            aVar = new o(j0Var2.f6175c, wVar3);
                            j10 = jK;
                            arrayList = arrayList;
                        }
                        j11 = 0;
                    } else {
                        j10 = jK;
                        arrayList = arrayList;
                        j11 = 0;
                        aVar = new e9.d(0L);
                    }
                    aVar.getClass();
                    y8.h hVar6 = aVar;
                    try {
                        zE = hVar6.e(eVar);
                        i12 = 0;
                        eVar.f18992f = 0;
                    } catch (EOFException unused3) {
                        i12 = 0;
                        eVar.f18992f = 0;
                        zE = false;
                    } catch (Throwable th2) {
                        eVar.f18992f = 0;
                        throw th2;
                    }
                    if (zE) {
                        bVar = new b(hVar6, j0Var2, wVar3);
                        break;
                    }
                    if (hVar5 == null && (iIntValue == iA0 || iIntValue == iB0 || iIntValue == iC0 || iIntValue == 11)) {
                        hVar5 = hVar6;
                    }
                    i17++;
                    arrayList = arrayList;
                    jK = j10;
                    i11 = 1;
                }
                bVar2 = bVar;
            }
            this.C = bVar2;
            y8.h hVar7 = bVar2.f6529a;
            boolean z14 = (hVar7 instanceof h9.e) || (hVar7 instanceof h9.a) || (hVar7 instanceof h9.c) || (hVar7 instanceof e9.d);
            this.D.I(z14 ? j10 != -9223372036854775807L ? this.f6573u.b(j10) : this.f17627g : j11);
            this.D.x.clear();
            ((b) this.C).f6529a.g(this.D);
        }
        m mVar = this.D;
        com.google.android.exoplayer2.drm.b bVar6 = this.x;
        if (!z.a(mVar.f6608d0, bVar6)) {
            mVar.f6608d0 = bVar6;
            while (true) {
                m.c[] cVarArr = mVar.f6626v;
                if (i12 >= cVarArr.length) {
                    break;
                }
                if (mVar.O[i12]) {
                    m.c cVar = cVarArr[i12];
                    cVar.I = bVar6;
                    cVar.f16716z = true;
                }
                i12++;
            }
        }
        return eVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public final void load() {
        j jVar;
        this.D.getClass();
        if (this.C == null && (jVar = this.f6571r) != null) {
            y8.h hVar = ((b) jVar).f6529a;
            if ((hVar instanceof c0) || (hVar instanceof f9.e)) {
                this.C = jVar;
                this.F = false;
            }
        }
        if (this.F) {
            ja.h hVar2 = this.f6569p;
            hVar2.getClass();
            ja.j jVar2 = this.f6570q;
            jVar2.getClass();
            b(hVar2, jVar2, this.B, false);
            this.E = 0;
            this.F = false;
        }
        if (this.G) {
            return;
        }
        if (!this.t) {
            b(this.f17629i, this.f17623b, this.A, true);
        }
        this.H = !this.G;
    }
}
