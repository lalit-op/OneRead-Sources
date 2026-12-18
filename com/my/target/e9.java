package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class e9 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f9047c = {"http://play.google.com", "https://play.google.com", "http://market.android.com", "https://market.android.com", "https://appgallery.huawei.com/", "https://appgallery.cloud.huawei.com/", "market://", "samsungapps://", "appmarket://", "hiapplink://", "https://apps.rustore.ru", "https://backapi.rustore.ru"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f9049b;

    public interface a {
        void a(String str);
    }

    public e9(String str) {
        this.f9048a = str;
    }

    public static String a(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("UrlResolver: Unable to decode url - "));
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        String strA = u1.d().a(this.f9048a, null, context);
        if (this.f9049b == null) {
            return;
        }
        z.c(new alldocumentreader.office.viewer.filereader.main.a(13, this, strA));
    }

    public static String b(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("UrlResolver: Unable to encode url - "));
            return "";
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("https");
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : f9047c) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (URLUtil.isHttpsUrl(str)) {
                return !TextUtils.isEmpty(new URL(str).getHost());
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
        a aVar = this.f9049b;
        if (aVar != null) {
            aVar.a(str);
            this.f9049b = null;
        }
    }

    public static e9 g(String str) {
        return new e9(str);
    }

    public e9 a(a aVar) {
        this.f9049b = aVar;
        return this;
    }

    public void b(Context context) {
        z.b(new com.drojian.pdfedit.relation.ui.base.a(7, this, context.getApplicationContext()));
    }
}
