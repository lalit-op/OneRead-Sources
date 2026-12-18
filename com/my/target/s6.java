package com.my.target;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<g9> f9818c = new ArrayList();

    public s6(String str, String str2) {
        this.f9817b = str;
        this.f9816a = str2;
    }

    public static s6 a(String str, String str2) {
        return new s6(str, str2);
    }
}
