package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import ja.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.u;
import u9.a0;
import u9.e0;
import u9.f0;
import u9.t;
import u9.z;

/* JADX INFO: loaded from: classes.dex */
public final class k implements u9.l, m.a, HlsPlaylistTracker.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HlsPlaylistTracker f6579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f6580c;
    public final x d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.d f6581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.c.a f6582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f6583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t.a f6584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ja.b f6585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IdentityHashMap<z, Integer> f6586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r1.b f6587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f6588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f6589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final u8.x f6592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u9.l.a f6593q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6594r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f0 f6595s;
    public m[] t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public m[] f6596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c2.a f6598w;

    public k(h hVar, HlsPlaylistTracker hlsPlaylistTracker, g gVar, x xVar, com.google.android.exoplayer2.drm.d dVar, com.google.android.exoplayer2.drm.c.a aVar, com.google.android.exoplayer2.upstream.b bVar, t.a aVar2, ja.b bVar2, u uVar, boolean z10, int i10, boolean z11, u8.x xVar2) {
        this.f6578a = hVar;
        this.f6579b = hlsPlaylistTracker;
        this.f6580c = gVar;
        this.d = xVar;
        this.f6581e = dVar;
        this.f6582f = aVar;
        this.f6583g = bVar;
        this.f6584h = aVar2;
        this.f6585i = bVar2;
        this.f6588l = uVar;
        this.f6589m = z10;
        this.f6590n = i10;
        this.f6591o = z11;
        this.f6592p = xVar2;
        uVar.getClass();
        this.f6598w = new c2.a(new a0[0]);
        this.f6586j = new IdentityHashMap<>();
        this.f6587k = new r1.b(3);
        this.t = new m[0];
        this.f6596u = new m[0];
    }

    public static j0 r(j0 j0Var, j0 j0Var2, boolean z10) {
        String strP;
        k9.a aVar;
        int i10;
        String str;
        String str2;
        int i11;
        int i12;
        if (j0Var2 != null) {
            strP = j0Var2.f6180i;
            aVar = j0Var2.f6181j;
            i11 = j0Var2.f6194y;
            i10 = j0Var2.d;
            i12 = j0Var2.f6176e;
            str = j0Var2.f6175c;
            str2 = j0Var2.f6174b;
        } else {
            strP = ka.z.p(1, j0Var.f6180i);
            aVar = j0Var.f6181j;
            if (z10) {
                i11 = j0Var.f6194y;
                i10 = j0Var.d;
                i12 = j0Var.f6176e;
                str = j0Var.f6175c;
                str2 = j0Var.f6174b;
            } else {
                i10 = 0;
                str = null;
                str2 = null;
                i11 = -1;
                i12 = 0;
            }
        }
        String strD = ka.n.d(strP);
        int i13 = z10 ? j0Var.f6177f : -1;
        int i14 = z10 ? j0Var.f6178g : -1;
        j0.a aVar2 = new j0.a();
        aVar2.f6196a = j0Var.f6173a;
        aVar2.f6197b = str2;
        aVar2.f6204j = j0Var.f6182k;
        aVar2.f6205k = strD;
        aVar2.f6202h = strP;
        aVar2.f6203i = aVar;
        aVar2.f6200f = i13;
        aVar2.f6201g = i14;
        aVar2.x = i11;
        aVar2.d = i10;
        aVar2.f6199e = i12;
        aVar2.f6198c = str;
        return aVar2.a();
    }

    @Override // u9.l, u9.a0
    public final long a() {
        return this.f6598w.a();
    }

    @Override // u9.l, u9.a0
    public final boolean b(long j10) {
        if (this.f6595s != null) {
            return this.f6598w.b(j10);
        }
        for (m mVar : this.t) {
            if (!mVar.D) {
                mVar.b(mVar.P);
            }
        }
        return false;
    }

    @Override // u9.l, u9.a0
    public final boolean c() {
        return this.f6598w.c();
    }

    @Override // u9.l, u9.a0
    public final long d() {
        return this.f6598w.d();
    }

    @Override // u9.l, u9.a0
    public final void e(long j10) {
        this.f6598w.e(j10);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
    public final void f() {
        for (m mVar : this.t) {
            ArrayList<i> arrayList = mVar.f6619n;
            if (!arrayList.isEmpty()) {
                i iVar = (i) fd.b.D(arrayList);
                int iB = mVar.d.b(iVar);
                if (iB == 1) {
                    iVar.K = true;
                } else if (iB == 2 && !mVar.f6604a0) {
                    Loader loader = mVar.f6615j;
                    if (loader.b()) {
                        loader.a();
                    }
                }
            }
        }
        this.f6593q.m(this);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f A[LOOP:1: B:17:0x0040->B:22:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0053 A[EDGE_INSN: B:50:0x0053->B:24:0x0053 BREAK  A[LOOP:1: B:17:0x0040->B:22:0x004f], SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
    public final boolean h(Uri uri, com.google.android.exoplayer2.upstream.b.c cVar, boolean z10) {
        long j10;
        int i10;
        Uri[] uriArr;
        boolean z11;
        int iT;
        boolean z12 = true;
        for (m mVar : this.t) {
            f fVar = mVar.d;
            if (ka.z.j(uri, fVar.f6538e)) {
                if (!z10) {
                    com.google.android.exoplayer2.upstream.b.C0064b c0064bA = ((com.google.android.exoplayer2.upstream.a) mVar.f6614i).a(ia.m.a(fVar.f6550q), cVar);
                    if (c0064bA != null && c0064bA.f6815a == 2) {
                        j10 = c0064bA.f6816b;
                    }
                    i10 = 0;
                    while (true) {
                        uriArr = fVar.f6538e;
                        if (i10 < uriArr.length) {
                            i10 = -1;
                            break;
                        }
                        if (uriArr[i10].equals(uri)) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 == -1 && (iT = fVar.f6550q.t(i10)) != -1) {
                        fVar.f6552s |= uri.equals(fVar.f6548o);
                        if (j10 != -9223372036854775807L || (fVar.f6550q.f(iT, j10) && fVar.f6540g.j(uri, j10))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = true;
                    }
                    boolean z13 = (z11 || j10 == -9223372036854775807L) ? false : true;
                    z12 &= z13;
                }
                j10 = -9223372036854775807L;
                i10 = 0;
                while (true) {
                    uriArr = fVar.f6538e;
                    if (i10 < uriArr.length) {
                        i10 = -1;
                        break;
                    }
                    if (uriArr[i10].equals(uri)) {
                        break;
                        break;
                    }
                    i10++;
                }
                if (i10 == -1) {
                    z11 = true;
                } else {
                    fVar.f6552s |= uri.equals(fVar.f6548o);
                    if (j10 != -9223372036854775807L) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                }
                if (z11) {
                }
                z12 &= z13;
            }
            z12 &= z13;
        }
        this.f6593q.m(this);
        return z12;
    }

    @Override // u9.l
    public final void i() throws ParserException {
        for (m mVar : this.t) {
            mVar.E();
            if (mVar.f6604a0 && !mVar.D) {
                throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // u9.l
    public final long j(long j10) {
        m[] mVarArr = this.f6596u;
        if (mVarArr.length > 0) {
            boolean zH = mVarArr[0].H(j10, false);
            int i10 = 1;
            while (true) {
                m[] mVarArr2 = this.f6596u;
                if (i10 >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i10].H(j10, zH);
                i10++;
            }
            if (zH) {
                ((SparseArray) this.f6587k.f15681a).clear();
            }
        }
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u9.l
    public final long k(long j10, h1 h1Var) {
        for (m mVar : this.f6596u) {
            if (mVar.A == 2) {
                f fVar = mVar.d;
                int iE = fVar.f6550q.e();
                Uri[] uriArr = fVar.f6538e;
                int length = uriArr.length;
                HlsPlaylistTracker hlsPlaylistTracker = fVar.f6540g;
                com.google.android.exoplayer2.source.hls.playlist.c cVarN = (iE >= length || iE == -1) ? null : hlsPlaylistTracker.n(uriArr[fVar.f6550q.l()], true);
                if (cVarN == null) {
                    break;
                }
                ImmutableList immutableList = cVarN.f6718r;
                if (immutableList.isEmpty() || !cVarN.f18744c) {
                    break;
                    break;
                }
                long jD = cVarN.f6708h - hlsPlaylistTracker.d();
                long j11 = j10 - jD;
                int iD = ka.z.d(immutableList, Long.valueOf(j11), true);
                long j12 = ((com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(iD)).f6732e;
                return h1Var.a(j11, j12, iD != immutableList.size() - 1 ? ((com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(iD + 1)).f6732e : j12) + jD;
            }
        }
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195  */
    /* JADX WARN: Code duplicated, block: B:82:0x019a A[LOOP:4: B:81:0x0198->B:82:0x019a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0218  */
    /* JADX WARN: Code duplicated, block: B:94:0x021f A[LOOP:5: B:92:0x0219->B:94:0x021f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x023e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0245 A[LOOP:6: B:96:0x0243->B:97:0x0245, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.android.exoplayer2.source.hls.k, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker$a] */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Map] */
    @Override // u9.l
    public final void l(u9.l.a aVar, long j10) {
        ?? EmptyMap;
        List<com.google.android.exoplayer2.source.hls.playlist.d.a> list;
        ?? r24;
        List<com.google.android.exoplayer2.source.hls.playlist.d.a> list2;
        int i10;
        ArrayList arrayList;
        HashSet hashSet;
        boolean z10;
        boolean z11;
        int i11;
        Uri[] uriArr;
        j0[] j0VarArr;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int iO;
        int iO2;
        boolean z12;
        int i15;
        ?? r25;
        m mVarQ;
        ArrayList arrayList2;
        j0 j0Var;
        String str;
        j0[] j0VarArr2;
        int i16;
        j0[] j0VarArr3;
        int i17;
        List<j0> list3;
        int i18;
        int i19;
        this.f6593q = aVar;
        HlsPlaylistTracker hlsPlaylistTracker = this.f6579b;
        hlsPlaylistTracker.m(this);
        com.google.android.exoplayer2.source.hls.playlist.d dVarI = hlsPlaylistTracker.i();
        dVarI.getClass();
        if (this.f6591o) {
            List<com.google.android.exoplayer2.drm.b> list4 = dVarI.f6752m;
            ArrayList arrayList3 = new ArrayList(list4);
            EmptyMap = new HashMap();
            int i20 = 0;
            while (i20 < arrayList3.size()) {
                com.google.android.exoplayer2.drm.b bVar = list4.get(i20);
                String str2 = bVar.f6057c;
                i20++;
                int i21 = i20;
                while (i21 < arrayList3.size()) {
                    com.google.android.exoplayer2.drm.b bVar2 = (com.google.android.exoplayer2.drm.b) arrayList3.get(i21);
                    if (TextUtils.equals(bVar2.f6057c, str2)) {
                        String str3 = bVar.f6057c;
                        String str4 = bVar2.f6057c;
                        ka.a.e(str3 == null || str4 == null || TextUtils.equals(str3, str4));
                        if (str3 == null) {
                            str3 = str4;
                        }
                        int i22 = ka.z.f13456a;
                        com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr = bVar.f6055a;
                        int length = c0058bArr.length;
                        com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr2 = bVar2.f6055a;
                        Object[] objArrCopyOf = Arrays.copyOf(c0058bArr, length + c0058bArr2.length);
                        System.arraycopy(c0058bArr2, 0, objArrCopyOf, c0058bArr.length, c0058bArr2.length);
                        bVar = new com.google.android.exoplayer2.drm.b(str3, true, (com.google.android.exoplayer2.drm.b.C0058b[]) objArrCopyOf);
                        arrayList3.remove(i21);
                    } else {
                        i21++;
                    }
                }
                EmptyMap.put(str2, bVar);
            }
        } else {
            EmptyMap = Collections.emptyMap();
        }
        ?? r12 = EmptyMap;
        List<com.google.android.exoplayer2.source.hls.playlist.d.b> list5 = dVarI.f6744e;
        boolean zIsEmpty = true ^ list5.isEmpty();
        this.f6594r = 0;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        boolean z13 = this.f6589m;
        List<com.google.android.exoplayer2.source.hls.playlist.d.a> list6 = dVarI.f6746g;
        if (zIsEmpty) {
            int size = list5.size();
            int[] iArr2 = new int[size];
            int i23 = 0;
            int i24 = 0;
            for (int i25 = 0; i25 < list5.size(); i25++) {
                j0 j0Var2 = list5.get(i25).f6757b;
                if (j0Var2.f6189r <= 0) {
                    String str5 = j0Var2.f6180i;
                    if (ka.z.p(2, str5) != null) {
                        iArr2[i25] = 2;
                        i23++;
                    } else if (ka.z.p(1, str5) != null) {
                        iArr2[i25] = 1;
                        i24++;
                    } else {
                        iArr2[i25] = -1;
                    }
                } else {
                    iArr2[i25] = 2;
                    i23++;
                }
            }
            if (i23 > 0) {
                size = i23;
                z10 = true;
            } else {
                if (i24 < size) {
                    size -= i24;
                    z10 = false;
                    z11 = true;
                } else {
                    z10 = false;
                }
                i11 = size;
                uriArr = new Uri[i11];
                j0VarArr = new j0[i11];
                iArr = new int[i11];
                i12 = 0;
                i13 = 0;
                while (i12 < list5.size()) {
                    if (z10) {
                        i19 = i11;
                        if (iArr2[i12] == 2) {
                        }
                        i12++;
                        i11 = i19;
                    } else {
                        i19 = i11;
                    }
                    if (z11 || iArr2[i12] != 1) {
                        com.google.android.exoplayer2.source.hls.playlist.d.b bVar3 = list5.get(i12);
                        uriArr[i13] = bVar3.f6756a;
                        j0VarArr[i13] = bVar3.f6757b;
                        iArr[i13] = i12;
                        i13++;
                    }
                    i12++;
                    i11 = i19;
                }
                i14 = i11;
                String str6 = j0VarArr[0].f6180i;
                iO = ka.z.o(2, str6);
                iO2 = ka.z.o(1, str6);
                if (iO2 <= 1 || iO > 1 || iO2 + iO <= 0) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (!z10 || iO2 <= 0) {
                    i15 = 0;
                } else {
                    i15 = 1;
                }
                list = list6;
                r25 = r12;
                mVarQ = q("main", i15, uriArr, j0VarArr, dVarI.f6749j, dVarI.f6750k, r12, j10);
                arrayList4.add(mVarQ);
                arrayList5.add(iArr);
                r24 = r25;
                r24 = r25;
                if (z13 && z12) {
                    arrayList2 = new ArrayList();
                    j0Var = dVarI.f6749j;
                    if (iO > 0) {
                        j0VarArr3 = new j0[i14];
                        for (i17 = 0; i17 < i14; i17++) {
                            j0 j0Var3 = j0VarArr[i17];
                            String strP = ka.z.p(2, j0Var3.f6180i);
                            String strD = ka.n.d(strP);
                            j0.a aVar2 = new j0.a();
                            aVar2.f6196a = j0Var3.f6173a;
                            aVar2.f6197b = j0Var3.f6174b;
                            aVar2.f6204j = j0Var3.f6182k;
                            aVar2.f6205k = strD;
                            aVar2.f6202h = strP;
                            aVar2.f6203i = j0Var3.f6181j;
                            aVar2.f6200f = j0Var3.f6177f;
                            aVar2.f6201g = j0Var3.f6178g;
                            aVar2.f6210p = j0Var3.f6188q;
                            aVar2.f6211q = j0Var3.f6189r;
                            aVar2.f6212r = j0Var3.f6190s;
                            aVar2.d = j0Var3.d;
                            aVar2.f6199e = j0Var3.f6176e;
                            j0VarArr3[i17] = new j0(aVar2);
                        }
                        str = "main";
                        arrayList2.add(new e0(str, j0VarArr3));
                        if (iO2 > 0 && (j0Var != null || list.isEmpty())) {
                            arrayList2.add(new e0(str.concat(":audio"), r(j0VarArr[0], j0Var, false)));
                        }
                        list3 = dVarI.f6750k;
                        if (list3 != null) {
                            for (i18 = 0; i18 < list3.size(); i18++) {
                                arrayList2.add(new e0(alldocumentreader.office.viewer.filereader.utils.d.a(19, "main:cc:", i18), list3.get(i18)));
                            }
                        }
                    } else {
                        str = "main";
                        j0VarArr2 = new j0[i14];
                        for (i16 = 0; i16 < i14; i16++) {
                            j0VarArr2[i16] = r(j0VarArr[i16], j0Var, true);
                        }
                        arrayList2.add(new e0(str, j0VarArr2));
                    }
                    String strConcat = str.concat(":id3");
                    j0.a aVar3 = new j0.a();
                    aVar3.f6196a = "ID3";
                    aVar3.f6205k = "application/id3";
                    e0 e0Var = new e0(strConcat, new j0(aVar3));
                    arrayList2.add(e0Var);
                    mVarQ.F((e0[]) arrayList2.toArray(new e0[0]), arrayList2.indexOf(e0Var));
                    r24 = r25;
                }
            }
            z11 = false;
            i11 = size;
            uriArr = new Uri[i11];
            j0VarArr = new j0[i11];
            iArr = new int[i11];
            i12 = 0;
            i13 = 0;
            while (i12 < list5.size()) {
                if (z10) {
                    i19 = i11;
                    if (iArr2[i12] == 2) {
                    }
                    i12++;
                    i11 = i19;
                } else {
                    i19 = i11;
                }
                if (z11) {
                    com.google.android.exoplayer2.source.hls.playlist.d.b bVar4 = list5.get(i12);
                    uriArr[i13] = bVar4.f6756a;
                    j0VarArr[i13] = bVar4.f6757b;
                    iArr[i13] = i12;
                    i13++;
                } else {
                    com.google.android.exoplayer2.source.hls.playlist.d.b bVar5 = list5.get(i12);
                    uriArr[i13] = bVar5.f6756a;
                    j0VarArr[i13] = bVar5.f6757b;
                    iArr[i13] = i12;
                    i13++;
                }
                i12++;
                i11 = i19;
            }
            i14 = i11;
            String str7 = j0VarArr[0].f6180i;
            iO = ka.z.o(2, str7);
            iO2 = ka.z.o(1, str7);
            if (iO2 <= 1) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z10) {
                i15 = 0;
            } else {
                i15 = 0;
            }
            list = list6;
            r25 = r12;
            mVarQ = q("main", i15, uriArr, j0VarArr, dVarI.f6749j, dVarI.f6750k, r12, j10);
            arrayList4.add(mVarQ);
            arrayList5.add(iArr);
            r24 = r25;
            r24 = r25;
            if (z13) {
                arrayList2 = new ArrayList();
                j0Var = dVarI.f6749j;
                if (iO > 0) {
                    j0VarArr3 = new j0[i14];
                    while (i17 < i14) {
                        j0 j0Var4 = j0VarArr[i17];
                        String strP2 = ka.z.p(2, j0Var4.f6180i);
                        String strD2 = ka.n.d(strP2);
                        j0.a aVar4 = new j0.a();
                        aVar4.f6196a = j0Var4.f6173a;
                        aVar4.f6197b = j0Var4.f6174b;
                        aVar4.f6204j = j0Var4.f6182k;
                        aVar4.f6205k = strD2;
                        aVar4.f6202h = strP2;
                        aVar4.f6203i = j0Var4.f6181j;
                        aVar4.f6200f = j0Var4.f6177f;
                        aVar4.f6201g = j0Var4.f6178g;
                        aVar4.f6210p = j0Var4.f6188q;
                        aVar4.f6211q = j0Var4.f6189r;
                        aVar4.f6212r = j0Var4.f6190s;
                        aVar4.d = j0Var4.d;
                        aVar4.f6199e = j0Var4.f6176e;
                        j0VarArr3[i17] = new j0(aVar4);
                    }
                    str = "main";
                    arrayList2.add(new e0(str, j0VarArr3));
                    if (iO2 > 0) {
                        arrayList2.add(new e0(str.concat(":audio"), r(j0VarArr[0], j0Var, false)));
                    }
                    list3 = dVarI.f6750k;
                    if (list3 != null) {
                        while (i18 < list3.size()) {
                            arrayList2.add(new e0(alldocumentreader.office.viewer.filereader.utils.d.a(19, "main:cc:", i18), list3.get(i18)));
                        }
                    }
                } else {
                    str = "main";
                    j0VarArr2 = new j0[i14];
                    while (i16 < i14) {
                        j0VarArr2[i16] = r(j0VarArr[i16], j0Var, true);
                    }
                    arrayList2.add(new e0(str, j0VarArr2));
                }
                String strConcat2 = str.concat(":id3");
                j0.a aVar5 = new j0.a();
                aVar5.f6196a = "ID3";
                aVar5.f6205k = "application/id3";
                e0 e0Var2 = new e0(strConcat2, new j0(aVar5));
                arrayList2.add(e0Var2);
                mVarQ.F((e0[]) arrayList2.toArray(new e0[0]), arrayList2.indexOf(e0Var2));
                r24 = r25;
            }
        } else {
            list = list6;
            r24 = r12;
        }
        ArrayList arrayList6 = new ArrayList(list.size());
        ArrayList arrayList7 = new ArrayList(list.size());
        ArrayList arrayList8 = new ArrayList(list.size());
        HashSet hashSet2 = new HashSet();
        int i26 = 0;
        while (i26 < list.size()) {
            List<com.google.android.exoplayer2.source.hls.playlist.d.a> list7 = list;
            String str8 = list7.get(i26).f6755c;
            if (hashSet2.add(str8)) {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                boolean z14 = true;
                for (int i27 = 0; i27 < list7.size(); i27++) {
                    if (ka.z.a(str8, list7.get(i27).f6755c)) {
                        com.google.android.exoplayer2.source.hls.playlist.d.a aVar6 = list7.get(i27);
                        arrayList8.add(Integer.valueOf(i27));
                        arrayList6.add(aVar6.f6753a);
                        j0 j0Var5 = aVar6.f6754b;
                        arrayList7.add(j0Var5);
                        z14 &= ka.z.o(1, j0Var5.f6180i) == 1;
                    }
                }
                String strValueOf = String.valueOf(str8);
                String strConcat3 = strValueOf.length() != 0 ? "audio:".concat(strValueOf) : new String("audio:");
                int i28 = ka.z.f13456a;
                list2 = list7;
                i10 = i26;
                arrayList = arrayList8;
                hashSet = hashSet2;
                m mVarQ2 = q(strConcat3, 1, (Uri[]) arrayList6.toArray(new Uri[0]), (j0[]) arrayList7.toArray(new j0[0]), null, Collections.emptyList(), r24, j10);
                arrayList5.add(Ints.K(arrayList));
                arrayList4.add(mVarQ2);
                if (z13 && z14) {
                    mVarQ2.F(new e0[]{new e0(strConcat3, (j0[]) arrayList7.toArray(new j0[0]))}, new int[0]);
                }
            } else {
                list2 = list7;
                i10 = i26;
                arrayList = arrayList8;
                hashSet = hashSet2;
            }
            i26 = i10 + 1;
            arrayList8 = arrayList;
            hashSet2 = hashSet;
            list = list2;
        }
        this.f6597v = arrayList4.size();
        int i29 = 0;
        while (true) {
            List<com.google.android.exoplayer2.source.hls.playlist.d.a> list8 = dVarI.f6747h;
            if (i29 >= list8.size()) {
                break;
            }
            com.google.android.exoplayer2.source.hls.playlist.d.a aVar7 = list8.get(i29);
            String str9 = aVar7.f6755c;
            StringBuilder sb2 = new StringBuilder(a.j.f(str9, 21));
            sb2.append("subtitle:");
            sb2.append(i29);
            sb2.append(":");
            sb2.append(str9);
            String string = sb2.toString();
            Uri[] uriArr2 = {aVar7.f6753a};
            j0 j0Var6 = aVar7.f6754b;
            m mVarQ3 = q(string, 3, uriArr2, new j0[]{j0Var6}, null, Collections.emptyList(), r24, j10);
            arrayList5.add(new int[]{i29});
            arrayList4.add(mVarQ3);
            mVarQ3.F(new e0[]{new e0(string, j0Var6)}, new int[0]);
            i29++;
        }
        this.t = (m[]) arrayList4.toArray(new m[0]);
        m[] mVarArr = this.t;
        this.f6594r = mVarArr.length;
        mVarArr[0].d.f6545l = true;
        for (m mVar : mVarArr) {
            if (!mVar.D) {
                mVar.b(mVar.P);
            }
        }
        this.f6596u = this.t;
    }

    @Override // u9.a0.a
    public final void m(a0 a0Var) {
        this.f6593q.m(this);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f4  */
    @Override // u9.l
    public final long n(ia.f[] fVarArr, boolean[] zArr, z[] zVarArr, boolean[] zArr2, long j10) {
        IdentityHashMap identityHashMap;
        IdentityHashMap identityHashMap2;
        int[] iArr;
        boolean z10;
        boolean z11;
        boolean z12;
        k kVar;
        IdentityHashMap identityHashMap3;
        ia.f[] fVarArr2;
        k kVar2 = this;
        z[] zVarArr2 = zVarArr;
        int[] iArr2 = new int[fVarArr.length];
        int[] iArr3 = new int[fVarArr.length];
        int i10 = 0;
        while (true) {
            int length = fVarArr.length;
            identityHashMap = kVar2.f6586j;
            if (i10 >= length) {
                break;
            }
            z zVar = zVarArr2[i10];
            iArr2[i10] = zVar == null ? -1 : ((Integer) identityHashMap.get(zVar)).intValue();
            iArr3[i10] = -1;
            ia.f fVar = fVarArr[i10];
            if (fVar != null) {
                e0 e0VarC = fVar.c();
                int i11 = 0;
                while (true) {
                    m[] mVarArr = kVar2.t;
                    if (i11 >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i11];
                    mVar.v();
                    int iIndexOf = mVar.I.f16572b.indexOf(e0VarC);
                    if (iIndexOf < 0) {
                        iIndexOf = -1;
                    }
                    if (iIndexOf != -1) {
                        iArr3[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
            i10++;
        }
        identityHashMap.clear();
        int length2 = fVarArr.length;
        z[] zVarArr3 = new z[length2];
        int length3 = fVarArr.length;
        z[] zVarArr4 = new z[length3];
        int length4 = fVarArr.length;
        ia.f[] fVarArr3 = new ia.f[length4];
        m[] mVarArr2 = new m[kVar2.t.length];
        int i12 = 0;
        int i13 = 0;
        boolean z13 = false;
        while (i13 < kVar2.t.length) {
            int i14 = i12;
            int i15 = 0;
            while (true) {
                identityHashMap2 = identityHashMap;
                if (i15 >= fVarArr.length) {
                    break;
                }
                zVarArr4[i15] = iArr2[i15] == i13 ? zVarArr2[i15] : null;
                fVarArr3[i15] = iArr3[i15] == i13 ? fVarArr[i15] : null;
                i15++;
                identityHashMap = identityHashMap2;
            }
            m mVar2 = kVar2.t[i13];
            mVar2.v();
            int i16 = mVar2.E;
            int i17 = 0;
            while (i17 < length4) {
                l lVar = (l) zVarArr4[i17];
                if (lVar == null || (fVarArr3[i17] != null && zArr[i17])) {
                    zVarArr3 = zVarArr3;
                } else {
                    mVar2.E--;
                    if (lVar.f6601c != -1) {
                        m mVar3 = lVar.f6600b;
                        mVar3.v();
                        mVar3.K.getClass();
                        int i18 = mVar3.K[lVar.f6599a];
                        ka.a.e(mVar3.N[i18]);
                        mVar3.N[i18] = false;
                        lVar.f6601c = -1;
                    }
                    zVarArr4[i17] = null;
                }
                i17++;
                iArr2 = iArr2;
                zVarArr3 = zVarArr3;
            }
            int[] iArr4 = iArr2;
            z[] zVarArr5 = zVarArr3;
            if (z13) {
                iArr = iArr3;
            } else if (mVar2.Z) {
                if (i16 != 0) {
                    iArr = iArr3;
                }
                iArr = iArr3;
            } else {
                iArr = iArr3;
                z10 = j10 != mVar2.P;
            }
            f fVar2 = mVar2.d;
            ia.f fVar3 = fVar2.f6550q;
            ia.f fVar4 = fVar3;
            int i19 = 0;
            while (i19 < length4) {
                ia.f fVar5 = fVarArr3[i19];
                int i20 = length4;
                if (fVar5 == null) {
                    fVarArr2 = fVarArr3;
                } else {
                    fVarArr2 = fVarArr3;
                    int iIndexOf2 = mVar2.I.f16572b.indexOf(fVar5.c());
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = -1;
                    }
                    if (iIndexOf2 == mVar2.L) {
                        fVar2.f6550q = fVar5;
                        fVar4 = fVar5;
                    }
                    if (zVarArr4[i19] == null) {
                        mVar2.E++;
                        l lVar2 = new l(mVar2, iIndexOf2);
                        zVarArr4[i19] = lVar2;
                        zArr2[i19] = true;
                        if (mVar2.K != null) {
                            lVar2.c();
                            if (!z10) {
                                m.c cVar = mVar2.f6626v[mVar2.K[iIndexOf2]];
                                z10 = (cVar.A(j10, true) || cVar.f16709q + cVar.f16711s == 0) ? false : true;
                            }
                        }
                    }
                }
                i19++;
                length4 = i20;
                fVarArr3 = fVarArr2;
            }
            int i21 = length4;
            ia.f[] fVarArr4 = fVarArr3;
            int i22 = mVar2.E;
            ArrayList<i> arrayList = mVar2.f6619n;
            if (i22 == 0) {
                fVar2.f6547n = null;
                mVar2.G = null;
                mVar2.Y = true;
                arrayList.clear();
                Loader loader = mVar2.f6615j;
                if (loader.b()) {
                    if (mVar2.C) {
                        for (m.c cVar2 : mVar2.f6626v) {
                            cVar2.i();
                        }
                    }
                    loader.a();
                } else {
                    mVar2.G();
                }
            } else {
                if (arrayList.isEmpty() || ka.z.a(fVar4, fVar3)) {
                    z11 = z13;
                } else {
                    if (mVar2.Z) {
                        z12 = true;
                    } else {
                        long j11 = j10 < 0 ? -j10 : 0L;
                        i iVarA = mVar2.A();
                        fVar4.r(j11, -9223372036854775807L, mVar2.f6620o, fVar2.a(iVarA, j10));
                        if (fVar4.l() != fVar2.f6541h.a(iVarA.d)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (z12) {
                        mVar2.Y = true;
                        z10 = true;
                        z11 = true;
                    } else {
                        z11 = z13;
                    }
                }
                if (z10) {
                    mVar2.H(j10, z11);
                    for (int i23 = 0; i23 < length3; i23++) {
                        if (zVarArr4[i23] != null) {
                            zArr2[i23] = true;
                        }
                    }
                }
            }
            ArrayList<l> arrayList2 = mVar2.f6624s;
            arrayList2.clear();
            for (int i24 = 0; i24 < length3; i24++) {
                z zVar2 = zVarArr4[i24];
                if (zVar2 != null) {
                    arrayList2.add((l) zVar2);
                }
            }
            mVar2.Z = true;
            int i25 = 0;
            boolean z14 = false;
            while (i25 < fVarArr.length) {
                z zVar3 = zVarArr4[i25];
                if (iArr[i25] == i13) {
                    zVar3.getClass();
                    zVarArr5[i25] = zVar3;
                    identityHashMap3 = identityHashMap2;
                    identityHashMap3.put(zVar3, Integer.valueOf(i13));
                    z14 = true;
                } else {
                    identityHashMap3 = identityHashMap2;
                    if (iArr4[i25] == i13) {
                        ka.a.e(zVar3 == null);
                    }
                }
                i25++;
                identityHashMap2 = identityHashMap3;
            }
            identityHashMap = identityHashMap2;
            if (z14) {
                mVarArr2[i14] = mVar2;
                i12 = i14 + 1;
                if (i14 == 0) {
                    fVar2.f6545l = true;
                    if (z10) {
                        kVar = this;
                    } else {
                        kVar = this;
                        m[] mVarArr3 = kVar.f6596u;
                        if (mVarArr3.length == 0 || mVar2 != mVarArr3[0]) {
                        }
                    }
                    ((SparseArray) kVar.f6587k.f15681a).clear();
                    z13 = true;
                } else {
                    kVar = this;
                    fVar2.f6545l = i13 < kVar.f6597v;
                }
            } else {
                kVar = this;
                i12 = i14;
            }
            i13++;
            iArr3 = iArr;
            kVar2 = kVar;
            iArr2 = iArr4;
            zVarArr3 = zVarArr5;
            length4 = i21;
            fVarArr3 = fVarArr4;
            zVarArr2 = zVarArr;
        }
        z[] zVarArr6 = zVarArr2;
        k kVar3 = kVar2;
        System.arraycopy(zVarArr3, 0, zVarArr6, 0, length2);
        m[] mVarArr4 = (m[]) ka.z.C(i12, mVarArr2);
        kVar3.f6596u = mVarArr4;
        kVar3.f6588l.getClass();
        kVar3.f6598w = new c2.a(mVarArr4);
        return j10;
    }

    @Override // u9.l
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // u9.l
    public final f0 p() {
        f0 f0Var = this.f6595s;
        f0Var.getClass();
        return f0Var;
    }

    public final m q(String str, int i10, Uri[] uriArr, j0[] j0VarArr, j0 j0Var, List<j0> list, Map<String, com.google.android.exoplayer2.drm.b> map, long j10) {
        return new m(str, i10, this, new f(this.f6578a, this.f6579b, uriArr, j0VarArr, this.f6580c, this.d, this.f6587k, list, this.f6592p), map, this.f6585i, j10, j0Var, this.f6581e, this.f6582f, this.f6583g, this.f6584h, this.f6590n);
    }

    public final void s() {
        int i10 = this.f6594r - 1;
        this.f6594r = i10;
        if (i10 > 0) {
            return;
        }
        int i11 = 0;
        for (m mVar : this.t) {
            mVar.v();
            i11 += mVar.I.f16571a;
        }
        e0[] e0VarArr = new e0[i11];
        int i12 = 0;
        for (m mVar2 : this.t) {
            mVar2.v();
            int i13 = mVar2.I.f16571a;
            int i14 = 0;
            while (i14 < i13) {
                mVar2.v();
                e0VarArr[i12] = mVar2.I.a(i14);
                i14++;
                i12++;
            }
        }
        this.f6595s = new f0(e0VarArr);
        this.f6593q.g(this);
    }

    @Override // u9.l
    public final void t(long j10, boolean z10) {
        for (m mVar : this.f6596u) {
            if (mVar.C && !mVar.C()) {
                int length = mVar.f6626v.length;
                for (int i10 = 0; i10 < length; i10++) {
                    mVar.f6626v[i10].h(j10, z10, mVar.N[i10]);
                }
            }
        }
    }
}
