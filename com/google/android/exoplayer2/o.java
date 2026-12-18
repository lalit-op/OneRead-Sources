package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public interface o extends z0 {

    public interface a {
        void u();

        void x();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f6402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ka.t f6403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.common.base.l<g1> f6404c;
        public final com.google.common.base.l<u9.n.a> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.google.common.base.l<ia.n> f6405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.google.common.base.l<m0> f6406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.google.common.base.l<ja.d> f6407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final com.google.common.base.c<ka.c, u8.a> f6408h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Looper f6409i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final v8.d f6410j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f6411k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f6412l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final h1 f6413m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final j f6414n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final long f6415o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final long f6416p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f6417q;

        public b(final Context context) {
            com.google.common.base.l<g1> lVar = new com.google.common.base.l() { // from class: com.google.android.exoplayer2.p
                @Override // com.google.common.base.l
                public final Object get() {
                    return new m(context);
                }
            };
            com.google.common.base.l<u9.n.a> lVar2 = new com.google.common.base.l() { // from class: com.google.android.exoplayer2.q
                @Override // com.google.common.base.l
                public final Object get() {
                    return new u9.e(context);
                }
            };
            r rVar = new r(context, 0);
            com.google.common.base.l<m0> lVar3 = new com.google.common.base.l() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.common.base.l
                public final Object get() {
                    return new k();
                }
            };
            com.google.common.base.l<ja.d> lVar4 = new com.google.common.base.l() { // from class: com.google.android.exoplayer2.t
                /* JADX WARN: Code duplicated, block: B:16:0x002d A[Catch: all -> 0x00e3, TryCatch #0 {, blocks: (B:4:0x0007, B:9:0x0013, B:11:0x0018, B:13:0x0022, B:17:0x0035, B:16:0x002d, B:8:0x000f, B:18:0x00df), top: B:24:0x0007 }] */
                @Override // com.google.common.base.l
                public final Object get() {
                    ja.m mVar;
                    String country;
                    TelephonyManager telephonyManager;
                    Context context2 = context;
                    ImmutableList<Long> immutableList = ja.m.f13064n;
                    synchronized (ja.m.class) {
                        if (ja.m.t == null) {
                            Context applicationContext = context2 == null ? null : context2.getApplicationContext();
                            int i10 = ka.z.f13456a;
                            if (context2 == null || (telephonyManager = (TelephonyManager) context2.getSystemService("phone")) == null) {
                                country = Locale.getDefault().getCountry();
                            } else {
                                country = telephonyManager.getNetworkCountryIso();
                                if (TextUtils.isEmpty(country)) {
                                    country = Locale.getDefault().getCountry();
                                }
                            }
                            int[] iArrJ = ja.m.j(a0.a.R(country));
                            HashMap map = new HashMap(8);
                            map.put(0, 1000000L);
                            ImmutableList<Long> immutableList2 = ja.m.f13064n;
                            map.put(2, immutableList2.get(iArrJ[0]));
                            map.put(3, ja.m.f13065o.get(iArrJ[1]));
                            map.put(4, ja.m.f13066p.get(iArrJ[2]));
                            map.put(5, ja.m.f13067q.get(iArrJ[3]));
                            map.put(10, ja.m.f13068r.get(iArrJ[4]));
                            map.put(9, ja.m.f13069s.get(iArrJ[5]));
                            map.put(7, immutableList2.get(iArrJ[0]));
                            ja.m.t = new ja.m(applicationContext, map, 2000, ka.c.f13378a, true);
                        }
                        mVar = ja.m.t;
                    }
                    return mVar;
                }
            };
            a.j jVar = new a.j();
            this.f6402a = context;
            this.f6404c = lVar;
            this.d = lVar2;
            this.f6405e = rVar;
            this.f6406f = lVar3;
            this.f6407g = lVar4;
            this.f6408h = jVar;
            int i10 = ka.z.f13456a;
            Looper looperMyLooper = Looper.myLooper();
            this.f6409i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
            this.f6410j = v8.d.f17027g;
            this.f6411k = 1;
            this.f6412l = true;
            this.f6413m = h1.f6148c;
            this.f6414n = new j(ka.z.A(20L), ka.z.A(500L), 0.999f);
            this.f6403b = ka.c.f13378a;
            this.f6415o = 500L;
            this.f6416p = 2000L;
        }
    }
}
