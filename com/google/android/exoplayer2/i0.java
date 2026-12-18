package com.google.android.exoplayer2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f6155a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f6156b = "goog.exo.core";

    public static synchronized void a(String str) {
        if (f6155a.add(str)) {
            String str2 = f6156b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(str);
            f6156b = sb2.toString();
        }
    }
}
