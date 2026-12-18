package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Account f7259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Scope> f7260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<Scope> f7261c;

    @Nullable
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xb.a f7264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f7265h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Account f7266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public t3.d<Scope> f7267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f7268c;
        public String d;
    }

    public c(@Nullable Account account, t3.d dVar, String str, String str2) {
        xb.a aVar = xb.a.f18770b;
        this.f7259a = account;
        Set<Scope> setEmptySet = dVar == null ? Collections.emptySet() : Collections.unmodifiableSet(dVar);
        this.f7260b = setEmptySet;
        Map mapEmptyMap = Collections.emptyMap();
        this.d = null;
        this.f7262e = str;
        this.f7263f = str2;
        this.f7264g = aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = mapEmptyMap.values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).getClass();
            hashSet.addAll(null);
        }
        this.f7261c = Collections.unmodifiableSet(hashSet);
    }
}
