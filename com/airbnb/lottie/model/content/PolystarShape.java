package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import c6.k;
import e6.m;
import i6.j;
import j6.b;

/* JADX INFO: loaded from: classes.dex */
public final class PolystarShape implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f5226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.b f5227c;
    public final j<PointF, PointF> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i6.b f5228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i6.b f5229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i6.b f5230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i6.b f5231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i6.b f5232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5233j;

    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i10) {
            this.value = i10;
        }

        public static Type forValue(int i10) {
            for (Type type : values()) {
                if (type.value == i10) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, i6.b bVar, j<PointF, PointF> jVar, i6.b bVar2, i6.b bVar3, i6.b bVar4, i6.b bVar5, i6.b bVar6, boolean z10) {
        this.f5225a = str;
        this.f5226b = type;
        this.f5227c = bVar;
        this.d = jVar;
        this.f5228e = bVar2;
        this.f5229f = bVar3;
        this.f5230g = bVar4;
        this.f5231h = bVar5;
        this.f5232i = bVar6;
        this.f5233j = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new m(kVar, aVar, this);
    }
}
