package com.my.target;

import android.content.Context;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.URI;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile h5 f9200b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CookieHandler f9201a;

    public h5(CookieManager cookieManager) {
        this.f9201a = cookieManager;
    }

    public static h5 a(Context context) {
        h5 h5Var = f9200b;
        if (h5Var == null) {
            synchronized (h5.class) {
                h5Var = f9200b;
                if (h5Var == null) {
                    h5Var = new h5(new CookieManager(new i5(context.getApplicationContext()), null));
                    f9200b = h5Var;
                }
            }
        }
        return h5Var;
    }

    public void a(URLConnection uRLConnection) {
        Map<String, List<String>> headerFields = uRLConnection.getHeaderFields();
        try {
            this.f9201a.put(URI.create(uRLConnection.getURL().toString()), headerFields);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("MyTargetCookieManager: Unable to set cookies from urlconnection - "));
        }
    }

    public final void a(URLConnection uRLConnection, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                uRLConnection.addRequestProperty(key, it.next());
            }
        }
    }

    public void b(URLConnection uRLConnection) {
        HashMap map = new HashMap();
        try {
            a(uRLConnection, this.f9201a.get(URI.create(uRLConnection.getURL().toString()), map));
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("MyTargetCookieManager: Unable to set cookies to urlconnection - "));
        }
    }
}
