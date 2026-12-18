package com.my.target;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9602c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f9605g;
    public final x8 d = x8.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, String> f9603e = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9606h = Constants.CP_MAC_ROMAN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9607i = 0.0f;

    public p4(String str, String str2, String str3) {
        this.f9600a = str;
        this.f9601b = str2;
        this.f9602c = str3;
    }

    public static p4 a(String str, String str2, String str3) {
        return new p4(str, str2, str3);
    }

    public String a() {
        return this.f9602c;
    }

    public void a(float f10) {
        this.f9607i = f10;
    }

    public void a(int i10) {
        this.f9606h = i10;
    }

    public void a(o oVar) {
        this.f9605g = oVar;
    }

    public void a(String str) {
        this.f9604f = str;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            this.f9603e.remove(str);
        } else {
            this.f9603e.put(str, str2);
        }
    }

    public String b() {
        return this.f9600a;
    }

    public Map<String, String> c() {
        return new HashMap(this.f9603e);
    }

    public String d() {
        return this.f9604f;
    }

    public String e() {
        return this.f9601b;
    }

    public float f() {
        return this.f9607i;
    }

    public o g() {
        return this.f9605g;
    }

    public x8 h() {
        return this.d;
    }

    public int i() {
        return this.f9606h;
    }
}
