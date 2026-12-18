package com.google.android.exoplayer2.drm;

import alldocumentreader.office.viewer.filereader.viewer.pdf.h0;
import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import ka.n;
import ka.z;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDrmSessionManager implements com.google.android.exoplayer2.drm.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f6023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g.c f6024c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, String> f6025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f6027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f6029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f6030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f6031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f6032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f6033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Set<d> f6034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Set<DefaultDrmSession> f6035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f6037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DefaultDrmSession f6038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DefaultDrmSession f6039s;
    public Looper t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Handler f6040u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6041v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public byte[] f6042w;
    public x x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile c f6043y;

    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid, a aVar) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 29);
            sb2.append("Media does not support uuid: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    public class b implements g.b {
        public b() {
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f6033m) {
                if (Arrays.equals(defaultDrmSession.f6014u, bArr)) {
                    if (message.what == 2 && defaultDrmSession.f5999e == 0 && defaultDrmSession.f6009o == 4) {
                        int i10 = z.f13456a;
                        defaultDrmSession.h(false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public class d implements com.google.android.exoplayer2.drm.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.drm.c.a f6046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public DrmSession f6047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f6048c;

        public d(com.google.android.exoplayer2.drm.c.a aVar) {
            this.f6046a = aVar;
        }

        @Override // com.google.android.exoplayer2.drm.d.b
        public final void release() {
            Handler handler = DefaultDrmSessionManager.this.f6040u;
            handler.getClass();
            z.D(handler, new h.j(this, 10));
        }
    }

    public class e implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f6049a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public DefaultDrmSession f6050b;

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Exception exc, boolean z10) {
            this.f6050b = null;
            HashSet hashSet = this.f6049a;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) hashSet);
            hashSet.clear();
            i0 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                DefaultDrmSession defaultDrmSession = (DefaultDrmSession) it.next();
                defaultDrmSession.getClass();
                defaultDrmSession.j(z10 ? 1 : 3, exc);
            }
        }
    }

    public class f implements DefaultDrmSession.b {
        public f() {
        }
    }

    public DefaultDrmSessionManager(UUID uuid, g.c cVar, i iVar, HashMap map, boolean z10, int[] iArr, boolean z11, com.google.android.exoplayer2.upstream.a aVar, long j10) {
        uuid.getClass();
        ka.a.b("Use C.CLEARKEY_UUID instead", !com.google.android.exoplayer2.i.f6152b.equals(uuid));
        this.f6023b = uuid;
        this.f6024c = cVar;
        this.d = iVar;
        this.f6025e = map;
        this.f6026f = z10;
        this.f6027g = iArr;
        this.f6028h = z11;
        this.f6030j = aVar;
        this.f6029i = new e();
        this.f6031k = new f();
        this.f6041v = 0;
        this.f6033m = new ArrayList();
        this.f6034n = Collections.newSetFromMap(new IdentityHashMap());
        this.f6035o = Collections.newSetFromMap(new IdentityHashMap());
        this.f6032l = j10;
    }

    public static boolean g(DefaultDrmSession defaultDrmSession) {
        if (defaultDrmSession.f6009o == 1) {
            if (z.f13456a < 19) {
                return true;
            }
            DrmSession.DrmSessionException drmSessionExceptionA = defaultDrmSession.a();
            drmSessionExceptionA.getClass();
            if (drmSessionExceptionA.getCause() instanceof ResourceBusyException) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList j(com.google.android.exoplayer2.drm.b bVar, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(bVar.d);
        for (int i10 = 0; i10 < bVar.d; i10++) {
            com.google.android.exoplayer2.drm.b.C0058b c0058b = bVar.f6055a[i10];
            if ((c0058b.l(uuid) || (com.google.android.exoplayer2.i.f6153c.equals(uuid) && c0058b.l(com.google.android.exoplayer2.i.f6152b))) && (c0058b.f6061e != null || z10)) {
                arrayList.add(c0058b);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.drm.d
    public final void a() {
        int i10 = this.f6036p;
        this.f6036p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f6037q == null) {
            g gVarB = this.f6024c.b(this.f6023b);
            this.f6037q = gVarB;
            gVarB.i(new b());
        } else {
            if (this.f6032l == -9223372036854775807L) {
                return;
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.f6033m;
                if (i11 >= arrayList.size()) {
                    return;
                }
                ((DefaultDrmSession) arrayList.get(i11)).b(null);
                i11++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    @Override // com.google.android.exoplayer2.drm.d
    public final int b(j0 j0Var) {
        String str;
        g gVar = this.f6037q;
        gVar.getClass();
        int iK = gVar.k();
        com.google.android.exoplayer2.drm.b bVar = j0Var.f6186o;
        boolean z10 = false;
        if (bVar == null) {
            int iH = n.h(j0Var.f6183l);
            int i10 = 0;
            while (true) {
                int[] iArr = this.f6027g;
                if (i10 >= iArr.length) {
                    i10 = -1;
                    break;
                }
                if (iArr[i10] == iH) {
                    break;
                }
                i10++;
            }
            if (i10 != -1) {
                return iK;
            }
            return 0;
        }
        if (this.f6042w != null) {
            z10 = true;
        } else {
            UUID uuid = this.f6023b;
            if (!j(bVar, uuid, true).isEmpty()) {
                str = bVar.f6057c;
                if (str != null || "cenc".equals(str) || (!"cbcs".equals(str) ? !("cbc1".equals(str) || "cens".equals(str)) : z.f13456a >= 25)) {
                    z10 = true;
                }
            } else if (bVar.d == 1 && bVar.f6055a[0].l(com.google.android.exoplayer2.i.f6152b)) {
                String strValueOf = String.valueOf(uuid);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 72);
                sb2.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
                sb2.append(strValueOf);
                Log.w("DefaultDrmSessionMgr", sb2.toString());
                str = bVar.f6057c;
                if (str != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
            }
        }
        if (z10) {
            return iK;
        }
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.d
    public final DrmSession c(com.google.android.exoplayer2.drm.c.a aVar, j0 j0Var) {
        ka.a.e(this.f6036p > 0);
        ka.a.f(this.t);
        return f(this.t, aVar, j0Var, true);
    }

    @Override // com.google.android.exoplayer2.drm.d
    public final com.google.android.exoplayer2.drm.d.b d(com.google.android.exoplayer2.drm.c.a aVar, j0 j0Var) {
        ka.a.e(this.f6036p > 0);
        ka.a.f(this.t);
        d dVar = new d(aVar);
        Handler handler = this.f6040u;
        handler.getClass();
        handler.post(new h0(5, dVar, j0Var));
        return dVar;
    }

    @Override // com.google.android.exoplayer2.drm.d
    public final void e(Looper looper, x xVar) {
        synchronized (this) {
            Looper looper2 = this.t;
            if (looper2 == null) {
                this.t = looper;
                this.f6040u = new Handler(looper);
            } else {
                ka.a.e(looper2 == looper);
                this.f6040u.getClass();
            }
        }
        this.x = xVar;
    }

    public final DrmSession f(Looper looper, com.google.android.exoplayer2.drm.c.a aVar, j0 j0Var, boolean z10) {
        ArrayList arrayListJ;
        if (this.f6043y == null) {
            this.f6043y = new c(looper);
        }
        com.google.android.exoplayer2.drm.b bVar = j0Var.f6186o;
        int i10 = 0;
        DefaultDrmSession defaultDrmSessionI = null;
        if (bVar == null) {
            int iH = n.h(j0Var.f6183l);
            g gVar = this.f6037q;
            gVar.getClass();
            if (gVar.k() == 2 && x8.e.d) {
                return null;
            }
            int[] iArr = this.f6027g;
            while (true) {
                if (i10 >= iArr.length) {
                    i10 = -1;
                    break;
                }
                if (iArr[i10] == iH) {
                    break;
                }
                i10++;
            }
            if (i10 == -1 || gVar.k() == 1) {
                return null;
            }
            DefaultDrmSession defaultDrmSession = this.f6038r;
            if (defaultDrmSession == null) {
                DefaultDrmSession defaultDrmSessionI2 = i(ImmutableList.of(), true, null, z10);
                this.f6033m.add(defaultDrmSessionI2);
                this.f6038r = defaultDrmSessionI2;
            } else {
                defaultDrmSession.b(null);
            }
            return this.f6038r;
        }
        if (this.f6042w == null) {
            arrayListJ = j(bVar, this.f6023b, false);
            if (arrayListJ.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f6023b, null);
                ka.a.g("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.e(missingSchemeDataException);
                }
                return new com.google.android.exoplayer2.drm.f(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            arrayListJ = null;
        }
        if (this.f6026f) {
            for (DefaultDrmSession defaultDrmSession2 : this.f6033m) {
                if (z.a(defaultDrmSession2.f5996a, arrayListJ)) {
                    defaultDrmSessionI = defaultDrmSession2;
                    break;
                }
            }
        } else {
            defaultDrmSessionI = this.f6039s;
        }
        if (defaultDrmSessionI == null) {
            defaultDrmSessionI = i(arrayListJ, false, aVar, z10);
            if (!this.f6026f) {
                this.f6039s = defaultDrmSessionI;
            }
            this.f6033m.add(defaultDrmSessionI);
        } else {
            defaultDrmSessionI.b(aVar);
        }
        return defaultDrmSessionI;
    }

    public final DefaultDrmSession h(List<com.google.android.exoplayer2.drm.b.C0058b> list, boolean z10, com.google.android.exoplayer2.drm.c.a aVar) {
        this.f6037q.getClass();
        boolean z11 = this.f6028h | z10;
        UUID uuid = this.f6023b;
        g gVar = this.f6037q;
        e eVar = this.f6029i;
        f fVar = this.f6031k;
        int i10 = this.f6041v;
        byte[] bArr = this.f6042w;
        HashMap<String, String> map = this.f6025e;
        j jVar = this.d;
        Looper looper = this.t;
        looper.getClass();
        com.google.android.exoplayer2.upstream.b bVar = this.f6030j;
        x xVar = this.x;
        xVar.getClass();
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(uuid, gVar, eVar, fVar, list, i10, z11, z10, bArr, map, jVar, looper, bVar, xVar);
        defaultDrmSession.b(aVar);
        if (this.f6032l != -9223372036854775807L) {
            defaultDrmSession.b(null);
        }
        return defaultDrmSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DefaultDrmSession i(List<com.google.android.exoplayer2.drm.b.C0058b> list, boolean z10, com.google.android.exoplayer2.drm.c.a aVar, boolean z11) {
        DefaultDrmSession defaultDrmSessionH = h(list, z10, aVar);
        boolean zG = g(defaultDrmSessionH);
        long j10 = this.f6032l;
        Set<DefaultDrmSession> set = this.f6035o;
        if (zG && !set.isEmpty()) {
            i0 it = ImmutableSet.copyOf((Collection) set).iterator();
            while (it.hasNext()) {
                ((DrmSession) it.next()).c(null);
            }
            defaultDrmSessionH.c(aVar);
            if (j10 != -9223372036854775807L) {
                defaultDrmSessionH.c(null);
            }
            defaultDrmSessionH = h(list, z10, aVar);
        }
        if (!g(defaultDrmSessionH) || !z11) {
            return defaultDrmSessionH;
        }
        Set<d> set2 = this.f6034n;
        if (set2.isEmpty()) {
            return defaultDrmSessionH;
        }
        i0 it2 = ImmutableSet.copyOf((Collection) set2).iterator();
        while (it2.hasNext()) {
            ((d) it2.next()).release();
        }
        if (!set.isEmpty()) {
            i0 it3 = ImmutableSet.copyOf((Collection) set).iterator();
            while (it3.hasNext()) {
                ((DrmSession) it3.next()).c(null);
            }
        }
        defaultDrmSessionH.c(aVar);
        if (j10 != -9223372036854775807L) {
            defaultDrmSessionH.c(null);
        }
        return h(list, z10, aVar);
    }

    public final void k() {
        if (this.f6037q != null && this.f6036p == 0 && this.f6033m.isEmpty() && this.f6034n.isEmpty()) {
            g gVar = this.f6037q;
            gVar.getClass();
            gVar.release();
            this.f6037q = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.drm.d
    public final void release() {
        int i10 = this.f6036p - 1;
        this.f6036p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f6032l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f6033m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((DefaultDrmSession) arrayList.get(i11)).c(null);
            }
        }
        i0 it = ImmutableSet.copyOf((Collection) this.f6034n).iterator();
        while (it.hasNext()) {
            ((d) it.next()).release();
        }
        k();
    }
}
