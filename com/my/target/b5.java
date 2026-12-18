package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8818b;

    public b5(String str, String str2) {
        str.getClass();
        switch (str) {
            case "vpaidInit":
            case "close":
            case "setOrientationProperties":
            case "setResizeProperties":
            case "vpaidEvent":
            case "playheadEvent":
                this.f8817a = false;
                break;
            case "playVideo":
            case "expand":
                this.f8817a = "inline".equals(str2);
                break;
            case "resize":
            case "createCalendarEvent":
            case "open":
            case "storePicture":
                this.f8817a = true;
                break;
            default:
                this.f8817a = false;
                str = "";
                break;
        }
        this.f8818b = str;
    }

    public String toString() {
        return this.f8818b;
    }
}
