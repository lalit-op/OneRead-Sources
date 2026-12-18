package v3;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f16942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16943b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u3.b[] f16948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u3.a f16949i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f16953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f16954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[] f16955o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f16956p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f16957q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashMap<String, r> f16961v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashMap<String, q> f16962w;
    public HashMap<String, g> x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public l[] f16963y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16944c = -1;
    public final p d = new p();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f16945e = new p();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f16946f = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f16947g = new m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16950j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16951k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16952l = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float[] f16958r = new float[4];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList<p> f16959s = new ArrayList<>();
    public final float[] t = new float[1];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<c> f16960u = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f16964z = -1;

    public n(View view) {
        this.f16942a = view;
        this.f16943b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).getClass();
        }
    }

    public final float a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f16952l;
            if (f12 != 1.0d) {
                float f13 = this.f16951k;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = (f10 - f13) * f12;
                }
            }
        }
        u3.c cVar = this.d.f16966a;
        float f14 = Float.NaN;
        for (p pVar : this.f16959s) {
            u3.c cVar2 = pVar.f16966a;
            if (cVar2 != null) {
                float f15 = pVar.f16968c;
                if (f15 < f10) {
                    cVar = cVar2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = pVar.f16968c;
                }
            }
        }
        if (cVar != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d = (f10 - f11) / f16;
            f10 = (((float) cVar.a(d)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d);
            }
        }
        return f10;
    }

    public final void b(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.t;
        float fA = a(f10, fArr2);
        u3.b[] bVarArr = this.f16948h;
        p pVar = this.d;
        int i10 = 0;
        if (bVarArr == null) {
            p pVar2 = this.f16945e;
            float f13 = pVar2.f16969e - pVar.f16969e;
            float f14 = pVar2.f16970f - pVar.f16970f;
            float f15 = pVar2.f16971g - pVar.f16971g;
            float f16 = (pVar2.f16972h - pVar.f16972h) + f14;
            fArr[0] = ((f15 + f13) * f11) + ((1.0f - f11) * f13);
            fArr[1] = (f16 * f12) + ((1.0f - f12) * f14);
            return;
        }
        double d = fA;
        bVarArr[0].f(d, this.f16955o);
        this.f16948h[0].c(d, this.f16954n);
        float f17 = fArr2[0];
        while (true) {
            dArr = this.f16955o;
            if (i10 >= dArr.length) {
                break;
            }
            dArr[i10] = dArr[i10] * ((double) f17);
            i10++;
        }
        u3.a aVar = this.f16949i;
        if (aVar == null) {
            int[] iArr = this.f16953m;
            double[] dArr2 = this.f16954n;
            pVar.getClass();
            p.d(f11, f12, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f16954n;
        if (dArr3.length > 0) {
            aVar.c(d, dArr3);
            this.f16949i.f(d, this.f16955o);
            int[] iArr2 = this.f16953m;
            double[] dArr4 = this.f16955o;
            double[] dArr5 = this.f16954n;
            pVar.getClass();
            p.d(f11, f12, fArr, iArr2, dArr4, dArr5);
        }
    }

    public final float c() {
        float[] fArr = new float[2];
        float f10 = 1.0f / 99;
        double d = 0.0d;
        double d10 = 0.0d;
        int i10 = 0;
        float fHypot = 0.0f;
        while (i10 < 100) {
            float f11 = i10 * f10;
            double dA = f11;
            p pVar = this.d;
            u3.c cVar = pVar.f16966a;
            float f12 = Float.NaN;
            float f13 = 0.0f;
            for (p pVar2 : this.f16959s) {
                float f14 = f10;
                u3.c cVar2 = pVar2.f16966a;
                if (cVar2 != null) {
                    float f15 = pVar2.f16968c;
                    if (f15 < f11) {
                        f13 = f15;
                        cVar = cVar2;
                    } else if (Float.isNaN(f12)) {
                        f12 = pVar2.f16968c;
                    }
                }
                f10 = f14;
            }
            float f16 = f10;
            if (cVar != null) {
                if (Float.isNaN(f12)) {
                    f12 = 1.0f;
                }
                float f17 = f12 - f13;
                dA = (((float) cVar.a((f11 - f13) / f17)) * f17) + f13;
            }
            this.f16948h[0].c(dA, this.f16954n);
            pVar.c(this.f16953m, this.f16954n, fArr, 0);
            if (i10 > 0) {
                fHypot = (float) (Math.hypot(d10 - ((double) fArr[1]), d - ((double) fArr[0])) + ((double) fHypot));
            }
            d = fArr[0];
            d10 = fArr[1];
            i10++;
            f10 = f16;
        }
        return fHypot;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0229  */
    /* JADX WARN: Code duplicated, block: B:102:0x0231  */
    /* JADX WARN: Code duplicated, block: B:103:0x0234  */
    /* JADX WARN: Code duplicated, block: B:105:0x023a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0242  */
    /* JADX WARN: Code duplicated, block: B:112:0x0248  */
    /* JADX WARN: Code duplicated, block: B:114:0x024f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x0277  */
    /* JADX WARN: Code duplicated, block: B:121:0x027b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0280  */
    /* JADX WARN: Code duplicated, block: B:125:0x0286  */
    /* JADX WARN: Code duplicated, block: B:126:0x028b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0292  */
    /* JADX WARN: Code duplicated, block: B:130:0x0297  */
    /* JADX WARN: Code duplicated, block: B:131:0x029b  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x02af  */
    /* JADX WARN: Code duplicated, block: B:141:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02da  */
    /* JADX WARN: Code duplicated, block: B:150:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:159:0x0307  */
    /* JADX WARN: Code duplicated, block: B:161:0x0315  */
    /* JADX WARN: Code duplicated, block: B:164:0x031e  */
    /* JADX WARN: Code duplicated, block: B:166:0x032c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0338  */
    /* JADX WARN: Code duplicated, block: B:174:0x0342  */
    /* JADX WARN: Code duplicated, block: B:177:0x0349  */
    /* JADX WARN: Code duplicated, block: B:180:0x0353 A[LOOP:7: B:178:0x034d->B:180:0x0353, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x0362  */
    /* JADX WARN: Code duplicated, block: B:184:0x0364  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:251:0x0403 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x021b A[EDGE_INSN: B:278:0x021b->B:95:0x021b BREAK  A[LOOP:5: B:92:0x01f7->B:94:0x01fc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x04e9 A[EDGE_INSN: B:279:0x04e9->B:225:0x04e9 BREAK  A[LOOP:6: B:110:0x0243->B:224:0x04e3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc A[LOOP:5: B:92:0x01f7->B:94:0x01fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0221  */
    /* JADX WARN: Code duplicated, block: B:99:0x0226  */
    public final boolean d(float f10, long j10, View view, j3.c cVar) {
        boolean zD;
        r.d dVar;
        float f11;
        p pVar;
        float degrees;
        int i10;
        int i11;
        boolean z10;
        HashMap<String, q> map;
        int i12;
        u3.b[] bVarArr;
        m mVar;
        int i13;
        l[] lVarArr;
        l lVar;
        boolean z11;
        boolean z12;
        float f12;
        float f13;
        boolean z13;
        float f14;
        float f15;
        float f16;
        MotionLayout.h hVar;
        ArrayList<MotionLayout.h> arrayList;
        Iterator<MotionLayout.h> it;
        View viewFindViewById;
        boolean z14;
        RectF rectF;
        RectF rectF2;
        boolean z15;
        boolean z16;
        boolean z17;
        m mVar2;
        int i14;
        float fA = a(f10, null);
        HashMap<String, q> map2 = this.f16962w;
        if (map2 != null) {
            Iterator<q> it2 = map2.values().iterator();
            while (it2.hasNext()) {
                it2.next().c(view, fA);
            }
        }
        HashMap<String, r> map3 = this.f16961v;
        if (map3 != null) {
            dVar = null;
            zD = false;
            for (r rVar : map3.values()) {
                if (rVar instanceof r.d) {
                    dVar = (r.d) rVar;
                } else {
                    zD |= rVar.d(fA, j10, view, cVar);
                }
            }
        } else {
            zD = false;
            dVar = null;
        }
        u3.b[] bVarArr2 = this.f16948h;
        p pVar2 = this.d;
        if (bVarArr2 != null) {
            double d = fA;
            bVarArr2[0].c(d, this.f16954n);
            this.f16948h[0].f(d, this.f16955o);
            u3.a aVar = this.f16949i;
            if (aVar != null) {
                double[] dArr = this.f16954n;
                if (dArr.length > 0) {
                    aVar.c(d, dArr);
                    this.f16949i.f(d, this.f16955o);
                }
            }
            int[] iArr = this.f16953m;
            double[] dArr2 = this.f16954n;
            double[] dArr3 = this.f16955o;
            float f17 = pVar2.f16969e;
            float f18 = pVar2.f16970f;
            float f19 = pVar2.f16971g;
            float f20 = pVar2.f16972h;
            if (iArr.length != 0) {
                f11 = f17;
                if (pVar2.f16977m.length <= iArr[iArr.length - 1]) {
                    int i15 = iArr[iArr.length - 1] + 1;
                    pVar2.f16977m = new double[i15];
                    pVar2.f16978n = new double[i15];
                }
            } else {
                f11 = f17;
            }
            float f21 = f18;
            float f22 = f19;
            Arrays.fill(pVar2.f16977m, Double.NaN);
            for (int i16 = 0; i16 < iArr.length; i16++) {
                double[] dArr4 = pVar2.f16977m;
                int i17 = iArr[i16];
                dArr4[i17] = dArr2[i16];
                pVar2.f16978n[i17] = dArr3[i16];
            }
            int i18 = 0;
            float f23 = Float.NaN;
            float f24 = 0.0f;
            float f25 = 0.0f;
            float f26 = f11;
            float f27 = f20;
            float f28 = 0.0f;
            float f29 = 0.0f;
            while (true) {
                double[] dArr5 = pVar2.f16977m;
                if (i18 >= dArr5.length) {
                    break;
                }
                if (!Double.isNaN(dArr5[i18])) {
                    float f30 = (float) (Double.isNaN(pVar2.f16977m[i18]) ? 0.0d : pVar2.f16977m[i18] + 0.0d);
                    float f31 = (float) pVar2.f16978n[i18];
                    if (i18 == 1) {
                        f25 = f31;
                        f26 = f30;
                    } else if (i18 == 2) {
                        f29 = f31;
                        f21 = f30;
                    } else if (i18 == 3) {
                        f28 = f31;
                        f22 = f30;
                    } else if (i18 == 4) {
                        f24 = f31;
                        f27 = f30;
                    } else if (i18 == 5) {
                        f23 = f30;
                    }
                }
                i18++;
            }
            if (Float.isNaN(f23)) {
                degrees = Float.NaN;
                pVar = pVar2;
                if (!Float.isNaN(Float.NaN)) {
                }
                float f32 = f26 + 0.5f;
                int i19 = (int) f32;
                float f33 = f21 + 0.5f;
                int i20 = (int) f33;
                int i21 = (int) (f32 + f22);
                int i22 = (int) (f33 + f27);
                i10 = i21 - i19;
                i11 = i22 - i20;
                if (i10 == view.getMeasuredWidth() || i11 != view.getMeasuredHeight()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                }
                view.layout(i19, i20, i21, i22);
                map = this.f16962w;
                if (map != null) {
                    for (q qVar : map.values()) {
                        if (qVar instanceof q.d) {
                            double[] dArr6 = this.f16955o;
                            view.setRotation(((q.d) qVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
                if (dVar != null) {
                    double[] dArr7 = this.f16955o;
                    view.setRotation(dVar.b(fA, j10, view, cVar) + ((float) Math.toDegrees(Math.atan2(dArr7[1], dArr7[0]))));
                    zD = dVar.f16992h | zD;
                }
                i12 = 1;
                while (true) {
                    bVarArr = this.f16948h;
                    if (i12 < bVarArr.length) {
                        break;
                    }
                    u3.b bVar = bVarArr[i12];
                    float[] fArr = this.f16958r;
                    bVar.d(d, fArr);
                    pVar.f16975k.get(this.f16956p[i12 - 1]).g(view, fArr);
                    i12++;
                }
                mVar = this.f16946f;
                if (mVar.f16927b == 0) {
                    if (fA <= 0.0f) {
                        i14 = mVar.f16928c;
                    } else {
                        mVar2 = this.f16947g;
                        if (fA >= 1.0f) {
                            i14 = mVar2.f16928c;
                        } else if (mVar2.f16928c != mVar.f16928c) {
                            i14 = 0;
                        }
                    }
                    view.setVisibility(i14);
                }
                if (this.f16963y != null) {
                    i13 = 0;
                    while (true) {
                        lVarArr = this.f16963y;
                        if (i13 < lVarArr.length) {
                            break;
                        }
                        lVar = lVarArr[i13];
                        if (lVar.f16912j != -1) {
                            if (lVar.f16913k == null) {
                                lVar.f16913k = ((ViewGroup) view.getParent()).findViewById(lVar.f16912j);
                            }
                            rectF = lVar.f16923v;
                            l.e(rectF, lVar.f16913k, lVar.f16922u);
                            rectF2 = lVar.f16924w;
                            l.e(rectF2, view, lVar.f16922u);
                            if (rectF.intersect(rectF2)) {
                                if (lVar.f16915m) {
                                    z16 = false;
                                    lVar.f16915m = false;
                                    z11 = true;
                                } else {
                                    z16 = false;
                                    z11 = false;
                                }
                                if (lVar.f16917o) {
                                    lVar.f16917o = z16;
                                    z17 = true;
                                    z13 = true;
                                } else {
                                    z17 = true;
                                    z13 = false;
                                }
                                lVar.f16916n = z17;
                                z12 = false;
                            } else {
                                if (lVar.f16915m) {
                                    z11 = false;
                                } else {
                                    lVar.f16915m = true;
                                    z11 = true;
                                }
                                if (lVar.f16916n) {
                                    lVar.f16916n = false;
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                lVar.f16917o = true;
                                z12 = z15;
                                z13 = false;
                            }
                        } else {
                            if (lVar.f16915m) {
                                f16 = lVar.f16918p;
                                if ((lVar.t - f16) * (fA - f16) < 0.0f) {
                                    lVar.f16915m = false;
                                    z11 = true;
                                }
                                if (lVar.f16916n) {
                                    f14 = lVar.f16918p;
                                    f15 = fA - f14;
                                    if ((lVar.t - f14) * f15 >= 0.0f && f15 < 0.0f) {
                                        lVar.f16916n = false;
                                        z12 = true;
                                    }
                                    if (lVar.f16917o) {
                                        f12 = lVar.f16918p;
                                        f13 = fA - f12;
                                        if ((lVar.t - f12) * f13 >= 0.0f && f13 > 0.0f) {
                                            lVar.f16917o = false;
                                            z13 = true;
                                        }
                                    } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                        lVar.f16917o = true;
                                    }
                                    z13 = false;
                                } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                    lVar.f16916n = true;
                                }
                                z12 = false;
                                if (lVar.f16917o) {
                                    f12 = lVar.f16918p;
                                    f13 = fA - f12;
                                    if ((lVar.t - f12) * f13 >= 0.0f) {
                                    }
                                } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                    lVar.f16917o = true;
                                }
                                z13 = false;
                            } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                lVar.f16915m = true;
                            }
                            z11 = false;
                            if (lVar.f16916n) {
                                f14 = lVar.f16918p;
                                f15 = fA - f14;
                                if ((lVar.t - f14) * f15 >= 0.0f) {
                                }
                                if (lVar.f16917o) {
                                    f12 = lVar.f16918p;
                                    f13 = fA - f12;
                                    if ((lVar.t - f12) * f13 >= 0.0f) {
                                    }
                                } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                    lVar.f16917o = true;
                                }
                                z13 = false;
                            } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                lVar.f16916n = true;
                            }
                            z12 = false;
                            if (lVar.f16917o) {
                                f12 = lVar.f16918p;
                                f13 = fA - f12;
                                if ((lVar.t - f12) * f13 >= 0.0f) {
                                }
                            } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                lVar.f16917o = true;
                            }
                            z13 = false;
                        }
                        lVar.t = fA;
                        if (z12 || z11 || z13) {
                            MotionLayout motionLayout = (MotionLayout) view.getParent();
                            hVar = motionLayout.I;
                            if (hVar != null) {
                                hVar.d();
                            }
                            arrayList = motionLayout.f3004j0;
                            if (arrayList != null) {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    it.next().d();
                                }
                            }
                        }
                        if (lVar.f16908f == -1) {
                            viewFindViewById = view;
                        } else {
                            viewFindViewById = ((MotionLayout) view.getParent()).findViewById(lVar.f16908f);
                        }
                        if (z12 || lVar.f16909g == null) {
                            z14 = zD;
                        } else {
                            if (lVar.f16920r == null) {
                                try {
                                    z14 = zD;
                                    try {
                                        lVar.f16920r = viewFindViewById.getClass().getMethod(lVar.f16909g, new Class[0]);
                                    } catch (NoSuchMethodException unused) {
                                        Log.e("KeyTrigger", "Could not find method \"" + lVar.f16909g + "\"on class " + viewFindViewById.getClass().getSimpleName() + " " + a.c(viewFindViewById));
                                    }
                                } catch (NoSuchMethodException unused2) {
                                    z14 = zD;
                                }
                            } else {
                                z14 = zD;
                            }
                            try {
                                lVar.f16920r.invoke(viewFindViewById, new Object[0]);
                            } catch (Exception unused3) {
                                Log.e("KeyTrigger", "Exception in call \"" + lVar.f16909g + "\"on class " + viewFindViewById.getClass().getSimpleName() + " " + a.c(viewFindViewById));
                            }
                        }
                        if (z13 && lVar.f16910h != null) {
                            if (lVar.f16921s == null) {
                                try {
                                    lVar.f16921s = viewFindViewById.getClass().getMethod(lVar.f16910h, new Class[0]);
                                } catch (NoSuchMethodException unused4) {
                                    Log.e("KeyTrigger", "Could not find method \"" + lVar.f16910h + "\"on class " + viewFindViewById.getClass().getSimpleName() + " " + a.c(viewFindViewById));
                                }
                            }
                            try {
                                lVar.f16921s.invoke(viewFindViewById, new Object[0]);
                            } catch (Exception unused5) {
                                Log.e("KeyTrigger", "Exception in call \"" + lVar.f16910h + "\"on class " + viewFindViewById.getClass().getSimpleName() + " " + a.c(viewFindViewById));
                            }
                        }
                        if (!z11 && lVar.f16907e != null) {
                            if (lVar.f16919q == null) {
                                try {
                                    lVar.f16919q = viewFindViewById.getClass().getMethod(lVar.f16907e, new Class[0]);
                                } catch (NoSuchMethodException unused6) {
                                    Log.e("KeyTrigger", "Could not find method \"" + lVar.f16907e + "\"on class " + viewFindViewById.getClass().getSimpleName() + " " + a.c(viewFindViewById));
                                }
                            }
                            try {
                                lVar.f16919q.invoke(viewFindViewById, new Object[0]);
                            } catch (Exception unused7) {
                                Log.e("KeyTrigger", "Exception in call \"" + lVar.f16907e + "\"on class " + viewFindViewById.getClass().getSimpleName() + " " + a.c(viewFindViewById));
                            }
                        }
                        i13++;
                        zD = z14;
                    }
                }
                zD = zD;
            } else {
                pVar = pVar2;
                degrees = (float) (Math.toDegrees(Math.atan2((f24 / 2.0f) + f29, (f28 / 2.0f) + f25)) + ((double) f23) + ((double) (Float.isNaN(Float.NaN) ? 0.0f : Float.NaN)));
            }
            view.setRotation(degrees);
            float f34 = f26 + 0.5f;
            int i110 = (int) f34;
            float f35 = f21 + 0.5f;
            int i23 = (int) f35;
            int i24 = (int) (f34 + f22);
            int i25 = (int) (f35 + f27);
            i10 = i24 - i110;
            i11 = i25 - i23;
            if (i10 == view.getMeasuredWidth()) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (z10) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
            }
            view.layout(i110, i23, i24, i25);
            map = this.f16962w;
            if (map != null) {
                while (r1.hasNext()) {
                    if (qVar instanceof q.d) {
                        double[] dArr8 = this.f16955o;
                        view.setRotation(((q.d) qVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                    }
                }
            }
            if (dVar != null) {
                double[] dArr9 = this.f16955o;
                view.setRotation(dVar.b(fA, j10, view, cVar) + ((float) Math.toDegrees(Math.atan2(dArr9[1], dArr9[0]))));
                zD = dVar.f16992h | zD;
            }
            i12 = 1;
            while (true) {
                bVarArr = this.f16948h;
                if (i12 < bVarArr.length) {
                    break;
                    break;
                }
                u3.b bVar2 = bVarArr[i12];
                float[] fArr2 = this.f16958r;
                bVar2.d(d, fArr2);
                pVar.f16975k.get(this.f16956p[i12 - 1]).g(view, fArr2);
                i12++;
            }
            mVar = this.f16946f;
            if (mVar.f16927b == 0) {
                if (fA <= 0.0f) {
                    i14 = mVar.f16928c;
                } else {
                    mVar2 = this.f16947g;
                    if (fA >= 1.0f) {
                        i14 = mVar2.f16928c;
                    } else if (mVar2.f16928c != mVar.f16928c) {
                        i14 = 0;
                    }
                }
                view.setVisibility(i14);
            }
            if (this.f16963y != null) {
                i13 = 0;
                while (true) {
                    lVarArr = this.f16963y;
                    if (i13 < lVarArr.length) {
                        break;
                        break;
                    }
                    lVar = lVarArr[i13];
                    if (lVar.f16912j != -1) {
                        if (lVar.f16913k == null) {
                            lVar.f16913k = ((ViewGroup) view.getParent()).findViewById(lVar.f16912j);
                        }
                        rectF = lVar.f16923v;
                        l.e(rectF, lVar.f16913k, lVar.f16922u);
                        rectF2 = lVar.f16924w;
                        l.e(rectF2, view, lVar.f16922u);
                        if (rectF.intersect(rectF2)) {
                            if (lVar.f16915m) {
                                z16 = false;
                                lVar.f16915m = false;
                                z11 = true;
                            } else {
                                z16 = false;
                                z11 = false;
                            }
                            if (lVar.f16917o) {
                                lVar.f16917o = z16;
                                z17 = true;
                                z13 = true;
                            } else {
                                z17 = true;
                                z13 = false;
                            }
                            lVar.f16916n = z17;
                            z12 = false;
                        } else {
                            if (lVar.f16915m) {
                                lVar.f16915m = true;
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (lVar.f16916n) {
                                lVar.f16916n = false;
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            lVar.f16917o = true;
                            z12 = z15;
                            z13 = false;
                        }
                    } else {
                        if (lVar.f16915m) {
                            f16 = lVar.f16918p;
                            if ((lVar.t - f16) * (fA - f16) < 0.0f) {
                                lVar.f16915m = false;
                                z11 = true;
                            }
                            if (lVar.f16916n) {
                                f14 = lVar.f16918p;
                                f15 = fA - f14;
                                if ((lVar.t - f14) * f15 >= 0.0f) {
                                }
                                if (lVar.f16917o) {
                                    f12 = lVar.f16918p;
                                    f13 = fA - f12;
                                    if ((lVar.t - f12) * f13 >= 0.0f) {
                                    }
                                } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                    lVar.f16917o = true;
                                }
                                z13 = false;
                            } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                lVar.f16916n = true;
                            }
                            z12 = false;
                            if (lVar.f16917o) {
                                f12 = lVar.f16918p;
                                f13 = fA - f12;
                                if ((lVar.t - f12) * f13 >= 0.0f) {
                                }
                            } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                lVar.f16917o = true;
                            }
                            z13 = false;
                        } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                            lVar.f16915m = true;
                        }
                        z11 = false;
                        if (lVar.f16916n) {
                            f14 = lVar.f16918p;
                            f15 = fA - f14;
                            if ((lVar.t - f14) * f15 >= 0.0f) {
                            }
                            if (lVar.f16917o) {
                                f12 = lVar.f16918p;
                                f13 = fA - f12;
                                if ((lVar.t - f12) * f13 >= 0.0f) {
                                }
                            } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                                lVar.f16917o = true;
                            }
                            z13 = false;
                        } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                            lVar.f16916n = true;
                        }
                        z12 = false;
                        if (lVar.f16917o) {
                            f12 = lVar.f16918p;
                            f13 = fA - f12;
                            if ((lVar.t - f12) * f13 >= 0.0f) {
                            }
                        } else if (Math.abs(fA - lVar.f16918p) > lVar.f16914l) {
                            lVar.f16917o = true;
                        }
                        z13 = false;
                    }
                    lVar.t = fA;
                    if (z12) {
                        MotionLayout motionLayout2 = (MotionLayout) view.getParent();
                        hVar = motionLayout2.I;
                        if (hVar != null) {
                            hVar.d();
                        }
                        arrayList = motionLayout2.f3004j0;
                        if (arrayList != null) {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                it.next().d();
                            }
                        }
                    } else {
                        MotionLayout motionLayout3 = (MotionLayout) view.getParent();
                        hVar = motionLayout3.I;
                        if (hVar != null) {
                            hVar.d();
                        }
                        arrayList = motionLayout3.f3004j0;
                        if (arrayList != null) {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                it.next().d();
                            }
                        }
                    }
                    if (lVar.f16908f == -1) {
                        viewFindViewById = view;
                    } else {
                        viewFindViewById = ((MotionLayout) view.getParent()).findViewById(lVar.f16908f);
                    }
                    if (z12) {
                        z14 = zD;
                    } else {
                        z14 = zD;
                    }
                    if (z13) {
                        if (lVar.f16921s == null) {
                            lVar.f16921s = viewFindViewById.getClass().getMethod(lVar.f16910h, new Class[0]);
                        }
                        lVar.f16921s.invoke(viewFindViewById, new Object[0]);
                    }
                    if (!z11) {
                    }
                    i13++;
                    zD = z14;
                }
            }
            zD = zD;
        } else {
            float f36 = pVar2.f16969e;
            p pVar3 = this.f16945e;
            float fB = a.i.b(pVar3.f16969e, f36, fA, f36);
            float f37 = pVar2.f16970f;
            float fB2 = a.i.b(pVar3.f16970f, f37, fA, f37);
            float f38 = pVar2.f16971g;
            float f39 = pVar3.f16971g;
            float fB3 = a.i.b(f39, f38, fA, f38);
            float f40 = pVar2.f16972h;
            float f41 = pVar3.f16972h;
            float f42 = fB + 0.5f;
            int i26 = (int) f42;
            float f43 = fB2 + 0.5f;
            int i27 = (int) f43;
            int i28 = (int) (f42 + fB3);
            int iB = (int) (f43 + a.i.b(f41, f40, fA, f40));
            int i29 = i28 - i26;
            int i30 = iB - i27;
            if (f39 != f38 || f41 != f40) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i29, 1073741824), View.MeasureSpec.makeMeasureSpec(i30, 1073741824));
            }
            view.layout(i26, i27, i28, iB);
        }
        HashMap<String, g> map4 = this.x;
        if (map4 != null) {
            for (g gVar : map4.values()) {
                if (gVar instanceof g.e) {
                    double[] dArr10 = this.f16955o;
                    view.setRotation(((g.e) gVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr10[1], dArr10[0]))));
                } else {
                    gVar.c(view, fA);
                }
            }
        }
        return zD;
    }

    public final void e(p pVar) {
        float x = (int) this.f16942a.getX();
        float y7 = (int) this.f16942a.getY();
        float width = this.f16942a.getWidth();
        float height = this.f16942a.getHeight();
        pVar.f16969e = x;
        pVar.f16970f = y7;
        pVar.f16971g = width;
        pVar.f16972h = height;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x028f  */
    /* JADX WARN: Code duplicated, block: B:335:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:354:0x0929  */
    /* JADX WARN: Code duplicated, block: B:358:0x093e A[PHI: r0
  0x093e: PHI (r0v144 java.lang.String) = 
  (r0v128 java.lang.String)
  (r0v129 java.lang.String)
  (r0v130 java.lang.String)
  (r0v131 java.lang.String)
  (r0v145 java.lang.String)
 binds: [B:369:0x0972, B:365:0x0962, B:361:0x0952, B:357:0x093c, B:354:0x0929] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:378:0x0996 A[PHI: r0 r4
  0x0996: PHI (r0v126 java.lang.String) = (r0v125 java.lang.String), (r0v127 java.lang.String) binds: [B:377:0x0994, B:373:0x0984] A[DONT_GENERATE, DONT_INLINE]
  0x0996: PHI (r4v107 java.lang.Object) = (r4v106 java.lang.Object), (r4v108 java.lang.Object) binds: [B:377:0x0994, B:373:0x0984] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:547:0x0f10 A[PHI: r5
  0x0f10: PHI (r5v46 java.lang.String) = (r5v45 java.lang.String), (r5v47 java.lang.String) binds: [B:546:0x0f0e, B:542:0x0ee9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:563:0x0fc3 A[PHI: r5 r6 r7 r8
  0x0fc3: PHI (r5v38 java.lang.String) = (r5v37 java.lang.String), (r5v39 java.lang.String) binds: [B:562:0x0fc1, B:558:0x0f9a] A[DONT_GENERATE, DONT_INLINE]
  0x0fc3: PHI (r6v41 java.lang.String) = (r6v40 java.lang.String), (r6v42 java.lang.String) binds: [B:562:0x0fc1, B:558:0x0f9a] A[DONT_GENERATE, DONT_INLINE]
  0x0fc3: PHI (r7v38 java.lang.String) = (r7v37 java.lang.String), (r7v39 java.lang.String) binds: [B:562:0x0fc1, B:558:0x0f9a] A[DONT_GENERATE, DONT_INLINE]
  0x0fc3: PHI (r8v17 java.lang.String) = (r8v16 java.lang.String), (r8v18 java.lang.String) binds: [B:562:0x0fc1, B:558:0x0f9a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:654:0x1283  */
    /* JADX WARN: Code duplicated, block: B:656:0x1295  */
    /* JADX WARN: Code duplicated, block: B:659:0x129c  */
    /* JADX WARN: Code duplicated, block: B:660:0x129f  */
    /* JADX WARN: Code duplicated, block: B:663:0x12a6  */
    /* JADX WARN: Code duplicated, block: B:664:0x12a9  */
    /* JADX WARN: Code duplicated, block: B:667:0x12b0  */
    /* JADX WARN: Code duplicated, block: B:668:0x12b3  */
    /* JADX WARN: Code duplicated, block: B:671:0x12ba  */
    /* JADX WARN: Code duplicated, block: B:672:0x12bd  */
    /* JADX WARN: Code duplicated, block: B:675:0x12c4  */
    /* JADX WARN: Code duplicated, block: B:677:0x12d9  */
    /* JADX WARN: Code duplicated, block: B:679:0x12e1  */
    /* JADX WARN: Code duplicated, block: B:680:0x12ec  */
    /* JADX WARN: Code duplicated, block: B:681:0x12fe  */
    /* JADX WARN: Code duplicated, block: B:683:0x1308  */
    /* JADX WARN: Code duplicated, block: B:684:0x1316  */
    /* JADX WARN: Code duplicated, block: B:685:0x1326  */
    /* JADX WARN: Code duplicated, block: B:687:0x1332  */
    /* JADX WARN: Code duplicated, block: B:688:0x1335  */
    /* JADX WARN: Code duplicated, block: B:689:0x1343  */
    /* JADX WARN: Code duplicated, block: B:691:0x1351 A[PHI: r0 r1 r2 r3
  0x1351: PHI (r0v36 java.lang.String) = (r0v35 java.lang.String), (r0v37 java.lang.String) binds: [B:690:0x134f, B:687:0x1332] A[DONT_GENERATE, DONT_INLINE]
  0x1351: PHI (r1v28 java.lang.String) = (r1v27 java.lang.String), (r1v29 java.lang.String) binds: [B:690:0x134f, B:687:0x1332] A[DONT_GENERATE, DONT_INLINE]
  0x1351: PHI (r2v29 java.lang.String) = (r2v28 java.lang.String), (r2v30 java.lang.String) binds: [B:690:0x134f, B:687:0x1332] A[DONT_GENERATE, DONT_INLINE]
  0x1351: PHI (r3v12 java.lang.String) = (r3v11 java.lang.String), (r3v16 java.lang.String) binds: [B:690:0x134f, B:687:0x1332] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:692:0x135b  */
    /* JADX WARN: Code duplicated, block: B:693:0x1367  */
    /* JADX WARN: Code duplicated, block: B:695:0x1377  */
    /* JADX WARN: Code duplicated, block: B:696:0x137f  */
    /* JADX WARN: Code duplicated, block: B:697:0x1389  */
    /* JADX WARN: Code duplicated, block: B:699:0x139b  */
    /* JADX WARN: Code duplicated, block: B:700:0x13a0  */
    /* JADX WARN: Code duplicated, block: B:701:0x13a7  */
    /* JADX WARN: Code duplicated, block: B:703:0x13bb  */
    /* JADX WARN: Code duplicated, block: B:704:0x13be  */
    /* JADX WARN: Code duplicated, block: B:705:0x13c3  */
    /* JADX WARN: Code duplicated, block: B:708:0x13da  */
    /* JADX WARN: Code duplicated, block: B:709:0x13dc A[PHI: r0 r1 r2 r3 r4 r10 r11 r12
  0x13dc: PHI (r0v61 java.lang.String) = 
  (r0v31 java.lang.String)
  (r0v32 java.lang.String)
  (r0v33 java.lang.String)
  (r0v34 java.lang.String)
  (r0v36 java.lang.String)
  (r0v38 java.lang.String)
  (r0v62 java.lang.String)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r1v40 java.lang.String) = 
  (r1v23 java.lang.String)
  (r1v24 java.lang.String)
  (r1v25 java.lang.String)
  (r1v26 java.lang.String)
  (r1v28 java.lang.String)
  (r1v30 java.lang.String)
  (r1v41 java.lang.String)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r2v42 java.lang.String) = 
  (r2v24 java.lang.String)
  (r2v25 java.lang.String)
  (r2v26 java.lang.String)
  (r2v27 java.lang.String)
  (r2v29 java.lang.String)
  (r2v34 java.lang.String)
  (r2v43 java.lang.String)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r3v26 java.lang.String) = 
  (r3v7 java.lang.String)
  (r3v8 java.lang.String)
  (r3v9 java.lang.String)
  (r3v10 java.lang.String)
  (r3v12 java.lang.String)
  (r3v18 java.lang.String)
  (r13v12 java.lang.String)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r4v44 java.lang.String) = 
  (r4v25 java.lang.String)
  (r4v26 java.lang.String)
  (r4v27 java.lang.String)
  (r4v28 java.lang.String)
  (r4v32 java.lang.String)
  (r4v35 java.lang.String)
  (r26v8 java.lang.String)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r10v28 java.lang.Object) = 
  (r10v9 java.lang.Object)
  (r10v10 java.lang.Object)
  (r10v11 java.lang.Object)
  (r10v15 java.lang.Object)
  (r10v17 java.lang.Object)
  (r10v20 java.lang.Object)
  (r19v8 java.lang.Object)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r11v30 java.lang.Object) = 
  (r11v10 java.lang.Object)
  (r11v11 java.lang.Object)
  (r11v15 java.lang.Object)
  (r11v17 java.lang.Object)
  (r11v19 java.lang.Object)
  (r11v22 java.lang.Object)
  (r18v10 java.lang.Object)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]
  0x13dc: PHI (r12v29 java.lang.Object) = 
  (r12v8 java.lang.Object)
  (r12v12 java.lang.Object)
  (r12v14 java.lang.Object)
  (r12v16 java.lang.Object)
  (r12v18 java.lang.Object)
  (r12v21 java.lang.Object)
  (r17v9 java.lang.Object)
 binds: [B:706:0x13d7, B:703:0x13bb, B:699:0x139b, B:695:0x1377, B:691:0x1351, B:683:0x1308, B:655:0x128f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:711:0x13e0  */
    /* JADX WARN: Code duplicated, block: B:712:0x13f2  */
    /* JADX WARN: Code duplicated, block: B:713:0x13f7  */
    /* JADX WARN: Code duplicated, block: B:714:0x13fc  */
    /* JADX WARN: Code duplicated, block: B:715:0x1401  */
    /* JADX WARN: Code duplicated, block: B:716:0x1406  */
    /* JADX WARN: Code duplicated, block: B:717:0x140b  */
    /* JADX WARN: Code duplicated, block: B:718:0x1410  */
    /* JADX WARN: Code duplicated, block: B:719:0x1415  */
    /* JADX WARN: Code duplicated, block: B:720:0x141a  */
    /* JADX WARN: Code duplicated, block: B:721:0x141f  */
    /* JADX WARN: Code duplicated, block: B:722:0x1424  */
    /* JADX WARN: Code duplicated, block: B:723:0x1429  */
    /* JADX WARN: Code duplicated, block: B:724:0x142e  */
    /* JADX WARN: Code duplicated, block: B:730:0x1465  */
    /* JADX WARN: Code duplicated, block: B:820:0x1488 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:821:0x143a A[SYNTHETIC] */
    public final void f(int i10, int i11, long j10) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList;
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object obj;
        Object obj2;
        Object obj3;
        String str11;
        ArrayList<p> arrayList2;
        ArrayList<c> arrayList3;
        String str12;
        String str13;
        String str14;
        Object obj4;
        Object obj5;
        Object obj6;
        n nVar;
        String str15;
        String str16;
        String str17;
        byte b10;
        byte b11;
        float f10;
        g gVar;
        int i12;
        String str18;
        String str19;
        String str20;
        String str21;
        byte b12;
        g hVar;
        g bVar;
        String str22;
        HashSet<String> hashSet3;
        Object obj7;
        Object obj8;
        String str23;
        byte b13;
        k kVar;
        int i13;
        float f11;
        Iterator<String> it;
        HashMap<String, Integer> map;
        String str24;
        String str25;
        Object obj9;
        Object obj10;
        Object obj11;
        byte b14;
        r gVar2;
        Object obj12;
        r bVar2;
        ConstraintAttribute constraintAttribute;
        HashSet<String> hashSet4;
        HashSet<String> hashSet5;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        Object obj13;
        byte b15;
        q iVar;
        Object obj14;
        q qVar;
        ConstraintAttribute constraintAttribute2;
        String str32;
        String str33;
        n nVar2 = this;
        new HashSet();
        HashSet<String> hashSet6 = new HashSet<>();
        HashSet<String> hashSet7 = new HashSet<>();
        HashSet<String> hashSet8 = new HashSet<>();
        HashMap<String, Integer> map2 = new HashMap<>();
        int i14 = nVar2.f16964z;
        p pVar = nVar2.d;
        if (i14 != -1) {
            pVar.f16974j = i14;
        }
        m mVar = nVar2.f16946f;
        float f12 = mVar.f16926a;
        m mVar2 = nVar2.f16947g;
        if (m.b(f12, mVar2.f16926a)) {
            hashSet7.add("alpha");
        }
        String str34 = "elevation";
        if (m.b(mVar.d, mVar2.d)) {
            hashSet7.add("elevation");
        }
        int i15 = mVar.f16928c;
        int i16 = mVar2.f16928c;
        if (i15 != i16 && mVar.f16927b == 0 && (i15 == 0 || i16 == 0)) {
            hashSet7.add("alpha");
        }
        boolean zB = m.b(mVar.f16929e, mVar2.f16929e);
        String str35 = CellUtil.ROTATION;
        if (zB) {
            hashSet7.add(CellUtil.ROTATION);
        }
        String str36 = "transitionPathRotate";
        if (!Float.isNaN(mVar.f16939o) || !Float.isNaN(mVar2.f16939o)) {
            hashSet7.add("transitionPathRotate");
        }
        String str37 = "progress";
        if (!Float.isNaN(mVar.f16940p) || !Float.isNaN(mVar2.f16940p)) {
            hashSet7.add("progress");
        }
        if (m.b(mVar.f16930f, mVar2.f16930f)) {
            hashSet7.add("rotationX");
        }
        if (m.b(mVar.f16931g, mVar2.f16931g)) {
            hashSet7.add("rotationY");
        }
        p pVar2 = pVar;
        if (m.b(mVar.f16934j, mVar2.f16934j)) {
            hashSet7.add("transformPivotX");
        }
        if (m.b(mVar.f16935k, mVar2.f16935k)) {
            hashSet7.add("transformPivotY");
        }
        String str38 = "scaleX";
        if (m.b(mVar.f16932h, mVar2.f16932h)) {
            hashSet7.add("scaleX");
        }
        Object obj15 = "rotationX";
        String str39 = "scaleY";
        if (m.b(mVar.f16933i, mVar2.f16933i)) {
            hashSet7.add("scaleY");
        }
        Object obj16 = "rotationY";
        if (m.b(mVar.f16936l, mVar2.f16936l)) {
            hashSet7.add("translationX");
        }
        Object obj17 = "translationX";
        String str40 = "translationY";
        if (m.b(mVar.f16937m, mVar2.f16937m)) {
            hashSet7.add("translationY");
        }
        String str41 = "translationZ";
        if (m.b(mVar.f16938n, mVar2.f16938n)) {
            hashSet7.add("translationZ");
        }
        ArrayList<c> arrayList4 = nVar2.f16960u;
        ArrayList<p> arrayList5 = nVar2.f16959s;
        if (arrayList4 != null) {
            ArrayList arrayList6 = null;
            for (c cVar : arrayList4) {
                String str42 = str40;
                String str43 = str41;
                if (cVar instanceof i) {
                    i iVar2 = (i) cVar;
                    str33 = str37;
                    str32 = str38;
                    p pVar3 = new p(i10, i11, iVar2, nVar2.d, nVar2.f16945e);
                    int iBinarySearch = Collections.binarySearch(arrayList5, pVar3);
                    if (iBinarySearch == 0) {
                        Log.e("MotionController", " KeyPath positon \"" + pVar3.d + "\" outside of range");
                    }
                    arrayList5.add((-iBinarySearch) - 1, pVar3);
                    int i17 = iVar2.f16890e;
                    if (i17 != -1) {
                        nVar2.f16944c = i17;
                    }
                } else {
                    str32 = str38;
                    str33 = str37;
                    str39 = str39;
                    if (cVar instanceof e) {
                        cVar.b(hashSet8);
                    } else if (cVar instanceof k) {
                        cVar.b(hashSet6);
                    } else if (cVar instanceof l) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        ArrayList arrayList7 = arrayList6;
                        arrayList7.add((l) cVar);
                        arrayList6 = arrayList7;
                    } else {
                        cVar.d(map2);
                        cVar.b(hashSet7);
                    }
                }
                str41 = str43;
                str40 = str42;
                str39 = str39;
                str37 = str33;
                str38 = str32;
            }
            str = str41;
            str2 = str38;
            str3 = str37;
            str4 = str39;
            str5 = str40;
            arrayList = arrayList6;
        } else {
            str = "translationZ";
            str2 = "scaleX";
            str3 = "progress";
            str4 = "scaleY";
            str5 = "translationY";
            arrayList = null;
        }
        if (arrayList != null) {
            nVar2.f16963y = (l[]) arrayList.toArray(new l[0]);
        }
        String str44 = "waveOffset";
        String str45 = "CUSTOM,";
        if (hashSet7.isEmpty()) {
            hashSet = hashSet7;
            hashSet2 = hashSet8;
            str6 = str;
            str7 = str4;
            str8 = str3;
            str9 = str2;
            str10 = "waveOffset";
            obj = obj17;
            obj2 = obj16;
            obj3 = obj15;
            str11 = str5;
            arrayList2 = arrayList5;
        } else {
            nVar2.f16962w = new HashMap<>();
            Iterator<String> it2 = hashSet7.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (next.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str46 = next.split(",")[1];
                    for (c cVar2 : arrayList4) {
                        HashSet<String> hashSet9 = hashSet8;
                        HashSet<String> hashSet10 = hashSet7;
                        HashMap<String, ConstraintAttribute> map3 = cVar2.d;
                        if (map3 != null && (constraintAttribute2 = map3.get(str46)) != null) {
                            sparseArray.append(cVar2.f16824a, constraintAttribute2);
                        }
                        hashSet7 = hashSet10;
                        hashSet8 = hashSet9;
                    }
                    hashSet4 = hashSet7;
                    hashSet5 = hashSet8;
                    q.b bVar3 = new q.b(next, sparseArray);
                    str26 = str;
                    str28 = str3;
                    str29 = str2;
                    obj17 = obj17;
                    obj13 = obj16;
                    obj14 = obj15;
                    ArrayList<p> arrayList8 = arrayList5;
                    qVar = bVar3;
                    str27 = str4;
                    str30 = str44;
                    str31 = str5;
                    arrayList5 = arrayList8;
                } else {
                    hashSet4 = hashSet7;
                    hashSet5 = hashSet8;
                    switch (next.hashCode()) {
                        case -1249320806:
                            str26 = str;
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            str30 = str44;
                            obj17 = obj17;
                            str31 = str5;
                            arrayList5 = arrayList5;
                            obj15 = obj15;
                            obj13 = obj16;
                            b15 = next.equals(obj15) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            str26 = str;
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            str30 = str44;
                            obj17 = obj17;
                            str31 = str5;
                            arrayList5 = arrayList5;
                            Object obj18 = obj16;
                            if (next.equals(obj18)) {
                                obj13 = obj18;
                                obj15 = obj15;
                                b15 = 1;
                            } else {
                                obj13 = obj18;
                                obj15 = obj15;
                            }
                            break;
                        case -1225497657:
                            str26 = str;
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            str30 = str44;
                            str31 = str5;
                            arrayList5 = arrayList5;
                            Object obj19 = obj17;
                            if (next.equals(obj19)) {
                                obj17 = obj19;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 2;
                            } else {
                                obj17 = obj19;
                                obj13 = obj16;
                            }
                            break;
                        case -1225497656:
                            str26 = str;
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            str30 = str44;
                            str31 = str5;
                            if (next.equals(str31)) {
                                b15 = 3;
                                obj13 = obj16;
                            }
                            arrayList5 = arrayList5;
                            obj17 = obj17;
                            obj13 = obj16;
                            break;
                        case -1225497655:
                            str26 = str;
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            if (next.equals(str26)) {
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 4;
                            } else {
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case -1001078227:
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            if (next.equals(str28)) {
                                str30 = str44;
                                str26 = str;
                                str31 = str5;
                                b15 = 5;
                                obj13 = obj16;
                            } else {
                                str30 = str44;
                                str26 = str;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj17 = obj17;
                                obj13 = obj16;
                            }
                            break;
                        case -908189618:
                            str27 = str4;
                            str29 = str2;
                            if (next.equals(str29)) {
                                str30 = str44;
                                str26 = str;
                                str31 = str5;
                                str28 = str3;
                                b15 = 6;
                                obj13 = obj16;
                            } else {
                                str30 = str44;
                                str26 = str;
                                str31 = str5;
                                str28 = str3;
                                arrayList5 = arrayList5;
                                obj17 = obj17;
                                obj13 = obj16;
                            }
                            break;
                        case -908189617:
                            str27 = str4;
                            if (next.equals(str27)) {
                                str30 = str44;
                                str26 = str;
                                str31 = str5;
                                str28 = str3;
                                str29 = str2;
                                b15 = 7;
                                obj13 = obj16;
                            } else {
                                str30 = str44;
                                str26 = str;
                                str31 = str5;
                                str28 = str3;
                                str29 = str2;
                                arrayList5 = arrayList5;
                                obj17 = obj17;
                                obj13 = obj16;
                            }
                            break;
                        case -797520672:
                            if (next.equals("waveVariesBy")) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 8;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case -760884510:
                            if (next.equals("transformPivotX")) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 9;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case -760884509:
                            if (next.equals("transformPivotY")) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 10;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case -40300674:
                            if (next.equals(CellUtil.ROTATION)) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 11;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case -4379043:
                            if (next.equals("elevation")) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 12;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case 37232917:
                            if (next.equals("transitionPathRotate")) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 13;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case 92909918:
                            if (next.equals("alpha")) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 14;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        case 156108012:
                            if (next.equals(str44)) {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj15 = obj15;
                                obj13 = obj16;
                                b15 = 15;
                            } else {
                                str26 = str;
                                str27 = str4;
                                str28 = str3;
                                str29 = str2;
                                str30 = str44;
                                obj17 = obj17;
                                str31 = str5;
                                arrayList5 = arrayList5;
                                obj13 = obj16;
                            }
                            break;
                        default:
                            str26 = str;
                            str27 = str4;
                            str28 = str3;
                            str29 = str2;
                            str30 = str44;
                            obj17 = obj17;
                            str31 = str5;
                            arrayList5 = arrayList5;
                            obj13 = obj16;
                            break;
                    }
                    switch (b15) {
                        case 0:
                            iVar = new q.i();
                            break;
                        case 1:
                            iVar = new q.j();
                            break;
                        case 2:
                            iVar = new q.m();
                            break;
                        case 3:
                            iVar = new q.n();
                            break;
                        case 4:
                            iVar = new q.o();
                            break;
                        case 5:
                            iVar = new q.g();
                            break;
                        case 6:
                            iVar = new q.k();
                            break;
                        case 7:
                            iVar = new q.l();
                            break;
                        case 8:
                            iVar = new q.a();
                            break;
                        case 9:
                            iVar = new q.e();
                            break;
                        case 10:
                            iVar = new q.f();
                            break;
                        case 11:
                            iVar = new q.h();
                            break;
                        case 12:
                            iVar = new q.c();
                            break;
                        case 13:
                            iVar = new q.d();
                            break;
                        case 14:
                            iVar = new q.a();
                            break;
                        case 15:
                            iVar = new q.a();
                            break;
                        default:
                            iVar = null;
                            break;
                    }
                    obj14 = obj15;
                    qVar = iVar;
                }
                if (qVar != null) {
                    qVar.f16982e = next;
                    nVar2.f16962w.put(next, qVar);
                }
                str2 = str29;
                str3 = str28;
                it2 = it2;
                arrayList5 = arrayList5;
                str44 = str30;
                hashSet8 = hashSet5;
                str4 = str27;
                str5 = str31;
                obj15 = obj14;
                obj16 = obj13;
                obj17 = obj17;
                hashSet7 = hashSet4;
                str = str26;
            }
            hashSet = hashSet7;
            hashSet2 = hashSet8;
            str6 = str;
            str7 = str4;
            str8 = str3;
            str9 = str2;
            str10 = str44;
            obj = obj17;
            obj2 = obj16;
            obj3 = obj15;
            str11 = str5;
            arrayList2 = arrayList5;
            if (arrayList4 != null) {
                for (c cVar3 : arrayList4) {
                    if (cVar3 instanceof d) {
                        cVar3.a(nVar2.f16962w);
                    }
                }
            }
            mVar.a(nVar2.f16962w, 0);
            mVar2.a(nVar2.f16962w, 100);
            for (Iterator<String> it3 = nVar2.f16962w.keySet().iterator(); it3.hasNext(); it3 = it3) {
                String next2 = it3.next();
                nVar2.f16962w.get(next2).d(map2.containsKey(next2) ? map2.get(next2).intValue() : 0);
            }
        }
        String str47 = "CUSTOM";
        if (hashSet6.isEmpty()) {
            arrayList3 = arrayList4;
            str12 = "CUSTOM";
            str13 = "CUSTOM,";
            str14 = str11;
            obj4 = obj3;
            obj5 = obj2;
            obj6 = obj;
            String str48 = str9;
            nVar = nVar2;
            str15 = str48;
        } else {
            if (nVar2.f16961v == null) {
                nVar2.f16961v = new HashMap<>();
            }
            Iterator<String> it4 = hashSet6.iterator();
            while (it4.hasNext()) {
                String next3 = it4.next();
                if (!nVar2.f16961v.containsKey(next3)) {
                    if (!next3.startsWith(str45)) {
                        it = it4;
                        map = map2;
                        str24 = str45;
                        switch (next3.hashCode()) {
                            case -1249320806:
                                str25 = str11;
                                obj9 = obj3;
                                obj10 = obj2;
                                obj11 = obj;
                                b14 = next3.equals(obj9) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                str25 = str11;
                                obj10 = obj2;
                                obj11 = obj;
                                if (next3.equals(obj10)) {
                                    obj9 = obj3;
                                    b14 = 1;
                                } else {
                                    obj9 = obj3;
                                }
                                break;
                            case -1225497657:
                                str25 = str11;
                                obj11 = obj;
                                if (next3.equals(obj11)) {
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    b14 = 2;
                                } else {
                                    obj9 = obj3;
                                    obj10 = obj2;
                                }
                                break;
                            case -1225497656:
                                str25 = str11;
                                if (next3.equals(str25)) {
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 3;
                                } else {
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case -1225497655:
                                if (next3.equals(str6)) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 4;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case -1001078227:
                                if (next3.equals(str8)) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 5;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case -908189618:
                                if (next3.equals(str9)) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 6;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case -908189617:
                                if (next3.equals(str7)) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 7;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case -40300674:
                                if (next3.equals(CellUtil.ROTATION)) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 8;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case -4379043:
                                if (next3.equals("elevation")) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 9;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case 37232917:
                                if (next3.equals("transitionPathRotate")) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 10;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            case 92909918:
                                if (next3.equals("alpha")) {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                    b14 = 11;
                                } else {
                                    str25 = str11;
                                    obj9 = obj3;
                                    obj10 = obj2;
                                    obj11 = obj;
                                }
                                break;
                            default:
                                str25 = str11;
                                obj9 = obj3;
                                obj10 = obj2;
                                obj11 = obj;
                                break;
                        }
                        switch (b14) {
                            case 0:
                                gVar2 = new r.g();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 1:
                                gVar2 = new r.h();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 2:
                                gVar2 = new r.k();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 3:
                                gVar2 = new r.l();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 4:
                                gVar2 = new r.m();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 5:
                                gVar2 = new r.e();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 6:
                                gVar2 = new r.i();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 7:
                                gVar2 = new r.j();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 8:
                                gVar2 = new r.f();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 9:
                                gVar2 = new r.c();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 10:
                                gVar2 = new r.d();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            case 11:
                                gVar2 = new r.a();
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = gVar2;
                                bVar2.f16993i = j10;
                                break;
                            default:
                                obj12 = obj11;
                                obj3 = obj9;
                                bVar2 = null;
                                break;
                        }
                    } else {
                        SparseArray sparseArray2 = new SparseArray();
                        it = it4;
                        String str49 = next3.split(",")[1];
                        for (c cVar4 : arrayList4) {
                            String str50 = str45;
                            HashMap<String, Integer> map4 = map2;
                            HashMap<String, ConstraintAttribute> map5 = cVar4.d;
                            if (map5 != null && (constraintAttribute = map5.get(str49)) != null) {
                                sparseArray2.append(cVar4.f16824a, constraintAttribute);
                            }
                            map2 = map4;
                            str45 = str50;
                        }
                        map = map2;
                        str24 = str45;
                        bVar2 = new r.b(next3, sparseArray2);
                        str25 = str11;
                        obj10 = obj2;
                        obj12 = obj;
                    }
                    if (bVar2 != null) {
                        bVar2.f16990f = next3;
                        nVar2.f16961v.put(next3, bVar2);
                    }
                    str11 = str25;
                    obj = obj12;
                    it4 = it;
                    map2 = map;
                    str9 = str9;
                    obj2 = obj10;
                    str45 = str24;
                }
            }
            String str51 = str9;
            HashMap<String, Integer> map6 = map2;
            str13 = str45;
            str14 = str11;
            obj5 = obj2;
            Object obj20 = obj;
            if (arrayList4 != null) {
                Iterator<c> it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    c next4 = it5.next();
                    if (next4 instanceof k) {
                        k kVar2 = (k) next4;
                        HashMap<String, r> map7 = nVar2.f16961v;
                        kVar2.getClass();
                        Iterator<String> it6 = map7.keySet().iterator();
                        while (it6.hasNext()) {
                            it5 = it5;
                            String next5 = it6.next();
                            r rVar = map7.get(next5);
                            if (next5.startsWith(str47)) {
                                HashMap<String, r> map8 = map7;
                                ConstraintAttribute constraintAttribute3 = kVar2.d.get(next5.substring(7));
                                if (constraintAttribute3 != null) {
                                    r.b bVar4 = (r.b) rVar;
                                    Iterator<String> it7 = it6;
                                    int i18 = kVar2.f16824a;
                                    String str52 = str47;
                                    float f13 = kVar2.f16905s;
                                    ArrayList<c> arrayList9 = arrayList4;
                                    int i19 = kVar2.f16904r;
                                    float f14 = kVar2.t;
                                    bVar4.f16995k.append(i18, constraintAttribute3);
                                    bVar4.f16996l.append(i18, new float[]{f13, f14});
                                    bVar4.f16987b = Math.max(bVar4.f16987b, i19);
                                    it6 = it7;
                                    map7 = map8;
                                    str47 = str52;
                                    arrayList4 = arrayList9;
                                    kVar2 = kVar2;
                                } else {
                                    map7 = map8;
                                }
                            } else {
                                k kVar3 = kVar2;
                                ArrayList<c> arrayList10 = arrayList4;
                                HashMap<String, r> map9 = map7;
                                String str53 = str47;
                                Iterator<String> it8 = it6;
                                switch (next5.hashCode()) {
                                    case -1249320806:
                                        obj7 = obj3;
                                        obj8 = obj20;
                                        str23 = str51;
                                        b13 = next5.equals(obj7) ? (byte) 0 : (byte) -1;
                                        break;
                                    case -1249320805:
                                        obj8 = obj20;
                                        str23 = str51;
                                        if (next5.equals(obj5)) {
                                            obj7 = obj3;
                                            b13 = 1;
                                        } else {
                                            obj7 = obj3;
                                        }
                                        break;
                                    case -1225497657:
                                        obj8 = obj20;
                                        str23 = str51;
                                        if (next5.equals(obj8)) {
                                            obj7 = obj3;
                                            b13 = 2;
                                        } else {
                                            obj7 = obj3;
                                        }
                                        break;
                                    case -1225497656:
                                        str23 = str51;
                                        if (next5.equals(str14)) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            b13 = 3;
                                        } else {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    case -1225497655:
                                        str23 = str51;
                                        if (next5.equals(str6)) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            b13 = 4;
                                        } else {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    case -1001078227:
                                        str23 = str51;
                                        if (next5.equals(str8)) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            b13 = 5;
                                        } else {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    case -908189618:
                                        str23 = str51;
                                        if (next5.equals(str23)) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            b13 = 6;
                                        } else {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    case -908189617:
                                        if (next5.equals(str7)) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                            b13 = 7;
                                        } else {
                                            str23 = str51;
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    case -40300674:
                                        if (next5.equals(CellUtil.ROTATION)) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                            b13 = 8;
                                        } else {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                        }
                                        break;
                                    case -4379043:
                                        if (next5.equals("elevation")) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                            b13 = 9;
                                        } else {
                                            str23 = str51;
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    case 37232917:
                                        if (next5.equals("transitionPathRotate")) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                            b13 = 10;
                                        } else {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                        }
                                        break;
                                    case 92909918:
                                        if (next5.equals("alpha")) {
                                            obj7 = obj3;
                                            obj8 = obj20;
                                            str23 = str51;
                                            b13 = 11;
                                        } else {
                                            str23 = str51;
                                            obj7 = obj3;
                                            obj8 = obj20;
                                        }
                                        break;
                                    default:
                                        obj7 = obj3;
                                        obj8 = obj20;
                                        str23 = str51;
                                        break;
                                }
                                switch (b13) {
                                    case 0:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16895i)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16895i;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 1:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16896j)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16896j;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 2:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16900n)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16900n;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 3:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16901o)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16901o;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 4:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16902p)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16902p;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 5:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16903q)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16903q;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 6:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16898l)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16898l;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 7:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16899m)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16899m;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 8:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16894h)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16894h;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 9:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16893g)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16893g;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 10:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16897k)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16897k;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    case 11:
                                        kVar = kVar3;
                                        if (!Float.isNaN(kVar.f16892f)) {
                                            i13 = kVar.f16824a;
                                            f11 = kVar.f16892f;
                                            rVar.c(f11, kVar.f16905s, kVar.t, i13, kVar.f16904r);
                                        }
                                        break;
                                    default:
                                        kVar = kVar3;
                                        Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + next5 + "\"");
                                        break;
                                }
                                it6 = it8;
                                str51 = str23;
                                obj20 = obj8;
                                obj3 = obj7;
                                kVar2 = kVar;
                                map7 = map9;
                                str47 = str53;
                                arrayList4 = arrayList10;
                            }
                        }
                    }
                    it5 = it5;
                    str51 = str51;
                    obj20 = obj20;
                    obj3 = obj3;
                    str47 = str47;
                    arrayList4 = arrayList4;
                    nVar2 = this;
                }
            }
            arrayList3 = arrayList4;
            str12 = str47;
            obj4 = obj3;
            obj6 = obj20;
            str15 = str51;
            nVar = this;
            for (Iterator<String> it9 = nVar.f16961v.keySet().iterator(); it9.hasNext(); it9 = it9) {
                String next6 = it9.next();
                map6 = map6;
                nVar.f16961v.get(next6).e(map6.containsKey(next6) ? map6.get(next6).intValue() : 0);
            }
        }
        int size = arrayList2.size() + 2;
        p[] pVarArr = new p[size];
        pVarArr[0] = pVar2;
        Object obj21 = obj4;
        pVarArr[size - 1] = nVar.f16945e;
        if (arrayList2.size() > 0 && nVar.f16944c == -1) {
            nVar.f16944c = 0;
        }
        Iterator<p> it10 = arrayList2.iterator();
        int i20 = 1;
        while (it10.hasNext()) {
            pVarArr[i20] = it10.next();
            i20++;
        }
        HashSet hashSet11 = new HashSet();
        Iterator<String> it11 = nVar.f16945e.f16975k.keySet().iterator();
        while (it11.hasNext()) {
            Iterator<String> it12 = it11;
            String next7 = it11.next();
            Object obj22 = obj6;
            Object obj23 = obj5;
            p pVar4 = pVar2;
            if (pVar4.f16975k.containsKey(next7)) {
                pVar2 = pVar4;
                hashSet3 = hashSet;
                if (!hashSet3.contains(str13 + next7)) {
                    hashSet11.add(next7);
                }
            } else {
                pVar2 = pVar4;
                hashSet3 = hashSet;
            }
            it11 = it12;
            hashSet = hashSet3;
            obj5 = obj23;
            obj6 = obj22;
        }
        Object obj24 = obj6;
        Object obj25 = obj5;
        String[] strArr = (String[]) hashSet11.toArray(new String[0]);
        nVar.f16956p = strArr;
        nVar.f16957q = new int[strArr.length];
        int i21 = 0;
        while (true) {
            String[] strArr2 = nVar.f16956p;
            if (i21 < strArr2.length) {
                String str54 = strArr2[i21];
                nVar.f16957q[i21] = 0;
                for (int i22 = 0; i22 < size; i22++) {
                    if (pVarArr[i22].f16975k.containsKey(str54)) {
                        int[] iArr = nVar.f16957q;
                        iArr[i21] = pVarArr[i22].f16975k.get(str54).d() + iArr[i21];
                        break;
                    }
                }
                i21++;
            } else {
                boolean z10 = pVarArr[0].f16974j != -1;
                int length = strArr2.length + 18;
                boolean[] zArr = new boolean[length];
                int i23 = 1;
                while (i23 < size) {
                    String str55 = str14;
                    p pVar5 = pVarArr[i23];
                    String str56 = str6;
                    p pVar6 = pVarArr[i23 - 1];
                    pVar5.getClass();
                    zArr[0] = zArr[0] | p.b(pVar5.d, pVar6.d);
                    zArr[1] = zArr[1] | p.b(pVar5.f16969e, pVar6.f16969e) | z10;
                    zArr[2] = zArr[2] | p.b(pVar5.f16970f, pVar6.f16970f) | z10;
                    zArr[3] = zArr[3] | p.b(pVar5.f16971g, pVar6.f16971g);
                    zArr[4] = p.b(pVar5.f16972h, pVar6.f16972h) | zArr[4];
                    i23++;
                    str7 = str7;
                    str6 = str56;
                    str14 = str55;
                    str8 = str8;
                    str15 = str15;
                }
                String str57 = str15;
                String str58 = str14;
                String str59 = str7;
                String str60 = str8;
                String str61 = str6;
                int i24 = 0;
                for (int i25 = 1; i25 < length; i25++) {
                    if (zArr[i25]) {
                        i24++;
                    }
                }
                nVar.f16953m = new int[i24];
                nVar.f16954n = new double[i24];
                nVar.f16955o = new double[i24];
                int i26 = 0;
                for (int i27 = 1; i27 < length; i27++) {
                    if (zArr[i27]) {
                        nVar.f16953m[i26] = i27;
                        i26++;
                    }
                }
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, nVar.f16953m.length);
                double[] dArr2 = new double[size];
                for (int i28 = 0; i28 < size; i28++) {
                    p pVar7 = pVarArr[i28];
                    double[] dArr3 = dArr[i28];
                    int[] iArr2 = nVar.f16953m;
                    float[] fArr = {pVar7.d, pVar7.f16969e, pVar7.f16970f, pVar7.f16971g, pVar7.f16972h, pVar7.f16973i};
                    int i29 = 0;
                    int i30 = 0;
                    while (i29 < iArr2.length) {
                        int i31 = iArr2[i29];
                        if (i31 < 6) {
                            dArr3[i30] = fArr[i31];
                            i30++;
                        }
                        i29++;
                        fArr = fArr;
                    }
                    dArr2[i28] = pVarArr[i28].f16968c;
                }
                int i32 = 0;
                while (true) {
                    int[] iArr3 = nVar.f16953m;
                    if (i32 < iArr3.length) {
                        if (iArr3[i32] < 6) {
                            String strE = alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), p.f16965o[nVar.f16953m[i32]], " [");
                            for (int i33 = 0; i33 < size; i33++) {
                                StringBuilder sbH = a.a.h(strE);
                                sbH.append(dArr[i33][i32]);
                                strE = sbH.toString();
                            }
                        }
                        i32++;
                    } else {
                        nVar.f16948h = new u3.b[nVar.f16956p.length + 1];
                        int i34 = 0;
                        while (true) {
                            String[] strArr3 = nVar.f16956p;
                            if (i34 >= strArr3.length) {
                                String str62 = str34;
                                String str63 = str35;
                                String str64 = str36;
                                nVar.f16948h[0] = u3.b.a(nVar.f16944c, dArr2, dArr);
                                if (pVarArr[0].f16974j != -1) {
                                    int[] iArr4 = new int[size];
                                    double[] dArr4 = new double[size];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 2);
                                    for (int i35 = 0; i35 < size; i35++) {
                                        p pVar8 = pVarArr[i35];
                                        iArr4[i35] = pVar8.f16974j;
                                        dArr4[i35] = pVar8.f16968c;
                                        double[] dArr6 = dArr5[i35];
                                        dArr6[0] = pVar8.f16969e;
                                        dArr6[1] = pVar8.f16970f;
                                    }
                                    nVar.f16949i = new u3.a(iArr4, dArr4, dArr5);
                                }
                                nVar.x = new HashMap<>();
                                if (arrayList3 != null) {
                                    Iterator<String> it13 = hashSet2.iterator();
                                    float fC = Float.NaN;
                                    while (it13.hasNext()) {
                                        String next8 = it13.next();
                                        String str65 = str12;
                                        if (!next8.startsWith(str65)) {
                                            switch (next8.hashCode()) {
                                                case -1249320806:
                                                    it13 = it13;
                                                    str59 = str59;
                                                    obj21 = obj21;
                                                    obj24 = obj24;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str61 = str61;
                                                    str58 = str58;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    b12 = next8.equals(obj21) ? (byte) 0 : (byte) -1;
                                                    break;
                                                case -1249320805:
                                                    it13 = it13;
                                                    str59 = str59;
                                                    Object obj26 = obj25;
                                                    obj24 = obj24;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str61 = str61;
                                                    str58 = str58;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    if (next8.equals(obj26)) {
                                                        b12 = 1;
                                                        obj25 = obj26;
                                                        obj21 = obj21;
                                                    } else {
                                                        obj25 = obj26;
                                                        obj21 = obj21;
                                                    }
                                                    break;
                                                case -1225497657:
                                                    str59 = str59;
                                                    obj24 = obj24;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str61 = str61;
                                                    str58 = str58;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    if (next8.equals(obj24)) {
                                                        b12 = 2;
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                    } else {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                    }
                                                    break;
                                                case -1225497656:
                                                    str59 = str59;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str61 = str61;
                                                    str58 = str58;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    if (next8.equals(str58)) {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        b12 = 3;
                                                    } else {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                    }
                                                    break;
                                                case -1225497655:
                                                    str59 = str59;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str61 = str61;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    if (next8.equals(str61)) {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str58 = str58;
                                                        b12 = 4;
                                                    } else {
                                                        str58 = str58;
                                                    }
                                                    break;
                                                case -1001078227:
                                                    str59 = str59;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    if (next8.equals(str20)) {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        b12 = 5;
                                                    } else {
                                                        str61 = str61;
                                                        str58 = str58;
                                                    }
                                                    break;
                                                case -908189618:
                                                    str59 = str59;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str21 = str57;
                                                    if (next8.equals(str21)) {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                        b12 = 6;
                                                    } else {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                    }
                                                    break;
                                                case -908189617:
                                                    str59 = str59;
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    if (next8.equals(str59)) {
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 7;
                                                    } else {
                                                        str21 = str57;
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                    }
                                                    break;
                                                case -797520672:
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    if (next8.equals("waveVariesBy")) {
                                                        it13 = it13;
                                                        str59 = str59;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 8;
                                                    } else {
                                                        str59 = str59;
                                                        str21 = str57;
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                    }
                                                    break;
                                                case -40300674:
                                                    str63 = str63;
                                                    str62 = str62;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    if (next8.equals(str63)) {
                                                        it13 = it13;
                                                        str59 = str59;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 9;
                                                    } else {
                                                        str59 = str59;
                                                        str21 = str57;
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                    }
                                                    break;
                                                case -4379043:
                                                    str62 = str62;
                                                    str18 = str10;
                                                    str19 = str64;
                                                    if (next8.equals(str62)) {
                                                        it13 = it13;
                                                        str59 = str59;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str63 = str63;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 10;
                                                    } else {
                                                        str59 = str59;
                                                        str63 = str63;
                                                        str21 = str57;
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                    }
                                                    break;
                                                case 37232917:
                                                    str18 = str10;
                                                    str19 = str64;
                                                    if (next8.equals(str19)) {
                                                        it13 = it13;
                                                        str59 = str59;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str63 = str63;
                                                        str62 = str62;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 11;
                                                    } else {
                                                        str62 = str62;
                                                        str59 = str59;
                                                        str63 = str63;
                                                        str21 = str57;
                                                        it13 = it13;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str20 = str60;
                                                    }
                                                    break;
                                                case 92909918:
                                                    str18 = str10;
                                                    if (next8.equals("alpha")) {
                                                        it13 = it13;
                                                        str59 = str59;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str63 = str63;
                                                        str62 = str62;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str19 = str64;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 12;
                                                    } else {
                                                        str19 = str64;
                                                        str20 = str60;
                                                        str21 = str57;
                                                    }
                                                    break;
                                                case 156108012:
                                                    str18 = str10;
                                                    if (next8.equals(str18)) {
                                                        it13 = it13;
                                                        str59 = str59;
                                                        obj21 = obj21;
                                                        obj24 = obj24;
                                                        str63 = str63;
                                                        str62 = str62;
                                                        str61 = str61;
                                                        str58 = str58;
                                                        str19 = str64;
                                                        str20 = str60;
                                                        str21 = str57;
                                                        b12 = 13;
                                                    } else {
                                                        str19 = str64;
                                                        str20 = str60;
                                                        str21 = str57;
                                                    }
                                                    break;
                                                default:
                                                    str18 = str10;
                                                    str19 = str64;
                                                    str20 = str60;
                                                    str21 = str57;
                                                    break;
                                            }
                                            switch (b12) {
                                                case 0:
                                                    hVar = new g.h();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 1:
                                                    hVar = new g.i();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 2:
                                                    hVar = new g.l();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 3:
                                                    hVar = new g.m();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 4:
                                                    hVar = new g.n();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 5:
                                                    hVar = new g.f();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 6:
                                                    hVar = new g.j();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 7:
                                                    hVar = new g.k();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 8:
                                                    hVar = new g.a();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 9:
                                                    hVar = new g.C0209g();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 10:
                                                    hVar = new g.d();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 11:
                                                    hVar = new g.e();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 12:
                                                    hVar = new g.a();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                case 13:
                                                    hVar = new g.a();
                                                    obj21 = obj21;
                                                    bVar = hVar;
                                                    break;
                                                default:
                                                    obj21 = obj21;
                                                    bVar = null;
                                                    break;
                                            }
                                        } else {
                                            it13 = it13;
                                            bVar = new g.b();
                                            str59 = str59;
                                            obj24 = obj24;
                                            str63 = str63;
                                            str62 = str62;
                                            str61 = str61;
                                            str58 = str58;
                                            str18 = str10;
                                            str19 = str64;
                                            str20 = str60;
                                            str21 = str57;
                                        }
                                        if (bVar != null) {
                                            if ((bVar.f16863e == 1) && Float.isNaN(fC)) {
                                                fC = c();
                                            }
                                            bVar.f16862c = next8;
                                            nVar.x.put(next8, bVar);
                                        }
                                        it13 = it13;
                                        str12 = str65;
                                        str10 = str18;
                                        str64 = str19;
                                        str62 = str62;
                                        str63 = str63;
                                        str59 = str59;
                                        str57 = str21;
                                        str60 = str20;
                                        str61 = str61;
                                    }
                                    String str66 = str59;
                                    String str67 = str12;
                                    String str68 = str63;
                                    String str69 = str62;
                                    String str70 = str61;
                                    String str71 = str10;
                                    String str72 = str64;
                                    String str73 = str60;
                                    String str74 = str57;
                                    Iterator<c> it14 = arrayList3.iterator();
                                    while (it14.hasNext()) {
                                        c next9 = it14.next();
                                        if (next9 instanceof e) {
                                            e eVar = (e) next9;
                                            HashMap<String, g> map10 = nVar.x;
                                            eVar.getClass();
                                            Iterator<String> it15 = map10.keySet().iterator();
                                            while (it15.hasNext()) {
                                                String next10 = it15.next();
                                                if (next10.startsWith(str67)) {
                                                    it14 = it14;
                                                    str67 = str67;
                                                    ConstraintAttribute constraintAttribute4 = eVar.d.get(next10.substring(7));
                                                    if (constraintAttribute4 != null) {
                                                        it15 = it15;
                                                        if (constraintAttribute4.f3357b == ConstraintAttribute.AttributeType.FLOAT_TYPE) {
                                                            g gVar3 = map10.get(next10);
                                                            int i36 = eVar.f16824a;
                                                            int i37 = eVar.f16844f;
                                                            map10 = map10;
                                                            int i38 = eVar.f16848j;
                                                            eVar = eVar;
                                                            gVar3.f16864f.add(new g.o(eVar.f16845g, eVar.f16846h, constraintAttribute4.b(), i36));
                                                            if (i38 != -1) {
                                                                gVar3.f16863e = i38;
                                                            }
                                                            gVar3.d = i37;
                                                            gVar3.f16861b = constraintAttribute4;
                                                        } else {
                                                            eVar = eVar;
                                                            map10 = map10;
                                                        }
                                                    }
                                                    switch (next10.hashCode()) {
                                                        case -1249320806:
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            if (next10.equals(obj21)) {
                                                                b10 = 0;
                                                            } else {
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -1249320805:
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            if (next10.equals(obj25)) {
                                                                obj21 = obj21;
                                                                b10 = 1;
                                                            } else {
                                                                obj21 = obj21;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -1225497657:
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            if (next10.equals(obj24)) {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                b10 = 2;
                                                            } else {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -1225497656:
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            if (next10.equals(str58)) {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                b10 = 3;
                                                            } else {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -1225497655:
                                                            str70 = str70;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            if (next10.equals(str70)) {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str58 = str58;
                                                                b10 = 4;
                                                            } else {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str58 = str58;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -1001078227:
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            if (next10.equals(str16)) {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                b10 = 5;
                                                            } else {
                                                                str70 = str70;
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str58 = str58;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -908189618:
                                                            str66 = str66;
                                                            str17 = str74;
                                                            if (next10.equals(str17)) {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str16 = str73;
                                                                b10 = 6;
                                                            } else {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str16 = str73;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -908189617:
                                                            str66 = str66;
                                                            if (next10.equals(str66)) {
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str16 = str73;
                                                                str17 = str74;
                                                                b10 = 7;
                                                            } else {
                                                                str16 = str73;
                                                                str17 = str74;
                                                                b10 = -1;
                                                            }
                                                            break;
                                                        case -40300674:
                                                            if (next10.equals(str68)) {
                                                                b11 = 8;
                                                                b10 = b11;
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str66 = str66;
                                                                str16 = str73;
                                                                str17 = str74;
                                                            }
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                            break;
                                                        case -4379043:
                                                            if (next10.equals(str69)) {
                                                                b11 = 9;
                                                                b10 = b11;
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str66 = str66;
                                                                str16 = str73;
                                                                str17 = str74;
                                                            }
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                            break;
                                                        case 37232917:
                                                            if (next10.equals(str72)) {
                                                                b11 = 10;
                                                                b10 = b11;
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str66 = str66;
                                                                str16 = str73;
                                                                str17 = str74;
                                                            }
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                            break;
                                                        case 92909918:
                                                            if (next10.equals("alpha")) {
                                                                b11 = 11;
                                                                b10 = b11;
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str66 = str66;
                                                                str16 = str73;
                                                                str17 = str74;
                                                            }
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                            break;
                                                        case 156108012:
                                                            if (next10.equals(str71)) {
                                                                b11 = 12;
                                                                b10 = b11;
                                                                obj21 = obj21;
                                                                obj25 = obj25;
                                                                obj24 = obj24;
                                                                str70 = str70;
                                                                str58 = str58;
                                                                str66 = str66;
                                                                str16 = str73;
                                                                str17 = str74;
                                                            }
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                            break;
                                                        default:
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                            break;
                                                    }
                                                    switch (b10) {
                                                        case 0:
                                                            eVar = eVar;
                                                            f10 = eVar.f16853o;
                                                            break;
                                                        case 1:
                                                            eVar = eVar;
                                                            f10 = eVar.f16854p;
                                                            break;
                                                        case 2:
                                                            eVar = eVar;
                                                            f10 = eVar.f16857s;
                                                            break;
                                                        case 3:
                                                            eVar = eVar;
                                                            f10 = eVar.t;
                                                            break;
                                                        case 4:
                                                            eVar = eVar;
                                                            f10 = eVar.f16858u;
                                                            break;
                                                        case 5:
                                                            eVar = eVar;
                                                            f10 = eVar.f16847i;
                                                            break;
                                                        case 6:
                                                            eVar = eVar;
                                                            f10 = eVar.f16855q;
                                                            break;
                                                        case 7:
                                                            eVar = eVar;
                                                            f10 = eVar.f16856r;
                                                            break;
                                                        case 8:
                                                            eVar = eVar;
                                                            f10 = eVar.f16851m;
                                                            break;
                                                        case 9:
                                                            eVar = eVar;
                                                            f10 = eVar.f16850l;
                                                            break;
                                                        case 10:
                                                            eVar = eVar;
                                                            f10 = eVar.f16852n;
                                                            break;
                                                        case 11:
                                                            eVar = eVar;
                                                            f10 = eVar.f16849k;
                                                            break;
                                                        case 12:
                                                            eVar = eVar;
                                                            f10 = eVar.f16846h;
                                                            break;
                                                        default:
                                                            eVar = eVar;
                                                            Log.v("WARNING! KeyCycle", "  UNKNOWN  ".concat(next10));
                                                            f10 = Float.NaN;
                                                            break;
                                                    }
                                                    if (Float.isNaN(f10)) {
                                                        str74 = str17;
                                                        str73 = str16;
                                                        str70 = str70;
                                                    } else {
                                                        gVar = map10.get(next10);
                                                        int i39 = eVar.f16824a;
                                                        String str75 = str17;
                                                        int i40 = eVar.f16844f;
                                                        String str76 = str16;
                                                        i12 = eVar.f16848j;
                                                        String str77 = str70;
                                                        String str78 = str71;
                                                        String str79 = str72;
                                                        gVar.f16864f.add(new g.o(eVar.f16845g, eVar.f16846h, f10, i39));
                                                        if (i12 != -1) {
                                                            gVar.f16863e = i12;
                                                        }
                                                        gVar.d = i40;
                                                        str71 = str78;
                                                        str70 = str77;
                                                        str72 = str79;
                                                        str74 = str75;
                                                        str73 = str76;
                                                    }
                                                } else {
                                                    it14 = it14;
                                                    str67 = str67;
                                                }
                                                it15 = it15;
                                                switch (next10.hashCode()) {
                                                    case -1249320806:
                                                        obj21 = obj21;
                                                        obj25 = obj25;
                                                        obj24 = obj24;
                                                        str70 = str70;
                                                        str58 = str58;
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        if (next10.equals(obj21)) {
                                                            b10 = -1;
                                                        } else {
                                                            b10 = 0;
                                                        }
                                                        break;
                                                    case -1249320805:
                                                        obj25 = obj25;
                                                        obj24 = obj24;
                                                        str70 = str70;
                                                        str58 = str58;
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        if (next10.equals(obj25)) {
                                                            obj21 = obj21;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            b10 = 1;
                                                        }
                                                        break;
                                                    case -1225497657:
                                                        obj24 = obj24;
                                                        str70 = str70;
                                                        str58 = str58;
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        if (next10.equals(obj24)) {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            b10 = 2;
                                                        }
                                                        break;
                                                    case -1225497656:
                                                        str70 = str70;
                                                        str58 = str58;
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        if (next10.equals(str58)) {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            b10 = 3;
                                                        }
                                                        break;
                                                    case -1225497655:
                                                        str70 = str70;
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        if (next10.equals(str70)) {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str58 = str58;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str58 = str58;
                                                            b10 = 4;
                                                        }
                                                        break;
                                                    case -1001078227:
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        if (next10.equals(str16)) {
                                                            str70 = str70;
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str58 = str58;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            b10 = 5;
                                                        }
                                                        break;
                                                    case -908189618:
                                                        str66 = str66;
                                                        str17 = str74;
                                                        if (next10.equals(str17)) {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str16 = str73;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str16 = str73;
                                                            b10 = 6;
                                                        }
                                                        break;
                                                    case -908189617:
                                                        str66 = str66;
                                                        if (next10.equals(str66)) {
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = -1;
                                                        } else {
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str16 = str73;
                                                            str17 = str74;
                                                            b10 = 7;
                                                        }
                                                        break;
                                                    case -40300674:
                                                        if (next10.equals(str68)) {
                                                            b11 = 8;
                                                            b10 = b11;
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                        }
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        b10 = -1;
                                                        break;
                                                    case -4379043:
                                                        if (next10.equals(str69)) {
                                                            b11 = 9;
                                                            b10 = b11;
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                        }
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        b10 = -1;
                                                        break;
                                                    case 37232917:
                                                        if (next10.equals(str72)) {
                                                            b11 = 10;
                                                            b10 = b11;
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                        }
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        b10 = -1;
                                                        break;
                                                    case 92909918:
                                                        if (next10.equals("alpha")) {
                                                            b11 = 11;
                                                            b10 = b11;
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                        }
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        b10 = -1;
                                                        break;
                                                    case 156108012:
                                                        if (next10.equals(str71)) {
                                                            b11 = 12;
                                                            b10 = b11;
                                                            obj21 = obj21;
                                                            obj25 = obj25;
                                                            obj24 = obj24;
                                                            str70 = str70;
                                                            str58 = str58;
                                                            str66 = str66;
                                                            str16 = str73;
                                                            str17 = str74;
                                                        }
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        b10 = -1;
                                                        break;
                                                    default:
                                                        str66 = str66;
                                                        str16 = str73;
                                                        str17 = str74;
                                                        b10 = -1;
                                                        break;
                                                }
                                                switch (b10) {
                                                    case 0:
                                                        eVar = eVar;
                                                        f10 = eVar.f16853o;
                                                        break;
                                                    case 1:
                                                        eVar = eVar;
                                                        f10 = eVar.f16854p;
                                                        break;
                                                    case 2:
                                                        eVar = eVar;
                                                        f10 = eVar.f16857s;
                                                        break;
                                                    case 3:
                                                        eVar = eVar;
                                                        f10 = eVar.t;
                                                        break;
                                                    case 4:
                                                        eVar = eVar;
                                                        f10 = eVar.f16858u;
                                                        break;
                                                    case 5:
                                                        eVar = eVar;
                                                        f10 = eVar.f16847i;
                                                        break;
                                                    case 6:
                                                        eVar = eVar;
                                                        f10 = eVar.f16855q;
                                                        break;
                                                    case 7:
                                                        eVar = eVar;
                                                        f10 = eVar.f16856r;
                                                        break;
                                                    case 8:
                                                        eVar = eVar;
                                                        f10 = eVar.f16851m;
                                                        break;
                                                    case 9:
                                                        eVar = eVar;
                                                        f10 = eVar.f16850l;
                                                        break;
                                                    case 10:
                                                        eVar = eVar;
                                                        f10 = eVar.f16852n;
                                                        break;
                                                    case 11:
                                                        eVar = eVar;
                                                        f10 = eVar.f16849k;
                                                        break;
                                                    case 12:
                                                        eVar = eVar;
                                                        f10 = eVar.f16846h;
                                                        break;
                                                    default:
                                                        eVar = eVar;
                                                        Log.v("WARNING! KeyCycle", "  UNKNOWN  ".concat(next10));
                                                        f10 = Float.NaN;
                                                        break;
                                                }
                                                if (Float.isNaN(f10)) {
                                                    gVar = map10.get(next10);
                                                    int i310 = eVar.f16824a;
                                                    String str710 = str17;
                                                    int i41 = eVar.f16844f;
                                                    String str711 = str16;
                                                    i12 = eVar.f16848j;
                                                    String str712 = str70;
                                                    String str713 = str71;
                                                    String str714 = str72;
                                                    gVar.f16864f.add(new g.o(eVar.f16845g, eVar.f16846h, f10, i310));
                                                    if (i12 != -1) {
                                                        gVar.f16863e = i12;
                                                    }
                                                    gVar.d = i41;
                                                    str71 = str713;
                                                    str70 = str712;
                                                    str72 = str714;
                                                    str74 = str710;
                                                    str73 = str711;
                                                } else {
                                                    str74 = str17;
                                                    str73 = str16;
                                                    str70 = str70;
                                                }
                                            }
                                        }
                                        nVar = this;
                                        it14 = it14;
                                        obj24 = obj24;
                                        obj25 = obj25;
                                        str71 = str71;
                                        str67 = str67;
                                        str70 = str70;
                                        str66 = str66;
                                        str72 = str72;
                                        str74 = str74;
                                        obj21 = obj21;
                                        str73 = str73;
                                    }
                                    Iterator<g> it16 = nVar.x.values().iterator();
                                    while (it16.hasNext()) {
                                        it16.next().d();
                                    }
                                    return;
                                }
                                return;
                            }
                            String str80 = strArr3[i34];
                            int i42 = 0;
                            int i43 = 0;
                            double[] dArr7 = null;
                            double[][] dArr8 = null;
                            while (i42 < size) {
                                if (pVarArr[i42].f16975k.containsKey(str80)) {
                                    if (dArr8 == null) {
                                        dArr7 = new double[size];
                                        dArr8 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, pVarArr[i42].f16975k.get(str80).d());
                                    }
                                    p pVar9 = pVarArr[i42];
                                    dArr7[i43] = pVar9.f16968c;
                                    double[] dArr9 = dArr8[i43];
                                    ConstraintAttribute constraintAttribute5 = pVar9.f16975k.get(str80);
                                    if (constraintAttribute5.d() == 1) {
                                        dArr9[0] = constraintAttribute5.b();
                                    } else {
                                        int iD = constraintAttribute5.d();
                                        float[] fArr2 = new float[iD];
                                        constraintAttribute5.c(fArr2);
                                        int i44 = 0;
                                        int i45 = 0;
                                        while (i44 < iD) {
                                            dArr9[i45] = fArr2[i44];
                                            i44++;
                                            iD = iD;
                                            i45++;
                                            str36 = str36;
                                            fArr2 = fArr2;
                                        }
                                    }
                                    str22 = str36;
                                    i43++;
                                    dArr7 = dArr7;
                                    dArr8 = dArr8;
                                } else {
                                    str22 = str36;
                                }
                                i42++;
                                str80 = str80;
                                str35 = str35;
                                str34 = str34;
                                str36 = str22;
                            }
                            i34++;
                            nVar.f16948h[i34] = u3.b.a(nVar.f16944c, Arrays.copyOf(dArr7, i43), (double[][]) Arrays.copyOf(dArr8, i43));
                            str34 = str34;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(" start: x: ");
        p pVar = this.d;
        sb2.append(pVar.f16969e);
        sb2.append(" y: ");
        sb2.append(pVar.f16970f);
        sb2.append(" end: x: ");
        p pVar2 = this.f16945e;
        sb2.append(pVar2.f16969e);
        sb2.append(" y: ");
        sb2.append(pVar2.f16970f);
        return sb2.toString();
    }
}
