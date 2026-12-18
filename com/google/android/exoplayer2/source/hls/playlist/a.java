package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.hls.g;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.common.collect.ImmutableList;
import ja.h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ka.z;
import n4.m;
import u9.t;

/* JADX INFO: loaded from: classes.dex */
public final class a implements HlsPlaylistTracker, Loader.a<com.google.android.exoplayer2.upstream.c<x9.c>> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final m f6680o = new m(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f6681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x9.d f6682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f6683c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t.a f6685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Loader f6686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f6687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HlsPlaylistTracker.b f6688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f6689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uri f6690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f6691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6692m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList<HlsPlaylistTracker.a> f6684e = new CopyOnWriteArrayList<>();
    public final HashMap<Uri, b> d = new HashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6693n = -9223372036854775807L;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a, reason: collision with other inner class name */
    public class C0062a implements HlsPlaylistTracker.a {
        public C0062a() {
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
        public final void f() {
            a.this.f6684e.remove(this);
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
        public final boolean h(Uri uri, com.google.android.exoplayer2.upstream.b.c cVar, boolean z10) {
            HashMap<Uri, b> map;
            b bVar;
            int i10;
            a aVar = a.this;
            if (aVar.f6691l == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                d dVar = aVar.f6689j;
                int i11 = z.f13456a;
                List<d.b> list = dVar.f6744e;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int size = list.size();
                    map = aVar.d;
                    if (i12 >= size) {
                        break;
                    }
                    b bVar2 = map.get(list.get(i12).f6756a);
                    if (bVar2 != null && jElapsedRealtime < bVar2.f6701h) {
                        i13++;
                    }
                    i12++;
                }
                int size2 = aVar.f6689j.f6744e.size();
                ((com.google.android.exoplayer2.upstream.a) aVar.f6683c).getClass();
                IOException iOException = cVar.f6817a;
                com.google.android.exoplayer2.upstream.b.C0064b c0064b = null;
                if ((iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i10 = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode) == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503)) {
                    if (size2 - i13 > 1) {
                        c0064b = new com.google.android.exoplayer2.upstream.b.C0064b(2, 60000L);
                    }
                }
                if (c0064b != null && c0064b.f6815a == 2 && (bVar = map.get(uri)) != null) {
                    b.a(bVar, c0064b.f6816b);
                }
            }
            return false;
        }
    }

    public final class b implements Loader.a<com.google.android.exoplayer2.upstream.c<x9.c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Loader f6696b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f6697c;
        public c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f6698e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f6699f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f6700g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f6701h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f6702i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public IOException f6703j;

        public b(Uri uri) {
            this.f6695a = uri;
            this.f6697c = a.this.f6681a.a();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0050 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
        public static boolean a(b bVar, long j10) {
            boolean z10;
            bVar.f6701h = SystemClock.elapsedRealtime() + j10;
            a aVar = a.this;
            if (!bVar.f6695a.equals(aVar.f6690k)) {
                return false;
            }
            List<d.b> list = aVar.f6689j.f6744e;
            int size = list.size();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (int i10 = 0; i10 < size; i10++) {
                b bVar2 = aVar.d.get(list.get(i10).f6756a);
                bVar2.getClass();
                if (jElapsedRealtime > bVar2.f6701h) {
                    Uri uri = bVar2.f6695a;
                    aVar.f6690k = uri;
                    bVar2.c(aVar.o(uri));
                    z10 = true;
                    if (z10) {
                        return false;
                    }
                    return true;
                }
            }
            z10 = false;
            if (z10) {
                return true;
            }
            return false;
        }

        public final void b(Uri uri) {
            a aVar = a.this;
            com.google.android.exoplayer2.upstream.c cVar = new com.google.android.exoplayer2.upstream.c(this.f6697c, uri, aVar.f6682b.a(aVar.f6689j, this.d));
            com.google.android.exoplayer2.upstream.a aVar2 = (com.google.android.exoplayer2.upstream.a) aVar.f6683c;
            int i10 = cVar.f6821c;
            this.f6696b.d(cVar, this, aVar2.b(i10));
            aVar.f6685f.j(new u9.h(cVar.f6820b), i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public final void c(Uri uri) {
            this.f6701h = 0L;
            if (this.f6702i) {
                return;
            }
            Loader loader = this.f6696b;
            if (loader.b()) {
                return;
            }
            if (loader.f6784c != null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = this.f6700g;
            if (jElapsedRealtime >= j10) {
                b(uri);
            } else {
                this.f6702i = true;
                a.this.f6687h.postDelayed(new a.b(5, this, uri), j10 - jElapsedRealtime);
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0225  */
        /* JADX WARN: Code duplicated, block: B:104:0x022a  */
        /* JADX WARN: Code duplicated, block: B:106:0x0230  */
        /* JADX WARN: Code duplicated, block: B:109:0x0246  */
        /* JADX WARN: Code duplicated, block: B:113:0x0251  */
        /* JADX WARN: Code duplicated, block: B:115:0x0254  */
        /* JADX WARN: Code duplicated, block: B:117:0x025a  */
        /* JADX WARN: Code duplicated, block: B:119:0x0262  */
        /* JADX WARN: Code duplicated, block: B:122:0x0267  */
        /* JADX WARN: Code duplicated, block: B:124:0x0273  */
        /* JADX WARN: Code duplicated, block: B:126:0x028e  */
        /* JADX WARN: Code duplicated, block: B:128:0x029a  */
        /* JADX WARN: Code duplicated, block: B:134:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:136:0x02bd  */
        /* JADX WARN: Code duplicated, block: B:137:0x02c0  */
        /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x0052  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:33:0x00af  */
        /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:38:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:44:0x00db  */
        /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:56:0x0105  */
        /* JADX WARN: Code duplicated, block: B:58:0x0109  */
        /* JADX WARN: Code duplicated, block: B:59:0x010c  */
        /* JADX WARN: Code duplicated, block: B:62:0x0110  */
        /* JADX WARN: Code duplicated, block: B:64:0x011c  */
        /* JADX WARN: Code duplicated, block: B:65:0x0123  */
        /* JADX WARN: Code duplicated, block: B:67:0x0126  */
        /* JADX WARN: Code duplicated, block: B:68:0x0136  */
        /* JADX WARN: Code duplicated, block: B:73:0x018d  */
        /* JADX WARN: Code duplicated, block: B:75:0x0199  */
        /* JADX WARN: Code duplicated, block: B:77:0x019d  */
        /* JADX WARN: Code duplicated, block: B:82:0x01ba A[LOOP:0: B:80:0x01b4->B:82:0x01ba, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:83:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:85:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:87:0x01da  */
        /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:91:0x01fb  */
        /* JADX WARN: Code duplicated, block: B:94:0x0200  */
        /* JADX WARN: Code duplicated, block: B:97:0x0212 A[LOOP:1: B:95:0x020c->B:97:0x0212, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        public final void d(c cVar) {
            boolean z10;
            boolean z11;
            long j10;
            c cVar2;
            long j11;
            ImmutableList immutableList;
            int size;
            long j12;
            int i10;
            c.C0063c c0063c;
            long j13;
            long j14;
            ImmutableList immutableList2;
            c cVar3;
            int i11;
            int i12;
            int i13;
            ImmutableList immutableList3;
            c.C0063c c0063c2;
            c cVar4;
            CopyOnWriteArrayList<HlsPlaylistTracker.a> copyOnWriteArrayList;
            Uri uriBuild;
            long size2;
            c cVar5;
            HlsPlaylistTracker.PlaylistStuckException playlistStuckException;
            IOException playlistResetException;
            boolean z12;
            com.google.android.exoplayer2.upstream.b.c cVar6;
            Iterator<HlsPlaylistTracker.a> it;
            c cVar7;
            long j15;
            boolean z13;
            c cVar8;
            c.e eVar;
            Uri.Builder builderBuildUpon;
            c cVar9;
            c.e eVar2;
            String str;
            c cVar10;
            ImmutableList immutableList4;
            int size3;
            long j16;
            Iterator<HlsPlaylistTracker.a> it2;
            int size4;
            int size5;
            int size6;
            c cVar11 = this.d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f6698e = jElapsedRealtime;
            a aVar = a.this;
            aVar.getClass();
            if (cVar11 != null) {
                long j17 = cVar.f6711k;
                long j18 = cVar11.f6711k;
                z10 = j17 > j18 || (j17 >= j18 && ((size4 = cVar.f6718r.size() - cVar11.f6718r.size()) == 0 ? (size5 = cVar.f6719s.size()) > (size6 = cVar11.f6719s.size()) || (size5 == size6 && cVar.f6715o && !cVar11.f6715o) : size4 > 0));
                if (!z10) {
                    z11 = cVar.f6716p;
                    j10 = cVar.f6711k;
                    if (z11) {
                        j14 = cVar.f6708h;
                    } else {
                        cVar2 = aVar.f6691l;
                        if (cVar2 != null) {
                            j11 = cVar2.f6708h;
                        } else {
                            j11 = 0;
                        }
                        if (cVar11 == null) {
                            immutableList = cVar11.f6718r;
                            size = immutableList.size();
                            j12 = cVar11.f6711k;
                            i10 = (int) (j10 - j12);
                            if (i10 < immutableList.size()) {
                                c0063c = (c.C0063c) immutableList.get(i10);
                            } else {
                                c0063c = null;
                            }
                            if (c0063c != null) {
                                j13 = c0063c.f6732e;
                            } else if (size == j10 - j12) {
                                j13 = cVar11.f6720u;
                            }
                            j14 = j13 + cVar11.f6708h;
                        }
                        j14 = j11;
                    }
                    immutableList2 = cVar.f6718r;
                    if (cVar.f6709i) {
                        i12 = cVar.f6710j;
                    } else {
                        cVar3 = aVar.f6691l;
                        if (cVar3 != null) {
                            i11 = cVar3.f6710j;
                        } else {
                            i11 = 0;
                        }
                        if (cVar11 == null) {
                            i13 = (int) (j10 - cVar11.f6711k);
                            immutableList3 = cVar11.f6718r;
                            if (i13 < immutableList3.size()) {
                                c0063c2 = (c.C0063c) immutableList3.get(i13);
                            } else {
                                c0063c2 = null;
                            }
                            if (c0063c2 != null) {
                                i11 = (cVar11.f6710j + c0063c2.d) - ((c.C0063c) immutableList2.get(0)).d;
                            }
                        }
                        i12 = i11;
                    }
                    cVar4 = new c(cVar.d, cVar.f18742a, cVar.f18743b, cVar.f6705e, cVar.f6707g, j14, true, i12, cVar.f6711k, cVar.f6712l, cVar.f6713m, cVar.f6714n, cVar.f18744c, cVar.f6715o, cVar.f6716p, cVar.f6717q, immutableList2, cVar.f6719s, cVar.f6721v, cVar.t);
                } else if (cVar.f6715o || cVar11.f6715o) {
                    cVar4 = cVar11;
                } else {
                    cVar4 = new c(cVar11.d, cVar11.f18742a, cVar11.f18743b, cVar11.f6705e, cVar11.f6707g, cVar11.f6708h, cVar11.f6709i, cVar11.f6710j, cVar11.f6711k, cVar11.f6712l, cVar11.f6713m, cVar11.f6714n, cVar11.f18744c, true, cVar11.f6716p, cVar11.f6717q, cVar11.f6718r, cVar11.f6719s, cVar11.f6721v, cVar11.t);
                }
                this.d = cVar4;
                copyOnWriteArrayList = aVar.f6684e;
                uriBuild = this.f6695a;
                if (cVar4 != cVar11) {
                    if (!cVar4.f6715o) {
                        size2 = cVar.f6711k + ((long) cVar.f6718r.size());
                        cVar5 = this.d;
                        if (size2 < cVar5.f6711k) {
                            playlistResetException = new HlsPlaylistTracker.PlaylistResetException(uriBuild);
                            z12 = true;
                        } else {
                            if (jElapsedRealtime - this.f6699f > z.H(cVar5.f6713m) * 3.5d) {
                                playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(uriBuild);
                            } else {
                                playlistStuckException = null;
                            }
                            playlistResetException = playlistStuckException;
                            z12 = false;
                        }
                        if (playlistResetException != null) {
                            this.f6703j = playlistResetException;
                            cVar6 = new com.google.android.exoplayer2.upstream.b.c(playlistResetException, 1);
                            it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                it.next().h(uriBuild, cVar6, z12);
                            }
                        }
                    }
                    cVar7 = this.d;
                    if (cVar7.f6721v.f6742e) {
                        j15 = 0;
                    } else {
                        j16 = cVar7.f6713m;
                        if (cVar7 == cVar11) {
                            j16 /= 2;
                        }
                        j15 = j16;
                    }
                    this.f6700g = z.H(j15) + jElapsedRealtime;
                    if (this.d.f6714n == -9223372036854775807L || uriBuild.equals(aVar.f6690k)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        cVar8 = this.d;
                        if (cVar8.f6715o) {
                        }
                        eVar = cVar8.f6721v;
                        if (eVar.f6739a == -9223372036854775807L || eVar.f6742e) {
                            builderBuildUpon = uriBuild.buildUpon();
                            cVar9 = this.d;
                            if (cVar9.f6721v.f6742e) {
                                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                                cVar10 = this.d;
                                if (cVar10.f6714n != -9223372036854775807L) {
                                    immutableList4 = cVar10.f6719s;
                                    size3 = immutableList4.size();
                                    if (!immutableList4.isEmpty() && ((c.a) fd.b.D(immutableList4)).f6723m) {
                                        size3--;
                                    }
                                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                                }
                            }
                            eVar2 = this.d.f6721v;
                            if (eVar2.f6739a != -9223372036854775807L) {
                                if (eVar2.f6740b) {
                                    str = "v2";
                                } else {
                                    str = "YES";
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                            }
                            uriBuild = builderBuildUpon.build();
                        }
                        c(uriBuild);
                    }
                }
                this.f6703j = null;
                this.f6699f = jElapsedRealtime;
                if (uriBuild.equals(aVar.f6690k)) {
                    if (aVar.f6691l == null) {
                        aVar.f6692m = !cVar4.f6715o;
                        aVar.f6693n = cVar4.f6708h;
                    }
                    aVar.f6691l = cVar4;
                    ((HlsMediaSource) aVar.f6688i).u(cVar4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().f();
                }
                cVar7 = this.d;
                if (cVar7.f6721v.f6742e) {
                    j16 = cVar7.f6713m;
                    if (cVar7 == cVar11) {
                        j16 /= 2;
                    }
                    j15 = j16;
                } else {
                    j15 = 0;
                }
                this.f6700g = z.H(j15) + jElapsedRealtime;
                if (this.d.f6714n == -9223372036854775807L) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                if (z13) {
                    cVar8 = this.d;
                    if (cVar8.f6715o) {
                        eVar = cVar8.f6721v;
                        if (eVar.f6739a == -9223372036854775807L) {
                            builderBuildUpon = uriBuild.buildUpon();
                            cVar9 = this.d;
                            if (cVar9.f6721v.f6742e) {
                                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                                cVar10 = this.d;
                                if (cVar10.f6714n != -9223372036854775807L) {
                                    immutableList4 = cVar10.f6719s;
                                    size3 = immutableList4.size();
                                    if (!immutableList4.isEmpty()) {
                                        size3--;
                                    }
                                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                                }
                            }
                            eVar2 = this.d.f6721v;
                            if (eVar2.f6739a != -9223372036854775807L) {
                                if (eVar2.f6740b) {
                                    str = "v2";
                                } else {
                                    str = "YES";
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                            }
                            uriBuild = builderBuildUpon.build();
                        } else {
                            builderBuildUpon = uriBuild.buildUpon();
                            cVar9 = this.d;
                            if (cVar9.f6721v.f6742e) {
                                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                                cVar10 = this.d;
                                if (cVar10.f6714n != -9223372036854775807L) {
                                    immutableList4 = cVar10.f6719s;
                                    size3 = immutableList4.size();
                                    if (!immutableList4.isEmpty()) {
                                        size3--;
                                    }
                                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                                }
                            }
                            eVar2 = this.d.f6721v;
                            if (eVar2.f6739a != -9223372036854775807L) {
                                if (eVar2.f6740b) {
                                    str = "v2";
                                } else {
                                    str = "YES";
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                            }
                            uriBuild = builderBuildUpon.build();
                        }
                        c(uriBuild);
                    }
                }
            }
            cVar.getClass();
            if (!z10) {
                z11 = cVar.f6716p;
                j10 = cVar.f6711k;
                if (z11) {
                    j14 = cVar.f6708h;
                } else {
                    cVar2 = aVar.f6691l;
                    if (cVar2 != null) {
                        j11 = cVar2.f6708h;
                    } else {
                        j11 = 0;
                    }
                    if (cVar11 == null) {
                        immutableList = cVar11.f6718r;
                        size = immutableList.size();
                        j12 = cVar11.f6711k;
                        i10 = (int) (j10 - j12);
                        if (i10 < immutableList.size()) {
                            c0063c = (c.C0063c) immutableList.get(i10);
                        } else {
                            c0063c = null;
                        }
                        if (c0063c != null) {
                            j13 = c0063c.f6732e;
                        } else if (size == j10 - j12) {
                            j13 = cVar11.f6720u;
                        }
                        j14 = j13 + cVar11.f6708h;
                    }
                    j14 = j11;
                }
                immutableList2 = cVar.f6718r;
                if (cVar.f6709i) {
                    i12 = cVar.f6710j;
                } else {
                    cVar3 = aVar.f6691l;
                    if (cVar3 != null) {
                        i11 = cVar3.f6710j;
                    } else {
                        i11 = 0;
                    }
                    if (cVar11 == null) {
                        i13 = (int) (j10 - cVar11.f6711k);
                        immutableList3 = cVar11.f6718r;
                        if (i13 < immutableList3.size()) {
                            c0063c2 = (c.C0063c) immutableList3.get(i13);
                        } else {
                            c0063c2 = null;
                        }
                        if (c0063c2 != null) {
                            i11 = (cVar11.f6710j + c0063c2.d) - ((c.C0063c) immutableList2.get(0)).d;
                        }
                    }
                    i12 = i11;
                }
                cVar4 = new c(cVar.d, cVar.f18742a, cVar.f18743b, cVar.f6705e, cVar.f6707g, j14, true, i12, cVar.f6711k, cVar.f6712l, cVar.f6713m, cVar.f6714n, cVar.f18744c, cVar.f6715o, cVar.f6716p, cVar.f6717q, immutableList2, cVar.f6719s, cVar.f6721v, cVar.t);
            } else if (cVar.f6715o) {
                cVar4 = cVar11;
            } else {
                cVar4 = cVar11;
            }
            this.d = cVar4;
            copyOnWriteArrayList = aVar.f6684e;
            uriBuild = this.f6695a;
            if (cVar4 != cVar11) {
                if (!cVar4.f6715o) {
                    size2 = cVar.f6711k + ((long) cVar.f6718r.size());
                    cVar5 = this.d;
                    if (size2 < cVar5.f6711k) {
                        playlistResetException = new HlsPlaylistTracker.PlaylistResetException(uriBuild);
                        z12 = true;
                    } else {
                        if (jElapsedRealtime - this.f6699f > z.H(cVar5.f6713m) * 3.5d) {
                            playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(uriBuild);
                        } else {
                            playlistStuckException = null;
                        }
                        playlistResetException = playlistStuckException;
                        z12 = false;
                    }
                    if (playlistResetException != null) {
                        this.f6703j = playlistResetException;
                        cVar6 = new com.google.android.exoplayer2.upstream.b.c(playlistResetException, 1);
                        it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().h(uriBuild, cVar6, z12);
                        }
                    }
                }
                cVar7 = this.d;
                if (cVar7.f6721v.f6742e) {
                    j16 = cVar7.f6713m;
                    if (cVar7 == cVar11) {
                        j16 /= 2;
                    }
                    j15 = j16;
                } else {
                    j15 = 0;
                }
                this.f6700g = z.H(j15) + jElapsedRealtime;
                if (this.d.f6714n == -9223372036854775807L) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                if (z13) {
                    cVar8 = this.d;
                    if (cVar8.f6715o) {
                        eVar = cVar8.f6721v;
                        if (eVar.f6739a == -9223372036854775807L) {
                            builderBuildUpon = uriBuild.buildUpon();
                            cVar9 = this.d;
                            if (cVar9.f6721v.f6742e) {
                                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                                cVar10 = this.d;
                                if (cVar10.f6714n != -9223372036854775807L) {
                                    immutableList4 = cVar10.f6719s;
                                    size3 = immutableList4.size();
                                    if (!immutableList4.isEmpty()) {
                                        size3--;
                                    }
                                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                                }
                            }
                            eVar2 = this.d.f6721v;
                            if (eVar2.f6739a != -9223372036854775807L) {
                                if (eVar2.f6740b) {
                                    str = "v2";
                                } else {
                                    str = "YES";
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                            }
                            uriBuild = builderBuildUpon.build();
                        } else {
                            builderBuildUpon = uriBuild.buildUpon();
                            cVar9 = this.d;
                            if (cVar9.f6721v.f6742e) {
                                builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                                cVar10 = this.d;
                                if (cVar10.f6714n != -9223372036854775807L) {
                                    immutableList4 = cVar10.f6719s;
                                    size3 = immutableList4.size();
                                    if (!immutableList4.isEmpty()) {
                                        size3--;
                                    }
                                    builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                                }
                            }
                            eVar2 = this.d.f6721v;
                            if (eVar2.f6739a != -9223372036854775807L) {
                                if (eVar2.f6740b) {
                                    str = "v2";
                                } else {
                                    str = "YES";
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                            }
                            uriBuild = builderBuildUpon.build();
                        }
                        c(uriBuild);
                    }
                }
            }
            this.f6703j = null;
            this.f6699f = jElapsedRealtime;
            if (uriBuild.equals(aVar.f6690k)) {
                if (aVar.f6691l == null) {
                    aVar.f6692m = !cVar4.f6715o;
                    aVar.f6693n = cVar4.f6708h;
                }
                aVar.f6691l = cVar4;
                ((HlsMediaSource) aVar.f6688i).u(cVar4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().f();
            }
            cVar7 = this.d;
            if (cVar7.f6721v.f6742e) {
                j16 = cVar7.f6713m;
                if (cVar7 == cVar11) {
                    j16 /= 2;
                }
                j15 = j16;
            } else {
                j15 = 0;
            }
            this.f6700g = z.H(j15) + jElapsedRealtime;
            if (this.d.f6714n == -9223372036854775807L) {
                z13 = true;
            } else {
                z13 = true;
            }
            if (z13) {
                cVar8 = this.d;
                if (cVar8.f6715o) {
                    eVar = cVar8.f6721v;
                    if (eVar.f6739a == -9223372036854775807L) {
                        builderBuildUpon = uriBuild.buildUpon();
                        cVar9 = this.d;
                        if (cVar9.f6721v.f6742e) {
                            builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                            cVar10 = this.d;
                            if (cVar10.f6714n != -9223372036854775807L) {
                                immutableList4 = cVar10.f6719s;
                                size3 = immutableList4.size();
                                if (!immutableList4.isEmpty()) {
                                    size3--;
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                            }
                        }
                        eVar2 = this.d.f6721v;
                        if (eVar2.f6739a != -9223372036854775807L) {
                            if (eVar2.f6740b) {
                                str = "v2";
                            } else {
                                str = "YES";
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                        }
                        uriBuild = builderBuildUpon.build();
                    } else {
                        builderBuildUpon = uriBuild.buildUpon();
                        cVar9 = this.d;
                        if (cVar9.f6721v.f6742e) {
                            builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f6711k + ((long) cVar9.f6718r.size())));
                            cVar10 = this.d;
                            if (cVar10.f6714n != -9223372036854775807L) {
                                immutableList4 = cVar10.f6719s;
                                size3 = immutableList4.size();
                                if (!immutableList4.isEmpty()) {
                                    size3--;
                                }
                                builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                            }
                        }
                        eVar2 = this.d.f6721v;
                        if (eVar2.f6739a != -9223372036854775807L) {
                            if (eVar2.f6740b) {
                                str = "v2";
                            } else {
                                str = "YES";
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                        }
                        uriBuild = builderBuildUpon.build();
                    }
                    c(uriBuild);
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.a
        public final void g(Loader.d dVar, long j10, long j11, boolean z10) {
            com.google.android.exoplayer2.upstream.c cVar = (com.google.android.exoplayer2.upstream.c) dVar;
            long j12 = cVar.f6819a;
            Uri uri = cVar.d.f13130c;
            u9.h hVar = new u9.h();
            a aVar = a.this;
            aVar.f6683c.getClass();
            aVar.f6685f.c(hVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.upstream.Loader.a
        public final void h(Loader.d dVar, long j10, long j11) {
            com.google.android.exoplayer2.upstream.c cVar = (com.google.android.exoplayer2.upstream.c) dVar;
            x9.c cVar2 = (x9.c) cVar.f6823f;
            Uri uri = cVar.d.f13130c;
            u9.h hVar = new u9.h();
            if (cVar2 instanceof c) {
                d((c) cVar2);
                a.this.f6685f.e(hVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
            } else {
                ParserException parserExceptionCreateForMalformedManifest = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
                this.f6703j = parserExceptionCreateForMalformedManifest;
                a.this.f6685f.h(hVar, 4, parserExceptionCreateForMalformedManifest, true);
            }
            a.this.f6683c.getClass();
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0040  */
        /* JADX WARN: Code duplicated, block: B:22:0x0052 A[LOOP:0: B:20:0x004c->B:22:0x0052, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:25:0x0063  */
        /* JADX WARN: Code duplicated, block: B:27:0x0073  */
        /* JADX WARN: Code duplicated, block: B:28:0x007a  */
        /* JADX WARN: Code duplicated, block: B:32:0x0082  */
        /* JADX WARN: Code duplicated, block: B:35:0x008c  */
        @Override // com.google.android.exoplayer2.upstream.Loader.a
        public final Loader.b q(Loader.d dVar, long j10, long j11, IOException iOException, int i10) {
            com.google.android.exoplayer2.upstream.b.c cVar;
            Iterator<HlsPlaylistTracker.a> it;
            boolean z10;
            com.google.android.exoplayer2.upstream.b bVar;
            boolean z11;
            long jC;
            com.google.android.exoplayer2.upstream.c cVar2 = (com.google.android.exoplayer2.upstream.c) dVar;
            long j12 = cVar2.f6819a;
            Uri uri = cVar2.d.f13130c;
            u9.h hVar = new u9.h();
            boolean z12 = uri.getQueryParameter("_HLS_msn") != null;
            boolean z13 = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            Loader.b bVar2 = Loader.f6780e;
            Uri uri2 = this.f6695a;
            a aVar = a.this;
            int i11 = cVar2.f6821c;
            if (z12 || z13) {
                int i12 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                if (z13 || i12 == 400 || i12 == 503) {
                    this.f6700g = SystemClock.elapsedRealtime();
                    c(uri2);
                    t.a aVar2 = aVar.f6685f;
                    int i13 = z.f13456a;
                    aVar2.h(hVar, i11, iOException, true);
                } else {
                    cVar = new com.google.android.exoplayer2.upstream.b.c(iOException, i10);
                    it = aVar.f6684e.iterator();
                    z10 = false;
                    while (it.hasNext()) {
                        z10 |= !it.next().h(uri2, cVar, false);
                    }
                    bVar = aVar.f6683c;
                    if (z10) {
                        jC = ((com.google.android.exoplayer2.upstream.a) bVar).c(cVar);
                        if (jC != -9223372036854775807L) {
                            bVar2 = new Loader.b(0, jC);
                        } else {
                            bVar2 = Loader.f6781f;
                        }
                    }
                    int i14 = bVar2.f6785a;
                    z11 = !(i14 != 0 || i14 == 1);
                    aVar.f6685f.h(hVar, i11, iOException, z11);
                    if (z11) {
                        bVar.getClass();
                    }
                }
            } else {
                cVar = new com.google.android.exoplayer2.upstream.b.c(iOException, i10);
                it = aVar.f6684e.iterator();
                z10 = false;
                while (it.hasNext()) {
                    z10 |= !it.next().h(uri2, cVar, false);
                }
                bVar = aVar.f6683c;
                if (z10) {
                    jC = ((com.google.android.exoplayer2.upstream.a) bVar).c(cVar);
                    if (jC != -9223372036854775807L) {
                        bVar2 = new Loader.b(0, jC);
                    } else {
                        bVar2 = Loader.f6781f;
                    }
                }
                int i15 = bVar2.f6785a;
                z11 = !(i15 != 0 || i15 == 1);
                aVar.f6685f.h(hVar, i11, iOException, z11);
                if (z11) {
                    bVar.getClass();
                }
            }
            return bVar2;
        }
    }

    public a(g gVar, com.google.android.exoplayer2.upstream.a aVar, x9.d dVar) {
        this.f6681a = gVar;
        this.f6682b = dVar;
        this.f6683c = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final boolean a(Uri uri) {
        int i10;
        b bVar = this.d.get(uri);
        if (bVar.d == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, z.H(bVar.d.f6720u));
        c cVar = bVar.d;
        return cVar.f6715o || (i10 = cVar.d) == 2 || i10 == 1 || bVar.f6698e + jMax > jElapsedRealtime;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void b(HlsPlaylistTracker.a aVar) {
        this.f6684e.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void c(Uri uri) throws IOException {
        IOException iOException;
        b bVar = this.d.get(uri);
        Loader loader = bVar.f6696b;
        IOException iOException2 = loader.f6784c;
        if (iOException2 != null) {
            throw iOException2;
        }
        Loader.c<? extends Loader.d> cVar = loader.f6783b;
        if (cVar != null && (iOException = cVar.f6790e) != null && cVar.f6791f > cVar.f6787a) {
            throw iOException;
        }
        IOException iOException3 = bVar.f6703j;
        if (iOException3 != null) {
            throw iOException3;
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final long d() {
        return this.f6693n;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void e(Uri uri, t.a aVar, HlsPlaylistTracker.b bVar) {
        this.f6687h = z.k(null);
        this.f6685f = aVar;
        this.f6688i = bVar;
        com.google.android.exoplayer2.upstream.c cVar = new com.google.android.exoplayer2.upstream.c(this.f6681a.a(), uri, this.f6682b.b());
        ka.a.e(this.f6686g == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f6686g = loader;
        com.google.android.exoplayer2.upstream.a aVar2 = (com.google.android.exoplayer2.upstream.a) this.f6683c;
        int i10 = cVar.f6821c;
        loader.d(cVar, this, aVar2.b(i10));
        aVar.j(new u9.h(cVar.f6820b), i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final boolean f() {
        return this.f6692m;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final void g(Loader.d dVar, long j10, long j11, boolean z10) {
        com.google.android.exoplayer2.upstream.c cVar = (com.google.android.exoplayer2.upstream.c) dVar;
        long j12 = cVar.f6819a;
        Uri uri = cVar.d.f13130c;
        u9.h hVar = new u9.h();
        this.f6683c.getClass();
        this.f6685f.c(hVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final void h(Loader.d dVar, long j10, long j11) {
        d dVar2;
        com.google.android.exoplayer2.upstream.c cVar = (com.google.android.exoplayer2.upstream.c) dVar;
        x9.c cVar2 = (x9.c) cVar.f6823f;
        boolean z10 = cVar2 instanceof c;
        if (z10) {
            String str = cVar2.f18742a;
            d dVar3 = d.f6743n;
            Uri uri = Uri.parse(str);
            j0.a aVar = new j0.a();
            aVar.f6196a = "0";
            aVar.f6204j = "application/x-mpegURL";
            dVar2 = new d("", Collections.emptyList(), Collections.singletonList(new d.b(uri, new j0(aVar), null, null, null, null)), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
        } else {
            dVar2 = (d) cVar2;
        }
        this.f6689j = dVar2;
        this.f6690k = dVar2.f6744e.get(0).f6756a;
        this.f6684e.add(new C0062a());
        List<Uri> list = dVar2.d;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri2 = list.get(i10);
            this.d.put(uri2, new b(uri2));
        }
        Uri uri3 = cVar.d.f13130c;
        u9.h hVar = new u9.h();
        b bVar = this.d.get(this.f6690k);
        if (z10) {
            bVar.d((c) cVar2);
        } else {
            bVar.c(bVar.f6695a);
        }
        this.f6683c.getClass();
        this.f6685f.e(hVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final d i() {
        return this.f6689j;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final boolean j(Uri uri, long j10) {
        b bVar = this.d.get(uri);
        if (bVar != null) {
            return !b.a(bVar, j10);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void k() throws IOException {
        IOException iOException;
        Loader loader = this.f6686g;
        if (loader != null) {
            IOException iOException2 = loader.f6784c;
            if (iOException2 != null) {
                throw iOException2;
            }
            Loader.c<? extends Loader.d> cVar = loader.f6783b;
            if (cVar != null && (iOException = cVar.f6790e) != null && cVar.f6791f > cVar.f6787a) {
                throw iOException;
            }
        }
        Uri uri = this.f6690k;
        if (uri != null) {
            c(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void l(Uri uri) {
        b bVar = this.d.get(uri);
        bVar.c(bVar.f6695a);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void m(HlsPlaylistTracker.a aVar) {
        aVar.getClass();
        this.f6684e.add(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final c n(Uri uri, boolean z10) {
        c cVar;
        HashMap<Uri, b> map = this.d;
        c cVar2 = map.get(uri).d;
        if (cVar2 != null && z10 && !uri.equals(this.f6690k)) {
            List<d.b> list = this.f6689j.f6744e;
            boolean z11 = false;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (uri.equals(list.get(i10).f6756a)) {
                    z11 = true;
                    break;
                }
            }
            if (z11 && ((cVar = this.f6691l) == null || !cVar.f6715o)) {
                this.f6690k = uri;
                b bVar = map.get(uri);
                c cVar3 = bVar.d;
                if (cVar3 == null || !cVar3.f6715o) {
                    bVar.c(o(uri));
                } else {
                    this.f6691l = cVar3;
                    ((HlsMediaSource) this.f6688i).u(cVar3);
                }
            }
        }
        return cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri o(Uri uri) {
        c.b bVar;
        c cVar = this.f6691l;
        if (cVar == null || !cVar.f6721v.f6742e || (bVar = (c.b) cVar.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(bVar.f6725b));
        int i10 = bVar.f6726c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final Loader.b q(Loader.d dVar, long j10, long j11, IOException iOException, int i10) {
        com.google.android.exoplayer2.upstream.c cVar = (com.google.android.exoplayer2.upstream.c) dVar;
        long j12 = cVar.f6819a;
        Uri uri = cVar.d.f13130c;
        u9.h hVar = new u9.h();
        com.google.android.exoplayer2.upstream.b bVar = this.f6683c;
        ((com.google.android.exoplayer2.upstream.a) bVar).getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : Math.min((i10 - 1) * 1000, 5000);
        boolean z10 = jMin == -9223372036854775807L;
        this.f6685f.h(hVar, cVar.f6821c, iOException, z10);
        if (z10) {
            bVar.getClass();
        }
        return z10 ? Loader.f6781f : new Loader.b(0, jMin);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public final void stop() {
        this.f6690k = null;
        this.f6691l = null;
        this.f6689j = null;
        this.f6693n = -9223372036854775807L;
        this.f6686g.c(null);
        this.f6686g = null;
        HashMap<Uri, b> map = this.d;
        Iterator<b> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().f6696b.c(null);
        }
        this.f6687h.removeCallbacksAndMessages(null);
        this.f6687h = null;
        map.clear();
    }
}
