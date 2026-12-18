package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.nonagon.signalgeneration.s;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzdpd;
import com.google.android.gms.internal.ads.zzdpn;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7187c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public final Map f7188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    public final ArrayDeque f7189f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    public final ArrayDeque f7190g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzdpn f7191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f7192i;

    public s(zzdpn zzdpnVar) {
        this.f7191h = zzdpnVar;
        zzbaj zzbajVar = zzbar.zzgA;
        wa.u uVar = wa.u.d;
        this.f7185a = ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue();
        this.f7186b = ((Long) uVar.f17802c.zzb(zzbar.zzgB)).longValue();
        this.f7187c = ((Boolean) uVar.f17802c.zzb(zzbar.zzgG)).booleanValue();
        this.d = ((Boolean) uVar.f17802c.zzb(zzbar.zzgE)).booleanValue();
        this.f7188e = Collections.synchronizedMap(new zzb(this));
    }

    public final synchronized void a(String str, String str2, zzdpd zzdpdVar) {
        Map map = this.f7188e;
        va.q.B.f17166j.getClass();
        map.put(str, new Pair(Long.valueOf(System.currentTimeMillis()), str2));
        e();
        c(zzdpdVar);
    }

    public final synchronized void b(String str) {
        this.f7188e.remove(str);
    }

    public final synchronized void c(final zzdpd zzdpdVar) {
        if (this.f7187c) {
            final ArrayDeque arrayDequeClone = this.f7190g.clone();
            this.f7190g.clear();
            final ArrayDeque arrayDequeClone2 = this.f7189f.clone();
            this.f7189f.clear();
            zzbzn.zza.execute(new Runnable() { // from class: pa.e
                @Override // java.lang.Runnable
                public final void run() {
                    s sVar = (s) this;
                    zzdpd zzdpdVar2 = (zzdpd) zzdpdVar;
                    ArrayDeque arrayDeque = (ArrayDeque) arrayDequeClone;
                    ArrayDeque arrayDeque2 = (ArrayDeque) arrayDequeClone2;
                    sVar.d(zzdpdVar2, arrayDeque, "to");
                    sVar.d(zzdpdVar2, arrayDeque2, "of");
                }
            });
        }
    }

    public final void d(zzdpd zzdpdVar, ArrayDeque arrayDeque, String str) {
        Pair pair;
        while (!arrayDeque.isEmpty()) {
            Pair pair2 = (Pair) arrayDeque.poll();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(zzdpdVar.zza());
            this.f7192i = concurrentHashMap;
            concurrentHashMap.put("action", "ev");
            this.f7192i.put("e_r", str);
            this.f7192i.put("e_id", (String) pair2.first);
            if (this.d) {
                try {
                    JSONObject jSONObject = new JSONObject((String) pair2.second);
                    pair = new Pair(v.a(jSONObject.getJSONObject("extras").getString("query_info_type")), jSONObject.getString("request_agent"));
                } catch (JSONException unused) {
                    pair = new Pair("", "");
                }
                ConcurrentHashMap concurrentHashMap2 = this.f7192i;
                String str2 = (String) pair.first;
                if (!TextUtils.isEmpty(str2)) {
                    concurrentHashMap2.put("e_type", str2);
                }
                ConcurrentHashMap concurrentHashMap3 = this.f7192i;
                String str3 = (String) pair.second;
                if (!TextUtils.isEmpty(str3)) {
                    concurrentHashMap3.put("e_agent", str3);
                }
            }
            this.f7191h.zze(this.f7192i);
        }
    }

    public final synchronized void e() {
        try {
            va.q.B.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Iterator it = this.f7188e.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (jCurrentTimeMillis - ((Long) ((Pair) entry.getValue()).first).longValue() <= this.f7186b) {
                        break;
                    }
                    this.f7190g.add(new Pair((String) entry.getKey(), (String) ((Pair) entry.getValue()).second));
                    it.remove();
                    throw th;
                }
            } catch (ConcurrentModificationException e4) {
                va.q.B.f17163g.zzu(e4, "QueryJsonMap.removeExpiredEntries");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
