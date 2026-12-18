package com.google.android.datatransport.cct.internal;

import i8.g;
import i8.h;
import i8.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5735a = new a();

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.a$a, reason: collision with other inner class name */
    public static final class C0053a implements ge.c<i8.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0053a f5736a = new C0053a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ge.b f5737b = ge.b.a("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ge.b f5738c = ge.b.a("model");
        public static final ge.b d = ge.b.a("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ge.b f5739e = ge.b.a("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ge.b f5740f = ge.b.a("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final ge.b f5741g = ge.b.a("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ge.b f5742h = ge.b.a("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final ge.b f5743i = ge.b.a("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final ge.b f5744j = ge.b.a("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final ge.b f5745k = ge.b.a("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final ge.b f5746l = ge.b.a("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final ge.b f5747m = ge.b.a("applicationBuild");

        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            i8.a aVar = (i8.a) obj;
            ge.d dVar2 = dVar;
            dVar2.a(f5737b, aVar.l());
            dVar2.a(f5738c, aVar.i());
            dVar2.a(d, aVar.e());
            dVar2.a(f5739e, aVar.c());
            dVar2.a(f5740f, aVar.k());
            dVar2.a(f5741g, aVar.j());
            dVar2.a(f5742h, aVar.g());
            dVar2.a(f5743i, aVar.d());
            dVar2.a(f5744j, aVar.f());
            dVar2.a(f5745k, aVar.b());
            dVar2.a(f5746l, aVar.h());
            dVar2.a(f5747m, aVar.a());
        }
    }

    public static final class b implements ge.c<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5748a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ge.b f5749b = ge.b.a("logRequest");

        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            dVar.a(f5749b, ((g) obj).a());
        }
    }

    public static final class c implements ge.c<ClientInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f5750a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ge.b f5751b = ge.b.a("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ge.b f5752c = ge.b.a("androidClientInfo");

        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            ClientInfo clientInfo = (ClientInfo) obj;
            ge.d dVar2 = dVar;
            dVar2.a(f5751b, clientInfo.b());
            dVar2.a(f5752c, clientInfo.a());
        }
    }

    public static final class d implements ge.c<h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5753a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ge.b f5754b = ge.b.a("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ge.b f5755c = ge.b.a("eventCode");
        public static final ge.b d = ge.b.a("eventUptimeMs");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ge.b f5756e = ge.b.a("sourceExtension");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ge.b f5757f = ge.b.a("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final ge.b f5758g = ge.b.a("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ge.b f5759h = ge.b.a("networkConnectionInfo");

        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            h hVar = (h) obj;
            ge.d dVar2 = dVar;
            dVar2.b(f5754b, hVar.b());
            dVar2.a(f5755c, hVar.a());
            dVar2.b(d, hVar.c());
            dVar2.a(f5756e, hVar.e());
            dVar2.a(f5757f, hVar.f());
            dVar2.b(f5758g, hVar.g());
            dVar2.a(f5759h, hVar.d());
        }
    }

    public static final class e implements ge.c<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f5760a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ge.b f5761b = ge.b.a("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ge.b f5762c = ge.b.a("requestUptimeMs");
        public static final ge.b d = ge.b.a("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ge.b f5763e = ge.b.a("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ge.b f5764f = ge.b.a("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final ge.b f5765g = ge.b.a("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ge.b f5766h = ge.b.a("qosTier");

        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            i iVar = (i) obj;
            ge.d dVar2 = dVar;
            dVar2.b(f5761b, iVar.f());
            dVar2.b(f5762c, iVar.g());
            dVar2.a(d, iVar.a());
            dVar2.a(f5763e, iVar.c());
            dVar2.a(f5764f, iVar.d());
            dVar2.a(f5765g, iVar.b());
            dVar2.a(f5766h, iVar.e());
        }
    }

    public static final class f implements ge.c<NetworkConnectionInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f5767a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ge.b f5768b = ge.b.a("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ge.b f5769c = ge.b.a("mobileSubtype");

        @Override // ge.a
        public final void a(Object obj, ge.d dVar) {
            NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
            ge.d dVar2 = dVar;
            dVar2.a(f5768b, networkConnectionInfo.b());
            dVar2.a(f5769c, networkConnectionInfo.a());
        }
    }

    public final void a(he.a<?> aVar) {
        b bVar = b.f5748a;
        ie.e eVar = (ie.e) aVar;
        eVar.a(g.class, bVar);
        eVar.a(i8.c.class, bVar);
        e eVar2 = e.f5760a;
        eVar.a(i.class, eVar2);
        eVar.a(i8.e.class, eVar2);
        c cVar = c.f5750a;
        eVar.a(ClientInfo.class, cVar);
        eVar.a(com.google.android.datatransport.cct.internal.b.class, cVar);
        C0053a c0053a = C0053a.f5736a;
        eVar.a(i8.a.class, c0053a);
        eVar.a(i8.b.class, c0053a);
        d dVar = d.f5753a;
        eVar.a(h.class, dVar);
        eVar.a(i8.d.class, dVar);
        f fVar = f.f5767a;
        eVar.a(NetworkConnectionInfo.class, fVar);
        eVar.a(com.google.android.datatransport.cct.internal.c.class, fVar);
    }
}
