package com.my.target;

import android.content.Context;
import com.my.target.common.MyTargetVersion;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends i1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final j1 f9282o = new j1();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public y4 f9294m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f9283a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f9284b = new d1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f9285c = new g1();
    public final o1 d = new o1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q6 f9286e = new q6();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w1 f9287f = new w1();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f9288g = new i0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f9289h = new f0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f9290i = new e0();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q9 f9291j = new q9();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l5 f9292k = new l5();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f9293l = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9295n = true;

    public static j1 c() {
        return f9282o;
    }

    public final long a(int i10, long j10) {
        if (this.f9294m == null) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f9294m.b(i10, jCurrentTimeMillis - j10);
        return jCurrentTimeMillis;
    }

    public d1.a a() {
        return this.f9284b.a();
    }

    public String a(Context context) {
        if (z.a()) {
            c9.a("FingerprintDataProvider: You must not call getBidderToken method from main thread");
            return "";
        }
        if (this.f9293l == null) {
            synchronized (this) {
                if (this.f9293l == null) {
                    removeAll();
                    this.f9284b.collectData(context);
                    if (this.f9295n) {
                        this.d.collectData(context);
                        this.f9287f.collectData(context);
                    }
                    Map<String, String> map = getMap();
                    this.f9284b.putDataTo(map);
                    if (this.f9295n) {
                        this.d.putDataTo(map);
                        this.f9287f.putDataTo(map);
                    }
                    map.put("sdk_ver_int", MyTargetVersion.VERSION_INT);
                    this.f9293l = f1.a(map);
                }
            }
        }
        String str = this.f9293l;
        return str != null ? str : "";
    }

    public void a(y4 y4Var) {
        this.f9294m = y4Var;
    }

    public void a(boolean z10) {
        this.f9295n = z10;
    }

    public g1 b() {
        return this.f9285c;
    }

    public String b(Context context) {
        return this.f9284b.d(context);
    }

    public void c(Context context) {
        if (z.a()) {
            c9.a("FingerprintDataProvider: You must not call collectData method from main thread");
            return;
        }
        this.f9283a.collectData(context);
        this.f9284b.collectData(context);
        this.d.collectData(context);
        this.f9287f.collectData(context);
    }

    @Override // com.my.target.i1
    public void collectData(Context context) {
        if (z.a()) {
            c9.a("FingerprintDataProvider: You must not call collectData method from main thread");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f9283a.collectData(context);
        a(23, jCurrentTimeMillis);
        this.f9284b.collectData(context);
        long jA = a(10, jCurrentTimeMillis);
        this.f9291j.collectData(context);
        a(21, jA);
        this.f9290i.collectData(context);
        long jA2 = a(16, jA);
        this.f9292k.collectData(context);
        a(22, jA2);
        if (this.f9295n) {
            this.f9285c.collectData(context);
            long jA3 = a(15, jA2);
            this.d.collectData(context);
            long jA4 = a(11, jA3);
            this.f9286e.collectData(context);
            long jA5 = a(14, jA4);
            this.f9287f.collectData(context);
            long jA6 = a(13, jA5);
            this.f9289h.collectData(context);
            long jA7 = a(17, jA6);
            this.f9288g.collectData(context);
            a(18, jA7);
        }
        a((y4) null);
        synchronized (this) {
            removeAll();
            Map<String, String> map = getMap();
            this.f9283a.putDataTo(map);
            this.f9284b.putDataTo(map);
            this.f9291j.putDataTo(map);
            this.f9290i.putDataTo(map);
            this.f9292k.putDataTo(map);
            if (this.f9295n) {
                this.f9285c.putDataTo(map);
                this.d.putDataTo(map);
                this.f9286e.putDataTo(map);
                this.f9287f.putDataTo(map);
                this.f9289h.putDataTo(map);
                this.f9288g.putDataTo(map);
            }
        }
    }
}
