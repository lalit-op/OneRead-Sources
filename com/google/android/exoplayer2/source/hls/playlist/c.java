package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends x9.c {
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f6711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f6713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f6714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f6716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.b f6717q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImmutableList f6718r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImmutableList f6719s;
    public final ImmutableMap t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f6720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final e f6721v;

    public static final class a extends d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f6722l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f6723m;

        public a(String str, C0063c c0063c, long j10, int i10, long j11, com.google.android.exoplayer2.drm.b bVar, String str2, String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, c0063c, j10, i10, j11, bVar, str2, str3, j12, j13, z10);
            this.f6722l = z11;
            this.f6723m = z12;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6726c;

        public b(Uri uri, long j10, int i10) {
            this.f6724a = uri;
            this.f6725b = j10;
            this.f6726c = i10;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.playlist.c$c, reason: collision with other inner class name */
    public static final class C0063c extends d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f6727l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ImmutableList f6728m;

        public C0063c(long j10, long j11, String str, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, ImmutableList.of());
        }

        public C0063c(String str, C0063c c0063c, String str2, long j10, int i10, long j11, com.google.android.exoplayer2.drm.b bVar, String str3, String str4, long j12, long j13, boolean z10, List<a> list) {
            super(str, c0063c, j10, i10, j11, bVar, str3, str4, j12, j13, z10);
            this.f6727l = str2;
            this.f6728m = ImmutableList.copyOf((Collection) list);
        }
    }

    public static class d implements Comparable<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0063c f6730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6731c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f6732e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.google.android.exoplayer2.drm.b f6733f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f6734g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f6735h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f6736i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f6737j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f6738k;

        public d(String str, C0063c c0063c, long j10, int i10, long j11, com.google.android.exoplayer2.drm.b bVar, String str2, String str3, long j12, long j13, boolean z10) {
            this.f6729a = str;
            this.f6730b = c0063c;
            this.f6731c = j10;
            this.d = i10;
            this.f6732e = j11;
            this.f6733f = bVar;
            this.f6734g = str2;
            this.f6735h = str3;
            this.f6736i = j12;
            this.f6737j = j13;
            this.f6738k = z10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Long l10) {
            Long l11 = l10;
            long jLongValue = l11.longValue();
            long j10 = this.f6732e;
            if (j10 > jLongValue) {
                return 1;
            }
            return j10 < l11.longValue() ? -1 : 0;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f6740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6741c;
        public final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6742e;

        public e(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f6739a = j10;
            this.f6740b = z10;
            this.f6741c = j11;
            this.d = j12;
            this.f6742e = z11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0079  */
    /* JADX WARN: Code duplicated, block: B:15:0x007f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0084  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    public c(int i10, String str, List<String> list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, com.google.android.exoplayer2.drm.b bVar, List<C0063c> list2, List<a> list3, e eVar, Map<Uri, b> map) {
        d dVar;
        long jMax;
        boolean z15;
        long j15;
        super(list, str, z12);
        this.d = i10;
        this.f6708h = j11;
        this.f6707g = z10;
        this.f6709i = z11;
        this.f6710j = i11;
        this.f6711k = j12;
        this.f6712l = i12;
        this.f6713m = j13;
        this.f6714n = j14;
        this.f6715o = z13;
        this.f6716p = z14;
        this.f6717q = bVar;
        this.f6718r = ImmutableList.copyOf((Collection) list2);
        this.f6719s = ImmutableList.copyOf((Collection) list3);
        this.t = ImmutableMap.copyOf((Map) map);
        if (list3.isEmpty()) {
            if (list2.isEmpty()) {
                this.f6720u = 0L;
            } else {
                dVar = (C0063c) fd.b.D(list2);
            }
            jMax = -9223372036854775807L;
            if (j10 != -9223372036854775807L) {
                j15 = this.f6720u;
                if (j10 >= 0) {
                    jMax = Math.min(j15, j10);
                } else {
                    jMax = Math.max(0L, j15 + j10);
                }
            }
            this.f6705e = jMax;
            if (j10 >= 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            this.f6706f = z15;
            this.f6721v = eVar;
        }
        dVar = (a) fd.b.D(list3);
        this.f6720u = dVar.f6732e + dVar.f6731c;
        jMax = -9223372036854775807L;
        if (j10 != -9223372036854775807L) {
            j15 = this.f6720u;
            if (j10 >= 0) {
                jMax = Math.min(j15, j10);
            } else {
                jMax = Math.max(0L, j15 + j10);
            }
        }
        this.f6705e = jMax;
        if (j10 >= 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.f6706f = z15;
        this.f6721v = eVar;
    }

    @Override // t9.a
    public final x9.c a(List list) {
        return this;
    }
}
