package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ContextWrapper {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f5349j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7.b f5350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Registry f5351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.a f5352c;
    public final List<s7.c<Object>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<Class<?>, k<?, ?>> f5353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.e f5354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f5355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s7.d f5357i;

    public g(Context context, d7.b bVar, Registry registry, c cVar, t3.b bVar2, List list, com.bumptech.glide.load.engine.e eVar, h hVar, int i10) {
        super(context.getApplicationContext());
        this.f5350a = bVar;
        this.f5351b = registry;
        this.f5352c = cVar;
        this.d = list;
        this.f5353e = bVar2;
        this.f5354f = eVar;
        this.f5355g = hVar;
        this.f5356h = i10;
    }
}
