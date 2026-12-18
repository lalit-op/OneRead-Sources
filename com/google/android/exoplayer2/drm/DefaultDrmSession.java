package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.i0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<com.google.android.exoplayer2.drm.b.C0058b> f5996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f5997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f5998c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, String> f6002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ka.g<com.google.android.exoplayer2.drm.c.a> f6003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f6004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f6005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f6006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UUID f6007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f6008n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HandlerThread f6011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f6012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public w8.b f6013s;
    public DrmSession.DrmSessionException t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f6014u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f6015v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public g.a f6016w;
    public g.d x;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th2) {
            super(th2);
        }
    }

    public interface a {
    }

    public interface b {
    }

    @SuppressLint({"HandlerLeak"})
    public class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6017a;

        public c(Looper looper) {
            super(looper);
        }

        public final boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f6020b) {
                return false;
            }
            int i10 = dVar.d + 1;
            dVar.d = i10;
            if (i10 > ((com.google.android.exoplayer2.upstream.a) DefaultDrmSession.this.f6004j).b(3)) {
                return false;
            }
            SystemClock.elapsedRealtime();
            SystemClock.elapsedRealtime();
            IOException unexpectedDrmSessionException = mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause());
            com.google.android.exoplayer2.upstream.b bVar = DefaultDrmSession.this.f6004j;
            int i11 = dVar.d;
            ((com.google.android.exoplayer2.upstream.a) bVar).getClass();
            long jMin = ((unexpectedDrmSessionException instanceof ParserException) || (unexpectedDrmSessionException instanceof FileNotFoundException) || (unexpectedDrmSessionException instanceof HttpDataSource$CleartextNotPermittedException) || (unexpectedDrmSessionException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(unexpectedDrmSessionException)) ? -9223372036854775807L : Math.min((i11 - 1) * 1000, 5000);
            if (jMin == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f6017a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), jMin);
                return true;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object objC;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 0) {
                    objC = ((i) DefaultDrmSession.this.f6006l).c((g.d) dVar.f6021c);
                } else {
                    if (i10 != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    objC = ((i) defaultDrmSession.f6006l).a(defaultDrmSession.f6007m, (g.a) dVar.f6021c);
                }
            } catch (MediaDrmCallbackException e4) {
                boolean zA = a(message, e4);
                objC = e4;
                if (zA) {
                    return;
                }
            } catch (Exception e10) {
                ka.a.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e10);
                objC = e10;
            }
            com.google.android.exoplayer2.upstream.b bVar = DefaultDrmSession.this.f6004j;
            long j10 = dVar.f6019a;
            bVar.getClass();
            synchronized (this) {
                if (!this.f6017a) {
                    DefaultDrmSession.this.f6008n.obtainMessage(message.what, Pair.create(dVar.f6021c, objC)).sendToTarget();
                }
            }
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f6020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f6021c;
        public int d;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f6019a = j10;
            this.f6020b = z10;
            this.f6021c = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Set<com.google.android.exoplayer2.drm.c.a> set;
            Set<com.google.android.exoplayer2.drm.c.a> set2;
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 0) {
                DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                if (obj == defaultDrmSession.x) {
                    if (defaultDrmSession.f6009o == 2 || defaultDrmSession.i()) {
                        defaultDrmSession.x = null;
                        boolean z10 = obj2 instanceof Exception;
                        a aVar = defaultDrmSession.f5998c;
                        if (z10) {
                            ((DefaultDrmSessionManager.e) aVar).a((Exception) obj2, false);
                            return;
                        }
                        try {
                            defaultDrmSession.f5997b.h((byte[]) obj2);
                            DefaultDrmSessionManager.e eVar = (DefaultDrmSessionManager.e) aVar;
                            eVar.f6050b = null;
                            HashSet hashSet = eVar.f6049a;
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) hashSet);
                            hashSet.clear();
                            i0 it = immutableListCopyOf.iterator();
                            while (it.hasNext()) {
                                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) it.next();
                                if (defaultDrmSession2.l()) {
                                    defaultDrmSession2.h(true);
                                }
                            }
                            return;
                        } catch (Exception e4) {
                            ((DefaultDrmSessionManager.e) aVar).a(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i10 != 1) {
                return;
            }
            DefaultDrmSession defaultDrmSession3 = DefaultDrmSession.this;
            if (obj == defaultDrmSession3.f6016w && defaultDrmSession3.i()) {
                defaultDrmSession3.f6016w = null;
                if (obj2 instanceof Exception) {
                    defaultDrmSession3.k((Exception) obj2, false);
                    return;
                }
                try {
                    byte[] bArr = (byte[]) obj2;
                    if (defaultDrmSession3.f5999e == 3) {
                        g gVar = defaultDrmSession3.f5997b;
                        byte[] bArr2 = defaultDrmSession3.f6015v;
                        int i11 = z.f13456a;
                        gVar.g(bArr2, bArr);
                        ka.g<com.google.android.exoplayer2.drm.c.a> gVar2 = defaultDrmSession3.f6003i;
                        synchronized (gVar2.f13383a) {
                            set2 = gVar2.f13385c;
                        }
                        Iterator<com.google.android.exoplayer2.drm.c.a> it2 = set2.iterator();
                        while (it2.hasNext()) {
                            it2.next().b();
                        }
                        return;
                    }
                    byte[] bArrG = defaultDrmSession3.f5997b.g(defaultDrmSession3.f6014u, bArr);
                    int i12 = defaultDrmSession3.f5999e;
                    if ((i12 == 2 || (i12 == 0 && defaultDrmSession3.f6015v != null)) && bArrG != null && bArrG.length != 0) {
                        defaultDrmSession3.f6015v = bArrG;
                    }
                    defaultDrmSession3.f6009o = 4;
                    ka.g<com.google.android.exoplayer2.drm.c.a> gVar3 = defaultDrmSession3.f6003i;
                    synchronized (gVar3.f13383a) {
                        set = gVar3.f13385c;
                    }
                    Iterator<com.google.android.exoplayer2.drm.c.a> it3 = set.iterator();
                    while (it3.hasNext()) {
                        it3.next().a();
                    }
                    return;
                } catch (Exception e10) {
                    defaultDrmSession3.k(e10, true);
                }
                defaultDrmSession3.k(e10, true);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, g gVar, DefaultDrmSessionManager.e eVar, DefaultDrmSessionManager.f fVar, List list, int i10, boolean z10, boolean z11, byte[] bArr, HashMap map, j jVar, Looper looper, com.google.android.exoplayer2.upstream.b bVar, x xVar) {
        List<com.google.android.exoplayer2.drm.b.C0058b> listUnmodifiableList;
        if (i10 == 1 || i10 == 3) {
            bArr.getClass();
        }
        this.f6007m = uuid;
        this.f5998c = eVar;
        this.d = fVar;
        this.f5997b = gVar;
        this.f5999e = i10;
        this.f6000f = z10;
        this.f6001g = z11;
        if (bArr != null) {
            this.f6015v = bArr;
            listUnmodifiableList = null;
        } else {
            list.getClass();
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        this.f5996a = listUnmodifiableList;
        this.f6002h = map;
        this.f6006l = jVar;
        this.f6003i = new ka.g<>();
        this.f6004j = bVar;
        this.f6005k = xVar;
        this.f6009o = 2;
        this.f6008n = new e(looper);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException a() {
        if (this.f6009o == 1) {
            return this.t;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final void b(com.google.android.exoplayer2.drm.c.a aVar) {
        int i10 = this.f6010p;
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(51);
            sb2.append("Session reference count less than zero: ");
            sb2.append(i10);
            Log.e("DefaultDrmSession", sb2.toString());
            this.f6010p = 0;
        }
        if (aVar != null) {
            ka.g<com.google.android.exoplayer2.drm.c.a> gVar = this.f6003i;
            synchronized (gVar.f13383a) {
                ArrayList arrayList = new ArrayList(gVar.d);
                arrayList.add(aVar);
                gVar.d = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) gVar.f13384b.get(aVar);
                if (num == null) {
                    HashSet hashSet = new HashSet(gVar.f13385c);
                    hashSet.add(aVar);
                    gVar.f13385c = Collections.unmodifiableSet(hashSet);
                }
                gVar.f13384b.put(aVar, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i11 = this.f6010p + 1;
        this.f6010p = i11;
        if (i11 == 1) {
            ka.a.e(this.f6009o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f6011q = handlerThread;
            handlerThread.start();
            this.f6012r = new c(this.f6011q.getLooper());
            if (l()) {
                h(true);
            }
        } else if (aVar != null && i() && this.f6003i.count(aVar) == 1) {
            aVar.d(this.f6009o);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
        if (defaultDrmSessionManager.f6032l != -9223372036854775807L) {
            defaultDrmSessionManager.f6035o.remove(this);
            Handler handler = defaultDrmSessionManager.f6040u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final void c(com.google.android.exoplayer2.drm.c.a aVar) {
        int i10 = this.f6010p;
        if (i10 <= 0) {
            Log.e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f6010p = i11;
        if (i11 == 0) {
            this.f6009o = 0;
            e eVar = this.f6008n;
            int i12 = z.f13456a;
            eVar.removeCallbacksAndMessages(null);
            c cVar = this.f6012r;
            synchronized (cVar) {
                cVar.removeCallbacksAndMessages(null);
                cVar.f6017a = true;
            }
            this.f6012r = null;
            this.f6011q.quit();
            this.f6011q = null;
            this.f6013s = null;
            this.t = null;
            this.f6016w = null;
            this.x = null;
            byte[] bArr = this.f6014u;
            if (bArr != null) {
                this.f5997b.f(bArr);
                this.f6014u = null;
            }
        }
        if (aVar != null) {
            this.f6003i.a(aVar);
            if (this.f6003i.count(aVar) == 0) {
                aVar.f();
            }
        }
        b bVar = this.d;
        int i13 = this.f6010p;
        DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
        if (i13 == 1 && defaultDrmSessionManager.f6036p > 0 && defaultDrmSessionManager.f6032l != -9223372036854775807L) {
            defaultDrmSessionManager.f6035o.add(this);
            Handler handler = defaultDrmSessionManager.f6040u;
            handler.getClass();
            handler.postAtTime(new defpackage.b(this, 18), this, SystemClock.uptimeMillis() + defaultDrmSessionManager.f6032l);
        } else if (i13 == 0) {
            defaultDrmSessionManager.f6033m.remove(this);
            if (defaultDrmSessionManager.f6038r == this) {
                defaultDrmSessionManager.f6038r = null;
            }
            if (defaultDrmSessionManager.f6039s == this) {
                defaultDrmSessionManager.f6039s = null;
            }
            DefaultDrmSessionManager.e eVar2 = defaultDrmSessionManager.f6029i;
            HashSet hashSet = eVar2.f6049a;
            hashSet.remove(this);
            if (eVar2.f6050b == this) {
                eVar2.f6050b = null;
                if (!hashSet.isEmpty()) {
                    DefaultDrmSession defaultDrmSession = (DefaultDrmSession) hashSet.iterator().next();
                    eVar2.f6050b = defaultDrmSession;
                    g.d dVarB = defaultDrmSession.f5997b.b();
                    defaultDrmSession.x = dVarB;
                    c cVar2 = defaultDrmSession.f6012r;
                    int i14 = z.f13456a;
                    dVarB.getClass();
                    cVar2.getClass();
                    cVar2.obtainMessage(0, new d(u9.h.f16578a.getAndIncrement(), true, SystemClock.elapsedRealtime(), dVarB)).sendToTarget();
                }
            }
            if (defaultDrmSessionManager.f6032l != -9223372036854775807L) {
                Handler handler2 = defaultDrmSessionManager.f6040u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                defaultDrmSessionManager.f6035o.remove(this);
            }
        }
        defaultDrmSessionManager.k();
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID d() {
        return this.f6007m;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final boolean e() {
        return this.f6000f;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final boolean f(String str) {
        byte[] bArr = this.f6014u;
        ka.a.f(bArr);
        return this.f5997b.m(str, bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final w8.b g() {
        return this.f6013s;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.f6009o;
    }

    @RequiresNonNull({"sessionId"})
    public final void h(boolean z10) {
        long j10;
        Pair pair;
        long jMin;
        Set<com.google.android.exoplayer2.drm.c.a> set;
        if (this.f6001g) {
            return;
        }
        byte[] bArr = this.f6014u;
        int i10 = z.f13456a;
        int i11 = this.f5999e;
        boolean z11 = false;
        if (i11 == 0 || i11 == 1) {
            byte[] bArr2 = this.f6015v;
            if (bArr2 == null) {
                m(bArr, 1, z10);
                return;
            }
            if (this.f6009o != 4) {
                try {
                    this.f5997b.e(bArr, bArr2);
                    z11 = true;
                } catch (Exception e4) {
                    j(1, e4);
                }
                if (!z11) {
                    return;
                }
            }
            if (com.google.android.exoplayer2.i.d.equals(this.f6007m)) {
                Map<String, String> mapN = n();
                if (mapN == null) {
                    pair = null;
                } else {
                    long j11 = -9223372036854775807L;
                    try {
                        String str = mapN.get("LicenseDurationRemaining");
                        j10 = str != null ? Long.parseLong(str) : -9223372036854775807L;
                    } catch (NumberFormatException unused) {
                    }
                    Long lValueOf = Long.valueOf(j10);
                    try {
                        String str2 = mapN.get("PlaybackDurationRemaining");
                        if (str2 != null) {
                            j11 = Long.parseLong(str2);
                        }
                    } catch (NumberFormatException unused2) {
                    }
                    pair = new Pair(lValueOf, Long.valueOf(j11));
                }
                pair.getClass();
                jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
            } else {
                jMin = Long.MAX_VALUE;
            }
            if (this.f5999e != 0 || jMin > 60) {
                if (jMin <= 0) {
                    j(2, new KeysExpiredException());
                    return;
                }
                this.f6009o = 4;
                ka.g<com.google.android.exoplayer2.drm.c.a> gVar = this.f6003i;
                synchronized (gVar.f13383a) {
                    set = gVar.f13385c;
                }
                Iterator<com.google.android.exoplayer2.drm.c.a> it = set.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
                return;
            }
            StringBuilder sb2 = new StringBuilder(88);
            sb2.append("Offline license has expired or will expire soon. Remaining seconds: ");
            sb2.append(jMin);
            Log.d("DefaultDrmSession", sb2.toString());
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.f6015v.getClass();
                this.f6014u.getClass();
                m(this.f6015v, 3, z10);
                return;
            }
            byte[] bArr3 = this.f6015v;
            if (bArr3 != null) {
                try {
                    this.f5997b.e(bArr, bArr3);
                    z11 = true;
                } catch (Exception e10) {
                    j(1, e10);
                }
                if (!z11) {
                    return;
                }
            }
        }
        m(bArr, 2, z10);
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    public final boolean i() {
        int i10 = this.f6009o;
        return i10 == 3 || i10 == 4;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    public final void j(int i10, Exception exc) {
        int iB;
        Set<com.google.android.exoplayer2.drm.c.a> set;
        int i11 = z.f13456a;
        if (i11 >= 21 && x8.c.a(exc)) {
            iB = x8.c.b(exc);
        } else if (i11 >= 23 && x8.d.a(exc)) {
            iB = PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
        } else if (i11 >= 18 && x8.b.b(exc)) {
            iB = 6002;
        } else if (i11 >= 18 && x8.b.a(exc)) {
            iB = PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED;
        } else if (exc instanceof UnsupportedDrmException) {
            iB = 6001;
        } else if (exc instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
            iB = 6003;
        } else if (exc instanceof KeysExpiredException) {
            iB = PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED;
        } else if (i10 == 1) {
            iB = PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
        } else if (i10 == 2) {
            iB = PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException();
            }
            iB = 6002;
        }
        this.t = new DrmSession.DrmSessionException(exc, iB);
        ka.a.g("DefaultDrmSession", "DRM session error", exc);
        ka.g<com.google.android.exoplayer2.drm.c.a> gVar = this.f6003i;
        synchronized (gVar.f13383a) {
            set = gVar.f13385c;
        }
        Iterator<com.google.android.exoplayer2.drm.c.a> it = set.iterator();
        while (it.hasNext()) {
            it.next().e(exc);
        }
        if (this.f6009o != 4) {
            this.f6009o = 1;
        }
    }

    public final void k(Exception exc, boolean z10) {
        if (!(exc instanceof NotProvisionedException)) {
            j(z10 ? 1 : 2, exc);
            return;
        }
        DefaultDrmSessionManager.e eVar = (DefaultDrmSessionManager.e) this.f5998c;
        eVar.f6049a.add(this);
        if (eVar.f6050b != null) {
            return;
        }
        eVar.f6050b = this;
        g.d dVarB = this.f5997b.b();
        this.x = dVarB;
        c cVar = this.f6012r;
        int i10 = z.f13456a;
        dVarB.getClass();
        cVar.getClass();
        cVar.obtainMessage(0, new d(u9.h.f16578a.getAndIncrement(), true, SystemClock.elapsedRealtime(), dVarB)).sendToTarget();
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    public final boolean l() {
        Set<com.google.android.exoplayer2.drm.c.a> set;
        if (i()) {
            return true;
        }
        try {
            byte[] bArrD = this.f5997b.d();
            this.f6014u = bArrD;
            this.f5997b.l(bArrD, this.f6005k);
            this.f6013s = this.f5997b.c(this.f6014u);
            this.f6009o = 3;
            ka.g<com.google.android.exoplayer2.drm.c.a> gVar = this.f6003i;
            synchronized (gVar.f13383a) {
                set = gVar.f13385c;
            }
            Iterator<com.google.android.exoplayer2.drm.c.a> it = set.iterator();
            while (it.hasNext()) {
                it.next().d(3);
            }
            this.f6014u.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            DefaultDrmSessionManager.e eVar = (DefaultDrmSessionManager.e) this.f5998c;
            eVar.f6049a.add(this);
            if (eVar.f6050b == null) {
                eVar.f6050b = this;
                g.d dVarB = this.f5997b.b();
                this.x = dVarB;
                c cVar = this.f6012r;
                int i10 = z.f13456a;
                dVarB.getClass();
                cVar.getClass();
                cVar.obtainMessage(0, new d(u9.h.f16578a.getAndIncrement(), true, SystemClock.elapsedRealtime(), dVarB)).sendToTarget();
            }
            return false;
        } catch (Exception e4) {
            j(1, e4);
            return false;
        }
    }

    public final void m(byte[] bArr, int i10, boolean z10) {
        try {
            g.a aVarJ = this.f5997b.j(bArr, this.f5996a, i10, this.f6002h);
            this.f6016w = aVarJ;
            c cVar = this.f6012r;
            int i11 = z.f13456a;
            aVarJ.getClass();
            cVar.getClass();
            cVar.obtainMessage(1, new d(u9.h.f16578a.getAndIncrement(), z10, SystemClock.elapsedRealtime(), aVarJ)).sendToTarget();
        } catch (Exception e4) {
            k(e4, true);
        }
    }

    public final Map<String, String> n() {
        byte[] bArr = this.f6014u;
        if (bArr == null) {
            return null;
        }
        return this.f5997b.a(bArr);
    }
}
