package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int[] d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f3443e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, ConstraintAttribute> f3444a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3445b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, C0021a> f3446c = new HashMap<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    public static class C0021a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f3448b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f3449c = new c();
        public final b d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f3450e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, ConstraintAttribute> f3451f = new HashMap<>();

        public final void a(ConstraintLayout.b bVar) {
            b bVar2 = this.d;
            bVar.d = bVar2.f3465h;
            bVar.f3392e = bVar2.f3467i;
            bVar.f3394f = bVar2.f3469j;
            bVar.f3396g = bVar2.f3471k;
            bVar.f3398h = bVar2.f3472l;
            bVar.f3400i = bVar2.f3473m;
            bVar.f3402j = bVar2.f3474n;
            bVar.f3404k = bVar2.f3475o;
            bVar.f3406l = bVar2.f3476p;
            bVar.f3411p = bVar2.f3477q;
            bVar.f3412q = bVar2.f3478r;
            bVar.f3413r = bVar2.f3479s;
            bVar.f3414s = bVar2.t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.G;
            bVar.x = bVar2.O;
            bVar.f3418y = bVar2.N;
            bVar.f3415u = bVar2.K;
            bVar.f3417w = bVar2.M;
            bVar.f3419z = bVar2.f3480u;
            bVar.A = bVar2.f3481v;
            bVar.f3408m = bVar2.x;
            bVar.f3409n = bVar2.f3483y;
            bVar.f3410o = bVar2.f3484z;
            bVar.B = bVar2.f3482w;
            bVar.P = bVar2.A;
            bVar.Q = bVar2.B;
            bVar.E = bVar2.P;
            bVar.D = bVar2.Q;
            bVar.G = bVar2.S;
            bVar.F = bVar2.R;
            bVar.S = bVar2.f3466h0;
            bVar.T = bVar2.f3468i0;
            bVar.H = bVar2.T;
            bVar.I = bVar2.U;
            bVar.L = bVar2.V;
            bVar.M = bVar2.W;
            bVar.J = bVar2.X;
            bVar.K = bVar2.Y;
            bVar.N = bVar2.Z;
            bVar.O = bVar2.f3454a0;
            bVar.R = bVar2.C;
            bVar.f3390c = bVar2.f3463g;
            bVar.f3386a = bVar2.f3459e;
            bVar.f3388b = bVar2.f3461f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f3457c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.d;
            String str = bVar2.f3464g0;
            if (str != null) {
                bVar.U = str;
            }
            bVar.setMarginStart(bVar2.I);
            bVar.setMarginEnd(bVar2.H);
            bVar.a();
        }

        public final void b(int i10, ConstraintLayout.b bVar) {
            this.f3447a = i10;
            int i11 = bVar.d;
            b bVar2 = this.d;
            bVar2.f3465h = i11;
            bVar2.f3467i = bVar.f3392e;
            bVar2.f3469j = bVar.f3394f;
            bVar2.f3471k = bVar.f3396g;
            bVar2.f3472l = bVar.f3398h;
            bVar2.f3473m = bVar.f3400i;
            bVar2.f3474n = bVar.f3402j;
            bVar2.f3475o = bVar.f3404k;
            bVar2.f3476p = bVar.f3406l;
            bVar2.f3477q = bVar.f3411p;
            bVar2.f3478r = bVar.f3412q;
            bVar2.f3479s = bVar.f3413r;
            bVar2.t = bVar.f3414s;
            bVar2.f3480u = bVar.f3419z;
            bVar2.f3481v = bVar.A;
            bVar2.f3482w = bVar.B;
            bVar2.x = bVar.f3408m;
            bVar2.f3483y = bVar.f3409n;
            bVar2.f3484z = bVar.f3410o;
            bVar2.A = bVar.P;
            bVar2.B = bVar.Q;
            bVar2.C = bVar.R;
            bVar2.f3463g = bVar.f3390c;
            bVar2.f3459e = bVar.f3386a;
            bVar2.f3461f = bVar.f3388b;
            bVar2.f3457c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.P = bVar.E;
            bVar2.Q = bVar.D;
            bVar2.S = bVar.G;
            bVar2.R = bVar.F;
            bVar2.f3466h0 = bVar.S;
            bVar2.f3468i0 = bVar.T;
            bVar2.T = bVar.H;
            bVar2.U = bVar.I;
            bVar2.V = bVar.L;
            bVar2.W = bVar.M;
            bVar2.X = bVar.J;
            bVar2.Y = bVar.K;
            bVar2.Z = bVar.N;
            bVar2.f3454a0 = bVar.O;
            bVar2.f3464g0 = bVar.U;
            bVar2.K = bVar.f3415u;
            bVar2.M = bVar.f3417w;
            bVar2.J = bVar.t;
            bVar2.L = bVar.f3416v;
            bVar2.O = bVar.x;
            bVar2.N = bVar.f3418y;
            bVar2.H = bVar.getMarginEnd();
            bVar2.I = bVar.getMarginStart();
        }

        public final void c(int i10, Constraints.a aVar) {
            b(i10, aVar);
            this.f3448b.d = aVar.f3428m0;
            float f10 = aVar.f3431p0;
            e eVar = this.f3450e;
            eVar.f3498b = f10;
            eVar.f3499c = aVar.q0;
            eVar.d = aVar.r0;
            eVar.f3500e = aVar.f3432s0;
            eVar.f3501f = aVar.f3433t0;
            eVar.f3502g = aVar.u0;
            eVar.f3503h = aVar.f3434v0;
            eVar.f3504i = aVar.f3435w0;
            eVar.f3505j = aVar.f3436x0;
            eVar.f3506k = aVar.f3437y0;
            eVar.f3508m = aVar.f3430o0;
            eVar.f3507l = aVar.f3429n0;
        }

        public final Object clone() {
            C0021a c0021a = new C0021a();
            c0021a.d.a(this.d);
            c0021a.f3449c.a(this.f3449c);
            d dVar = c0021a.f3448b;
            dVar.getClass();
            d dVar2 = this.f3448b;
            dVar.f3492a = dVar2.f3492a;
            dVar.f3493b = dVar2.f3493b;
            dVar.d = dVar2.d;
            dVar.f3495e = dVar2.f3495e;
            dVar.f3494c = dVar2.f3494c;
            c0021a.f3450e.a(this.f3450e);
            c0021a.f3447a = this.f3447a;
            return c0021a;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static final SparseIntArray f3452k0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3457c;
        public int d;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f3460e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f3462f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f3464g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3453a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3455b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3459e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3461f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3463g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3465h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3467i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3469j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3471k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f3472l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3473m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3474n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3475o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3476p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3477q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3478r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3479s = -1;
        public int t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f3480u = 0.5f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f3481v = 0.5f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f3482w = null;
        public int x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f3483y = 0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f3484z = 0.0f;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public int O = -1;
        public float P = -1.0f;
        public float Q = -1.0f;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public int Y = -1;
        public float Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f3454a0 = 1.0f;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f3456b0 = -1;
        public int c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f3458d0 = -1;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f3466h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f3468i0 = false;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f3470j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3452k0 = sparseIntArray;
            sparseIntArray.append(38, 24);
            sparseIntArray.append(39, 25);
            sparseIntArray.append(41, 28);
            sparseIntArray.append(42, 29);
            sparseIntArray.append(47, 35);
            sparseIntArray.append(46, 34);
            sparseIntArray.append(20, 4);
            sparseIntArray.append(19, 3);
            sparseIntArray.append(17, 1);
            sparseIntArray.append(55, 6);
            sparseIntArray.append(56, 7);
            sparseIntArray.append(27, 17);
            sparseIntArray.append(28, 18);
            sparseIntArray.append(29, 19);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(43, 31);
            sparseIntArray.append(44, 32);
            sparseIntArray.append(26, 10);
            sparseIntArray.append(25, 9);
            sparseIntArray.append(59, 13);
            sparseIntArray.append(62, 16);
            sparseIntArray.append(60, 14);
            sparseIntArray.append(57, 11);
            sparseIntArray.append(61, 15);
            sparseIntArray.append(58, 12);
            sparseIntArray.append(50, 38);
            sparseIntArray.append(36, 37);
            sparseIntArray.append(35, 39);
            sparseIntArray.append(49, 40);
            sparseIntArray.append(34, 20);
            sparseIntArray.append(48, 36);
            sparseIntArray.append(24, 5);
            sparseIntArray.append(37, 76);
            sparseIntArray.append(45, 76);
            sparseIntArray.append(40, 76);
            sparseIntArray.append(18, 76);
            sparseIntArray.append(16, 76);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(21, 61);
            sparseIntArray.append(23, 62);
            sparseIntArray.append(22, 63);
            sparseIntArray.append(54, 69);
            sparseIntArray.append(33, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(b bVar) {
            this.f3453a = bVar.f3453a;
            this.f3457c = bVar.f3457c;
            this.f3455b = bVar.f3455b;
            this.d = bVar.d;
            this.f3459e = bVar.f3459e;
            this.f3461f = bVar.f3461f;
            this.f3463g = bVar.f3463g;
            this.f3465h = bVar.f3465h;
            this.f3467i = bVar.f3467i;
            this.f3469j = bVar.f3469j;
            this.f3471k = bVar.f3471k;
            this.f3472l = bVar.f3472l;
            this.f3473m = bVar.f3473m;
            this.f3474n = bVar.f3474n;
            this.f3475o = bVar.f3475o;
            this.f3476p = bVar.f3476p;
            this.f3477q = bVar.f3477q;
            this.f3478r = bVar.f3478r;
            this.f3479s = bVar.f3479s;
            this.t = bVar.t;
            this.f3480u = bVar.f3480u;
            this.f3481v = bVar.f3481v;
            this.f3482w = bVar.f3482w;
            this.x = bVar.x;
            this.f3483y = bVar.f3483y;
            this.f3484z = bVar.f3484z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f3454a0 = bVar.f3454a0;
            this.f3456b0 = bVar.f3456b0;
            this.c0 = bVar.c0;
            this.f3458d0 = bVar.f3458d0;
            this.f3464g0 = bVar.f3464g0;
            int[] iArr = bVar.f3460e0;
            if (iArr != null) {
                this.f3460e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f3460e0 = null;
            }
            this.f3462f0 = bVar.f3462f0;
            this.f3466h0 = bVar.f3466h0;
            this.f3468i0 = bVar.f3468i0;
            this.f3470j0 = bVar.f3470j0;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            StringBuilder sb2;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18515m);
            this.f3455b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseIntArray sparseIntArray = f3452k0;
                int i11 = sparseIntArray.get(index);
                if (i11 == 80) {
                    this.f3466h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3466h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f3476p = a.j(typedArrayObtainStyledAttributes, index, this.f3476p);
                            break;
                        case 2:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            this.f3475o = a.j(typedArrayObtainStyledAttributes, index, this.f3475o);
                            break;
                        case 4:
                            this.f3474n = a.j(typedArrayObtainStyledAttributes, index, this.f3474n);
                            break;
                        case 5:
                            this.f3482w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 7:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            break;
                        case 8:
                            this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 9:
                            this.t = a.j(typedArrayObtainStyledAttributes, index, this.t);
                            break;
                        case 10:
                            this.f3479s = a.j(typedArrayObtainStyledAttributes, index, this.f3479s);
                            break;
                        case 11:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 13:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 14:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 17:
                            this.f3459e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3459e);
                            break;
                        case 18:
                            this.f3461f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3461f);
                            break;
                        case 19:
                            this.f3463g = typedArrayObtainStyledAttributes.getFloat(index, this.f3463g);
                            break;
                        case 20:
                            this.f3480u = typedArrayObtainStyledAttributes.getFloat(index, this.f3480u);
                            break;
                        case 21:
                            this.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.d);
                            break;
                        case 22:
                            this.f3457c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f3457c);
                            break;
                        case 23:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            this.f3465h = a.j(typedArrayObtainStyledAttributes, index, this.f3465h);
                            break;
                        case 25:
                            this.f3467i = a.j(typedArrayObtainStyledAttributes, index, this.f3467i);
                            break;
                        case 26:
                            this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                            break;
                        case 27:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 28:
                            this.f3469j = a.j(typedArrayObtainStyledAttributes, index, this.f3469j);
                            break;
                        case 29:
                            this.f3471k = a.j(typedArrayObtainStyledAttributes, index, this.f3471k);
                            break;
                        case 30:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 31:
                            this.f3477q = a.j(typedArrayObtainStyledAttributes, index, this.f3477q);
                            break;
                        case 32:
                            this.f3478r = a.j(typedArrayObtainStyledAttributes, index, this.f3478r);
                            break;
                        case 33:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 34:
                            this.f3473m = a.j(typedArrayObtainStyledAttributes, index, this.f3473m);
                            break;
                        case 35:
                            this.f3472l = a.j(typedArrayObtainStyledAttributes, index, this.f3472l);
                            break;
                        case 36:
                            this.f3481v = typedArrayObtainStyledAttributes.getFloat(index, this.f3481v);
                            break;
                        case 37:
                            this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case 38:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case 39:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        case 40:
                            this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case 55:
                                    this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case 56:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case 57:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 58:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case 59:
                                    this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.x = a.j(typedArrayObtainStyledAttributes, index, this.x);
                                            break;
                                        case 62:
                                            this.f3483y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3483y);
                                            break;
                                        case 63:
                                            this.f3484z = typedArrayObtainStyledAttributes.getFloat(index, this.f3484z);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 70:
                                                    this.f3454a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.f3456b0 = typedArrayObtainStyledAttributes.getInt(index, this.f3456b0);
                                                    continue;
                                                case 73:
                                                    this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                                    continue;
                                                case 74:
                                                    this.f3462f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.f3470j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3470j0);
                                                    continue;
                                                case 76:
                                                    sb2 = new StringBuilder("unused attribute 0x");
                                                    break;
                                                case 77:
                                                    this.f3464g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    sb2 = new StringBuilder("Unknown attribute 0x");
                                                    break;
                                            }
                                            sb2.append(Integer.toHexString(index));
                                            sb2.append("   ");
                                            sb2.append(sparseIntArray.get(index));
                                            Log.w("ConstraintSet", sb2.toString());
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f3468i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f3468i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final SparseIntArray f3485h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3486a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3487b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3488c = null;
        public int d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3489e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3490f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3491g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3485h = sparseIntArray;
            sparseIntArray.append(2, 1);
            sparseIntArray.append(4, 2);
            sparseIntArray.append(5, 3);
            sparseIntArray.append(1, 4);
            sparseIntArray.append(0, 5);
            sparseIntArray.append(3, 6);
        }

        public final void a(c cVar) {
            this.f3486a = cVar.f3486a;
            this.f3487b = cVar.f3487b;
            this.f3488c = cVar.f3488c;
            this.d = cVar.d;
            this.f3489e = cVar.f3489e;
            this.f3491g = cVar.f3491g;
            this.f3490f = cVar.f3490f;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18517o);
            this.f3486a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f3485h.get(index)) {
                    case 1:
                        this.f3491g = typedArrayObtainStyledAttributes.getFloat(index, this.f3491g);
                        break;
                    case 2:
                        this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
                        break;
                    case 3:
                        this.f3488c = typedArrayObtainStyledAttributes.peekValue(index).type == 3 ? typedArrayObtainStyledAttributes.getString(index) : u3.c.f16439c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f3489e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f3487b = a.j(typedArrayObtainStyledAttributes, index, this.f3487b);
                        break;
                    case 6:
                        this.f3490f = typedArrayObtainStyledAttributes.getFloat(index, this.f3490f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3492a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3493b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3494c = 0;
        public float d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3495e = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18523v);
            this.f3492a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                } else if (index == 0) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f3493b);
                    this.f3493b = i11;
                    this.f3493b = a.d[i11];
                } else if (index == 4) {
                    this.f3494c = typedArrayObtainStyledAttributes.getInt(index, this.f3494c);
                } else if (index == 3) {
                    this.f3495e = typedArrayObtainStyledAttributes.getFloat(index, this.f3495e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final SparseIntArray f3496n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3497a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3498b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3499c = 0.0f;
        public float d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3500e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3501f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3502g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3503h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f3504i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3505j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f3506k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f3507l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f3508m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3496n = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
        }

        public final void a(e eVar) {
            this.f3497a = eVar.f3497a;
            this.f3498b = eVar.f3498b;
            this.f3499c = eVar.f3499c;
            this.d = eVar.d;
            this.f3500e = eVar.f3500e;
            this.f3501f = eVar.f3501f;
            this.f3502g = eVar.f3502g;
            this.f3503h = eVar.f3503h;
            this.f3504i = eVar.f3504i;
            this.f3505j = eVar.f3505j;
            this.f3506k = eVar.f3506k;
            this.f3507l = eVar.f3507l;
            this.f3508m = eVar.f3508m;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18525y);
            this.f3497a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f3496n.get(index)) {
                    case 1:
                        this.f3498b = typedArrayObtainStyledAttributes.getFloat(index, this.f3498b);
                        break;
                    case 2:
                        this.f3499c = typedArrayObtainStyledAttributes.getFloat(index, this.f3499c);
                        break;
                    case 3:
                        this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                        break;
                    case 4:
                        this.f3500e = typedArrayObtainStyledAttributes.getFloat(index, this.f3500e);
                        break;
                    case 5:
                        this.f3501f = typedArrayObtainStyledAttributes.getFloat(index, this.f3501f);
                        break;
                    case 6:
                        this.f3502g = typedArrayObtainStyledAttributes.getDimension(index, this.f3502g);
                        break;
                    case 7:
                        this.f3503h = typedArrayObtainStyledAttributes.getDimension(index, this.f3503h);
                        break;
                    case 8:
                        this.f3504i = typedArrayObtainStyledAttributes.getDimension(index, this.f3504i);
                        break;
                    case 9:
                        this.f3505j = typedArrayObtainStyledAttributes.getDimension(index, this.f3505j);
                        break;
                    case 10:
                        this.f3506k = typedArrayObtainStyledAttributes.getDimension(index, this.f3506k);
                        break;
                    case 11:
                        this.f3507l = true;
                        this.f3508m = typedArrayObtainStyledAttributes.getDimension(index, this.f3508m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3443e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(106, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(107, 67);
        sparseIntArray.append(103, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(102, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(104, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] e(Barrier barrier, String str) {
        int iIntValue;
        HashMap<String, Integer> map;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            Integer num = null;
            try {
                iIntValue = z3.c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, FacebookMediationAdapter.KEY_ID, context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.f3382m) != null && map.containsKey(strTrim)) {
                    num = constraintLayout.f3382m.get(strTrim);
                }
                if (num != null && (num instanceof Integer)) {
                    iIntValue = num.intValue();
                }
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    public static C0021a f(Context context, AttributeSet attributeSet) {
        StringBuilder sb2;
        C0021a c0021a = new C0021a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18505b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            d dVar = c0021a.f3448b;
            c cVar = c0021a.f3449c;
            e eVar = c0021a.f3450e;
            b bVar = c0021a.d;
            if (index != 1 && 23 != index && 24 != index) {
                cVar.f3486a = true;
                bVar.f3455b = true;
                dVar.f3492a = true;
                eVar.f3497a = true;
            }
            SparseIntArray sparseIntArray = f3443e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    bVar.f3476p = j(typedArrayObtainStyledAttributes, index, bVar.f3476p);
                    continue;
                    break;
                case 2:
                    bVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.G);
                    continue;
                    break;
                case 3:
                    bVar.f3475o = j(typedArrayObtainStyledAttributes, index, bVar.f3475o);
                    continue;
                    break;
                case 4:
                    bVar.f3474n = j(typedArrayObtainStyledAttributes, index, bVar.f3474n);
                    continue;
                    break;
                case 5:
                    bVar.f3482w = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 6:
                    bVar.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.A);
                    continue;
                    break;
                case 7:
                    bVar.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.B);
                    continue;
                    break;
                case 8:
                    bVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.H);
                    continue;
                    break;
                case 9:
                    bVar.t = j(typedArrayObtainStyledAttributes, index, bVar.t);
                    continue;
                    break;
                case 10:
                    bVar.f3479s = j(typedArrayObtainStyledAttributes, index, bVar.f3479s);
                    continue;
                    break;
                case 11:
                    bVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.M);
                    continue;
                    break;
                case 12:
                    bVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.N);
                    continue;
                    break;
                case 13:
                    bVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.J);
                    continue;
                    break;
                case 14:
                    bVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.L);
                    continue;
                    break;
                case 15:
                    bVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.O);
                    continue;
                    break;
                case 16:
                    bVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.K);
                    continue;
                    break;
                case 17:
                    bVar.f3459e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f3459e);
                    continue;
                    break;
                case 18:
                    bVar.f3461f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f3461f);
                    continue;
                    break;
                case 19:
                    bVar.f3463g = typedArrayObtainStyledAttributes.getFloat(index, bVar.f3463g);
                    continue;
                    break;
                case 20:
                    bVar.f3480u = typedArrayObtainStyledAttributes.getFloat(index, bVar.f3480u);
                    continue;
                    break;
                case 21:
                    bVar.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.d);
                    continue;
                    break;
                case 22:
                    dVar.f3493b = d[typedArrayObtainStyledAttributes.getInt(index, dVar.f3493b)];
                    continue;
                    break;
                case 23:
                    bVar.f3457c = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f3457c);
                    continue;
                    break;
                case 24:
                    bVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.D);
                    continue;
                    break;
                case 25:
                    bVar.f3465h = j(typedArrayObtainStyledAttributes, index, bVar.f3465h);
                    continue;
                    break;
                case 26:
                    bVar.f3467i = j(typedArrayObtainStyledAttributes, index, bVar.f3467i);
                    continue;
                    break;
                case 27:
                    bVar.C = typedArrayObtainStyledAttributes.getInt(index, bVar.C);
                    continue;
                    break;
                case 28:
                    bVar.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.E);
                    continue;
                    break;
                case 29:
                    bVar.f3469j = j(typedArrayObtainStyledAttributes, index, bVar.f3469j);
                    continue;
                    break;
                case 30:
                    bVar.f3471k = j(typedArrayObtainStyledAttributes, index, bVar.f3471k);
                    continue;
                    break;
                case 31:
                    bVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.I);
                    continue;
                    break;
                case 32:
                    bVar.f3477q = j(typedArrayObtainStyledAttributes, index, bVar.f3477q);
                    continue;
                    break;
                case 33:
                    bVar.f3478r = j(typedArrayObtainStyledAttributes, index, bVar.f3478r);
                    continue;
                    break;
                case 34:
                    bVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.F);
                    continue;
                    break;
                case 35:
                    bVar.f3473m = j(typedArrayObtainStyledAttributes, index, bVar.f3473m);
                    continue;
                    break;
                case 36:
                    bVar.f3472l = j(typedArrayObtainStyledAttributes, index, bVar.f3472l);
                    continue;
                    break;
                case 37:
                    bVar.f3481v = typedArrayObtainStyledAttributes.getFloat(index, bVar.f3481v);
                    continue;
                    break;
                case 38:
                    c0021a.f3447a = typedArrayObtainStyledAttributes.getResourceId(index, c0021a.f3447a);
                    continue;
                    break;
                case 39:
                    bVar.Q = typedArrayObtainStyledAttributes.getFloat(index, bVar.Q);
                    continue;
                    break;
                case 40:
                    bVar.P = typedArrayObtainStyledAttributes.getFloat(index, bVar.P);
                    continue;
                    break;
                case 41:
                    bVar.R = typedArrayObtainStyledAttributes.getInt(index, bVar.R);
                    continue;
                    break;
                case 42:
                    bVar.S = typedArrayObtainStyledAttributes.getInt(index, bVar.S);
                    continue;
                    break;
                case 43:
                    dVar.d = typedArrayObtainStyledAttributes.getFloat(index, dVar.d);
                    continue;
                    break;
                case 44:
                    eVar.f3507l = true;
                    eVar.f3508m = typedArrayObtainStyledAttributes.getDimension(index, eVar.f3508m);
                    continue;
                    break;
                case 45:
                    eVar.f3499c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f3499c);
                    continue;
                    break;
                case 46:
                    eVar.d = typedArrayObtainStyledAttributes.getFloat(index, eVar.d);
                    continue;
                    break;
                case 47:
                    eVar.f3500e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f3500e);
                    continue;
                    break;
                case 48:
                    eVar.f3501f = typedArrayObtainStyledAttributes.getFloat(index, eVar.f3501f);
                    continue;
                    break;
                case 49:
                    eVar.f3502g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f3502g);
                    continue;
                    break;
                case 50:
                    eVar.f3503h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f3503h);
                    continue;
                    break;
                case 51:
                    eVar.f3504i = typedArrayObtainStyledAttributes.getDimension(index, eVar.f3504i);
                    continue;
                    break;
                case 52:
                    eVar.f3505j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f3505j);
                    continue;
                    break;
                case 53:
                    eVar.f3506k = typedArrayObtainStyledAttributes.getDimension(index, eVar.f3506k);
                    continue;
                    break;
                case 54:
                    bVar.T = typedArrayObtainStyledAttributes.getInt(index, bVar.T);
                    continue;
                    break;
                case 55:
                    bVar.U = typedArrayObtainStyledAttributes.getInt(index, bVar.U);
                    continue;
                    break;
                case 56:
                    bVar.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.V);
                    continue;
                    break;
                case 57:
                    bVar.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.W);
                    continue;
                    break;
                case 58:
                    bVar.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.X);
                    continue;
                    break;
                case 59:
                    bVar.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.Y);
                    continue;
                    break;
                case 60:
                    eVar.f3498b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f3498b);
                    continue;
                    break;
                case 61:
                    bVar.x = j(typedArrayObtainStyledAttributes, index, bVar.x);
                    continue;
                    break;
                case 62:
                    bVar.f3483y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f3483y);
                    continue;
                    break;
                case 63:
                    bVar.f3484z = typedArrayObtainStyledAttributes.getFloat(index, bVar.f3484z);
                    continue;
                    break;
                case 64:
                    cVar.f3487b = j(typedArrayObtainStyledAttributes, index, cVar.f3487b);
                    continue;
                    break;
                case 65:
                    cVar.f3488c = typedArrayObtainStyledAttributes.peekValue(index).type == 3 ? typedArrayObtainStyledAttributes.getString(index) : u3.c.f16439c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    continue;
                    break;
                case 66:
                    cVar.f3489e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    continue;
                    break;
                case 67:
                    cVar.f3491g = typedArrayObtainStyledAttributes.getFloat(index, cVar.f3491g);
                    continue;
                    break;
                case 68:
                    dVar.f3495e = typedArrayObtainStyledAttributes.getFloat(index, dVar.f3495e);
                    continue;
                    break;
                case 69:
                    bVar.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    continue;
                    break;
                case 70:
                    bVar.f3454a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    continue;
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                    break;
                case 72:
                    bVar.f3456b0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f3456b0);
                    continue;
                    break;
                case 73:
                    bVar.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.c0);
                    continue;
                    break;
                case 74:
                    bVar.f3462f0 = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 75:
                    bVar.f3470j0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f3470j0);
                    continue;
                    break;
                case 76:
                    cVar.d = typedArrayObtainStyledAttributes.getInt(index, cVar.d);
                    continue;
                    break;
                case 77:
                    bVar.f3464g0 = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 78:
                    dVar.f3494c = typedArrayObtainStyledAttributes.getInt(index, dVar.f3494c);
                    continue;
                    break;
                case 79:
                    cVar.f3490f = typedArrayObtainStyledAttributes.getFloat(index, cVar.f3490f);
                    continue;
                    break;
                case 80:
                    bVar.f3466h0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f3466h0);
                    continue;
                    break;
                case 81:
                    bVar.f3468i0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f3468i0);
                    continue;
                    break;
                case 82:
                    sb2 = new StringBuilder("unused attribute 0x");
                    break;
                default:
                    sb2 = new StringBuilder("Unknown attribute 0x");
                    break;
            }
            sb2.append(Integer.toHexString(index));
            sb2.append("   ");
            sb2.append(sparseIntArray.get(index));
            Log.w("ConstraintSet", sb2.toString());
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0021a;
    }

    public static int j(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    public final void a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            HashMap<Integer, C0021a> map = this.f3446c;
            if (!map.containsKey(Integer.valueOf(id2))) {
                Log.v("ConstraintSet", "id unknown " + v3.a.c(childAt));
            } else {
                if (this.f3445b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id2))) {
                    ConstraintAttribute.f(childAt, map.get(Integer.valueOf(id2)).f3451f);
                }
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, C0021a> map = this.f3446c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + v3.a.c(childAt));
            } else {
                if (this.f3445b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (map.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        C0021a c0021a = map.get(Integer.valueOf(id2));
                        if (childAt instanceof Barrier) {
                            c0021a.d.f3458d0 = 1;
                        }
                        int i11 = c0021a.d.f3458d0;
                        if (i11 != -1 && i11 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            b bVar = c0021a.d;
                            barrier.setType(bVar.f3456b0);
                            barrier.setMargin(bVar.c0);
                            barrier.setAllowsGoneWidget(bVar.f3470j0);
                            int[] iArr = bVar.f3460e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f3462f0;
                                if (str != null) {
                                    int[] iArrE = e(barrier, str);
                                    bVar.f3460e0 = iArrE;
                                    barrier.setReferencedIds(iArrE);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        c0021a.a(bVar2);
                        ConstraintAttribute.f(childAt, c0021a.f3451f);
                        childAt.setLayoutParams(bVar2);
                        d dVar = c0021a.f3448b;
                        if (dVar.f3494c == 0) {
                            childAt.setVisibility(dVar.f3493b);
                        }
                        childAt.setAlpha(dVar.d);
                        e eVar = c0021a.f3450e;
                        childAt.setRotation(eVar.f3498b);
                        childAt.setRotationX(eVar.f3499c);
                        childAt.setRotationY(eVar.d);
                        childAt.setScaleX(eVar.f3500e);
                        childAt.setScaleY(eVar.f3501f);
                        if (!Float.isNaN(eVar.f3502g)) {
                            childAt.setPivotX(eVar.f3502g);
                        }
                        if (!Float.isNaN(eVar.f3503h)) {
                            childAt.setPivotY(eVar.f3503h);
                        }
                        childAt.setTranslationX(eVar.f3504i);
                        childAt.setTranslationY(eVar.f3505j);
                        childAt.setTranslationZ(eVar.f3506k);
                        if (eVar.f3507l) {
                            childAt.setElevation(eVar.f3508m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            C0021a c0021a2 = map.get(num);
            b bVar3 = c0021a2.d;
            int i12 = bVar3.f3458d0;
            if (i12 != -1 && i12 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = bVar3.f3460e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f3462f0;
                    if (str2 != null) {
                        int[] iArrE2 = e(barrier2, str2);
                        bVar3.f3460e0 = iArrE2;
                        barrier2.setReferencedIds(iArrE2);
                    }
                }
                barrier2.setType(bVar3.f3456b0);
                barrier2.setMargin(bVar3.c0);
                int i13 = ConstraintLayout.f3370p;
                ConstraintLayout.b bVar4 = new ConstraintLayout.b(-2, -2);
                barrier2.p();
                c0021a2.a(bVar4);
                constraintLayout.addView(barrier2, bVar4);
            }
            if (bVar3.f3453a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                int i14 = ConstraintLayout.f3370p;
                ConstraintLayout.b bVar5 = new ConstraintLayout.b(-2, -2);
                c0021a2.a(bVar5);
                constraintLayout.addView(guideline, bVar5);
            }
        }
    }

    public final void d(Context context, int i10) {
        ConstraintAttribute constraintAttribute;
        a aVar = this;
        ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null);
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, C0021a> map = aVar.f3446c;
        map.clear();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = constraintLayout.getChildAt(i11);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (aVar.f3445b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new C0021a());
            }
            C0021a c0021a = map.get(Integer.valueOf(id2));
            HashMap<String, ConstraintAttribute> map2 = aVar.f3444a;
            HashMap<String, ConstraintAttribute> map3 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                ConstraintAttribute constraintAttribute2 = map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        constraintAttribute = new ConstraintAttribute(constraintAttribute2, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                    } else {
                        constraintAttribute = new ConstraintAttribute(constraintAttribute2, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0]));
                    }
                    try {
                        map3.put(str, constraintAttribute);
                    } catch (IllegalAccessException e4) {
                        e = e4;
                        e.printStackTrace();
                    } catch (NoSuchMethodException e10) {
                        e = e10;
                        e.printStackTrace();
                    } catch (InvocationTargetException e11) {
                        e = e11;
                        e.printStackTrace();
                    }
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e12) {
                    e = e12;
                    constraintLayout = constraintLayout;
                }
                constraintLayout = constraintLayout;
            }
            ConstraintLayout constraintLayout2 = constraintLayout;
            c0021a.f3451f = map3;
            c0021a.b(id2, bVar);
            int visibility = childAt.getVisibility();
            d dVar = c0021a.f3448b;
            dVar.f3493b = visibility;
            dVar.d = childAt.getAlpha();
            float rotation = childAt.getRotation();
            e eVar = c0021a.f3450e;
            eVar.f3498b = rotation;
            eVar.f3499c = childAt.getRotationX();
            eVar.d = childAt.getRotationY();
            eVar.f3500e = childAt.getScaleX();
            eVar.f3501f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                eVar.f3502g = pivotX;
                eVar.f3503h = pivotY;
            }
            eVar.f3504i = childAt.getTranslationX();
            eVar.f3505j = childAt.getTranslationY();
            eVar.f3506k = childAt.getTranslationZ();
            if (eVar.f3507l) {
                eVar.f3508m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                boolean z10 = barrier.f3355j.f3212k0;
                b bVar2 = c0021a.d;
                bVar2.f3470j0 = z10;
                bVar2.f3460e0 = barrier.getReferencedIds();
                bVar2.f3456b0 = barrier.getType();
                bVar2.c0 = barrier.getMargin();
            }
            i11++;
            aVar = this;
            constraintLayout = constraintLayout2;
        }
    }

    public final C0021a g(int i10) {
        HashMap<Integer, C0021a> map = this.f3446c;
        if (!map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(i10), new C0021a());
        }
        return map.get(Integer.valueOf(i10));
    }

    public final void h(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0021a c0021aF = f(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0021aF.d.f3453a = true;
                    }
                    this.f3446c.put(Integer.valueOf(c0021aF.f3447a), c0021aF);
                }
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    public final void i(Context context, XmlResourceParser xmlResourceParser) {
        C0021a c0021aF;
        try {
            int eventType = xmlResourceParser.getEventType();
            C0021a c0021a = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlResourceParser.getName()) {
                            case "Constraint":
                                c0021aF = f(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            case "Guideline":
                                c0021aF = f(context, Xml.asAttributeSet(xmlResourceParser));
                                b bVar = c0021aF.d;
                                bVar.f3453a = true;
                                bVar.f3455b = true;
                                break;
                            case "Barrier":
                                c0021aF = f(context, Xml.asAttributeSet(xmlResourceParser));
                                c0021aF.d.f3458d0 = 1;
                                break;
                            case "PropertySet":
                                if (c0021a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                c0021a.f3448b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                continue;
                                break;
                                break;
                            case "Transform":
                                if (c0021a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                c0021a.f3450e.b(context, Xml.asAttributeSet(xmlResourceParser));
                                continue;
                                break;
                                break;
                            case "Layout":
                                if (c0021a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                c0021a.d.b(context, Xml.asAttributeSet(xmlResourceParser));
                                continue;
                                break;
                                break;
                            case "Motion":
                                if (c0021a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                c0021a.f3449c.b(context, Xml.asAttributeSet(xmlResourceParser));
                                continue;
                                break;
                                break;
                            case "CustomAttribute":
                                if (c0021a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                ConstraintAttribute.e(context, xmlResourceParser, c0021a.f3451f);
                                continue;
                                break;
                                break;
                            default:
                                continue;
                                break;
                        }
                        c0021a = c0021aF;
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlResourceParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.f3446c.put(Integer.valueOf(c0021a.f3447a), c0021a);
                            c0021a = null;
                        }
                    }
                } else {
                    xmlResourceParser.getName();
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }
}
