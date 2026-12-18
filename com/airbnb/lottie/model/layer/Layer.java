package com.airbnb.lottie.model.layer;

import c6.e;
import com.airbnb.lottie.model.content.Mask;
import i6.c;
import i6.h;
import i6.i;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Layer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<j6.b> f5265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5267c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayerType f5268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Mask> f5271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f5272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f5276m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f5277n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5278o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5279p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f5280q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final h f5281r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i6.b f5282s;
    public final List<n6.a<Float>> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final MatteType f5283u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f5284v;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List<j6.b> list, e eVar, String str, long j10, LayerType layerType, long j11, String str2, List<Mask> list2, i iVar, int i10, int i11, int i12, float f10, float f11, int i13, int i14, c cVar, h hVar, List<n6.a<Float>> list3, MatteType matteType, i6.b bVar, boolean z10) {
        this.f5265a = list;
        this.f5266b = eVar;
        this.f5267c = str;
        this.d = j10;
        this.f5268e = layerType;
        this.f5269f = j11;
        this.f5270g = str2;
        this.f5271h = list2;
        this.f5272i = iVar;
        this.f5273j = i10;
        this.f5274k = i11;
        this.f5275l = i12;
        this.f5276m = f10;
        this.f5277n = f11;
        this.f5278o = i13;
        this.f5279p = i14;
        this.f5280q = cVar;
        this.f5281r = hVar;
        this.t = list3;
        this.f5283u = matteType;
        this.f5282s = bVar;
        this.f5284v = z10;
    }

    public final String a(String str) {
        int i10;
        StringBuilder sbH = a.a.h(str);
        sbH.append(this.f5267c);
        sbH.append("\n");
        long j10 = this.f5269f;
        e eVar = this.f5266b;
        Layer layerD = eVar.d(j10);
        if (layerD != null) {
            String str2 = "\t\tParents: ";
            while (true) {
                sbH.append(str2);
                sbH.append(layerD.f5267c);
                layerD = eVar.d(layerD.f5269f);
                if (layerD == null) {
                    break;
                }
                str2 = "->";
            }
            sbH.append(str);
            sbH.append("\n");
        }
        List<Mask> list = this.f5271h;
        if (!list.isEmpty()) {
            sbH.append(str);
            sbH.append("\tMasks: ");
            sbH.append(list.size());
            sbH.append("\n");
        }
        int i11 = this.f5273j;
        if (i11 != 0 && (i10 = this.f5274k) != 0) {
            sbH.append(str);
            sbH.append("\tBackground: ");
            sbH.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(this.f5275l)));
        }
        List<j6.b> list2 = this.f5265a;
        if (!list2.isEmpty()) {
            sbH.append(str);
            sbH.append("\tShapes:\n");
            for (j6.b bVar : list2) {
                sbH.append(str);
                sbH.append("\t\t");
                sbH.append(bVar);
                sbH.append("\n");
            }
        }
        return sbH.toString();
    }

    public final String toString() {
        return a("");
    }
}
