package com.my.target;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(9)
public class i5 implements CookieStore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f9244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<URI, Set<HttpCookie>> f9245b = new HashMap();

    public i5(Context context) {
        this.f9244a = context.getSharedPreferences("mytarget_httpcookie_prefs", 0);
        a();
    }

    public static URI a(URI uri, HttpCookie httpCookie) {
        if (httpCookie.getDomain() == null) {
            return uri;
        }
        String domain = httpCookie.getDomain();
        if (domain.charAt(0) == '.') {
            domain = domain.substring(1);
        }
        try {
            return new URI(uri.getScheme() == null ? "http" : uri.getScheme(), domain, httpCookie.getPath() == null ? PackagingURIHelper.FORWARD_SLASH_STRING : httpCookie.getPath(), null);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("MyTargetCookieStore: Error - "));
            return uri;
        }
    }

    public final List<HttpCookie> a(URI uri) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<URI, Set<HttpCookie>> entry : this.f9245b.entrySet()) {
            URI key = entry.getKey();
            if (a(key.getHost(), uri.getHost()) && b(key.getPath(), uri.getPath())) {
                hashSet.addAll(entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) it.next();
            if (httpCookie.hasExpired()) {
                arrayList.add(httpCookie);
                it.remove();
            }
        }
        if (!arrayList.isEmpty()) {
            a(uri, arrayList);
        }
        return new ArrayList(hashSet);
    }

    public final void a(URI uri, List<HttpCookie> list) {
        SharedPreferences.Editor editorEdit = this.f9244a.edit();
        Iterator<HttpCookie> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(uri.toString() + "|" + it.next().getName());
        }
        editorEdit.apply();
    }

    public final boolean a(String str, String str2) {
        if (!str2.equals(str)) {
            if (!str2.endsWith("." + str)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.net.CookieStore
    public synchronized void add(URI uri, HttpCookie httpCookie) {
        URI uriA = a(uri, httpCookie);
        Set<HttpCookie> hashSet = this.f9245b.get(uriA);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f9245b.put(uriA, hashSet);
        }
        hashSet.remove(httpCookie);
        hashSet.add(httpCookie);
        c(uriA, httpCookie);
    }

    public final void b() {
        this.f9244a.edit().clear().apply();
    }

    public final void b(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.f9244a.edit();
        editorEdit.remove(uri.toString() + "|" + httpCookie.getName());
        editorEdit.apply();
    }

    public final boolean b(String str, String str2) {
        if (str2.equals(str)) {
            return true;
        }
        if (str2.startsWith(str) && str.charAt(str.length() - 1) == '/') {
            return true;
        }
        return str2.startsWith(str) && str2.substring(str.length()).charAt(0) == '/';
    }

    public final void c(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.f9244a.edit();
        editorEdit.putString(uri.toString() + "|" + httpCookie.getName(), new j5().a(httpCookie));
        editorEdit.apply();
    }

    @Override // java.net.CookieStore
    public synchronized List<HttpCookie> get(URI uri) {
        return a(uri);
    }

    @Override // java.net.CookieStore
    public synchronized List<HttpCookie> getCookies() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<URI> it = this.f9245b.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(a(it.next()));
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public synchronized List<URI> getURIs() {
        return new ArrayList(this.f9245b.keySet());
    }

    @Override // java.net.CookieStore
    public synchronized boolean remove(URI uri, HttpCookie httpCookie) {
        boolean z10;
        Set<HttpCookie> set = this.f9245b.get(uri);
        z10 = set != null && set.remove(httpCookie);
        if (z10) {
            b(uri, httpCookie);
        }
        return z10;
    }

    @Override // java.net.CookieStore
    public synchronized boolean removeAll() {
        this.f9245b.clear();
        b();
        return true;
    }

    public final void a() {
        for (Map.Entry<String, ?> entry : this.f9244a.getAll().entrySet()) {
            try {
                URI uri = new URI(entry.getKey().split("\\|", 2)[0]);
                HttpCookie httpCookieA = new j5().a((String) entry.getValue());
                Set<HttpCookie> hashSet = this.f9245b.get(uri);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.f9245b.put(uri, hashSet);
                }
                hashSet.add(httpCookieA);
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("MyTargetCookieStore: Error - "));
            }
        }
    }
}
