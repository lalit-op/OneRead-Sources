package e6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.airbnb.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d, f6.a.InterfaceC0111a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.layer.a f10625c;
    public final t3.e<LinearGradient> d = new t3.e<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t3.e<RadialGradient> f10626e = new t3.e<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f10627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d6.a f10628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f10629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GradientType f10631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f6.f f10632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f6.e f10633l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f6.j f10634m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f6.j f10635n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f6.p f10636o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f6.p f10637p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c6.k f10638q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10639r;

    public g(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.d dVar) {
        Path path = new Path();
        this.f10627f = path;
        this.f10628g = new d6.a(1);
        this.f10629h = new RectF();
        this.f10630i = new ArrayList();
        this.f10625c = aVar;
        this.f10623a = dVar.f12861g;
        this.f10624b = dVar.f12862h;
        this.f10638q = kVar;
        this.f10631j = dVar.f12856a;
        path.setFillType(dVar.f12857b);
        this.f10639r = (int) (kVar.f4932b.b() / 32.0f);
        f6.a aVarE = dVar.f12858c.e();
        this.f10632k = (f6.f) aVarE;
        aVarE.a(this);
        aVar.d(aVarE);
        f6.a<Integer, Integer> aVarE2 = dVar.d.e();
        this.f10633l = (f6.e) aVarE2;
        aVarE2.a(this);
        aVar.d(aVarE2);
        f6.a<PointF, PointF> aVarE3 = dVar.f12859e.e();
        this.f10634m = (f6.j) aVarE3;
        aVarE3.a(this);
        aVar.d(aVarE3);
        f6.a<PointF, PointF> aVarE4 = dVar.f12860f.e();
        this.f10635n = (f6.j) aVarE4;
        aVarE4.a(this);
        aVar.d(aVarE4);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10638q.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            b bVar = list2.get(i10);
            if (bVar instanceof l) {
                this.f10630i.add((l) bVar);
            }
        }
    }

    @Override // e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f10627f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f10630i;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((l) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    public final int[] d(int[] iArr) {
        f6.p pVar = this.f10637p;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.f();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        m6.f.d(dVar, i10, arrayList, dVar2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        Shader radialGradient;
        if (this.f10624b) {
            return;
        }
        Path path = this.f10627f;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f10630i;
            if (i11 >= arrayList.size()) {
                break;
            }
            path.addPath(((l) arrayList.get(i11)).getPath(), matrix);
            i11++;
        }
        path.computeBounds(this.f10629h, false);
        GradientType gradientType = GradientType.LINEAR;
        GradientType gradientType2 = this.f10631j;
        f6.f fVar = this.f10632k;
        f6.j jVar = this.f10635n;
        f6.j jVar2 = this.f10634m;
        if (gradientType2 == gradientType) {
            long jH = h();
            t3.e<LinearGradient> eVar = this.d;
            radialGradient = (LinearGradient) eVar.e(jH, null);
            if (radialGradient == null) {
                PointF pointFF = jVar2.f();
                PointF pointFF2 = jVar.f();
                j6.c cVar = (j6.c) fVar.f();
                radialGradient = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, d(cVar.f12855b), cVar.f12854a, Shader.TileMode.CLAMP);
                eVar.f(jH, radialGradient);
            }
        } else {
            long jH2 = h();
            t3.e<RadialGradient> eVar2 = this.f10626e;
            radialGradient = (RadialGradient) eVar2.e(jH2, null);
            if (radialGradient == null) {
                PointF pointFF3 = jVar2.f();
                PointF pointFF4 = jVar.f();
                j6.c cVar2 = (j6.c) fVar.f();
                int[] iArrD = d(cVar2.f12855b);
                float[] fArr = cVar2.f12854a;
                float f10 = pointFF3.x;
                float f11 = pointFF3.y;
                float fHypot = (float) Math.hypot(pointFF4.x - f10, pointFF4.y - f11);
                radialGradient = new RadialGradient(f10, f11, fHypot <= 0.0f ? 0.001f : fHypot, iArrD, fArr, Shader.TileMode.CLAMP);
                eVar2.f(jH2, radialGradient);
            }
        }
        radialGradient.setLocalMatrix(matrix);
        d6.a aVar = this.f10628g;
        aVar.setShader(radialGradient);
        f6.p pVar = this.f10636o;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        int iA = (int) a.a.a(i10 / 255.0f, this.f10633l.f().intValue(), 100.0f, 255.0f);
        PointF pointF = m6.f.f14382a;
        aVar.setAlpha(Math.max(0, Math.min(FunctionEval.FunctionID.EXTERNAL_FUNC, iA)));
        canvas.drawPath(path, aVar);
        fd.b.v();
    }

    @Override // h6.e
    public final void g(n6.c cVar, Object obj) {
        f6.p pVar;
        if (obj == c6.p.d) {
            this.f10633l.j(cVar);
            return;
        }
        ColorFilter colorFilter = c6.p.C;
        com.airbnb.lottie.model.layer.a aVar = this.f10625c;
        if (obj == colorFilter) {
            f6.p pVar2 = this.f10636o;
            if (pVar2 != null) {
                aVar.m(pVar2);
            }
            if (cVar == null) {
                this.f10636o = null;
                return;
            }
            f6.p pVar3 = new f6.p(cVar, null);
            this.f10636o = pVar3;
            pVar3.a(this);
            pVar = this.f10636o;
        } else {
            if (obj != c6.p.D) {
                return;
            }
            f6.p pVar4 = this.f10637p;
            if (pVar4 != null) {
                aVar.m(pVar4);
            }
            if (cVar == null) {
                this.f10637p = null;
                return;
            }
            this.d.b();
            this.f10626e.b();
            f6.p pVar5 = new f6.p(cVar, null);
            this.f10637p = pVar5;
            pVar5.a(this);
            pVar = this.f10637p;
        }
        aVar.d(pVar);
    }

    @Override // e6.b
    public final String getName() {
        return this.f10623a;
    }

    public final int h() {
        float f10 = this.f10634m.d;
        float f11 = this.f10639r;
        int iRound = Math.round(f10 * f11);
        int iRound2 = Math.round(this.f10635n.d * f11);
        int iRound3 = Math.round(this.f10632k.d * f11);
        int i10 = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }
}
