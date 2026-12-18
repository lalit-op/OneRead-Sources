package com.airbnb.lottie.model.content;

import c6.k;
import e6.h;
import i6.c;
import i6.d;
import i6.e;
import j6.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GradientType f5254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f5255c;
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f5256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f5257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i6.b f5258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke.LineCapType f5259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeStroke.LineJoinType f5260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<i6.b> f5262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i6.b f5263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5264m;

    public a(String str, GradientType gradientType, c cVar, d dVar, e eVar, e eVar2, i6.b bVar, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f10, ArrayList arrayList, i6.b bVar2, boolean z10) {
        this.f5253a = str;
        this.f5254b = gradientType;
        this.f5255c = cVar;
        this.d = dVar;
        this.f5256e = eVar;
        this.f5257f = eVar2;
        this.f5258g = bVar;
        this.f5259h = lineCapType;
        this.f5260i = lineJoinType;
        this.f5261j = f10;
        this.f5262k = arrayList;
        this.f5263l = bVar2;
        this.f5264m = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new h(kVar, aVar, this);
    }
}
