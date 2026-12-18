package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8872b;

    public c5() {
        this.f8871a = -1;
        this.f8872b = "none";
    }

    public c5(String str, int i10) {
        this.f8872b = str;
        this.f8871a = i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static c5 a(String str) {
        str.getClass();
        int i10 = 1;
        switch (str) {
            case "none":
                i10 = -1;
                break;
            case "portrait":
                break;
            case "landscape":
                i10 = 0;
                break;
            default:
                return null;
        }
        return new c5(str, i10);
    }

    public static c5 b() {
        return new c5();
    }

    public int a() {
        return this.f8871a;
    }

    public String toString() {
        return this.f8872b;
    }
}
