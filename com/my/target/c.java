package com.my.target;

import com.my.target.common.models.ImageData;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageData f8832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<a> f8834c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8837c;
        public final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f8838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f8839f;

        public a(String str, String str2, String str3, String str4, String str5, boolean z10) {
            this.f8835a = str;
            this.f8836b = str2;
            this.f8837c = str3;
            this.d = str4;
            this.f8838e = str5;
            this.f8839f = z10;
        }

        public static a a(String str, String str2, String str3, String str4, String str5, boolean z10) {
            return new a(str, str2, str3, str4, str5, z10);
        }
    }

    public c(ImageData imageData, String str) {
        this.f8832a = imageData;
        this.f8833b = str;
    }

    public static c a(ImageData imageData, String str) {
        return new c(imageData, str);
    }

    public List<a> a() {
        return this.f8834c;
    }

    public void a(List<a> list) {
        this.f8834c = list;
    }

    public String b() {
        return this.f8833b;
    }

    public ImageData c() {
        return this.f8832a;
    }
}
