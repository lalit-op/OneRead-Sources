package com.my.target;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
public class c8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseIntArray f8923a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8902c = a();
    public static final int d = a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8903e = a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8904f = a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f8905g = a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f8906h = a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f8907i = a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f8908j = a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f8909k = a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f8910l = a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f8911m = a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f8912n = a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f8913o = a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f8914p = a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f8915q = a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f8916r = a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f8917s = a();
    public static final int t = a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f8918u = a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f8919v = a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f8920w = a();
    public static final int x = a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f8921y = a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f8922z = a();
    public static final int A = a();
    public static final int B = a();
    public static final int C = a();
    public static final int D = a();
    public static final int E = a();
    public static final int F = a();
    public static final int G = a();
    public static final int H = a();
    public static final int I = a();
    public static final int J = a();
    public static final int K = a();
    public static final int L = a();
    public static final int M = a();
    public static final int N = a();
    public static final int O = a();
    public static final int P = a();
    public static final int Q = a();
    public static final int R = a();
    public static final int S = a();
    public static final int T = a();
    public static final int U = a();
    public static final int V = a();
    public static final int W = a();
    public static final int X = a();
    public static int Y = 0;

    public c8(Context context) {
        int i10;
        float f10;
        d9 d9VarE = d9.e(context);
        DisplayMetrics displayMetricsA = d9.a(context);
        int i11 = displayMetricsA.heightPixels;
        if (i11 <= 0 || (i10 = displayMetricsA.widthPixels) <= 0) {
            this.f8924b = 1.0f;
            a(d9VarE);
            return;
        }
        float f11 = displayMetricsA.density;
        float fMin = Math.min(i10 / f11, i11 / f11);
        if (fMin < 720.0f) {
            if (fMin >= 600.0f) {
                f10 = 1.2f;
            } else {
                this.f8924b = 1.0f;
            }
            a(d9VarE);
        }
        f10 = 2.0f;
        this.f8924b = f10;
        a(d9VarE);
    }

    public static int a() {
        int i10 = Y;
        Y = i10 + 1;
        return i10;
    }

    public static c8 a(Context context) {
        return new c8(context);
    }

    public int a(int i10) {
        return this.f8923a.get(i10);
    }

    public final void a(int i10, int i11) {
        this.f8923a.put(i10, (int) (i11 * this.f8924b));
    }

    public final void a(d9 d9Var) {
        a(f8902c, d9Var.b(200));
        a(d, d9Var.b(1));
        a(f8903e, d9Var.b(4));
        a(f8904f, 1);
        a(f8905g, 18);
        a(f8906h, d9Var.b(16));
        a(f8907i, d9Var.b(8));
        a(f8908j, d9Var.b(6));
        a(f8909k, d9Var.b(2));
        a(f8910l, d9Var.b(48));
        a(f8911m, d9Var.b(6));
        a(f8912n, d9Var.b(6));
        a(f8913o, d9Var.b(14));
        a(f8914p, d9Var.b(20));
        a(f8915q, d9Var.b(27));
        a(f8916r, 22);
        a(f8917s, 2);
        a(t, 16);
        a(f8918u, 3);
        a(f8919v, 16);
        a(f8920w, d9Var.b(6));
        a(x, d9Var.b(2));
        a(f8921y, 1);
        a(f8922z, d9Var.b(3));
        a(B, 16);
        a(W, 14);
        a(A, 1);
        a(C, 2);
        a(D, 2);
        a(E, d9Var.b(32));
        a(F, d9Var.b(16));
        a(H, d9Var.b(2));
        a(I, 16);
        a(K, 16);
        a(L, 2);
        a(M, 14);
        a(J, 22);
        a(P, 16);
        a(Q, 16);
        a(N, d9Var.b(4));
        a(O, d9Var.b(8));
        a(R, d9Var.b(100));
        a(S, d9Var.b(32));
        a(T, d9Var.b(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE));
        a(U, d9Var.b(ShapeTypes.FLOW_CHART_MAGNETIC_DRUM));
        a(G, d9Var.b(24));
        a(V, d9Var.b(10));
        a(X, d9Var.b(40));
    }
}
