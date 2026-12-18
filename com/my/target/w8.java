package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10007c = true;

    public w8(String str, String str2) {
        this.f10005a = str;
        this.f10006b = str2;
    }

    public static w8 a(String str, String str2) {
        return new w8(str, str2);
    }

    public String a() {
        return this.f10005a;
    }

    public void a(boolean z10) {
        this.f10007c = z10;
    }

    public String b() {
        return this.f10006b;
    }

    public boolean c() {
        return this.f10007c;
    }
}
