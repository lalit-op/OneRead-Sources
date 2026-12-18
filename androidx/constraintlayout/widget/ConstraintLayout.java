package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import y3.e;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f3370p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<View> f3371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<ConstraintHelper> f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f3373c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.constraintlayout.widget.a f3379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public z3.a f3380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap<String, Integer> f3382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray<ConstraintWidget> f3383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f3384o;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3385a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            f3385a = iArr;
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3385a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3385a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3385a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public final int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public String U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3386a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f3387a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3388b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f3389b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3390c;
        public int c0;
        public int d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f3391d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3392e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f3393e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3394f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f3395f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3396g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f3397g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3398h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public float f3399h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3400i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f3401i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3402j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f3403j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3404k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public float f3405k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f3406l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public ConstraintWidget f3407l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3408m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3409n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f3410o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3411p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3412q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3413r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3414s;
        public final int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f3415u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f3416v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3417w;
        public int x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f3418y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f3419z;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f3420a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f3420a = sparseIntArray;
                sparseIntArray.append(63, 8);
                sparseIntArray.append(64, 9);
                sparseIntArray.append(66, 10);
                sparseIntArray.append(67, 11);
                sparseIntArray.append(73, 12);
                sparseIntArray.append(72, 13);
                sparseIntArray.append(45, 14);
                sparseIntArray.append(44, 15);
                sparseIntArray.append(42, 16);
                sparseIntArray.append(46, 2);
                sparseIntArray.append(48, 3);
                sparseIntArray.append(47, 4);
                sparseIntArray.append(81, 49);
                sparseIntArray.append(82, 50);
                sparseIntArray.append(52, 5);
                sparseIntArray.append(53, 6);
                sparseIntArray.append(54, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(68, 17);
                sparseIntArray.append(69, 18);
                sparseIntArray.append(51, 19);
                sparseIntArray.append(50, 20);
                sparseIntArray.append(85, 21);
                sparseIntArray.append(88, 22);
                sparseIntArray.append(86, 23);
                sparseIntArray.append(83, 24);
                sparseIntArray.append(87, 25);
                sparseIntArray.append(84, 26);
                sparseIntArray.append(59, 29);
                sparseIntArray.append(74, 30);
                sparseIntArray.append(49, 44);
                sparseIntArray.append(61, 45);
                sparseIntArray.append(76, 46);
                sparseIntArray.append(60, 47);
                sparseIntArray.append(75, 48);
                sparseIntArray.append(40, 27);
                sparseIntArray.append(39, 28);
                sparseIntArray.append(77, 31);
                sparseIntArray.append(55, 32);
                sparseIntArray.append(79, 33);
                sparseIntArray.append(78, 34);
                sparseIntArray.append(80, 35);
                sparseIntArray.append(57, 36);
                sparseIntArray.append(56, 37);
                sparseIntArray.append(58, 38);
                sparseIntArray.append(62, 39);
                sparseIntArray.append(71, 40);
                sparseIntArray.append(65, 41);
                sparseIntArray.append(43, 42);
                sparseIntArray.append(41, 43);
                sparseIntArray.append(70, 51);
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f3386a = -1;
            this.f3388b = -1;
            this.f3390c = -1.0f;
            this.d = -1;
            this.f3392e = -1;
            this.f3394f = -1;
            this.f3396g = -1;
            this.f3398h = -1;
            this.f3400i = -1;
            this.f3402j = -1;
            this.f3404k = -1;
            this.f3406l = -1;
            this.f3408m = -1;
            this.f3409n = 0;
            this.f3410o = 0.0f;
            this.f3411p = -1;
            this.f3412q = -1;
            this.f3413r = -1;
            this.f3414s = -1;
            this.t = -1;
            this.f3415u = -1;
            this.f3416v = -1;
            this.f3417w = -1;
            this.x = -1;
            this.f3418y = -1;
            this.f3419z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f3387a0 = false;
            this.f3389b0 = -1;
            this.c0 = -1;
            this.f3391d0 = -1;
            this.f3393e0 = -1;
            this.f3395f0 = -1;
            this.f3397g0 = -1;
            this.f3399h0 = 0.5f;
            this.f3407l0 = new ConstraintWidget();
        }

        public b(Context context, AttributeSet attributeSet) {
            String str;
            int i10;
            super(context, attributeSet);
            this.f3386a = -1;
            this.f3388b = -1;
            this.f3390c = -1.0f;
            this.d = -1;
            this.f3392e = -1;
            this.f3394f = -1;
            this.f3396g = -1;
            this.f3398h = -1;
            this.f3400i = -1;
            this.f3402j = -1;
            this.f3404k = -1;
            this.f3406l = -1;
            this.f3408m = -1;
            this.f3409n = 0;
            this.f3410o = 0.0f;
            this.f3411p = -1;
            this.f3412q = -1;
            this.f3413r = -1;
            this.f3414s = -1;
            this.t = -1;
            this.f3415u = -1;
            this.f3416v = -1;
            this.f3417w = -1;
            this.x = -1;
            this.f3418y = -1;
            this.f3419z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f3387a0 = false;
            this.f3389b0 = -1;
            this.c0 = -1;
            this.f3391d0 = -1;
            this.f3393e0 = -1;
            this.f3395f0 = -1;
            this.f3397g0 = -1;
            this.f3399h0 = 0.5f;
            this.f3407l0 = new ConstraintWidget();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wc.a.f18506c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f3420a.get(index);
                switch (i12) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        continue;
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f3408m);
                        this.f3408m = resourceId;
                        if (resourceId == -1) {
                            this.f3408m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 3:
                        this.f3409n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3409n);
                        continue;
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f3410o) % 360.0f;
                        this.f3410o = f10;
                        if (f10 < 0.0f) {
                            this.f3410o = (360.0f - f10) % 360.0f;
                        } else {
                            continue;
                        }
                        break;
                    case 5:
                        this.f3386a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3386a);
                        continue;
                        break;
                    case 6:
                        this.f3388b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3388b);
                        continue;
                        break;
                    case 7:
                        this.f3390c = typedArrayObtainStyledAttributes.getFloat(index, this.f3390c);
                        continue;
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
                        this.d = resourceId2;
                        if (resourceId2 == -1) {
                            this.d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3392e);
                        this.f3392e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f3392e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3394f);
                        this.f3394f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f3394f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3396g);
                        this.f3396g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f3396g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3398h);
                        this.f3398h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f3398h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3400i);
                        this.f3400i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f3400i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3402j);
                        this.f3402j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f3402j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3404k);
                        this.f3404k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f3404k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3406l);
                        this.f3406l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f3406l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3411p);
                        this.f3411p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f3411p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3412q);
                        this.f3412q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f3412q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3413r);
                        this.f3413r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f3413r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f3414s);
                        this.f3414s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f3414s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 21:
                        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        continue;
                        break;
                    case 22:
                        this.f3415u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3415u);
                        continue;
                        break;
                    case 23:
                        this.f3416v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3416v);
                        continue;
                        break;
                    case 24:
                        this.f3417w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3417w);
                        continue;
                        break;
                    case 25:
                        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        continue;
                        break;
                    case 26:
                        this.f3418y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f3418y);
                        continue;
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        continue;
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                        break;
                    case 29:
                        this.f3419z = typedArrayObtainStyledAttributes.getFloat(index, this.f3419z);
                        continue;
                        break;
                    case 30:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        continue;
                        break;
                    case 31:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.H = i13;
                        if (i13 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        }
                        break;
                    case 32:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.I = i14;
                        if (i14 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        }
                        break;
                    case 33:
                        try {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                        break;
                    case 35:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        continue;
                        break;
                    case 36:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case 38:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i10 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.B.substring(i10);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                            continue;
                                        }
                                    } else {
                                        String strSubstring3 = this.B.substring(i10, iIndexOf2);
                                        String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f11 = Float.parseFloat(strSubstring3);
                                                float f12 = Float.parseFloat(strSubstring4);
                                                if (f11 > 0.0f && f12 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(f12 / f11);
                                                    } else {
                                                        Math.abs(f11 / f12);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case 51:
                                this.U = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3386a = -1;
            this.f3388b = -1;
            this.f3390c = -1.0f;
            this.d = -1;
            this.f3392e = -1;
            this.f3394f = -1;
            this.f3396g = -1;
            this.f3398h = -1;
            this.f3400i = -1;
            this.f3402j = -1;
            this.f3404k = -1;
            this.f3406l = -1;
            this.f3408m = -1;
            this.f3409n = 0;
            this.f3410o = 0.0f;
            this.f3411p = -1;
            this.f3412q = -1;
            this.f3413r = -1;
            this.f3414s = -1;
            this.t = -1;
            this.f3415u = -1;
            this.f3416v = -1;
            this.f3417w = -1;
            this.x = -1;
            this.f3418y = -1;
            this.f3419z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f3387a0 = false;
            this.f3389b0 = -1;
            this.c0 = -1;
            this.f3391d0 = -1;
            this.f3393e0 = -1;
            this.f3395f0 = -1;
            this.f3397g0 = -1;
            this.f3399h0 = 0.5f;
            this.f3407l0 = new ConstraintWidget();
        }

        public final void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.V = false;
                if (i10 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.W = false;
                if (i11 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.f3390c == -1.0f && this.f3386a == -1 && this.f3388b == -1) {
                return;
            }
            this.Y = true;
            this.V = true;
            this.W = true;
            if (!(this.f3407l0 instanceof f)) {
                this.f3407l0 = new f();
            }
            ((f) this.f3407l0).E(this.R);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:40:0x0085 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:41:0x0087  */
        /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public final void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f3391d0 = -1;
            this.f3393e0 = -1;
            this.f3389b0 = -1;
            this.c0 = -1;
            this.f3395f0 = this.t;
            this.f3397g0 = this.f3416v;
            float f10 = this.f3419z;
            this.f3399h0 = f10;
            int i17 = this.f3386a;
            this.f3401i0 = i17;
            int i18 = this.f3388b;
            this.f3403j0 = i18;
            float f11 = this.f3390c;
            this.f3405k0 = f11;
            if (z11) {
                int i19 = this.f3411p;
                if (i19 != -1) {
                    this.f3391d0 = i19;
                } else {
                    int i20 = this.f3412q;
                    if (i20 != -1) {
                        this.f3393e0 = i20;
                    } else {
                        i11 = this.f3413r;
                        if (i11 != -1) {
                            this.c0 = i11;
                            z10 = true;
                        }
                        i12 = this.f3414s;
                        if (i12 != -1) {
                            this.f3389b0 = i12;
                            z10 = true;
                        }
                        i13 = this.x;
                        if (i13 != -1) {
                            this.f3397g0 = i13;
                        }
                        i14 = this.f3418y;
                        if (i14 != -1) {
                            this.f3395f0 = i14;
                        }
                        if (z10) {
                            this.f3399h0 = 1.0f - f10;
                        }
                        if (this.Y && this.R == 1) {
                            if (f11 != -1.0f) {
                                this.f3405k0 = 1.0f - f11;
                                this.f3401i0 = -1;
                                this.f3403j0 = -1;
                            } else {
                                if (i17 != -1) {
                                    this.f3403j0 = i17;
                                    this.f3401i0 = -1;
                                } else if (i18 != -1) {
                                    this.f3401i0 = i18;
                                    this.f3403j0 = -1;
                                }
                                this.f3405k0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f3413r;
                if (i11 != -1) {
                    this.c0 = i11;
                    z10 = true;
                }
                i12 = this.f3414s;
                if (i12 != -1) {
                    this.f3389b0 = i12;
                    z10 = true;
                }
                i13 = this.x;
                if (i13 != -1) {
                    this.f3397g0 = i13;
                }
                i14 = this.f3418y;
                if (i14 != -1) {
                    this.f3395f0 = i14;
                }
                if (z10) {
                    this.f3399h0 = 1.0f - f10;
                }
                if (this.Y) {
                    if (f11 != -1.0f) {
                        this.f3405k0 = 1.0f - f11;
                        this.f3401i0 = -1;
                        this.f3403j0 = -1;
                    } else {
                        if (i17 != -1) {
                            this.f3403j0 = i17;
                            this.f3401i0 = -1;
                        } else if (i18 != -1) {
                            this.f3401i0 = i18;
                            this.f3403j0 = -1;
                        }
                        this.f3405k0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f3411p;
                if (i21 != -1) {
                    this.c0 = i21;
                }
                int i22 = this.f3412q;
                if (i22 != -1) {
                    this.f3389b0 = i22;
                }
                int i23 = this.f3413r;
                if (i23 != -1) {
                    this.f3391d0 = i23;
                }
                int i24 = this.f3414s;
                if (i24 != -1) {
                    this.f3393e0 = i24;
                }
                int i25 = this.x;
                if (i25 != -1) {
                    this.f3395f0 = i25;
                }
                int i26 = this.f3418y;
                if (i26 != -1) {
                    this.f3397g0 = i26;
                }
            }
            if (this.f3413r == -1 && this.f3414s == -1 && this.f3412q == -1 && this.f3411p == -1) {
                int i27 = this.f3394f;
                if (i27 != -1) {
                    this.f3391d0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f3396g;
                    if (i28 != -1) {
                        this.f3393e0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.d;
                if (i29 != -1) {
                    this.f3389b0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                } else {
                    int i30 = this.f3392e;
                    if (i30 == -1) {
                        return;
                    }
                    this.c0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
            }
        }
    }

    public class c implements y3.b.InterfaceC0220b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f3421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3423c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3424e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3425f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3426g;

        public c(ConstraintLayout constraintLayout) {
            this.f3421a = constraintLayout;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0155  */
        /* JADX WARN: Code duplicated, block: B:105:0x015c  */
        /* JADX WARN: Code duplicated, block: B:108:0x0160  */
        /* JADX WARN: Code duplicated, block: B:111:0x0168  */
        /* JADX WARN: Code duplicated, block: B:113:0x016b  */
        /* JADX WARN: Code duplicated, block: B:116:0x0173  */
        /* JADX WARN: Code duplicated, block: B:119:0x017e A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:127:0x0191  */
        /* JADX WARN: Code duplicated, block: B:129:0x0195  */
        /* JADX WARN: Code duplicated, block: B:132:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:135:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:136:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:138:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:139:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:142:0x01d8  */
        /* JADX WARN: Code duplicated, block: B:143:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:146:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:149:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:150:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:153:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:156:0x01fc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:158:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:159:0x0208 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:161:0x0213 A[PHI: r3
  0x0213: PHI (r3v9 int) = (r3v6 int), (r3v6 int), (r3v11 int) binds: [B:158:0x0206, B:159:0x0208, B:157:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:163:0x0216 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:167:0x021d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:168:0x021f  */
        /* JADX WARN: Code duplicated, block: B:169:0x0226  */
        /* JADX WARN: Code duplicated, block: B:171:0x022a  */
        /* JADX WARN: Code duplicated, block: B:174:0x0243  */
        /* JADX WARN: Code duplicated, block: B:175:0x0245  */
        /* JADX WARN: Code duplicated, block: B:178:0x024a  */
        /* JADX WARN: Code duplicated, block: B:182:0x0251  */
        /* JADX WARN: Code duplicated, block: B:185:0x0258  */
        /* JADX WARN: Code duplicated, block: B:186:0x025a  */
        /* JADX WARN: Code duplicated, block: B:188:0x025d  */
        /* JADX WARN: Code duplicated, block: B:50:0x00be A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:63:0x00df  */
        /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
        /* JADX WARN: Code duplicated, block: B:68:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:76:0x0105  */
        /* JADX WARN: Code duplicated, block: B:78:0x0109  */
        /* JADX WARN: Code duplicated, block: B:79:0x0110  */
        /* JADX WARN: Code duplicated, block: B:81:0x0113  */
        /* JADX WARN: Code duplicated, block: B:83:0x0122  */
        /* JADX WARN: Code duplicated, block: B:85:0x012e  */
        /* JADX WARN: Code duplicated, block: B:88:0x013f  */
        /* JADX WARN: Code duplicated, block: B:89:0x0141  */
        /* JADX WARN: Code duplicated, block: B:91:0x0144  */
        /* JADX WARN: Code duplicated, block: B:92:0x0146  */
        /* JADX WARN: Code duplicated, block: B:95:0x014b  */
        /* JADX WARN: Code duplicated, block: B:99:0x0152  */
        @SuppressLint({"WrongCall"})
        public final void a(ConstraintWidget constraintWidget, y3.b.a aVar) {
            int iMakeMeasureSpec;
            boolean z10;
            int i10;
            int iMakeMeasureSpec2;
            boolean z11;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour;
            boolean z12;
            boolean z13;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            b bVar;
            int measuredWidth;
            int measuredHeight;
            int i11;
            int i12;
            int iMin;
            int i13;
            int i14;
            int measuredHeight2;
            int i15;
            int i16;
            int i17;
            int i18;
            int baseline;
            int i19;
            boolean z18;
            boolean z19;
            boolean z20;
            int i20;
            boolean z21;
            if (constraintWidget == null) {
                return;
            }
            if (constraintWidget.X == 8 && !constraintWidget.x) {
                aVar.f18851e = 0;
                aVar.f18852f = 0;
                aVar.f18853g = 0;
                return;
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f18848a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = aVar.f18849b;
            int i21 = aVar.f18850c;
            int i22 = aVar.d;
            int i23 = this.f3422b + this.f3423c;
            int i24 = this.d;
            View view = (View) constraintWidget.W;
            int[] iArr = a.f3385a;
            int i25 = iArr[dimensionBehaviour3.ordinal()];
            ConstraintAnchor constraintAnchor = constraintWidget.A;
            ConstraintAnchor constraintAnchor2 = constraintWidget.f3206y;
            int[] iArr2 = constraintWidget.f3189g;
            if (i25 != 1) {
                if (i25 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3425f, i24, -2);
                    iArr2[2] = -2;
                } else if (i25 == 3) {
                    int i26 = this.f3425f;
                    int i27 = constraintAnchor2 != null ? constraintAnchor2.f3174e + 0 : 0;
                    if (constraintAnchor != null) {
                        i27 += constraintAnchor.f3174e;
                    }
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i26, i24 + i27, -1);
                    iArr2[2] = -1;
                } else if (i25 != 4) {
                    iMakeMeasureSpec = 0;
                } else {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3425f, i24, -2);
                    boolean z22 = constraintWidget.f3193j == 1;
                    iArr2[2] = 0;
                    if (aVar.f18856j) {
                        boolean z23 = !(!z22 || iArr2[3] == 0 || iArr2[0] == constraintWidget.o()) || (view instanceof Placeholder);
                        if (!z22 || z23) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(constraintWidget.o(), 1073741824);
                        }
                        i10 = iArr[dimensionBehaviour4.ordinal()];
                        if (i10 != 1) {
                            if (i10 == 2) {
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3426g, i23, -2);
                                iArr2[3] = -2;
                            } else if (i10 == 3) {
                                int i28 = this.f3426g;
                                if (constraintAnchor2 != null) {
                                    i20 = constraintWidget.f3207z.f3174e + 0;
                                } else {
                                    i20 = 0;
                                }
                                if (constraintAnchor != null) {
                                    i20 += constraintWidget.B.f3174e;
                                }
                                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i28, i23 + i20, -1);
                                iArr2[3] = -1;
                            } else if (i10 != 4) {
                                iMakeMeasureSpec2 = 0;
                            } else {
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f3426g, i23, -2);
                                if (constraintWidget.f3194k == 1) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                iArr2[3] = 0;
                                if (aVar.f18856j) {
                                    boolean z24 = !(z21 || iArr2[2] == 0 || iArr2[1] == constraintWidget.m()) || (view instanceof Placeholder);
                                    if (z21 || z24) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m(), 1073741824);
                                    }
                                }
                                iMakeMeasureSpec2 = childMeasureSpec;
                            }
                            z11 = true;
                            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            if (dimensionBehaviour3 == dimensionBehaviour) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (dimensionBehaviour4 == dimensionBehaviour) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                            if (dimensionBehaviour4 != dimensionBehaviour2 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (dimensionBehaviour3 != dimensionBehaviour2 || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z12 || constraintWidget.N <= 0.0f) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if (z13 || constraintWidget.N <= 0.0f) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            bVar = (b) view.getLayoutParams();
                            if (aVar.f18856j && z12 && constraintWidget.f3193j == 0 && z13 && constraintWidget.f3194k == 0) {
                                i18 = 0;
                                i19 = -1;
                                measuredHeight2 = 0;
                                baseline = 0;
                            } else {
                                if ((view instanceof VirtualLayout) || !(constraintWidget instanceof h)) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    ((VirtualLayout) view).q((h) constraintWidget, iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline2 = view.getBaseline();
                                if (z10) {
                                    i11 = 0;
                                    iArr2[0] = measuredWidth;
                                    iArr2[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    iArr2[0] = 0;
                                    iArr2[2] = 0;
                                }
                                if (z11) {
                                    iArr2[1] = measuredHeight;
                                    iArr2[3] = measuredWidth;
                                } else {
                                    iArr2[1] = i11;
                                    iArr2[3] = i11;
                                }
                                i12 = constraintWidget.f3196m;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = constraintWidget.f3197n;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = constraintWidget.f3199p;
                                if (i14 > 0) {
                                    measuredHeight2 = Math.max(i14, measuredHeight);
                                } else {
                                    measuredHeight2 = measuredHeight;
                                }
                                i15 = constraintWidget.f3200q;
                                if (i15 > 0) {
                                    measuredHeight2 = Math.min(i15, measuredHeight2);
                                }
                                if (z16 || !z14) {
                                    if (z17 && z15) {
                                        i16 = iMin;
                                        measuredHeight2 = (int) ((iMin / constraintWidget.N) + 0.5f);
                                    }
                                    if (measuredWidth == i16 || measuredHeight != measuredHeight2) {
                                        if (measuredWidth != i16) {
                                            i17 = 1073741824;
                                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                        } else {
                                            i17 = 1073741824;
                                        }
                                        if (measuredHeight != measuredHeight2) {
                                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                        }
                                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        int measuredWidth2 = view.getMeasuredWidth();
                                        measuredHeight2 = view.getMeasuredHeight();
                                        i18 = measuredWidth2;
                                        baseline = view.getBaseline();
                                    } else {
                                        i18 = i16;
                                        baseline = baseline2;
                                    }
                                    i19 = -1;
                                } else {
                                    iMin = (int) ((measuredHeight2 * constraintWidget.N) + 0.5f);
                                }
                                i16 = iMin;
                                if (measuredWidth == i16) {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth3 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth3;
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != i16) {
                                        i17 = 1073741824;
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    if (measuredHeight != measuredHeight2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    int measuredWidth4 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    i18 = measuredWidth4;
                                    baseline = view.getBaseline();
                                }
                                i19 = -1;
                            }
                            if (baseline != i19) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (i18 == aVar.f18850c || measuredHeight2 != aVar.d) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            aVar.f18855i = z19;
                            if (bVar.X) {
                                z20 = true;
                            } else {
                                z20 = z18;
                            }
                            if (z20 && baseline != -1 && constraintWidget.R != baseline) {
                                aVar.f18855i = true;
                            }
                            aVar.f18851e = i18;
                            aVar.f18852f = measuredHeight2;
                            aVar.f18854h = z20;
                            aVar.f18853g = baseline;
                        }
                        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
                        iArr2[3] = i22;
                        iMakeMeasureSpec2 = iMakeMeasureSpec3;
                        z11 = false;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour3 == dimensionBehaviour) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (dimensionBehaviour4 == dimensionBehaviour) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                        if (dimensionBehaviour4 != dimensionBehaviour2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (dimensionBehaviour3 != dimensionBehaviour2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar = (b) view.getLayoutParams();
                        if (aVar.f18856j) {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline3 = view.getBaseline();
                            if (z10) {
                                i11 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i11;
                                iArr2[3] = i11;
                            }
                            i12 = constraintWidget.f3196m;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = constraintWidget.f3197n;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = constraintWidget.f3199p;
                            if (i14 > 0) {
                                measuredHeight2 = Math.max(i14, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i15 = constraintWidget.f3200q;
                            if (i15 > 0) {
                                measuredHeight2 = Math.min(i15, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                            } else if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                            if (measuredWidth == i16) {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth5 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth5;
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth6 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth6;
                                baseline = view.getBaseline();
                            }
                            i19 = -1;
                        } else {
                            if (view instanceof VirtualLayout) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline4 = view.getBaseline();
                            if (z10) {
                                i11 = 0;
                                iArr2[0] = measuredWidth;
                                iArr2[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                iArr2[0] = 0;
                                iArr2[2] = 0;
                            }
                            if (z11) {
                                iArr2[1] = measuredHeight;
                                iArr2[3] = measuredWidth;
                            } else {
                                iArr2[1] = i11;
                                iArr2[3] = i11;
                            }
                            i12 = constraintWidget.f3196m;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = constraintWidget.f3197n;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = constraintWidget.f3199p;
                            if (i14 > 0) {
                                measuredHeight2 = Math.max(i14, measuredHeight);
                            } else {
                                measuredHeight2 = measuredHeight;
                            }
                            i15 = constraintWidget.f3200q;
                            if (i15 > 0) {
                                measuredHeight2 = Math.min(i15, measuredHeight2);
                            }
                            if (z16) {
                                if (z17) {
                                    i16 = iMin;
                                } else {
                                    i16 = iMin;
                                }
                            } else if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                            if (measuredWidth == i16) {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth7 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth7;
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != i16) {
                                    i17 = 1073741824;
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                } else {
                                    i17 = 1073741824;
                                }
                                if (measuredHeight != measuredHeight2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                int measuredWidth8 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                i18 = measuredWidth8;
                                baseline = view.getBaseline();
                            }
                            i19 = -1;
                        }
                        if (baseline != i19) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (i18 == aVar.f18850c) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        aVar.f18855i = z19;
                        if (bVar.X) {
                            z20 = true;
                        } else {
                            z20 = z18;
                        }
                        if (z20) {
                            aVar.f18855i = true;
                        }
                        aVar.f18851e = i18;
                        aVar.f18852f = measuredHeight2;
                        aVar.f18854h = z20;
                        aVar.f18853g = baseline;
                    }
                }
                z10 = true;
                i10 = iArr[dimensionBehaviour4.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3426g, i23, -2);
                        iArr2[3] = -2;
                    } else if (i10 == 3) {
                        int i29 = this.f3426g;
                        if (constraintAnchor2 != null) {
                            i20 = constraintWidget.f3207z.f3174e + 0;
                        } else {
                            i20 = 0;
                        }
                        if (constraintAnchor != null) {
                            i20 += constraintWidget.B.f3174e;
                        }
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i29, i23 + i20, -1);
                        iArr2[3] = -1;
                    } else if (i10 != 4) {
                        iMakeMeasureSpec2 = 0;
                    } else {
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3426g, i23, -2);
                        if (constraintWidget.f3194k == 1) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        iArr2[3] = 0;
                        if (aVar.f18856j) {
                            if (z21) {
                            }
                            if (z21) {
                            }
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m(), 1073741824);
                        }
                        iMakeMeasureSpec2 = childMeasureSpec2;
                    }
                    z11 = true;
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour3 == dimensionBehaviour) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (dimensionBehaviour4 == dimensionBehaviour) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                    if (dimensionBehaviour4 != dimensionBehaviour2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (dimensionBehaviour3 != dimensionBehaviour2) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (z12) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z13) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    bVar = (b) view.getLayoutParams();
                    if (aVar.f18856j) {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline5 = view.getBaseline();
                        if (z10) {
                            i11 = 0;
                            iArr2[0] = measuredWidth;
                            iArr2[2] = measuredHeight;
                        } else {
                            i11 = 0;
                            iArr2[0] = 0;
                            iArr2[2] = 0;
                        }
                        if (z11) {
                            iArr2[1] = measuredHeight;
                            iArr2[3] = measuredWidth;
                        } else {
                            iArr2[1] = i11;
                            iArr2[3] = i11;
                        }
                        i12 = constraintWidget.f3196m;
                        if (i12 > 0) {
                            iMin = Math.max(i12, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i13 = constraintWidget.f3197n;
                        if (i13 > 0) {
                            iMin = Math.min(i13, iMin);
                        }
                        i14 = constraintWidget.f3199p;
                        if (i14 > 0) {
                            measuredHeight2 = Math.max(i14, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i15 = constraintWidget.f3200q;
                        if (i15 > 0) {
                            measuredHeight2 = Math.min(i15, measuredHeight2);
                        }
                        if (z16) {
                            if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                        } else if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                        if (measuredWidth == i16) {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth9 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth9;
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth10 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth10;
                            baseline = view.getBaseline();
                        }
                        i19 = -1;
                    } else {
                        if (view instanceof VirtualLayout) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline6 = view.getBaseline();
                        if (z10) {
                            i11 = 0;
                            iArr2[0] = measuredWidth;
                            iArr2[2] = measuredHeight;
                        } else {
                            i11 = 0;
                            iArr2[0] = 0;
                            iArr2[2] = 0;
                        }
                        if (z11) {
                            iArr2[1] = measuredHeight;
                            iArr2[3] = measuredWidth;
                        } else {
                            iArr2[1] = i11;
                            iArr2[3] = i11;
                        }
                        i12 = constraintWidget.f3196m;
                        if (i12 > 0) {
                            iMin = Math.max(i12, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i13 = constraintWidget.f3197n;
                        if (i13 > 0) {
                            iMin = Math.min(i13, iMin);
                        }
                        i14 = constraintWidget.f3199p;
                        if (i14 > 0) {
                            measuredHeight2 = Math.max(i14, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i15 = constraintWidget.f3200q;
                        if (i15 > 0) {
                            measuredHeight2 = Math.min(i15, measuredHeight2);
                        }
                        if (z16) {
                            if (z17) {
                                i16 = iMin;
                            } else {
                                i16 = iMin;
                            }
                        } else if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                        if (measuredWidth == i16) {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth11 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth11;
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != i16) {
                                i17 = 1073741824;
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                            } else {
                                i17 = 1073741824;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            int measuredWidth12 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            i18 = measuredWidth12;
                            baseline = view.getBaseline();
                        }
                        i19 = -1;
                    }
                    if (baseline != i19) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (i18 == aVar.f18850c) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    aVar.f18855i = z19;
                    if (bVar.X) {
                        z20 = true;
                    } else {
                        z20 = z18;
                    }
                    if (z20) {
                        aVar.f18855i = true;
                    }
                    aVar.f18851e = i18;
                    aVar.f18852f = measuredHeight2;
                    aVar.f18854h = z20;
                    aVar.f18853g = baseline;
                }
                int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
                iArr2[3] = i22;
                iMakeMeasureSpec2 = iMakeMeasureSpec4;
                z11 = false;
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour3 == dimensionBehaviour) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (dimensionBehaviour4 == dimensionBehaviour) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour4 != dimensionBehaviour2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (dimensionBehaviour3 != dimensionBehaviour2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar = (b) view.getLayoutParams();
                if (aVar.f18856j) {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline7 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f3196m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f3197n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f3199p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f3200q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth13 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth13;
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth14 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth14;
                        baseline = view.getBaseline();
                    }
                    i19 = -1;
                } else {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline8 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f3196m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f3197n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f3199p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f3200q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth15 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth15;
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth16 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth16;
                        baseline = view.getBaseline();
                    }
                    i19 = -1;
                }
                if (baseline != i19) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (i18 == aVar.f18850c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f18855i = z19;
                if (bVar.X) {
                    z20 = true;
                } else {
                    z20 = z18;
                }
                if (z20) {
                    aVar.f18855i = true;
                }
                aVar.f18851e = i18;
                aVar.f18852f = measuredHeight2;
                aVar.f18854h = z20;
                aVar.f18853g = baseline;
            }
            int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i21, 1073741824);
            iArr2[2] = i21;
            iMakeMeasureSpec = iMakeMeasureSpec5;
            z10 = false;
            i10 = iArr[dimensionBehaviour4.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f3426g, i23, -2);
                    iArr2[3] = -2;
                } else if (i10 == 3) {
                    int i210 = this.f3426g;
                    if (constraintAnchor2 != null) {
                        i20 = constraintWidget.f3207z.f3174e + 0;
                    } else {
                        i20 = 0;
                    }
                    if (constraintAnchor != null) {
                        i20 += constraintWidget.B.f3174e;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i210, i23 + i20, -1);
                    iArr2[3] = -1;
                } else if (i10 != 4) {
                    iMakeMeasureSpec2 = 0;
                } else {
                    int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f3426g, i23, -2);
                    if (constraintWidget.f3194k == 1) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    iArr2[3] = 0;
                    if (aVar.f18856j) {
                        if (z21) {
                        }
                        if (z21) {
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m(), 1073741824);
                    }
                    iMakeMeasureSpec2 = childMeasureSpec3;
                }
                z11 = true;
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour3 == dimensionBehaviour) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (dimensionBehaviour4 == dimensionBehaviour) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour4 != dimensionBehaviour2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (dimensionBehaviour3 != dimensionBehaviour2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar = (b) view.getLayoutParams();
                if (aVar.f18856j) {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline9 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f3196m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f3197n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f3199p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f3200q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth17 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth17;
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth18 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth18;
                        baseline = view.getBaseline();
                    }
                    i19 = -1;
                } else {
                    if (view instanceof VirtualLayout) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline10 = view.getBaseline();
                    if (z10) {
                        i11 = 0;
                        iArr2[0] = measuredWidth;
                        iArr2[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        iArr2[0] = 0;
                        iArr2[2] = 0;
                    }
                    if (z11) {
                        iArr2[1] = measuredHeight;
                        iArr2[3] = measuredWidth;
                    } else {
                        iArr2[1] = i11;
                        iArr2[3] = i11;
                    }
                    i12 = constraintWidget.f3196m;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = constraintWidget.f3197n;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = constraintWidget.f3199p;
                    if (i14 > 0) {
                        measuredHeight2 = Math.max(i14, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i15 = constraintWidget.f3200q;
                    if (i15 > 0) {
                        measuredHeight2 = Math.min(i15, measuredHeight2);
                    }
                    if (z16) {
                        if (z17) {
                            i16 = iMin;
                        } else {
                            i16 = iMin;
                        }
                    } else if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                    if (measuredWidth == i16) {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth19 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth19;
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != i16) {
                            i17 = 1073741824;
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                        } else {
                            i17 = 1073741824;
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth110 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        i18 = measuredWidth110;
                        baseline = view.getBaseline();
                    }
                    i19 = -1;
                }
                if (baseline != i19) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (i18 == aVar.f18850c) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                aVar.f18855i = z19;
                if (bVar.X) {
                    z20 = true;
                } else {
                    z20 = z18;
                }
                if (z20) {
                    aVar.f18855i = true;
                }
                aVar.f18851e = i18;
                aVar.f18852f = measuredHeight2;
                aVar.f18854h = z20;
                aVar.f18853g = baseline;
            }
            int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(i22, 1073741824);
            iArr2[3] = i22;
            iMakeMeasureSpec2 = iMakeMeasureSpec6;
            z11 = false;
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour3 == dimensionBehaviour) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (dimensionBehaviour4 == dimensionBehaviour) {
                z13 = true;
            } else {
                z13 = false;
            }
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour4 != dimensionBehaviour2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (dimensionBehaviour3 != dimensionBehaviour2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            bVar = (b) view.getLayoutParams();
            if (aVar.f18856j) {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline11 = view.getBaseline();
                if (z10) {
                    i11 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i11 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i11;
                    iArr2[3] = i11;
                }
                i12 = constraintWidget.f3196m;
                if (i12 > 0) {
                    iMin = Math.max(i12, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i13 = constraintWidget.f3197n;
                if (i13 > 0) {
                    iMin = Math.min(i13, iMin);
                }
                i14 = constraintWidget.f3199p;
                if (i14 > 0) {
                    measuredHeight2 = Math.max(i14, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i15 = constraintWidget.f3200q;
                if (i15 > 0) {
                    measuredHeight2 = Math.min(i15, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                } else if (z17) {
                    i16 = iMin;
                } else {
                    i16 = iMin;
                }
                if (measuredWidth == i16) {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth111 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth111;
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth112 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth112;
                    baseline = view.getBaseline();
                }
                i19 = -1;
            } else {
                if (view instanceof VirtualLayout) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline12 = view.getBaseline();
                if (z10) {
                    i11 = 0;
                    iArr2[0] = measuredWidth;
                    iArr2[2] = measuredHeight;
                } else {
                    i11 = 0;
                    iArr2[0] = 0;
                    iArr2[2] = 0;
                }
                if (z11) {
                    iArr2[1] = measuredHeight;
                    iArr2[3] = measuredWidth;
                } else {
                    iArr2[1] = i11;
                    iArr2[3] = i11;
                }
                i12 = constraintWidget.f3196m;
                if (i12 > 0) {
                    iMin = Math.max(i12, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i13 = constraintWidget.f3197n;
                if (i13 > 0) {
                    iMin = Math.min(i13, iMin);
                }
                i14 = constraintWidget.f3199p;
                if (i14 > 0) {
                    measuredHeight2 = Math.max(i14, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i15 = constraintWidget.f3200q;
                if (i15 > 0) {
                    measuredHeight2 = Math.min(i15, measuredHeight2);
                }
                if (z16) {
                    if (z17) {
                        i16 = iMin;
                    } else {
                        i16 = iMin;
                    }
                } else if (z17) {
                    i16 = iMin;
                } else {
                    i16 = iMin;
                }
                if (measuredWidth == i16) {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth113 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth113;
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != i16) {
                        i17 = 1073741824;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                    } else {
                        i17 = 1073741824;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i17);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth114 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    i18 = measuredWidth114;
                    baseline = view.getBaseline();
                }
                i19 = -1;
            }
            if (baseline != i19) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (i18 == aVar.f18850c) {
                z19 = true;
            } else {
                z19 = true;
            }
            aVar.f18855i = z19;
            if (bVar.X) {
                z20 = true;
            } else {
                z20 = z18;
            }
            if (z20) {
                aVar.f18855i = true;
            }
            aVar.f18851e = i18;
            aVar.f18852f = measuredHeight2;
            aVar.f18854h = z20;
            aVar.f18853g = baseline;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f3371a = new SparseArray<>();
        this.f3372b = new ArrayList<>(4);
        this.f3373c = new d();
        this.d = 0;
        this.f3374e = 0;
        this.f3375f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f3376g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f3377h = true;
        this.f3378i = 263;
        this.f3379j = null;
        this.f3380k = null;
        this.f3381l = -1;
        this.f3382m = new HashMap<>();
        this.f3383n = new SparseArray<>();
        this.f3384o = new c(this);
        d(null, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3371a = new SparseArray<>();
        this.f3372b = new ArrayList<>(4);
        this.f3373c = new d();
        this.d = 0;
        this.f3374e = 0;
        this.f3375f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f3376g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f3377h = true;
        this.f3378i = 263;
        this.f3379j = null;
        this.f3380k = null;
        this.f3381l = -1;
        this.f3382m = new HashMap<>();
        this.f3383n = new SparseArray<>();
        this.f3384o = new c(this);
        d(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3371a = new SparseArray<>();
        this.f3372b = new ArrayList<>(4);
        this.f3373c = new d();
        this.d = 0;
        this.f3374e = 0;
        this.f3375f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f3376g = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f3377h = true;
        this.f3378i = 263;
        this.f3379j = null;
        this.f3380k = null;
        this.f3381l = -1;
        this.f3382m = new HashMap<>();
        this.f3383n = new SparseArray<>();
        this.f3384o = new c(this);
        d(attributeSet, i10);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x02dc -> B:155:0x02dd). Please report as a decompilation issue!!! */
    public final void a(boolean z10, View view, ConstraintWidget constraintWidget, b bVar, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintWidget constraintWidget2;
        ConstraintAnchor.Type type;
        int i10;
        ConstraintAnchor.Type type2;
        ConstraintWidget constraintWidget3;
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        int i11;
        ConstraintWidget constraintWidget4;
        ConstraintAnchor.Type type5;
        int i12;
        int i13;
        ConstraintAnchor.Type type6;
        ConstraintWidget constraintWidget5;
        ConstraintWidget constraintWidget6;
        ConstraintAnchor.Type type7;
        int i14;
        int i15;
        ConstraintWidget constraintWidget7;
        ConstraintAnchor.Type type8;
        int i16;
        float f10;
        int i17;
        float fAbs;
        int i18;
        bVar.a();
        constraintWidget.X = view.getVisibility();
        if (bVar.f3387a0) {
            constraintWidget.x = true;
            constraintWidget.X = 8;
        }
        constraintWidget.W = view;
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).m(constraintWidget, this.f3373c.f3262l0);
        }
        int i19 = -1;
        if (bVar.Y) {
            f fVar = (f) constraintWidget;
            int i20 = bVar.f3401i0;
            int i21 = bVar.f3403j0;
            float f11 = bVar.f3405k0;
            if (f11 != -1.0f) {
                if (f11 > -1.0f) {
                    fVar.f3292h0 = f11;
                    fVar.f3293i0 = -1;
                    fVar.f3294j0 = -1;
                    return;
                }
                return;
            }
            if (i20 != -1) {
                if (i20 > -1) {
                    fVar.f3292h0 = -1.0f;
                    fVar.f3293i0 = i20;
                    fVar.f3294j0 = -1;
                    return;
                }
                return;
            }
            if (i21 == -1 || i21 <= -1) {
                return;
            }
            fVar.f3292h0 = -1.0f;
            fVar.f3293i0 = -1;
            fVar.f3294j0 = i21;
            return;
        }
        int i22 = bVar.f3389b0;
        int i23 = bVar.c0;
        int i24 = bVar.f3391d0;
        int i25 = bVar.f3393e0;
        int i26 = bVar.f3395f0;
        int i27 = bVar.f3397g0;
        float f12 = bVar.f3399h0;
        int i28 = bVar.f3408m;
        if (i28 != -1) {
            ConstraintWidget constraintWidget8 = sparseArray.get(i28);
            if (constraintWidget8 != null) {
                float f13 = bVar.f3410o;
                int i29 = bVar.f3409n;
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.CENTER;
                constraintWidget.r(type9, constraintWidget8, type9, i29, 0);
                constraintWidget.f3204v = f13;
            }
            f10 = 0.0f;
            i16 = 0;
        } else {
            if (i22 != -1) {
                constraintWidget2 = sparseArray.get(i22);
                if (constraintWidget2 != null) {
                    type = ConstraintAnchor.Type.LEFT;
                    type2 = type;
                    i10 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                    constraintWidget.r(type, constraintWidget2, type2, i10, i26);
                }
            } else if (i23 != -1 && (constraintWidget2 = sparseArray.get(i23)) != null) {
                type = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor.Type type10 = ConstraintAnchor.Type.RIGHT;
                i10 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                type2 = type10;
                constraintWidget.r(type, constraintWidget2, type2, i10, i26);
            }
            if (i24 != -1) {
                constraintWidget3 = sparseArray.get(i24);
                if (constraintWidget3 != null) {
                    type3 = ConstraintAnchor.Type.RIGHT;
                    ConstraintAnchor.Type type11 = ConstraintAnchor.Type.LEFT;
                    i11 = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                    type4 = type11;
                    constraintWidget.r(type3, constraintWidget3, type4, i11, i27);
                }
            } else if (i25 != -1 && (constraintWidget3 = sparseArray.get(i25)) != null) {
                type3 = ConstraintAnchor.Type.RIGHT;
                type4 = type3;
                i11 = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                constraintWidget.r(type3, constraintWidget3, type4, i11, i27);
            }
            int i30 = bVar.f3398h;
            if (i30 != -1) {
                ConstraintWidget constraintWidget9 = sparseArray.get(i30);
                if (constraintWidget9 != null) {
                    type5 = ConstraintAnchor.Type.TOP;
                    i13 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                    i12 = bVar.f3415u;
                    constraintWidget5 = constraintWidget9;
                    type6 = type5;
                    constraintWidget.r(type5, constraintWidget5, type6, i13, i12);
                }
            } else {
                int i31 = bVar.f3400i;
                if (i31 != -1 && (constraintWidget4 = sparseArray.get(i31)) != null) {
                    type5 = ConstraintAnchor.Type.TOP;
                    ConstraintAnchor.Type type12 = ConstraintAnchor.Type.BOTTOM;
                    int i32 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                    i12 = bVar.f3415u;
                    i13 = i32;
                    type6 = type12;
                    constraintWidget5 = constraintWidget4;
                    constraintWidget.r(type5, constraintWidget5, type6, i13, i12);
                }
            }
            int i33 = bVar.f3402j;
            if (i33 != -1) {
                ConstraintWidget constraintWidget10 = sparseArray.get(i33);
                if (constraintWidget10 != null) {
                    type7 = ConstraintAnchor.Type.BOTTOM;
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
                    int i34 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                    i15 = bVar.f3417w;
                    i14 = i34;
                    type8 = type13;
                    constraintWidget7 = constraintWidget10;
                    constraintWidget.r(type7, constraintWidget7, type8, i14, i15);
                }
            } else {
                int i35 = bVar.f3404k;
                if (i35 != -1 && (constraintWidget6 = sparseArray.get(i35)) != null) {
                    type7 = ConstraintAnchor.Type.BOTTOM;
                    i14 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                    i15 = bVar.f3417w;
                    constraintWidget7 = constraintWidget6;
                    type8 = type7;
                    constraintWidget.r(type7, constraintWidget7, type8, i14, i15);
                }
            }
            int i36 = bVar.f3406l;
            if (i36 != -1) {
                View view2 = this.f3371a.get(i36);
                ConstraintWidget constraintWidget11 = sparseArray.get(bVar.f3406l);
                if (constraintWidget11 == null || view2 == null || !(view2.getLayoutParams() instanceof b)) {
                    i16 = 0;
                } else {
                    b bVar2 = (b) view2.getLayoutParams();
                    bVar.X = true;
                    bVar2.X = true;
                    ConstraintAnchor.Type type14 = ConstraintAnchor.Type.BASELINE;
                    ConstraintAnchor constraintAnchorK = constraintWidget.k(type14);
                    ConstraintAnchor constraintAnchorK2 = constraintWidget11.k(type14);
                    i16 = 0;
                    constraintAnchorK.b(constraintAnchorK2, 0, -1, true);
                    constraintWidget.f3205w = true;
                    bVar2.f3407l0.f3205w = true;
                    constraintWidget.k(ConstraintAnchor.Type.TOP).h();
                    constraintWidget.k(ConstraintAnchor.Type.BOTTOM).h();
                }
            } else {
                i16 = 0;
            }
            f10 = 0.0f;
            if (f12 >= 0.0f) {
                constraintWidget.U = f12;
            }
            float f14 = bVar.A;
            if (f14 >= 0.0f) {
                constraintWidget.V = f14;
            }
        }
        if (z10 && ((i18 = bVar.P) != -1 || bVar.Q != -1)) {
            int i37 = bVar.Q;
            constraintWidget.P = i18;
            constraintWidget.Q = i37;
        }
        if (bVar.V) {
            constraintWidget.z(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.B(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                constraintWidget.z(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            constraintWidget.z(bVar.S ? ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT : ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            constraintWidget.k(ConstraintAnchor.Type.LEFT).f3174e = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            constraintWidget.k(ConstraintAnchor.Type.RIGHT).f3174e = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            constraintWidget.z(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget.B(i16);
        }
        if (bVar.W) {
            constraintWidget.A(ConstraintWidget.DimensionBehaviour.FIXED);
            constraintWidget.y(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                constraintWidget.A(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            constraintWidget.A(bVar.T ? ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT : ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
            constraintWidget.k(ConstraintAnchor.Type.TOP).f3174e = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            constraintWidget.k(ConstraintAnchor.Type.BOTTOM).f3174e = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            constraintWidget.A(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            constraintWidget.y(i16);
        }
        String str = bVar.B;
        if (str == null || str.length() == 0) {
            constraintWidget.N = f10;
        } else {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                i17 = 0;
            } else {
                String strSubstring = str.substring(i16, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i19 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i19 = 1;
                }
                i17 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i17);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    } else {
                        fAbs = 0.0f;
                    }
                } else {
                    String strSubstring3 = str.substring(i17, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                        fAbs = 0.0f;
                    } else {
                        float f15 = Float.parseFloat(strSubstring3);
                        float f16 = Float.parseFloat(strSubstring4);
                        if (f15 <= f10 || f16 <= f10) {
                            fAbs = 0.0f;
                        } else {
                            fAbs = i19 == 1 ? Math.abs(f16 / f15) : Math.abs(f15 / f16);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
            if (fAbs > f10) {
                constraintWidget.N = fAbs;
                constraintWidget.O = i19;
            }
        }
        float f17 = bVar.D;
        float[] fArr = constraintWidget.c0;
        fArr[i16] = f17;
        fArr[1] = bVar.E;
        constraintWidget.f3180a0 = bVar.F;
        constraintWidget.f3182b0 = bVar.G;
        int i38 = bVar.H;
        int i39 = bVar.J;
        int i40 = bVar.L;
        float f18 = bVar.N;
        constraintWidget.f3193j = i38;
        constraintWidget.f3196m = i39;
        if (i40 == Integer.MAX_VALUE) {
            i40 = 0;
        }
        constraintWidget.f3197n = i40;
        constraintWidget.f3198o = f18;
        if (f18 > f10 && f18 < 1.0f && i38 == 0) {
            constraintWidget.f3193j = 2;
        }
        int i41 = bVar.I;
        int i42 = bVar.K;
        int i43 = bVar.M;
        float f19 = bVar.O;
        constraintWidget.f3194k = i41;
        constraintWidget.f3199p = i42;
        constraintWidget.f3200q = i43 == Integer.MAX_VALUE ? 0 : i43;
        constraintWidget.f3201r = f19;
        if (f19 <= f10 || f19 >= 1.0f || i41 != 0) {
            return;
        }
        constraintWidget.f3194k = 2;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    public final View b(int i10) {
        return this.f3371a.get(i10);
    }

    public final ConstraintWidget c(View view) {
        if (view == this) {
            return this.f3373c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f3407l0;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public final void d(AttributeSet attributeSet, int i10) {
        d dVar = this.f3373c;
        dVar.W = this;
        c cVar = this.f3384o;
        dVar.f3261k0 = cVar;
        dVar.f3260j0.f18863f = cVar;
        this.f3371a.put(getId(), this);
        this.f3379j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18506c, i10, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == 9) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == 10) {
                    this.f3374e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3374e);
                } else if (index == 7) {
                    this.f3375f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3375f);
                } else if (index == 8) {
                    this.f3376g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f3376g);
                } else if (index == 89) {
                    this.f3378i = typedArrayObtainStyledAttributes.getInt(index, this.f3378i);
                } else if (index == 38) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            f(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f3380k = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
                        this.f3379j = aVar;
                        aVar.h(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f3379j = null;
                    }
                    this.f3381l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i12 = this.f3378i;
        dVar.f3268t0 = i12;
        androidx.constraintlayout.solver.c.f3141p = (i12 & 256) == 256;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f3372b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).o(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    public final boolean e() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    public void f(int i10) {
        this.f3380k = new z3.a(getContext(), this, i10);
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f3377h = true;
        super.forceLayout();
    }

    public final void g(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f3384o;
        int i14 = cVar.f3424e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f3375f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f3376g, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int getMaxHeight() {
        return this.f3376g;
    }

    public int getMaxWidth() {
        return this.f3375f;
    }

    public int getMinHeight() {
        return this.f3374e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.f3373c.f3268t0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0095 A[PHI: r15
  0x0095: PHI (r15v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r15v1 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
  (r15v32 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:21:0x0093, B:17:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:247:0x0468  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3 A[PHI: r12
  0x00c3: PHI (r12v3 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r12v2 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
  (r12v28 androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:35:0x00c1, B:31:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    public final void h(d dVar, int i10, int i11, int i12) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        int i13;
        int iMax;
        int iMax2;
        boolean z10;
        y3.b bVar;
        y3.b.InterfaceC0220b interfaceC0220b;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean zH;
        y3.b bVar2;
        d dVar2;
        int i18;
        boolean z11;
        ArrayList<ConstraintWidget> arrayList;
        int i19;
        y3.b.InterfaceC0220b interfaceC0220b2;
        y3.b.InterfaceC0220b interfaceC0220b3;
        boolean z12;
        y3.b bVar3;
        e eVar;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean zH2;
        int i24;
        boolean z13;
        boolean z14;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i25 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        c cVar = this.f3384o;
        cVar.f3422b = iMax3;
        cVar.f3423c = iMax4;
        cVar.d = paddingWidth;
        cVar.f3424e = i25;
        cVar.f3425f = i11;
        cVar.f3426g = i12;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if (e()) {
            iMax5 = iMax6;
        }
        int i26 = size - paddingWidth;
        int i27 = size2 - i25;
        int i28 = cVar.f3424e;
        int i29 = cVar.d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (childCount == 0) {
                    i13 = Integer.MIN_VALUE;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviour;
                    iMax = Math.max(0, this.d);
                    dimensionBehaviour2 = dimensionBehaviour4;
                }
            } else if (mode != 1073741824) {
                dimensionBehaviour = dimensionBehaviour3;
            } else {
                iMax = Math.min(this.f3375f - i29, i26);
                dimensionBehaviour2 = dimensionBehaviour3;
                i13 = Integer.MIN_VALUE;
            }
            dimensionBehaviour2 = dimensionBehaviour;
            i13 = Integer.MIN_VALUE;
            iMax = 0;
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Integer.MIN_VALUE;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviour;
                iMax = Math.max(0, this.d);
                dimensionBehaviour2 = dimensionBehaviour5;
            } else {
                dimensionBehaviour2 = dimensionBehaviour;
                i13 = Integer.MIN_VALUE;
                iMax = i26;
            }
        }
        if (mode2 != i13) {
            if (mode2 == 0) {
                dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (childCount == 0) {
                    iMax2 = Math.max(0, this.f3374e);
                }
            } else if (mode2 == 1073741824) {
                iMax2 = Math.min(this.f3376g - i28, i27);
            }
            iMax2 = 0;
        } else {
            dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f3374e);
            } else {
                iMax2 = i27;
            }
        }
        int iO = dVar.o();
        e eVar2 = dVar.f3260j0;
        if (iMax != iO || iMax2 != dVar.m()) {
            eVar2.f18861c = true;
        }
        dVar.P = 0;
        dVar.Q = 0;
        int i30 = this.f3375f - i29;
        int[] iArr = dVar.f3203u;
        iArr[0] = i30;
        iArr[1] = this.f3376g - i28;
        dVar.S = 0;
        dVar.T = 0;
        dVar.z(dimensionBehaviour2);
        dVar.B(iMax);
        dVar.A(dimensionBehaviour3);
        dVar.y(iMax2);
        int i31 = this.d - i29;
        if (i31 < 0) {
            i31 = 0;
        }
        dVar.S = i31;
        int i32 = this.f3374e - i28;
        if (i32 < 0) {
            i32 = 0;
        }
        dVar.T = i32;
        dVar.f3264n0 = iMax5;
        dVar.f3265o0 = iMax3;
        y3.b bVar4 = dVar.f3259i0;
        bVar4.getClass();
        y3.b.InterfaceC0220b interfaceC0220b4 = dVar.f3261k0;
        int size3 = dVar.f18703h0.size();
        int iO2 = dVar.o();
        int iM = dVar.m();
        boolean z15 = (i10 & 128) == 128;
        if (z15) {
            z10 = true;
        } else if ((i10 & 64) == 64) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            for (int i33 = 0; i33 < size3; i33++) {
                ConstraintWidget constraintWidget = dVar.f18703h0.get(i33);
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.J;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z16 = (dimensionBehaviour6 == dimensionBehaviour7) && (dimensionBehaviourArr[1] == dimensionBehaviour7) && constraintWidget.N > 0.0f;
                if ((constraintWidget.t() && z16) || ((constraintWidget.u() && z16) || (constraintWidget instanceof h) || constraintWidget.t() || constraintWidget.u())) {
                    z10 = false;
                    break;
                }
            }
        }
        if (z10 && ((mode == 1073741824 && mode2 == 1073741824) || z15)) {
            int iMin = Math.min(dVar.f3203u[0], i26);
            int iMin2 = Math.min(dVar.f3203u[1], i27);
            if (mode != 1073741824 || dVar.o() == iMin) {
                eVar = eVar2;
            } else {
                dVar.B(iMin);
                eVar = eVar2;
                eVar.f18860b = true;
            }
            if (mode2 == 1073741824 && dVar.m() != iMin2) {
                dVar.y(iMin2);
                eVar.f18860b = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z17 = z15 & true;
                boolean z18 = eVar.f18860b;
                d dVar3 = eVar.f18859a;
                if (z18 || eVar.f18861c) {
                    for (ConstraintWidget constraintWidget2 : dVar3.f18703h0) {
                        constraintWidget2.f3179a = false;
                        constraintWidget2.d.n();
                        constraintWidget2.f3185e.m();
                    }
                    i24 = 0;
                    dVar3.f3179a = false;
                    dVar3.d.n();
                    dVar3.f3185e.m();
                    eVar.f18861c = false;
                } else {
                    i24 = 0;
                }
                eVar.b(eVar.d);
                dVar3.P = i24;
                dVar3.Q = i24;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourL = dVar3.l(i24);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourL2 = dVar3.l(1);
                if (eVar.f18860b) {
                    eVar.c();
                }
                int iP = dVar3.p();
                int iQ = dVar3.q();
                androidx.constraintlayout.solver.widgets.analyzer.c cVar2 = dVar3.d;
                interfaceC0220b = interfaceC0220b4;
                cVar2.f3232h.d(iP);
                androidx.constraintlayout.solver.widgets.analyzer.d dVar4 = dVar3.f3185e;
                i15 = iO2;
                dVar4.f3232h.d(iQ);
                eVar.g();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                i16 = iM;
                ArrayList<WidgetRun> arrayList2 = eVar.f18862e;
                bVar = bVar4;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar = cVar2.f3229e;
                i14 = size3;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = dVar4.f3229e;
                if (dimensionBehaviourL == dimensionBehaviour8 || dimensionBehaviourL2 == dimensionBehaviour8) {
                    if (z17) {
                        Iterator<WidgetRun> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            if (!it.next().k()) {
                                z17 = false;
                                break;
                            }
                        }
                    }
                    if (z17 && dimensionBehaviourL == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        dVar3.z(ConstraintWidget.DimensionBehaviour.FIXED);
                        dVar3.B(eVar.d(dVar3, 0));
                        aVar.d(dVar3.o());
                    }
                    if (z17 && dimensionBehaviourL2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        dVar3.A(ConstraintWidget.DimensionBehaviour.FIXED);
                        dVar3.y(eVar.d(dVar3, 1));
                        aVar2.d(dVar3.m());
                    }
                } else {
                    mode2 = mode2;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dVar3.J[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour9 == dimensionBehaviour10 || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    int iO3 = dVar3.o() + iP;
                    cVar2.f3233i.d(iO3);
                    aVar.d(iO3 - iP);
                    eVar.g();
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = dVar3.J[1];
                    if (dimensionBehaviour11 == dimensionBehaviour10 || dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        int iM2 = dVar3.m() + iQ;
                        dVar4.f3233i.d(iM2);
                        aVar2.d(iM2 - iQ);
                    }
                    eVar.g();
                    z13 = true;
                } else {
                    z13 = false;
                }
                for (WidgetRun widgetRun : arrayList2) {
                    if (widgetRun.f3227b != dVar3 || widgetRun.f3231g) {
                        widgetRun.e();
                    }
                }
                Iterator<WidgetRun> it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z14 = true;
                        break;
                    }
                    WidgetRun next = it2.next();
                    if (z13 || next.f3227b != dVar3) {
                        if (!next.f3232h.f3222j || ((!next.f3233i.f3222j && !(next instanceof y3.f)) || (!next.f3229e.f3222j && !(next instanceof y3.c) && !(next instanceof y3.f)))) {
                            z14 = false;
                            break;
                        }
                    }
                }
                dVar3.z(dimensionBehaviourL);
                dVar3.A(dimensionBehaviourL2);
                zH = z14;
                i20 = mode2;
                i22 = 1073741824;
                i17 = 2;
            } else {
                bVar = bVar4;
                i20 = mode2;
                interfaceC0220b = interfaceC0220b4;
                i14 = size3;
                i15 = iO2;
                i16 = iM;
                boolean z19 = eVar.f18860b;
                d dVar5 = eVar.f18859a;
                if (z19) {
                    for (ConstraintWidget constraintWidget3 : dVar5.f18703h0) {
                        constraintWidget3.f3179a = false;
                        androidx.constraintlayout.solver.widgets.analyzer.c cVar3 = constraintWidget3.d;
                        cVar3.f3229e.f3222j = false;
                        cVar3.f3231g = false;
                        cVar3.n();
                        androidx.constraintlayout.solver.widgets.analyzer.d dVar6 = constraintWidget3.f3185e;
                        dVar6.f3229e.f3222j = false;
                        dVar6.f3231g = false;
                        dVar6.m();
                    }
                    i21 = 0;
                    dVar5.f3179a = false;
                    androidx.constraintlayout.solver.widgets.analyzer.c cVar4 = dVar5.d;
                    cVar4.f3229e.f3222j = false;
                    cVar4.f3231g = false;
                    cVar4.n();
                    androidx.constraintlayout.solver.widgets.analyzer.d dVar7 = dVar5.f3185e;
                    dVar7.f3229e.f3222j = false;
                    dVar7.f3231g = false;
                    dVar7.m();
                    eVar.c();
                } else {
                    i21 = 0;
                }
                eVar.b(eVar.d);
                dVar5.P = i21;
                dVar5.Q = i21;
                dVar5.d.f3232h.d(i21);
                dVar5.f3185e.f3232h.d(i21);
                i22 = 1073741824;
                if (mode == 1073741824) {
                    i23 = 1;
                    zH2 = dVar.H(i21, z15) & true;
                    i17 = 1;
                } else {
                    i23 = 1;
                    i17 = 0;
                    zH2 = true;
                }
                if (i20 == 1073741824) {
                    zH = zH2 & dVar.H(i23, z15);
                    i17++;
                } else {
                    zH = zH2;
                }
            }
            if (zH) {
                dVar.C(mode == i22, i20 == i22);
            }
        } else {
            bVar = bVar4;
            interfaceC0220b = interfaceC0220b4;
            i14 = size3;
            i15 = iO2;
            i16 = iM;
            i17 = 0;
            zH = false;
        }
        if (zH && i17 == 2) {
            return;
        }
        if (i14 > 0) {
            int size4 = dVar.f18703h0.size();
            y3.b.InterfaceC0220b interfaceC0220b5 = dVar.f3261k0;
            int i34 = 0;
            while (i34 < size4) {
                ConstraintWidget constraintWidget4 = dVar.f18703h0.get(i34);
                if ((constraintWidget4 instanceof f) || (constraintWidget4.d.f3229e.f3222j && constraintWidget4.f3185e.f3229e.f3222j)) {
                    bVar3 = bVar;
                } else {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourL3 = constraintWidget4.l(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourL4 = constraintWidget4.l(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourL3 == dimensionBehaviour12 && constraintWidget4.f3193j != 1 && dimensionBehaviourL4 == dimensionBehaviour12 && constraintWidget4.f3194k != 1) {
                        bVar3 = bVar;
                    } else {
                        bVar3 = bVar;
                        bVar3.a(interfaceC0220b5, constraintWidget4, false);
                    }
                }
                i34++;
                bVar = bVar3;
            }
            bVar2 = bVar;
            ConstraintLayout constraintLayout = ((c) interfaceC0220b5).f3421a;
            int childCount2 = constraintLayout.getChildCount();
            for (int i35 = 0; i35 < childCount2; i35++) {
                View childAt = constraintLayout.getChildAt(i35);
                if (childAt instanceof Placeholder) {
                    Placeholder placeholder = (Placeholder) childAt;
                    if (placeholder.f3439b != null) {
                        b bVar5 = (b) placeholder.getLayoutParams();
                        b bVar6 = (b) placeholder.f3439b.getLayoutParams();
                        ConstraintWidget constraintWidget5 = bVar6.f3407l0;
                        constraintWidget5.X = 0;
                        ConstraintWidget constraintWidget6 = bVar5.f3407l0;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = constraintWidget6.J[0];
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                        if (dimensionBehaviour13 != dimensionBehaviour14) {
                            constraintWidget6.B(constraintWidget5.o());
                        }
                        ConstraintWidget constraintWidget7 = bVar5.f3407l0;
                        if (constraintWidget7.J[1] != dimensionBehaviour14) {
                            constraintWidget7.y(bVar6.f3407l0.m());
                        }
                        bVar6.f3407l0.X = 8;
                    }
                }
            }
            ArrayList<ConstraintHelper> arrayList3 = constraintLayout.f3372b;
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i36 = 0; i36 < size5; i36++) {
                    arrayList3.get(i36).getClass();
                }
            }
        } else {
            bVar2 = bVar;
        }
        int i37 = dVar.f3268t0;
        ArrayList<ConstraintWidget> arrayList4 = bVar2.f18845a;
        int size6 = arrayList4.size();
        int i38 = i15;
        int i39 = i16;
        if (i14 > 0) {
            bVar2.b(dVar, i38, i39);
        }
        if (size6 > 0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar.J;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = dimensionBehaviourArr2[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z20 = dimensionBehaviour15 == dimensionBehaviour16;
            boolean z21 = dimensionBehaviourArr2[1] == dimensionBehaviour16;
            int iO4 = dVar.o();
            d dVar8 = bVar2.f18847c;
            int iMax7 = Math.max(iO4, dVar8.S);
            int iMax8 = Math.max(dVar.m(), dVar8.T);
            int i40 = 0;
            boolean zA = false;
            while (i40 < size6) {
                ConstraintWidget constraintWidget8 = arrayList4.get(i40);
                if (constraintWidget8 instanceof h) {
                    int iO5 = constraintWidget8.o();
                    int iM3 = constraintWidget8.m();
                    interfaceC0220b3 = interfaceC0220b;
                    boolean zA2 = zA | bVar2.a(interfaceC0220b3, constraintWidget8, true);
                    int iO6 = constraintWidget8.o();
                    int iM4 = constraintWidget8.m();
                    if (iO6 != iO5) {
                        constraintWidget8.B(iO6);
                        if (z20 && constraintWidget8.p() + constraintWidget8.L > iMax7) {
                            iMax7 = Math.max(iMax7, constraintWidget8.k(ConstraintAnchor.Type.RIGHT).c() + constraintWidget8.p() + constraintWidget8.L);
                        }
                        z12 = true;
                    } else {
                        z12 = zA2;
                    }
                    if (iM4 != iM3) {
                        constraintWidget8.y(iM4);
                        if (z21 && constraintWidget8.q() + constraintWidget8.M > iMax8) {
                            iMax8 = Math.max(iMax8, constraintWidget8.k(ConstraintAnchor.Type.BOTTOM).c() + constraintWidget8.q() + constraintWidget8.M);
                        }
                        z12 = true;
                    }
                    zA = ((h) constraintWidget8).f3305p0 | z12;
                } else {
                    interfaceC0220b3 = interfaceC0220b;
                }
                i40++;
                interfaceC0220b = interfaceC0220b3;
                i37 = i37;
            }
            i18 = i37;
            y3.b.InterfaceC0220b interfaceC0220b6 = interfaceC0220b;
            int i41 = 0;
            for (int i42 = 2; i41 < i42; i42 = 2) {
                int i43 = 0;
                while (i43 < size6) {
                    ConstraintWidget constraintWidget9 = arrayList4.get(i43);
                    if ((!(constraintWidget9 instanceof x3.a) || (constraintWidget9 instanceof h)) && !(constraintWidget9 instanceof f)) {
                        if (constraintWidget9.X != 8 && ((!constraintWidget9.d.f3229e.f3222j || !constraintWidget9.f3185e.f3229e.f3222j) && !(constraintWidget9 instanceof h))) {
                            int iO7 = constraintWidget9.o();
                            int iM5 = constraintWidget9.m();
                            arrayList = arrayList4;
                            int i44 = constraintWidget9.R;
                            i19 = size6;
                            zA |= bVar2.a(interfaceC0220b6, constraintWidget9, true);
                            int iO8 = constraintWidget9.o();
                            interfaceC0220b2 = interfaceC0220b6;
                            int iM6 = constraintWidget9.m();
                            if (iO8 != iO7) {
                                constraintWidget9.B(iO8);
                                if (z20 && constraintWidget9.p() + constraintWidget9.L > iMax7) {
                                    iMax7 = Math.max(iMax7, constraintWidget9.k(ConstraintAnchor.Type.RIGHT).c() + constraintWidget9.p() + constraintWidget9.L);
                                }
                                zA = true;
                            }
                            if (iM6 != iM5) {
                                constraintWidget9.y(iM6);
                                if (z21 && constraintWidget9.q() + constraintWidget9.M > iMax8) {
                                    iMax8 = Math.max(iMax8, constraintWidget9.k(ConstraintAnchor.Type.BOTTOM).c() + constraintWidget9.q() + constraintWidget9.M);
                                }
                                zA = true;
                            }
                            if (constraintWidget9.f3205w && i44 != constraintWidget9.R) {
                                zA = true;
                            }
                        }
                        i43++;
                        size6 = i19;
                        arrayList4 = arrayList;
                        interfaceC0220b6 = interfaceC0220b2;
                    }
                    interfaceC0220b2 = interfaceC0220b6;
                    arrayList = arrayList4;
                    i19 = size6;
                    i43++;
                    size6 = i19;
                    arrayList4 = arrayList;
                    interfaceC0220b6 = interfaceC0220b2;
                }
                y3.b.InterfaceC0220b interfaceC0220b7 = interfaceC0220b6;
                ArrayList<ConstraintWidget> arrayList5 = arrayList4;
                int i45 = size6;
                if (zA) {
                    bVar2.b(dVar, i38, i39);
                    zA = false;
                }
                i41++;
                size6 = i45;
                arrayList4 = arrayList5;
                interfaceC0220b6 = interfaceC0220b7;
            }
            dVar2 = dVar;
            if (zA) {
                bVar2.b(dVar2, i38, i39);
                if (dVar.o() < iMax7) {
                    dVar2.B(iMax7);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (dVar.m() < iMax8) {
                    dVar2.y(iMax8);
                    z11 = true;
                }
                if (z11) {
                    bVar2.b(dVar2, i38, i39);
                }
            }
        } else {
            dVar2 = dVar;
            i18 = i37;
        }
        int i46 = i18;
        dVar2.f3268t0 = i46;
        androidx.constraintlayout.solver.c.f3141p = (i46 & 256) == 256;
    }

    public final void i(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.f3382m == null) {
                this.f3382m = new HashMap<>();
            }
            int iIndexOf = str.indexOf(PackagingURIHelper.FORWARD_SLASH_STRING);
            if (iIndexOf != -1) {
                str = str.substring(iIndexOf + 1);
            }
            this.f3382m.put(str, Integer.valueOf(num.intValue()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = bVar.f3407l0;
            if ((childAt.getVisibility() != 8 || bVar.Y || bVar.Z || zIsInEditMode) && !bVar.f3387a0) {
                int iP = constraintWidget.p();
                int iQ = constraintWidget.q();
                int iO = constraintWidget.o() + iP;
                int iM = constraintWidget.m() + iQ;
                childAt.layout(iP, iQ, iO, iM);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iP, iQ, iO, iM);
                }
            }
        }
        ArrayList<ConstraintHelper> arrayList = this.f3372b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.get(i15).n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x017f  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        ConstraintWidget constraintWidget;
        boolean zE = e();
        d dVar = this.f3373c;
        dVar.f3262l0 = zE;
        if (this.f3377h) {
            this.f3377h = false;
            int childCount = getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    z10 = false;
                    break;
                } else {
                    if (getChildAt(i12).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i13 = 0; i13 < childCount2; i13++) {
                    ConstraintWidget constraintWidgetC = c(getChildAt(i13));
                    if (constraintWidgetC != null) {
                        constraintWidgetC.v();
                    }
                }
                if (zIsInEditMode) {
                    for (int i14 = 0; i14 < childCount2; i14++) {
                        View childAt = getChildAt(i14);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            i(resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 != 0) {
                                View viewFindViewById = this.f3371a.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id2)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                if (viewFindViewById != this) {
                                    constraintWidget = viewFindViewById == null ? null : ((b) viewFindViewById.getLayoutParams()).f3407l0;
                                }
                                constraintWidget.Y = resourceName;
                            }
                            constraintWidget = dVar;
                            constraintWidget.Y = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f3381l != -1) {
                    for (int i15 = 0; i15 < childCount2; i15++) {
                        View childAt2 = getChildAt(i15);
                        if (childAt2.getId() == this.f3381l && (childAt2 instanceof Constraints)) {
                            this.f3379j = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                androidx.constraintlayout.widget.a aVar = this.f3379j;
                if (aVar != null) {
                    aVar.c(this);
                }
                dVar.f18703h0.clear();
                ArrayList<ConstraintHelper> arrayList = this.f3372b;
                int size = arrayList.size();
                if (size > 0) {
                    for (int i16 = 0; i16 < size; i16++) {
                        ConstraintHelper constraintHelper = arrayList.get(i16);
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f3367e);
                        }
                        x3.b bVar = constraintHelper.d;
                        if (bVar != null) {
                            bVar.b();
                            for (int i17 = 0; i17 < constraintHelper.f3365b; i17++) {
                                int i18 = constraintHelper.f3364a[i17];
                                View viewB = b(i18);
                                if (viewB == null) {
                                    Integer numValueOf = Integer.valueOf(i18);
                                    HashMap<Integer, String> map = constraintHelper.f3369g;
                                    String str = map.get(numValueOf);
                                    int iH = constraintHelper.h(this, str);
                                    if (iH != 0) {
                                        constraintHelper.f3364a[i17] = iH;
                                        map.put(Integer.valueOf(iH), str);
                                        viewB = b(iH);
                                    }
                                }
                                if (viewB != null) {
                                    constraintHelper.d.a(c(viewB));
                                }
                            }
                            constraintHelper.d.c();
                        }
                    }
                }
                for (int i19 = 0; i19 < childCount2; i19++) {
                    View childAt3 = getChildAt(i19);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f3438a == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.f3440c);
                        }
                        View viewFindViewById2 = findViewById(placeholder.f3438a);
                        placeholder.f3439b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((b) viewFindViewById2.getLayoutParams()).f3387a0 = true;
                            placeholder.f3439b.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                SparseArray<ConstraintWidget> sparseArray = this.f3383n;
                sparseArray.clear();
                sparseArray.put(0, dVar);
                sparseArray.put(getId(), dVar);
                for (int i20 = 0; i20 < childCount2; i20++) {
                    View childAt4 = getChildAt(i20);
                    sparseArray.put(childAt4.getId(), c(childAt4));
                }
                for (int i21 = 0; i21 < childCount2; i21++) {
                    View childAt5 = getChildAt(i21);
                    ConstraintWidget constraintWidgetC2 = c(childAt5);
                    if (constraintWidgetC2 != null) {
                        b bVar2 = (b) childAt5.getLayoutParams();
                        dVar.f18703h0.add(constraintWidgetC2);
                        ConstraintWidget constraintWidget2 = constraintWidgetC2.K;
                        if (constraintWidget2 != null) {
                            ((x3.c) constraintWidget2).f18703h0.remove(constraintWidgetC2);
                            constraintWidgetC2.K = null;
                        }
                        constraintWidgetC2.K = dVar;
                        a(zIsInEditMode, childAt5, constraintWidgetC2, bVar2, sparseArray);
                    }
                }
            }
            if (z10) {
                dVar.I();
            }
        }
        h(dVar, this.f3378i, i10, i11);
        g(i10, i11, dVar.o(), dVar.m(), dVar.u0, dVar.f3269v0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget constraintWidgetC = c(view);
        if ((view instanceof Guideline) && !(constraintWidgetC instanceof f)) {
            b bVar = (b) view.getLayoutParams();
            f fVar = new f();
            bVar.f3407l0 = fVar;
            bVar.Y = true;
            fVar.E(bVar.R);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.p();
            ((b) view.getLayoutParams()).Z = true;
            ArrayList<ConstraintHelper> arrayList = this.f3372b;
            if (!arrayList.contains(constraintHelper)) {
                arrayList.add(constraintHelper);
            }
        }
        this.f3371a.put(view.getId(), view);
        this.f3377h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f3371a.remove(view.getId());
        ConstraintWidget constraintWidgetC = c(view);
        this.f3373c.f18703h0.remove(constraintWidgetC);
        constraintWidgetC.K = null;
        this.f3372b.remove(view);
        this.f3377h = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f3377h = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.a aVar) {
        this.f3379j = aVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        int id2 = getId();
        SparseArray<View> sparseArray = this.f3371a;
        sparseArray.remove(id2);
        super.setId(i10);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f3376g) {
            return;
        }
        this.f3376g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f3375f) {
            return;
        }
        this.f3375f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f3374e) {
            return;
        }
        this.f3374e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.d) {
            return;
        }
        this.d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(z3.b bVar) {
        z3.a aVar = this.f3380k;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f3378i = i10;
        this.f3373c.f3268t0 = i10;
        androidx.constraintlayout.solver.c.f3141p = (i10 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
