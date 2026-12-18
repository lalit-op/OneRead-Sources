package v3;

import android.util.Log;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Comparable<m> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16928c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16926a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16927b = 0;
    public float d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16929e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16930f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16931g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16932h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16933i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16934j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16935k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16936l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16937m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16938n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16939o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16940p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashMap<String, ConstraintAttribute> f16941q = new LinkedHashMap<>();

    public static boolean b(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x0164  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    public final void a(HashMap<String, q> map, int i10) {
        String strConcat;
        float f10;
        for (String str : map.keySet()) {
            q qVar = map.get(str);
            str.getClass();
            switch (str) {
                case "rotationX":
                    if (Float.isNaN(this.f16930f)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16930f;
                    }
                    qVar.b(f10, i10);
                    break;
                case "rotationY":
                    if (Float.isNaN(this.f16931g)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16931g;
                    }
                    qVar.b(f10, i10);
                    break;
                case "translationX":
                    if (Float.isNaN(this.f16936l)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16936l;
                    }
                    qVar.b(f10, i10);
                    break;
                case "translationY":
                    if (Float.isNaN(this.f16937m)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16937m;
                    }
                    qVar.b(f10, i10);
                    break;
                case "translationZ":
                    if (Float.isNaN(this.f16938n)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16938n;
                    }
                    qVar.b(f10, i10);
                    break;
                case "progress":
                    if (Float.isNaN(this.f16940p)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16940p;
                    }
                    qVar.b(f10, i10);
                    break;
                case "scaleX":
                    if (Float.isNaN(this.f16932h)) {
                        f10 = 1.0f;
                    } else {
                        f10 = this.f16932h;
                    }
                    qVar.b(f10, i10);
                    break;
                case "scaleY":
                    if (Float.isNaN(this.f16933i)) {
                        f10 = 1.0f;
                    } else {
                        f10 = this.f16933i;
                    }
                    qVar.b(f10, i10);
                    break;
                case "transformPivotX":
                    if (Float.isNaN(this.f16934j)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16934j;
                    }
                    qVar.b(f10, i10);
                    break;
                case "transformPivotY":
                    if (Float.isNaN(this.f16935k)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16935k;
                    }
                    qVar.b(f10, i10);
                    break;
                case "rotation":
                    if (Float.isNaN(this.f16929e)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16929e;
                    }
                    qVar.b(f10, i10);
                    break;
                case "elevation":
                    if (Float.isNaN(this.d)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.d;
                    }
                    qVar.b(f10, i10);
                    break;
                case "transitionPathRotate":
                    if (Float.isNaN(this.f16939o)) {
                        f10 = 0.0f;
                    } else {
                        f10 = this.f16939o;
                    }
                    qVar.b(f10, i10);
                    break;
                case "alpha":
                    if (Float.isNaN(this.f16926a)) {
                        f10 = 1.0f;
                    } else {
                        f10 = this.f16926a;
                    }
                    qVar.b(f10, i10);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        LinkedHashMap<String, ConstraintAttribute> linkedHashMap = this.f16941q;
                        if (linkedHashMap.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = linkedHashMap.get(str2);
                            if (qVar instanceof q.b) {
                                ((q.b) qVar).f16983f.append(i10, constraintAttribute);
                            } else {
                                strConcat = str + " splineSet not a CustomSet frame = " + i10 + ", value" + constraintAttribute.b() + qVar;
                            }
                        } else {
                            strConcat = a.a.d("UNKNOWN customName ", str2);
                        }
                        break;
                    } else {
                        strConcat = "UNKNOWN spline ".concat(str);
                    }
                    Log.e("MotionPaths", strConcat);
                    break;
            }
        }
    }

    public final void c(ConstraintWidget constraintWidget, androidx.constraintlayout.widget.a aVar, int i10) {
        constraintWidget.p();
        constraintWidget.q();
        androidx.constraintlayout.widget.a.C0021a c0021aG = aVar.g(i10);
        androidx.constraintlayout.widget.a.d dVar = c0021aG.f3448b;
        int i11 = dVar.f3494c;
        this.f16927b = i11;
        int i12 = dVar.f3493b;
        this.f16928c = i12;
        this.f16926a = (i12 == 0 || i11 != 0) ? dVar.d : 0.0f;
        androidx.constraintlayout.widget.a.e eVar = c0021aG.f3450e;
        boolean z10 = eVar.f3507l;
        this.d = eVar.f3508m;
        this.f16929e = eVar.f3498b;
        this.f16930f = eVar.f3499c;
        this.f16931g = eVar.d;
        this.f16932h = eVar.f3500e;
        this.f16933i = eVar.f3501f;
        this.f16934j = eVar.f3502g;
        this.f16935k = eVar.f3503h;
        this.f16936l = eVar.f3504i;
        this.f16937m = eVar.f3505j;
        this.f16938n = eVar.f3506k;
        androidx.constraintlayout.widget.a.c cVar = c0021aG.f3449c;
        u3.c.c(cVar.f3488c);
        this.f16939o = cVar.f3491g;
        this.f16940p = c0021aG.f3448b.f3495e;
        for (String str : c0021aG.f3451f.keySet()) {
            ConstraintAttribute constraintAttribute = c0021aG.f3451f.get(str);
            if (constraintAttribute.f3357b != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f16941q.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(m mVar) {
        mVar.getClass();
        return Float.compare(0.0f, 0.0f);
    }
}
