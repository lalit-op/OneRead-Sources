package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import ka.q;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import u8.x;
import u9.a0;
import u9.e0;
import u9.f0;
import u9.t;
import u9.y;
import y8.u;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Loader.a<w9.b>, Loader.e, a0, y8.j, y.c {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Set<Integer> f6602f0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public int E;
    public j0 F;
    public j0 G;
    public boolean H;
    public f0 I;
    public Set<e0> J;
    public int[] K;
    public int L;
    public boolean M;
    public boolean[] N;
    public boolean[] O;
    public long P;
    public long X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6603a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f6604a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6605b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f6606b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6607c;
    public long c0;
    public final f d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.google.android.exoplayer2.drm.b f6608d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ja.b f6609e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public i f6610e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0 f6611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.d f6612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.c.a f6613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f6614i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t.a f6616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6617l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<i> f6619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List<i> f6620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a.d f6621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h.j f6622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f6623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList<l> f6624s;
    public final Map<String, com.google.android.exoplayer2.drm.b> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public w9.b f6625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c[] f6626v;
    public final HashSet x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final SparseIntArray f6628y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b f6629z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Loader f6615j = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f.b f6618m = new f.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int[] f6627w = new int[0];

    public interface a extends a0.a<m> {
    }

    public static class b implements w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final j0 f6630g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final j0 f6631h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m9.b f6632a = new m9.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w f6633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j0 f6634c;
        public j0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f6635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6636f;

        static {
            j0.a aVar = new j0.a();
            aVar.f6205k = "application/id3";
            f6630g = aVar.a();
            j0.a aVar2 = new j0.a();
            aVar2.f6205k = "application/x-emsg";
            f6631h = aVar2.a();
        }

        public b(w wVar, int i10) {
            j0 j0Var;
            this.f6633b = wVar;
            if (i10 == 1) {
                j0Var = f6630g;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.a(33, "Unknown metadataType: ", i10));
                }
                j0Var = f6631h;
            }
            this.f6634c = j0Var;
            this.f6635e = new byte[0];
            this.f6636f = 0;
        }

        @Override // y8.w
        public final int a(ja.f fVar, int i10, boolean z10) {
            return f(fVar, i10, z10);
        }

        @Override // y8.w
        public final void b(int i10, q qVar) {
            e(qVar, i10);
        }

        @Override // y8.w
        public final void c(long j10, int i10, int i11, int i12, w.a aVar) {
            this.d.getClass();
            int i13 = this.f6636f - i12;
            q qVar = new q(Arrays.copyOfRange(this.f6635e, i13 - i11, i13));
            byte[] bArr = this.f6635e;
            System.arraycopy(bArr, i13, bArr, 0, i12);
            this.f6636f = i12;
            String str = this.d.f6183l;
            j0 j0Var = this.f6634c;
            if (!z.a(str, j0Var.f6183l)) {
                if (!"application/x-emsg".equals(this.d.f6183l)) {
                    String strValueOf = String.valueOf(this.d.f6183l);
                    Log.w("HlsSampleStreamWrapper", strValueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(strValueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                }
                this.f6632a.getClass();
                m9.a aVarG = m9.b.G(qVar);
                j0 j0VarF = aVarG.f();
                String str2 = j0Var.f6183l;
                if (!(j0VarF != null && z.a(str2, j0VarF.f6183l))) {
                    Log.w("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", str2, aVarG.f()));
                    return;
                } else {
                    byte[] bArrQ = aVarG.q();
                    bArrQ.getClass();
                    qVar = new q(bArrQ);
                }
            }
            int i14 = qVar.f13438c - qVar.f13437b;
            this.f6633b.b(i14, qVar);
            this.f6633b.c(j10, i10, i14, i12, aVar);
        }

        @Override // y8.w
        public final void d(j0 j0Var) {
            this.d = j0Var;
            this.f6633b.d(this.f6634c);
        }

        @Override // y8.w
        public final void e(q qVar, int i10) {
            int i11 = this.f6636f + i10;
            byte[] bArr = this.f6635e;
            if (bArr.length < i11) {
                this.f6635e = Arrays.copyOf(bArr, (i11 / 2) + i11);
            }
            qVar.b(this.f6636f, i10, this.f6635e);
            this.f6636f += i10;
        }

        public final int f(ja.f fVar, int i10, boolean z10) throws EOFException {
            int i11 = this.f6636f + i10;
            byte[] bArr = this.f6635e;
            if (bArr.length < i11) {
                this.f6635e = Arrays.copyOf(bArr, (i11 / 2) + i11);
            }
            int i12 = fVar.read(this.f6635e, this.f6636f, i10);
            if (i12 != -1) {
                this.f6636f += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
    }

    public static final class c extends y {
        public final Map<String, com.google.android.exoplayer2.drm.b> H;
        public com.google.android.exoplayer2.drm.b I;

        public c() {
            throw null;
        }

        public c(ja.b bVar, com.google.android.exoplayer2.drm.d dVar, com.google.android.exoplayer2.drm.c.a aVar, Map map) {
            super(bVar, dVar, aVar);
            this.H = map;
        }

        @Override // u9.y, y8.w
        public final void c(long j10, int i10, int i11, int i12, w.a aVar) {
            super.c(j10, i10, i11, i12, aVar);
        }

        @Override // u9.y
        public final j0 l(j0 j0Var) {
            com.google.android.exoplayer2.drm.b bVar;
            com.google.android.exoplayer2.drm.b bVar2 = this.I;
            if (bVar2 == null) {
                bVar2 = j0Var.f6186o;
            }
            if (bVar2 != null && (bVar = this.H.get(bVar2.f6057c)) != null) {
                bVar2 = bVar;
            }
            k9.a aVar = j0Var.f6181j;
            k9.a aVar2 = null;
            if (aVar == null) {
                aVar = aVar2;
            } else {
                k9.a.b[] bVarArr = aVar.f13366a;
                int length = bVarArr.length;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    }
                    k9.a.b bVar3 = bVarArr[i11];
                    if ((bVar3 instanceof p9.k) && "com.apple.streaming.transportStreamTimestamp".equals(((p9.k) bVar3).f15323b)) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1) {
                    if (length != 1) {
                        k9.a.b[] bVarArr2 = new k9.a.b[length - 1];
                        while (i10 < length) {
                            if (i10 != i11) {
                                bVarArr2[i10 < i11 ? i10 : i10 - 1] = bVarArr[i10];
                            }
                            i10++;
                        }
                        aVar2 = new k9.a(bVarArr2);
                    }
                    aVar = aVar2;
                }
            }
            if (bVar2 != j0Var.f6186o || aVar != j0Var.f6181j) {
                j0.a aVarA = j0Var.a();
                aVarA.f6208n = bVar2;
                aVarA.f6203i = aVar;
                j0Var = aVarA.a();
            }
            return super.l(j0Var);
        }
    }

    public m(String str, int i10, a aVar, f fVar, Map<String, com.google.android.exoplayer2.drm.b> map, ja.b bVar, long j10, j0 j0Var, com.google.android.exoplayer2.drm.d dVar, com.google.android.exoplayer2.drm.c.a aVar2, com.google.android.exoplayer2.upstream.b bVar2, t.a aVar3, int i11) {
        this.f6603a = str;
        this.f6605b = i10;
        this.f6607c = aVar;
        this.d = fVar;
        this.t = map;
        this.f6609e = bVar;
        this.f6611f = j0Var;
        this.f6612g = dVar;
        this.f6613h = aVar2;
        this.f6614i = bVar2;
        this.f6616k = aVar3;
        this.f6617l = i11;
        Set<Integer> set = f6602f0;
        this.x = new HashSet(set.size());
        this.f6628y = new SparseIntArray(set.size());
        this.f6626v = new c[0];
        this.O = new boolean[0];
        this.N = new boolean[0];
        ArrayList<i> arrayList = new ArrayList<>();
        this.f6619n = arrayList;
        this.f6620o = Collections.unmodifiableList(arrayList);
        this.f6624s = new ArrayList<>();
        this.f6621p = new a.d(this, 14);
        this.f6622q = new h.j(this, 12);
        this.f6623r = z.k(null);
        this.P = j10;
        this.X = j10;
    }

    public static int B(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    public static y8.g w(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("Unmapped track with id ");
        sb2.append(i10);
        sb2.append(" of type ");
        sb2.append(i11);
        Log.w("HlsSampleStreamWrapper", sb2.toString());
        return new y8.g();
    }

    public static j0 y(j0 j0Var, j0 j0Var2, boolean z10) {
        String strD;
        String strP;
        if (j0Var == null) {
            return j0Var2;
        }
        String str = j0Var2.f6183l;
        int iH = ka.n.h(str);
        String str2 = j0Var.f6180i;
        if (z.o(iH, str2) == 1) {
            strP = z.p(iH, str2);
            strD = ka.n.d(strP);
        } else {
            String strB = ka.n.b(str2, str);
            strD = str;
            strP = strB;
        }
        j0.a aVar = new j0.a(j0Var2);
        aVar.f6196a = j0Var.f6173a;
        aVar.f6197b = j0Var.f6174b;
        aVar.f6198c = j0Var.f6175c;
        aVar.d = j0Var.d;
        aVar.f6199e = j0Var.f6176e;
        aVar.f6200f = z10 ? j0Var.f6177f : -1;
        aVar.f6201g = z10 ? j0Var.f6178g : -1;
        aVar.f6202h = strP;
        if (iH == 2) {
            aVar.f6210p = j0Var.f6188q;
            aVar.f6211q = j0Var.f6189r;
            aVar.f6212r = j0Var.f6190s;
        }
        if (strD != null) {
            aVar.f6205k = strD;
        }
        int i10 = j0Var.f6194y;
        if (i10 != -1 && iH == 1) {
            aVar.x = i10;
        }
        k9.a aVar2 = j0Var.f6181j;
        if (aVar2 != null) {
            k9.a aVar3 = j0Var2.f6181j;
            if (aVar3 != null) {
                k9.a.b[] bVarArr = aVar2.f13366a;
                if (bVarArr.length == 0) {
                    aVar2 = aVar3;
                } else {
                    k9.a.b[] bVarArr2 = aVar3.f13366a;
                    Object[] objArrCopyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, objArrCopyOf, bVarArr2.length, bVarArr.length);
                    aVar2 = new k9.a((k9.a.b[]) objArrCopyOf);
                }
            }
            aVar.f6203i = aVar2;
        }
        return new j0(aVar);
    }

    public final i A() {
        ArrayList<i> arrayList = this.f6619n;
        return arrayList.get(arrayList.size() - 1);
    }

    public final boolean C() {
        return this.X != -9223372036854775807L;
    }

    public final void D() {
        if (!this.H && this.K == null && this.C) {
            for (c cVar : this.f6626v) {
                if (cVar.r() == null) {
                    return;
                }
            }
            f0 f0Var = this.I;
            if (f0Var != null) {
                int i10 = f0Var.f16571a;
                int[] iArr = new int[i10];
                this.K = iArr;
                Arrays.fill(iArr, -1);
                for (int i11 = 0; i11 < i10; i11++) {
                    int i12 = 0;
                    while (true) {
                        c[] cVarArr = this.f6626v;
                        if (i12 >= cVarArr.length) {
                            break;
                        }
                        j0 j0VarR = cVarArr[i12].r();
                        ka.a.f(j0VarR);
                        j0 j0Var = this.I.a(i11).f16569c[0];
                        String str = j0Var.f6183l;
                        String str2 = j0VarR.f6183l;
                        int iH = ka.n.h(str2);
                        if (iH == 3 ? z.a(str2, str) && (!("application/cea-608".equals(str2) || "application/cea-708".equals(str2)) || j0VarR.D == j0Var.D) : iH == ka.n.h(str)) {
                            this.K[i11] = i12;
                            break;
                        }
                        i12++;
                    }
                }
                Iterator<l> it = this.f6624s.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
                return;
            }
            int length = this.f6626v.length;
            int i13 = 0;
            int i14 = -2;
            int i15 = -1;
            while (true) {
                int i16 = 2;
                if (i13 >= length) {
                    break;
                }
                j0 j0VarR2 = this.f6626v[i13].r();
                ka.a.f(j0VarR2);
                String str3 = j0VarR2.f6183l;
                if (!ka.n.k(str3)) {
                    i16 = ka.n.i(str3) ? 1 : ka.n.j(str3) ? 3 : -2;
                }
                if (B(i16) > B(i14)) {
                    i15 = i13;
                    i14 = i16;
                } else if (i16 == i14 && i15 != -1) {
                    i15 = -1;
                }
                i13++;
            }
            e0 e0Var = this.d.f6541h;
            int i17 = e0Var.f16567a;
            this.L = -1;
            this.K = new int[length];
            for (int i18 = 0; i18 < length; i18++) {
                this.K[i18] = i18;
            }
            e0[] e0VarArr = new e0[length];
            int i19 = 0;
            while (i19 < length) {
                j0 j0VarR3 = this.f6626v[i19].r();
                ka.a.f(j0VarR3);
                j0 j0Var2 = this.f6611f;
                String str4 = this.f6603a;
                if (i19 == i15) {
                    j0[] j0VarArr = new j0[i17];
                    for (int i20 = 0; i20 < i17; i20++) {
                        j0 j0VarE = e0Var.f16569c[i20];
                        if (i14 == 1 && j0Var2 != null) {
                            j0VarE = j0VarE.e(j0Var2);
                        }
                        j0VarArr[i20] = i17 == 1 ? j0VarR3.e(j0VarE) : y(j0VarE, j0VarR3, true);
                    }
                    e0VarArr[i19] = new e0(str4, j0VarArr);
                    this.L = i19;
                } else {
                    if (i14 != 2 || !ka.n.i(j0VarR3.f6183l)) {
                        j0Var2 = null;
                    }
                    int i21 = i19 < i15 ? i19 : i19 - 1;
                    StringBuilder sb2 = new StringBuilder(a.j.f(str4, 18));
                    sb2.append(str4);
                    sb2.append(":muxed:");
                    sb2.append(i21);
                    e0VarArr[i19] = new e0(sb2.toString(), y(j0Var2, j0VarR3, false));
                }
                i19++;
            }
            this.I = x(e0VarArr);
            ka.a.e(this.J == null);
            this.J = Collections.emptySet();
            this.D = true;
            ((k) this.f6607c).s();
        }
    }

    public final void E() {
        IOException iOException;
        Loader loader = this.f6615j;
        IOException iOException2 = loader.f6784c;
        if (iOException2 != null) {
            throw iOException2;
        }
        Loader.c<? extends Loader.d> cVar = loader.f6783b;
        if (cVar != null && (iOException = cVar.f6790e) != null && cVar.f6791f > cVar.f6787a) {
            throw iOException;
        }
        f fVar = this.d;
        BehindLiveWindowException behindLiveWindowException = fVar.f6547n;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = fVar.f6548o;
        if (uri == null || !fVar.f6552s) {
            return;
        }
        fVar.f6540g.c(uri);
    }

    public final void F(e0[] e0VarArr, int... iArr) {
        this.I = x(e0VarArr);
        this.J = new HashSet();
        for (int i10 : iArr) {
            this.J.add(this.I.a(i10));
        }
        this.L = 0;
        Handler handler = this.f6623r;
        a aVar = this.f6607c;
        Objects.requireNonNull(aVar);
        handler.post(new a.c(aVar, 15));
        this.D = true;
    }

    public final void G() {
        for (c cVar : this.f6626v) {
            cVar.x(this.Y);
        }
        this.Y = false;
    }

    public final boolean H(long j10, boolean z10) {
        boolean z11;
        this.P = j10;
        if (C()) {
            this.X = j10;
            return true;
        }
        if (this.C && !z10) {
            int length = this.f6626v.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z11 = true;
                    break;
                }
                if (!this.f6626v[i10].A(j10, false) && (this.O[i10] || !this.M)) {
                    z11 = false;
                    break;
                }
                i10++;
            }
            if (z11) {
                return false;
            }
        }
        this.X = j10;
        this.f6604a0 = false;
        this.f6619n.clear();
        Loader loader = this.f6615j;
        if (loader.b()) {
            if (this.C) {
                for (c cVar : this.f6626v) {
                    cVar.i();
                }
            }
            loader.a();
        } else {
            loader.f6784c = null;
            G();
        }
        return true;
    }

    public final void I(long j10) {
        if (this.c0 != j10) {
            this.c0 = j10;
            for (c cVar : this.f6626v) {
                if (cVar.F != j10) {
                    cVar.F = j10;
                    cVar.f16716z = true;
                }
            }
        }
    }

    @Override // u9.a0
    public final long a() {
        if (C()) {
            return this.X;
        }
        if (this.f6604a0) {
            return Long.MIN_VALUE;
        }
        return A().f17628h;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x031b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0320  */
    /* JADX WARN: Code duplicated, block: B:161:0x032a  */
    /* JADX WARN: Code duplicated, block: B:162:0x032c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0355  */
    /* JADX WARN: Code duplicated, block: B:166:0x035a  */
    /* JADX WARN: Code duplicated, block: B:168:0x035e  */
    /* JADX WARN: Code duplicated, block: B:170:0x036d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0370  */
    /* JADX WARN: Code duplicated, block: B:173:0x0374  */
    /* JADX WARN: Code duplicated, block: B:174:0x037e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0383  */
    /* JADX WARN: Code duplicated, block: B:178:0x038e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0394 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0396  */
    /* JADX WARN: Code duplicated, block: B:183:0x0398  */
    /* JADX WARN: Code duplicated, block: B:185:0x039b  */
    /* JADX WARN: Code duplicated, block: B:186:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:190:0x03de  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:195:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:205:0x041c  */
    /* JADX WARN: Code duplicated, block: B:211:0x042b  */
    /* JADX WARN: Code duplicated, block: B:219:0x043c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0448  */
    /* JADX WARN: Code duplicated, block: B:224:0x0476  */
    /* JADX WARN: Code duplicated, block: B:249:0x0552  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // u9.a0
    public final boolean b(long j10) {
        long jMax;
        List<i> listEmptyList;
        long j11;
        int iIntValue;
        Uri uri;
        com.google.android.exoplayer2.source.hls.playlist.c cVar;
        Loader loader;
        f.e eVar;
        f.e eVar2;
        f fVar;
        boolean z10;
        boolean z11;
        h hVar;
        j0 j0Var;
        List<j0> list;
        int iN;
        Object objP;
        boolean z12;
        e eVar3;
        byte[] bArr;
        byte[] bArr2;
        x xVar;
        Map mapEmptyMap;
        Uri uriD;
        long j12;
        long j13;
        int i10;
        boolean z13;
        byte[] bArrC;
        ja.h hVar2;
        ja.h aVar;
        com.google.android.exoplayer2.source.hls.playlist.c.C0063c c0063c;
        ja.j jVar;
        ja.h hVar3;
        boolean z14;
        int i11;
        p9.g gVar;
        j jVar2;
        q qVar;
        r1.b bVar;
        ka.w wVar;
        f.b bVar2;
        ja.j jVar3;
        boolean z15;
        boolean z16;
        j jVar4;
        boolean z17;
        byte[] bArrC2;
        ja.h aVar2;
        String str;
        String str2;
        if (!this.f6604a0) {
            Loader loader2 = this.f6615j;
            if (!loader2.b()) {
                if (!(loader2.f6784c != null)) {
                    if (C()) {
                        listEmptyList = Collections.emptyList();
                        jMax = this.X;
                        for (c cVar2 : this.f6626v) {
                            cVar2.t = this.X;
                        }
                    } else {
                        i iVarA = A();
                        jMax = iVarA.H ? iVarA.f17628h : Math.max(this.P, iVarA.f17627g);
                        listEmptyList = this.f6620o;
                    }
                    List<i> list2 = listEmptyList;
                    f.b bVar3 = this.f6618m;
                    bVar3.f6554a = null;
                    bVar3.f6555b = false;
                    bVar3.f6556c = null;
                    boolean z18 = this.D || !list2.isEmpty();
                    f fVar2 = this.d;
                    fVar2.getClass();
                    i iVar = list2.isEmpty() ? null : (i) fd.b.D(list2);
                    long jMax2 = jMax - j10;
                    int iA = iVar == null ? -1 : fVar2.f6541h.a(iVar.d);
                    long j14 = fVar2.f6551r;
                    long jMax3 = (j14 > (-9223372036854775807L) ? 1 : (j14 == (-9223372036854775807L) ? 0 : -1)) != 0 ? j14 - j10 : -9223372036854775807L;
                    if (iVar == null || fVar2.f6549p) {
                        j11 = jMax;
                    } else {
                        j11 = jMax;
                        long j15 = iVar.f17628h - iVar.f17627g;
                        jMax2 = Math.max(0L, jMax2 - j15);
                        if (jMax3 != -9223372036854775807L) {
                            jMax3 = Math.max(0L, jMax3 - j15);
                        }
                    }
                    long j16 = j11;
                    i iVar2 = iVar;
                    fVar2.f6550q.r(jMax2, jMax3, list2, fVar2.a(iVar, j16));
                    int iL = fVar2.f6550q.l();
                    boolean z19 = iA != iL;
                    Uri[] uriArr = fVar2.f6538e;
                    Uri uri2 = uriArr[iL];
                    HlsPlaylistTracker hlsPlaylistTracker = fVar2.f6540g;
                    if (hlsPlaylistTracker.a(uri2)) {
                        f.b bVar4 = bVar3;
                        com.google.android.exoplayer2.source.hls.playlist.c cVarN = hlsPlaylistTracker.n(uri2, true);
                        cVarN.getClass();
                        fVar2.f6549p = cVarN.f18744c;
                        boolean z20 = cVarN.f6715o;
                        long j17 = cVarN.f6708h;
                        fVar2.f6551r = z20 ? -9223372036854775807L : (cVarN.f6720u + j17) - hlsPlaylistTracker.d();
                        long jD = j17 - hlsPlaylistTracker.d();
                        Pair<Long, Integer> pairC = fVar2.c(iVar2, z19, cVarN, jD, j16);
                        long jLongValue = ((Long) pairC.first).longValue();
                        int iIntValue2 = ((Integer) pairC.second).intValue();
                        if (jLongValue >= cVarN.f6711k || iVar2 == null || !z19) {
                            iIntValue = iIntValue2;
                            uri = uri2;
                            cVar = cVarN;
                        } else {
                            uri = uriArr[iA];
                            com.google.android.exoplayer2.source.hls.playlist.c cVarN2 = hlsPlaylistTracker.n(uri, true);
                            cVarN2.getClass();
                            jD = cVarN2.f6708h - hlsPlaylistTracker.d();
                            Pair<Long, Integer> pairC2 = fVar2.c(iVar2, false, cVarN2, jD, j16);
                            jLongValue = ((Long) pairC2.first).longValue();
                            iIntValue = ((Integer) pairC2.second).intValue();
                            iL = iA;
                            cVar = cVarN2;
                        }
                        long j18 = cVar.f6711k;
                        if (jLongValue < j18) {
                            fVar2.f6547n = new BehindLiveWindowException();
                            loader = loader2;
                        } else {
                            int i12 = (int) (jLongValue - j18);
                            ImmutableList immutableList = cVar.f6718r;
                            int size = immutableList.size();
                            ImmutableList immutableList2 = cVar.f6719s;
                            if (i12 == size) {
                                if (iIntValue == -1) {
                                    iIntValue = 0;
                                }
                                if (iIntValue < immutableList2.size()) {
                                    eVar2 = new f.e((com.google.android.exoplayer2.source.hls.playlist.c.d) immutableList2.get(iIntValue), jLongValue, iIntValue);
                                    loader = loader2;
                                } else {
                                    loader = loader2;
                                    eVar2 = null;
                                }
                            } else {
                                com.google.android.exoplayer2.source.hls.playlist.c.C0063c c0063c2 = (com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(i12);
                                loader = loader2;
                                if (iIntValue == -1) {
                                    eVar = new f.e(c0063c2, jLongValue, -1);
                                } else if (iIntValue < c0063c2.f6728m.size()) {
                                    eVar = new f.e((com.google.android.exoplayer2.source.hls.playlist.c.d) c0063c2.f6728m.get(iIntValue), jLongValue, iIntValue);
                                } else {
                                    int i13 = i12 + 1;
                                    if (i13 < immutableList.size()) {
                                        eVar2 = new f.e((com.google.android.exoplayer2.source.hls.playlist.c.d) immutableList.get(i13), jLongValue + 1, -1);
                                    } else if (immutableList2.isEmpty()) {
                                        eVar2 = null;
                                    } else {
                                        eVar = new f.e((com.google.android.exoplayer2.source.hls.playlist.c.d) immutableList2.get(0), jLongValue + 1, 0);
                                    }
                                }
                                eVar2 = eVar;
                            }
                            if (eVar2 != null) {
                                fVar = fVar2;
                            } else if (!cVar.f6715o) {
                                bVar4.f6556c = uri;
                                fVar2.f6552s &= uri.equals(fVar2.f6548o);
                                fVar2.f6548o = uri;
                            } else if (z18 || immutableList.isEmpty()) {
                                bVar4.f6555b = true;
                            } else {
                                eVar2 = new f.e((com.google.android.exoplayer2.source.hls.playlist.c.d) fd.b.D(immutableList), (cVar.f6711k + ((long) immutableList.size())) - 1, -1);
                                fVar = fVar2;
                            }
                            fVar.f6552s = false;
                            fVar.f6548o = null;
                            com.google.android.exoplayer2.source.hls.playlist.c.C0063c c0063c3 = eVar2.f6560a.f6730b;
                            String str3 = cVar.f18742a;
                            Uri uriD2 = (c0063c3 == null || (str2 = c0063c3.f6734g) == null) ? null : ka.x.d(str3, str2);
                            f.a aVarD = fVar.d(uriD2, iL);
                            bVar4.f6554a = aVarD;
                            if (aVarD == null) {
                                com.google.android.exoplayer2.source.hls.playlist.c.d dVar = eVar2.f6560a;
                                Uri uriD3 = (dVar == null || (str = dVar.f6734g) == null) ? null : ka.x.d(str3, str);
                                f.a aVarD2 = fVar.d(uriD3, iL);
                                bVar4.f6554a = aVarD2;
                                if (aVarD2 == null) {
                                    if (iVar2 == null) {
                                        AtomicInteger atomicInteger = i.L;
                                    } else {
                                        if (!uri.equals(iVar2.f6566m) || !iVar2.H) {
                                            long j19 = dVar.f6732e + jD;
                                            boolean z21 = dVar instanceof com.google.android.exoplayer2.source.hls.playlist.c.a;
                                            boolean z22 = cVar.f18744c;
                                            if (z21) {
                                                z22 = ((com.google.android.exoplayer2.source.hls.playlist.c.a) dVar).f6722l || (eVar2.f6562c == 0 && z22);
                                            }
                                            z10 = !z22 || j19 < iVar2.f17628h;
                                        }
                                        z11 = eVar2.d;
                                        if (z10 || !z11) {
                                            hVar = fVar.f6535a;
                                            j0Var = fVar.f6539f[iL];
                                            list = fVar.f6542i;
                                            iN = fVar.f6550q.n();
                                            objP = fVar.f6550q.p();
                                            z12 = fVar.f6545l;
                                            eVar3 = fVar.f6543j;
                                            if (uriD3 == null) {
                                                eVar3.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = eVar3.f6534a.get(uriD3);
                                            }
                                            if (uriD2 == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = eVar3.f6534a.get(uriD2);
                                            }
                                            xVar = fVar.f6544k;
                                            AtomicInteger atomicInteger2 = i.L;
                                            mapEmptyMap = Collections.emptyMap();
                                            uriD = ka.x.d(str3, dVar.f6729a);
                                            j12 = dVar.f6736i;
                                            j13 = dVar.f6737j;
                                            if (z11) {
                                                i10 = 8;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (uriD != null) {
                                                throw new IllegalStateException("The uri must be set.");
                                            }
                                            ja.j jVar5 = new ja.j(uriD, 0L, 1, null, mapEmptyMap, j12, j13, null, i10, null);
                                            if (bArr != null) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (z13) {
                                                String str4 = dVar.f6735h;
                                                str4.getClass();
                                                bArrC = i.c(str4);
                                            } else {
                                                bArrC = null;
                                            }
                                            hVar2 = fVar.f6536b;
                                            if (bArr != null) {
                                                bArrC.getClass();
                                                aVar = new com.google.android.exoplayer2.source.hls.a(hVar2, bArr, bArrC);
                                            } else {
                                                aVar = hVar2;
                                            }
                                            c0063c = dVar.f6730b;
                                            if (c0063c != null) {
                                                if (bArr2 != null) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                if (z17) {
                                                    String str5 = c0063c.f6735h;
                                                    str5.getClass();
                                                    bArrC2 = i.c(str5);
                                                } else {
                                                    bArrC2 = null;
                                                }
                                                jVar = new ja.j(ka.x.d(str3, c0063c.f6729a), 0L, 1, null, Collections.emptyMap(), c0063c.f6736i, c0063c.f6737j, null, 0, null);
                                                if (bArr2 != null) {
                                                    bArrC2.getClass();
                                                    aVar2 = new com.google.android.exoplayer2.source.hls.a(hVar2, bArr2, bArrC2);
                                                } else {
                                                    aVar2 = hVar2;
                                                }
                                                z14 = z17;
                                                hVar3 = aVar2;
                                            } else {
                                                jVar = null;
                                                hVar3 = null;
                                                z14 = false;
                                            }
                                            long j20 = jD + dVar.f6732e;
                                            long j21 = j20 + dVar.f6731c;
                                            i11 = cVar.f6710j + dVar.d;
                                            if (iVar2 != null) {
                                                jVar3 = iVar2.f6570q;
                                                if (jVar != jVar3 || (jVar != null && jVar3 != null && jVar.f13049a.equals(jVar3.f13049a) && jVar.f13053f == jVar3.f13053f)) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (uri.equals(iVar2.f6566m) || !iVar2.H) {
                                                    z16 = false;
                                                } else {
                                                    z16 = true;
                                                }
                                                if (z15 || !z16 || iVar2.J || iVar2.f6565l != i11) {
                                                    jVar4 = null;
                                                } else {
                                                    jVar4 = iVar2.C;
                                                }
                                                gVar = iVar2.f6576y;
                                                qVar = iVar2.f6577z;
                                                jVar2 = jVar4;
                                            } else {
                                                gVar = new p9.g(null);
                                                jVar2 = null;
                                                qVar = new q(10);
                                            }
                                            f.e eVar4 = eVar2;
                                            long j22 = eVar4.f6561b;
                                            int i14 = eVar4.f6562c;
                                            boolean z23 = !z11;
                                            boolean z24 = dVar.f6738k;
                                            bVar = fVar.d;
                                            wVar = (ka.w) ((SparseArray) bVar.f15681a).get(i11);
                                            if (wVar == null) {
                                                wVar = new ka.w(9223372036854775806L);
                                                ((SparseArray) bVar.f15681a).put(i11, wVar);
                                            }
                                            i iVar3 = new i(hVar, aVar, jVar5, j0Var, z13, hVar3, jVar, z14, uri, list, iN, objP, j20, j21, j22, i14, z23, i11, z24, z12, wVar, dVar.f6733f, jVar2, gVar, qVar, z10, xVar);
                                            bVar2 = bVar4;
                                            bVar2.f6554a = iVar3;
                                        }
                                    }
                                    z10 = false;
                                    z11 = eVar2.d;
                                    if (z10) {
                                    }
                                    hVar = fVar.f6535a;
                                    j0Var = fVar.f6539f[iL];
                                    list = fVar.f6542i;
                                    iN = fVar.f6550q.n();
                                    objP = fVar.f6550q.p();
                                    z12 = fVar.f6545l;
                                    eVar3 = fVar.f6543j;
                                    if (uriD3 == null) {
                                        eVar3.getClass();
                                        bArr = null;
                                    } else {
                                        bArr = eVar3.f6534a.get(uriD3);
                                    }
                                    if (uriD2 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = eVar3.f6534a.get(uriD2);
                                    }
                                    xVar = fVar.f6544k;
                                    AtomicInteger atomicInteger3 = i.L;
                                    mapEmptyMap = Collections.emptyMap();
                                    uriD = ka.x.d(str3, dVar.f6729a);
                                    j12 = dVar.f6736i;
                                    j13 = dVar.f6737j;
                                    if (z11) {
                                        i10 = 8;
                                    } else {
                                        i10 = 0;
                                    }
                                    if (uriD != null) {
                                        throw new IllegalStateException("The uri must be set.");
                                    }
                                    ja.j jVar6 = new ja.j(uriD, 0L, 1, null, mapEmptyMap, j12, j13, null, i10, null);
                                    if (bArr != null) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        String str6 = dVar.f6735h;
                                        str6.getClass();
                                        bArrC = i.c(str6);
                                    } else {
                                        bArrC = null;
                                    }
                                    hVar2 = fVar.f6536b;
                                    if (bArr != null) {
                                        bArrC.getClass();
                                        aVar = new com.google.android.exoplayer2.source.hls.a(hVar2, bArr, bArrC);
                                    } else {
                                        aVar = hVar2;
                                    }
                                    c0063c = dVar.f6730b;
                                    if (c0063c != null) {
                                        if (bArr2 != null) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        if (z17) {
                                            String str7 = c0063c.f6735h;
                                            str7.getClass();
                                            bArrC2 = i.c(str7);
                                        } else {
                                            bArrC2 = null;
                                        }
                                        jVar = new ja.j(ka.x.d(str3, c0063c.f6729a), 0L, 1, null, Collections.emptyMap(), c0063c.f6736i, c0063c.f6737j, null, 0, null);
                                        if (bArr2 != null) {
                                            bArrC2.getClass();
                                            aVar2 = new com.google.android.exoplayer2.source.hls.a(hVar2, bArr2, bArrC2);
                                        } else {
                                            aVar2 = hVar2;
                                        }
                                        z14 = z17;
                                        hVar3 = aVar2;
                                    } else {
                                        jVar = null;
                                        hVar3 = null;
                                        z14 = false;
                                    }
                                    long j23 = jD + dVar.f6732e;
                                    long j24 = j23 + dVar.f6731c;
                                    i11 = cVar.f6710j + dVar.d;
                                    if (iVar2 != null) {
                                        jVar3 = iVar2.f6570q;
                                        if (jVar != jVar3) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        if (uri.equals(iVar2.f6566m)) {
                                            z16 = false;
                                        } else {
                                            z16 = false;
                                        }
                                        if (z15) {
                                            jVar4 = null;
                                        } else {
                                            jVar4 = null;
                                        }
                                        gVar = iVar2.f6576y;
                                        qVar = iVar2.f6577z;
                                        jVar2 = jVar4;
                                    } else {
                                        gVar = new p9.g(null);
                                        jVar2 = null;
                                        qVar = new q(10);
                                    }
                                    f.e eVar5 = eVar2;
                                    long j25 = eVar5.f6561b;
                                    int i15 = eVar5.f6562c;
                                    boolean z25 = !z11;
                                    boolean z26 = dVar.f6738k;
                                    bVar = fVar.d;
                                    wVar = (ka.w) ((SparseArray) bVar.f15681a).get(i11);
                                    if (wVar == null) {
                                        wVar = new ka.w(9223372036854775806L);
                                        ((SparseArray) bVar.f15681a).put(i11, wVar);
                                    }
                                    i iVar4 = new i(hVar, aVar, jVar6, j0Var, z13, hVar3, jVar, z14, uri, list, iN, objP, j23, j24, j25, i15, z25, i11, z26, z12, wVar, dVar.f6733f, jVar2, gVar, qVar, z10, xVar);
                                    bVar2 = bVar4;
                                    bVar2.f6554a = iVar4;
                                }
                                bVar2 = bVar4;
                            }
                        }
                        bVar4 = bVar4;
                        bVar2 = bVar4;
                    } else {
                        bVar3.f6556c = uri2;
                        fVar2.f6552s &= uri2.equals(fVar2.f6548o);
                        fVar2.f6548o = uri2;
                        loader = loader2;
                        bVar2 = bVar3;
                    }
                    boolean z27 = bVar2.f6555b;
                    w9.b bVar5 = bVar2.f6554a;
                    Uri uri3 = bVar2.f6556c;
                    if (z27) {
                        this.X = -9223372036854775807L;
                        this.f6604a0 = true;
                        return true;
                    }
                    if (bVar5 == null) {
                        if (uri3 == null) {
                            return false;
                        }
                        ((k) this.f6607c).f6579b.l(uri3);
                        return false;
                    }
                    if (bVar5 instanceof i) {
                        i iVar5 = (i) bVar5;
                        this.f6610e0 = iVar5;
                        this.F = iVar5.d;
                        this.X = -9223372036854775807L;
                        this.f6619n.add(iVar5);
                        ImmutableList.a aVarBuilder = ImmutableList.builder();
                        for (c cVar3 : this.f6626v) {
                            aVarBuilder.c(Integer.valueOf(cVar3.f16709q + cVar3.f16708p));
                        }
                        ImmutableList<Integer> immutableListF = aVarBuilder.f();
                        iVar5.D = this;
                        iVar5.I = immutableListF;
                        for (c cVar4 : this.f6626v) {
                            cVar4.getClass();
                            cVar4.C = iVar5.f6564k;
                            if (iVar5.f6567n) {
                                cVar4.G = true;
                            }
                        }
                    }
                    this.f6625u = bVar5;
                    loader.d(bVar5, this, ((com.google.android.exoplayer2.upstream.a) this.f6614i).b(bVar5.f17624c));
                    this.f6616k.j(new u9.h(bVar5.f17623b), bVar5.f17624c, this.f6605b, bVar5.d, bVar5.f17625e, bVar5.f17626f, bVar5.f17627g, bVar5.f17628h);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u9.a0
    public final boolean c() {
        return this.f6615j.b();
    }

    @Override // u9.a0
    public final long d() {
        if (this.f6604a0) {
            return Long.MIN_VALUE;
        }
        if (C()) {
            return this.X;
        }
        long jMax = this.P;
        i iVarA = A();
        if (!iVarA.H) {
            ArrayList<i> arrayList = this.f6619n;
            iVarA = arrayList.size() > 1 ? arrayList.get(arrayList.size() - 2) : null;
        }
        if (iVarA != null) {
            jMax = Math.max(jMax, iVarA.f17628h);
        }
        if (this.C) {
            for (c cVar : this.f6626v) {
                jMax = Math.max(jMax, cVar.m());
            }
        }
        return jMax;
    }

    @Override // u9.a0
    public final void e(long j10) {
        Loader loader = this.f6615j;
        if ((loader.f6784c != null) || C()) {
            return;
        }
        boolean zB = loader.b();
        f fVar = this.d;
        if (zB) {
            this.f6625u.getClass();
            if (fVar.f6547n != null) {
                return;
            }
            fVar.f6550q.b();
            return;
        }
        List<i> list = this.f6620o;
        int size = list.size();
        while (size > 0) {
            int i10 = size - 1;
            if (fVar.b(list.get(i10)) != 2) {
                break;
            } else {
                size = i10;
            }
        }
        if (size < list.size()) {
            z(size);
        }
        int size2 = (fVar.f6547n != null || fVar.f6550q.length() < 2) ? list.size() : fVar.f6550q.k(j10, list);
        if (size2 < this.f6619n.size()) {
            z(size2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void f() {
        for (c cVar : this.f6626v) {
            cVar.x(true);
            DrmSession drmSession = cVar.f16700h;
            if (drmSession != null) {
                drmSession.c(cVar.f16697e);
                cVar.f16700h = null;
                cVar.f16699g = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final void g(Loader.d dVar, long j10, long j11, boolean z10) {
        w9.b bVar = (w9.b) dVar;
        this.f6625u = null;
        long j12 = bVar.f17622a;
        Uri uri = bVar.f17629i.f13130c;
        u9.h hVar = new u9.h();
        this.f6614i.getClass();
        this.f6616k.c(hVar, bVar.f17624c, this.f6605b, bVar.d, bVar.f17625e, bVar.f17626f, bVar.f17627g, bVar.f17628h);
        if (z10) {
            return;
        }
        if (C() || this.E == 0) {
            G();
        }
        if (this.E > 0) {
            ((k) this.f6607c).m(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final void h(Loader.d dVar, long j10, long j11) {
        w9.b bVar = (w9.b) dVar;
        this.f6625u = null;
        f fVar = this.d;
        fVar.getClass();
        if (bVar instanceof f.a) {
            f.a aVar = (f.a) bVar;
            fVar.f6546m = aVar.f17630j;
            Uri uri = aVar.f17623b.f13049a;
            byte[] bArr = aVar.f6553l;
            bArr.getClass();
            LinkedHashMap<Uri, byte[]> linkedHashMap = fVar.f6543j.f6534a;
            uri.getClass();
            linkedHashMap.put(uri, bArr);
        }
        long j12 = bVar.f17622a;
        Uri uri2 = bVar.f17629i.f13130c;
        u9.h hVar = new u9.h();
        this.f6614i.getClass();
        this.f6616k.e(hVar, bVar.f17624c, this.f6605b, bVar.d, bVar.f17625e, bVar.f17626f, bVar.f17627g, bVar.f17628h);
        if (this.D) {
            ((k) this.f6607c).m(this);
        } else {
            b(this.P);
        }
    }

    @Override // y8.j
    public final void m() {
        this.f6606b0 = true;
        this.f6623r.post(this.f6622q);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final Loader.b q(Loader.d dVar, long j10, long j11, IOException iOException, int i10) {
        boolean zF;
        Loader.b bVar;
        Loader.b bVar2;
        boolean z10;
        int i11;
        w9.b bVar3 = (w9.b) dVar;
        boolean z11 = bVar3 instanceof i;
        if (z11 && !((i) bVar3).K && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i11 = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode) == 410 || i11 == 404)) {
            return Loader.d;
        }
        long j12 = bVar3.f17629i.f13129b;
        Uri uri = bVar3.f17629i.f13130c;
        u9.h hVar = new u9.h();
        z.H(bVar3.f17627g);
        z.H(bVar3.f17628h);
        com.google.android.exoplayer2.upstream.b.c cVar = new com.google.android.exoplayer2.upstream.b.c(iOException, i10);
        f fVar = this.d;
        com.google.android.exoplayer2.upstream.b.a aVarA = ia.m.a(fVar.f6550q);
        com.google.android.exoplayer2.upstream.b bVar4 = this.f6614i;
        com.google.android.exoplayer2.upstream.a aVar = (com.google.android.exoplayer2.upstream.a) bVar4;
        com.google.android.exoplayer2.upstream.b.C0064b c0064bA = aVar.a(aVarA, cVar);
        if (c0064bA == null || c0064bA.f6815a != 2) {
            zF = false;
        } else {
            ia.f fVar2 = fVar.f6550q;
            zF = fVar2.f(fVar2.t(fVar.f6541h.a(bVar3.d)), c0064bA.f6816b);
        }
        if (!zF) {
            long jC = aVar.c(cVar);
            if (jC != -9223372036854775807L) {
                bVar2 = new Loader.b(0, jC);
            } else {
                bVar = Loader.f6781f;
            }
            int i12 = bVar2.f6785a;
            z10 = !(i12 != 0 || i12 == 1);
            Loader.b bVar5 = bVar2;
            this.f6616k.g(hVar, bVar3.f17624c, this.f6605b, bVar3.d, bVar3.f17625e, bVar3.f17626f, bVar3.f17627g, bVar3.f17628h, iOException, z10);
            if (z10) {
                this.f6625u = null;
                bVar4.getClass();
            }
            if (zF) {
                if (this.D) {
                    ((k) this.f6607c).m(this);
                } else {
                    b(this.P);
                }
            }
            return bVar5;
        }
        if (z11 && j12 == 0) {
            ArrayList<i> arrayList = this.f6619n;
            ka.a.e(arrayList.remove(arrayList.size() - 1) == bVar3);
            if (arrayList.isEmpty()) {
                this.X = this.P;
            } else {
                ((i) fd.b.D(arrayList)).J = true;
            }
        }
        bVar = Loader.f6780e;
        bVar2 = bVar;
        int i13 = bVar2.f6785a;
        z10 = !(i13 != 0 || i13 == 1);
        Loader.b bVar6 = bVar2;
        this.f6616k.g(hVar, bVar3.f17624c, this.f6605b, bVar3.d, bVar3.f17625e, bVar3.f17626f, bVar3.f17627g, bVar3.f17628h, iOException, z10);
        if (z10) {
            this.f6625u = null;
            bVar4.getClass();
        }
        if (zF) {
            if (this.D) {
                b(this.P);
            } else {
                ((k) this.f6607c).m(this);
            }
        }
        return bVar6;
    }

    @Override // y8.j
    public final w r(int i10, int i11) {
        w wVarW;
        Integer numValueOf = Integer.valueOf(i11);
        Set<Integer> set = f6602f0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.x;
        SparseIntArray sparseIntArray = this.f6628y;
        if (!zContains) {
            int i12 = 0;
            while (true) {
                w[] wVarArr = this.f6626v;
                if (i12 >= wVarArr.length) {
                    wVarW = null;
                    break;
                }
                if (this.f6627w[i12] == i10) {
                    wVarW = wVarArr[i12];
                    break;
                }
                i12++;
            }
        } else {
            ka.a.c(set.contains(Integer.valueOf(i11)));
            int i13 = sparseIntArray.get(i11, -1);
            if (i13 == -1) {
                wVarW = null;
                break;
            }
            if (hashSet.add(Integer.valueOf(i11))) {
                this.f6627w[i13] = i10;
            }
            wVarW = this.f6627w[i13] == i10 ? this.f6626v[i13] : w(i10, i11);
        }
        if (wVarW == null) {
            if (this.f6606b0) {
                return w(i10, i11);
            }
            int length = this.f6626v.length;
            boolean z10 = i11 == 1 || i11 == 2;
            c cVar = new c(this.f6609e, this.f6612g, this.f6613h, this.t);
            cVar.t = this.P;
            if (z10) {
                cVar.I = this.f6608d0;
                cVar.f16716z = true;
            }
            long j10 = this.c0;
            if (cVar.F != j10) {
                cVar.F = j10;
                cVar.f16716z = true;
            }
            i iVar = this.f6610e0;
            if (iVar != null) {
                cVar.C = iVar.f6564k;
            }
            cVar.f16698f = this;
            int i14 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.f6627w, i14);
            this.f6627w = iArrCopyOf;
            iArrCopyOf[length] = i10;
            c[] cVarArr = this.f6626v;
            int i15 = z.f13456a;
            Object[] objArrCopyOf = Arrays.copyOf(cVarArr, cVarArr.length + 1);
            objArrCopyOf[cVarArr.length] = cVar;
            this.f6626v = (c[]) objArrCopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.O, i14);
            this.O = zArrCopyOf;
            zArrCopyOf[length] = z10;
            this.M |= z10;
            hashSet.add(Integer.valueOf(i11));
            sparseIntArray.append(i11, length);
            if (B(i11) > B(this.A)) {
                this.B = length;
                this.A = i11;
            }
            this.N = Arrays.copyOf(this.N, i14);
            wVarW = cVar;
        }
        if (i11 != 5) {
            return wVarW;
        }
        if (this.f6629z == null) {
            this.f6629z = new b(wVarW, this.f6617l);
        }
        return this.f6629z;
    }

    @Override // u9.y.c
    public final void s() {
        this.f6623r.post(this.f6621p);
    }

    @Override // y8.j
    public final void u(u uVar) {
    }

    @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
    public final void v() {
        ka.a.e(this.D);
        this.I.getClass();
        this.J.getClass();
    }

    public final f0 x(e0[] e0VarArr) {
        for (int i10 = 0; i10 < e0VarArr.length; i10++) {
            e0 e0Var = e0VarArr[i10];
            j0[] j0VarArr = new j0[e0Var.f16567a];
            for (int i11 = 0; i11 < e0Var.f16567a; i11++) {
                j0 j0Var = e0Var.f16569c[i11];
                int iB = this.f6612g.b(j0Var);
                j0.a aVarA = j0Var.a();
                aVarA.D = iB;
                j0VarArr[i11] = aVarA.a();
            }
            e0VarArr[i10] = new e0(e0Var.f16568b, j0VarArr);
        }
        return new f0(e0VarArr);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    public final void z(int i10) {
        ArrayList<i> arrayList;
        i iVar;
        boolean z10;
        ka.a.e(!this.f6615j.b());
        int i11 = i10;
        while (true) {
            arrayList = this.f6619n;
            if (i11 >= arrayList.size()) {
                i11 = -1;
                break;
            }
            int i12 = i11;
            while (true) {
                if (i12 >= arrayList.size()) {
                    i iVar2 = arrayList.get(i11);
                    int i13 = 0;
                    while (true) {
                        if (i13 >= this.f6626v.length) {
                            z10 = true;
                            break;
                        }
                        int iD = iVar2.d(i13);
                        c cVar = this.f6626v[i13];
                        if (cVar.f16709q + cVar.f16711s <= iD) {
                            i13++;
                        }
                    }
                } else if (!arrayList.get(i12).f6567n) {
                    i12++;
                }
                z10 = false;
                break;
            }
            if (z10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            return;
        }
        long j10 = A().f17628h;
        i iVar3 = arrayList.get(i11);
        int size = arrayList.size();
        int i14 = z.f13456a;
        if (i11 < 0 || size > arrayList.size() || i11 > size) {
            throw new IllegalArgumentException();
        }
        if (i11 != size) {
            arrayList.subList(i11, size).clear();
        }
        int i15 = 0;
        while (i15 < this.f6626v.length) {
            int iD2 = iVar3.d(i15);
            c cVar2 = this.f6626v[i15];
            long j11 = cVar2.j(iD2);
            u9.x xVar = cVar2.f16694a;
            ka.a.c(j11 <= xVar.f16690g);
            xVar.f16690g = j11;
            int i16 = xVar.f16686b;
            if (j11 != 0) {
                u9.x.a aVar = xVar.d;
                if (j11 == aVar.f16691a) {
                    iVar = iVar3;
                    xVar.a(xVar.d);
                    u9.x.a aVar2 = new u9.x.a(xVar.f16690g, i16);
                    xVar.d = aVar2;
                    xVar.f16688e = aVar2;
                    xVar.f16689f = aVar2;
                } else {
                    while (xVar.f16690g > aVar.f16692b) {
                        aVar = aVar.d;
                    }
                    u9.x.a aVar3 = aVar.d;
                    aVar3.getClass();
                    xVar.a(aVar3);
                    u9.x.a aVar4 = new u9.x.a(aVar.f16692b, i16);
                    aVar.d = aVar4;
                    iVar = iVar3;
                    if (xVar.f16690g == aVar.f16692b) {
                        aVar = aVar4;
                    }
                    xVar.f16689f = aVar;
                    if (xVar.f16688e == aVar3) {
                        xVar.f16688e = aVar4;
                    }
                }
            } else {
                iVar = iVar3;
                xVar.a(xVar.d);
                u9.x.a aVar5 = new u9.x.a(xVar.f16690g, i16);
                xVar.d = aVar5;
                xVar.f16688e = aVar5;
                xVar.f16689f = aVar5;
            }
            i15++;
            iVar3 = iVar;
        }
        i iVar4 = iVar3;
        if (arrayList.isEmpty()) {
            this.X = this.P;
        } else {
            ((i) fd.b.D(arrayList)).J = true;
        }
        this.f6604a0 = false;
        int i17 = this.A;
        long j12 = iVar4.f17627g;
        t.a aVar6 = this.f6616k;
        aVar6.l(new u9.k(1, i17, null, 3, null, aVar6.a(j12), aVar6.a(j10)));
    }
}
