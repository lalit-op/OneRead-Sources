package le;

import android.content.Context;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements g, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final me.b<i> f13962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final me.b<se.g> f13964c;
    public final Set<f> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f13965e;

    public e() {
        throw null;
    }

    public e(Context context, String str, Set<f> set, me.b<se.g> bVar, Executor executor) {
        this.f13962a = new qd.h(1, context, str);
        this.d = set;
        this.f13965e = executor;
        this.f13964c = bVar;
        this.f13963b = context;
    }

    @Override // le.g
    public final x a() {
        return j4.g.a(this.f13963b) ^ true ? zb.j.e("") : zb.j.c(new Callable() { // from class: le.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string;
                e eVar = this.f13959a;
                synchronized (eVar) {
                    i iVar = eVar.f13962a.get();
                    ArrayList arrayListC = iVar.c();
                    iVar.b();
                    JSONArray jSONArray = new JSONArray();
                    for (int i10 = 0; i10 < arrayListC.size(); i10++) {
                        j jVar = (j) arrayListC.get(i10);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("agent", jVar.b());
                        jSONObject.put("dates", new JSONArray((Collection) jVar.a()));
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("heartbeats", jSONArray);
                    jSONObject2.put("version", "2");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                    try {
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                        try {
                            gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                            gZIPOutputStream.close();
                            base64OutputStream.close();
                            string = byteArrayOutputStream.toString("UTF-8");
                        } catch (Throwable th2) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            base64OutputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                return string;
            }
        }, this.f13965e);
    }

    public final void b() {
        if (this.d.size() <= 0) {
            zb.j.e(null);
        } else if (!j4.g.a(this.f13963b)) {
            zb.j.e(null);
        } else {
            zb.j.c(new Callable() { // from class: le.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    e eVar = this.f13958a;
                    synchronized (eVar) {
                        eVar.f13962a.get().g(System.currentTimeMillis(), eVar.f13964c.get().a());
                    }
                    return null;
                }
            }, this.f13965e);
        }
    }
}
