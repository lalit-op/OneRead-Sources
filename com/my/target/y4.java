package com.my.target;

import android.content.Context;
import android.util.Base64;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f10043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Integer, Long> f10044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10045c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10046e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10048b = false;

        public a(int i10) {
            this.f10047a = i10;
        }

        public y4 a() {
            y4 y4Var = new y4(this.f10047a, "myTarget", 0);
            y4Var.a(this.f10048b);
            return y4Var;
        }

        public y4 a(String str, float f10) {
            y4 y4Var = new y4(this.f10047a, str, 5);
            y4Var.a(this.f10048b);
            y4Var.f10043a.put("priority", Float.valueOf(f10));
            return y4Var;
        }

        public void a(boolean z10) {
            this.f10048b = z10;
        }

        public y4 b() {
            y4 y4Var = new y4(this.f10047a, "myTarget", 4);
            y4Var.a(this.f10048b);
            return y4Var;
        }
    }

    public y4(int i10, String str, int i11) {
        HashMap map = new HashMap();
        this.f10043a = map;
        this.f10044b = new HashMap();
        this.d = i11;
        this.f10045c = System.currentTimeMillis();
        map.put("slot", Integer.valueOf(i10));
        map.put("network", str);
    }

    public static a a(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        String strA = a();
        c9.a("MetricMessage: Send metrics message - \n " + strA);
        s1.d().a("https://ad.mail.ru/sdk/ms/", Base64.encodeToString(strA.getBytes(Charset.forName("UTF-8")), 0), context);
    }

    public String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.f10043a.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("events", jSONArray);
            for (Map.Entry<Integer, Long> entry2 : this.f10044b.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", entry2.getKey());
                jSONObject2.put("value", entry2.getValue());
                jSONArray.put(jSONObject2);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public void a(int i10, long j10) {
        Long l10 = this.f10044b.get(Integer.valueOf(i10));
        if (l10 != null) {
            j10 += l10.longValue();
        }
        b(i10, j10);
    }

    public void a(boolean z10) {
        this.f10046e = z10;
    }

    public void b() {
        b(this.d, System.currentTimeMillis() - this.f10045c);
    }

    public void b(int i10, long j10) {
        this.f10044b.put(Integer.valueOf(i10), Long.valueOf(j10));
    }

    public void b(Context context) {
        if (!this.f10046e) {
            c9.a("MetricMessage: Metrics sending disabled");
            return;
        }
        if (this.f10044b.isEmpty()) {
            c9.a("MetricMessage: Metrics not send: empty");
            return;
        }
        d1.a aVarA = j1.c().a();
        if (aVarA == null) {
            c9.a("MetricMessage: Metrics not send: basic info not collected");
            return;
        }
        this.f10043a.put("instanceId", aVarA.f8936a);
        this.f10043a.put("os", aVarA.f8937b);
        this.f10043a.put("osver", aVarA.f8938c);
        this.f10043a.put("app", aVarA.d);
        this.f10043a.put("appver", aVarA.f8939e);
        this.f10043a.put("sdkver", aVarA.f8940f);
        z.b(new alldocumentreader.office.viewer.filereader.main.a(14, this, context));
    }
}
