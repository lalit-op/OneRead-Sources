package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import ka.z;
import u8.x;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ja.h f6536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ja.h f6537c;
    public final r1.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri[] f6538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j0[] f6539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HlsPlaylistTracker f6540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f6541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<j0> f6542i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f6544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6545l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BehindLiveWindowException f6547n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f6548o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6549p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ia.f f6550q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6552s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.hls.e f6543j = new com.google.android.exoplayer2.source.hls.e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f6546m = z.f13460f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6551r = -9223372036854775807L;

    public static final class a extends w9.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public byte[] f6553l;

        public a(ja.h hVar, ja.j jVar, j0 j0Var, int i10, Object obj, byte[] bArr) {
            super(hVar, jVar, j0Var, i10, obj, bArr);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public w9.b f6554a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6555b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f6556c = null;
    }

    public static final class c extends w9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<com.google.android.exoplayer2.source.hls.playlist.c.d> f6557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f6558f;

        public c(long j10, List list) {
            super(list.size() - 1);
            this.f6558f = j10;
            this.f6557e = list;
        }

        @Override // w9.e
        public final long a() {
            long j10 = this.d;
            if (j10 < this.f17620b || j10 > this.f17621c) {
                throw new NoSuchElementException();
            }
            return this.f6558f + this.f6557e.get((int) j10).f6732e;
        }

        @Override // w9.e
        public final long b() {
            long j10 = this.d;
            if (j10 < this.f17620b || j10 > this.f17621c) {
                throw new NoSuchElementException();
            }
            com.google.android.exoplayer2.source.hls.playlist.c.d dVar = this.f6557e.get((int) j10);
            return this.f6558f + dVar.f6732e + dVar.f6731c;
        }
    }

    public static final class d extends ia.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6559g;

        public d(e0 e0Var, int[] iArr) {
            super(e0Var, iArr);
            int i10 = 0;
            j0 j0Var = e0Var.f16569c[iArr[0]];
            while (i10 < this.f12481b) {
                if (this.d[i10] == j0Var) {
                    this.f6559g = i10;
                }
                i10++;
            }
            i10 = -1;
            this.f6559g = i10;
        }

        @Override // ia.f
        public final int e() {
            return this.f6559g;
        }

        @Override // ia.f
        public final int n() {
            return 0;
        }

        @Override // ia.f
        public final Object p() {
            return null;
        }

        @Override // ia.f
        public final void r(long j10, long j11, List list, w9.e[] eVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (g(this.f6559g, jElapsedRealtime)) {
                int i10 = this.f12481b;
                do {
                    i10--;
                    if (i10 < 0) {
                        throw new IllegalStateException();
                    }
                } while (g(i10, jElapsedRealtime));
                this.f6559g = i10;
            }
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.hls.playlist.c.d f6560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6562c;
        public final boolean d;

        public e(com.google.android.exoplayer2.source.hls.playlist.c.d dVar, long j10, int i10) {
            this.f6560a = dVar;
            this.f6561b = j10;
            this.f6562c = i10;
            this.d = (dVar instanceof com.google.android.exoplayer2.source.hls.playlist.c.a) && ((com.google.android.exoplayer2.source.hls.playlist.c.a) dVar).f6723m;
        }
    }

    public f(h hVar, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, j0[] j0VarArr, g gVar, ja.x xVar, r1.b bVar, List<j0> list, x xVar2) {
        this.f6535a = hVar;
        this.f6540g = hlsPlaylistTracker;
        this.f6538e = uriArr;
        this.f6539f = j0VarArr;
        this.d = bVar;
        this.f6542i = list;
        this.f6544k = xVar2;
        ja.h hVarA = gVar.a();
        this.f6536b = hVarA;
        if (xVar != null) {
            hVarA.b(xVar);
        }
        this.f6537c = gVar.a();
        this.f6541h = new e0("", j0VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((j0VarArr[i10].f6176e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        this.f6550q = new d(this.f6541h, Ints.K(arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Multi-variable type inference failed */
    public final w9.e[] a(i iVar, long j10) {
        List listOf;
        int iA = iVar == null ? -1 : this.f6541h.a(iVar.d);
        int length = this.f6550q.length();
        w9.e[] eVarArr = new w9.e[length];
        boolean z10 = false;
        int i10 = 0;
        while (i10 < length) {
            int iJ = this.f6550q.j(i10);
            Uri uri = this.f6538e[iJ];
            HlsPlaylistTracker hlsPlaylistTracker = this.f6540g;
            if (hlsPlaylistTracker.a(uri)) {
                com.google.android.exoplayer2.source.hls.playlist.c cVarN = hlsPlaylistTracker.n(uri, z10);
                cVarN.getClass();
                long jD = cVarN.f6708h - hlsPlaylistTracker.d();
                Pair<Long, Integer> pairC = c(iVar, iJ != iA, cVarN, jD, j10);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                int i11 = (int) (jLongValue - cVarN.f6711k);
                if (i11 >= 0) {
                    ImmutableList immutableList = cVarN.f6718r;
                    if (immutableList.size() < i11) {
                        listOf = ImmutableList.of();
                    } else {
                        ArrayList arrayList = new ArrayList();
                        if (i11 < immutableList.size()) {
                            if (iIntValue != -1) {
                                com.google.android.exoplayer2.source.hls.playlist.c.C0063c c0063c = (com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(i11);
                                if (iIntValue == 0) {
                                    arrayList.add(c0063c);
                                } else if (iIntValue < c0063c.f6728m.size()) {
                                    ImmutableList immutableList2 = c0063c.f6728m;
                                    arrayList.addAll(immutableList2.subList(iIntValue, immutableList2.size()));
                                }
                                i11++;
                            }
                            arrayList.addAll(immutableList.subList(i11, immutableList.size()));
                            iIntValue = 0;
                        }
                        if (cVarN.f6714n != -9223372036854775807L) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            ImmutableList immutableList3 = cVarN.f6719s;
                            if (iIntValue < immutableList3.size()) {
                                arrayList.addAll(immutableList3.subList(iIntValue, immutableList3.size()));
                            }
                        }
                        listOf = Collections.unmodifiableList(arrayList);
                    }
                } else {
                    listOf = ImmutableList.of();
                }
                eVarArr[i10] = new c(jD, listOf);
            } else {
                eVarArr[i10] = w9.e.f17633a;
            }
            i10++;
            z10 = false;
        }
        return eVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(i iVar) {
        if (iVar.f6568o == -1) {
            return 1;
        }
        com.google.android.exoplayer2.source.hls.playlist.c cVarN = this.f6540g.n(this.f6538e[this.f6541h.a(iVar.d)], false);
        cVarN.getClass();
        int i10 = (int) (iVar.f17632j - cVarN.f6711k);
        if (i10 < 0) {
            return 1;
        }
        ImmutableList immutableList = cVarN.f6718r;
        ImmutableList immutableList2 = i10 < immutableList.size() ? ((com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(i10)).f6728m : cVarN.f6719s;
        int size = immutableList2.size();
        int i11 = iVar.f6568o;
        if (i11 >= size) {
            return 2;
        }
        com.google.android.exoplayer2.source.hls.playlist.c.a aVar = (com.google.android.exoplayer2.source.hls.playlist.c.a) immutableList2.get(i11);
        if (aVar.f6723m) {
            return 0;
        }
        return z.a(Uri.parse(ka.x.c(cVarN.f18742a, aVar.f6729a)), iVar.f17623b.f13049a) ? 1 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, Integer> c(i iVar, boolean z10, com.google.android.exoplayer2.source.hls.playlist.c cVar, long j10, long j11) {
        Long lValueOf;
        Integer numValueOf;
        boolean z11 = true;
        int i10 = -1;
        if (iVar != null && !z10) {
            boolean z12 = iVar.H;
            int i11 = iVar.f6568o;
            long j12 = iVar.f17632j;
            if (z12) {
                if (i11 == -1) {
                    j12 = j12 != -1 ? j12 + 1 : -1L;
                }
                lValueOf = Long.valueOf(j12);
                numValueOf = Integer.valueOf(i11 != -1 ? i11 + 1 : -1);
            } else {
                lValueOf = Long.valueOf(j12);
                numValueOf = Integer.valueOf(i11);
            }
            return new Pair<>(lValueOf, numValueOf);
        }
        long j13 = j10 + cVar.f6720u;
        long j14 = (iVar == null || this.f6549p) ? j11 : iVar.f17627g;
        boolean z13 = cVar.f6715o;
        long j15 = cVar.f6711k;
        ImmutableList immutableList = cVar.f6718r;
        if (!z13 && j14 >= j13) {
            return new Pair<>(Long.valueOf(j15 + ((long) immutableList.size())), -1);
        }
        long j16 = j14 - j10;
        Long lValueOf2 = Long.valueOf(j16);
        if (this.f6540g.f() && iVar != null) {
            z11 = false;
        }
        int iD = z.d(immutableList, lValueOf2, z11);
        long j17 = ((long) iD) + j15;
        if (iD >= 0) {
            com.google.android.exoplayer2.source.hls.playlist.c.C0063c c0063c = (com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(iD);
            long j18 = c0063c.f6732e + c0063c.f6731c;
            ImmutableList immutableList2 = cVar.f6719s;
            ImmutableList immutableList3 = j16 < j18 ? c0063c.f6728m : immutableList2;
            for (int i12 = 0; i12 < immutableList3.size(); i12++) {
                com.google.android.exoplayer2.source.hls.playlist.c.a aVar = (com.google.android.exoplayer2.source.hls.playlist.c.a) immutableList3.get(i12);
                if (j16 < aVar.f6732e + aVar.f6731c) {
                    if (!aVar.f6722l) {
                        break;
                    }
                    j17 += immutableList3 != immutableList2 ? 0L : 1L;
                    i10 = i12;
                    break;
                }
            }
        }
        return new Pair<>(Long.valueOf(j17), Integer.valueOf(i10));
    }

    public final a d(Uri uri, int i10) {
        if (uri == null) {
            return null;
        }
        com.google.android.exoplayer2.source.hls.e eVar = this.f6543j;
        byte[] bArrRemove = eVar.f6534a.remove(uri);
        if (bArrRemove != null) {
            eVar.f6534a.put(uri, bArrRemove);
            return null;
        }
        return new a(this.f6537c, new ja.j(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 1, null), this.f6539f[i10], this.f6550q.n(), this.f6550q.p(), this.f6546m);
    }
}
