package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, Object> f5358a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f5359a = new HashMap();
    }

    public h(a aVar) {
        this.f5358a = Collections.unmodifiableMap(new HashMap(aVar.f5359a));
    }
}
