package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import c6.k;
import e6.q;
import i6.d;
import j6.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ShapeStroke implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.b f5236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<i6.b> f5237c;
    public final i6.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f5238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i6.b f5239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LineCapType f5240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LineJoinType f5241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f5242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5243j;

    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i10 = a.f5246a[ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i10 = a.f5247b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5247b;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            f5247b = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5247b[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5247b[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            f5246a = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5246a[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5246a[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ShapeStroke(String str, i6.b bVar, ArrayList arrayList, i6.a aVar, d dVar, i6.b bVar2, LineCapType lineCapType, LineJoinType lineJoinType, float f10, boolean z10) {
        this.f5235a = str;
        this.f5236b = bVar;
        this.f5237c = arrayList;
        this.d = aVar;
        this.f5238e = dVar;
        this.f5239f = bVar2;
        this.f5240g = lineCapType;
        this.f5241h = lineJoinType;
        this.f5242i = f10;
        this.f5243j = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new q(kVar, aVar, this);
    }
}
