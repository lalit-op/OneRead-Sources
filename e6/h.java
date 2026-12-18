package e6;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f10640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f10641p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t3.e<LinearGradient> f10642q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t3.e<RadialGradient> f10643r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f10644s;
    public final GradientType t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10645u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f6.f f10646v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f6.j f10647w;
    public final f6.j x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f6.p f10648y;

    public h(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.a aVar2) {
        super(kVar, aVar, aVar2.f5259h.toPaintCap(), aVar2.f5260i.toPaintJoin(), aVar2.f5261j, aVar2.d, aVar2.f5258g, aVar2.f5262k, aVar2.f5263l);
        this.f10642q = new t3.e<>();
        this.f10643r = new t3.e<>();
        this.f10644s = new RectF();
        this.f10640o = aVar2.f5253a;
        this.t = aVar2.f5254b;
        this.f10641p = aVar2.f5264m;
        this.f10645u = (int) (kVar.f4932b.b() / 32.0f);
        f6.a aVarE = aVar2.f5255c.e();
        this.f10646v = (f6.f) aVarE;
        aVarE.a(this);
        aVar.d(aVarE);
        f6.a<PointF, PointF> aVarE2 = aVar2.f5256e.e();
        this.f10647w = (f6.j) aVarE2;
        aVarE2.a(this);
        aVar.d(aVarE2);
        f6.a<PointF, PointF> aVarE3 = aVar2.f5257f.e();
        this.x = (f6.j) aVarE3;
        aVarE3.a(this);
        aVar.d(aVarE3);
    }

    public final int[] d(int[] iArr) {
        f6.p pVar = this.f10648y;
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
    @Override // e6.a, e6.d
    public final void f(Canvas canvas, Matrix matrix, int i10) {
        Shader radialGradient;
        if (this.f10641p) {
            return;
        }
        c(this.f10644s, matrix, false);
        GradientType gradientType = GradientType.LINEAR;
        GradientType gradientType2 = this.t;
        f6.f fVar = this.f10646v;
        f6.j jVar = this.x;
        f6.j jVar2 = this.f10647w;
        if (gradientType2 == gradientType) {
            long jH = h();
            t3.e<LinearGradient> eVar = this.f10642q;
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
            t3.e<RadialGradient> eVar2 = this.f10643r;
            radialGradient = (RadialGradient) eVar2.e(jH2, null);
            if (radialGradient == null) {
                PointF pointFF3 = jVar2.f();
                PointF pointFF4 = jVar.f();
                j6.c cVar2 = (j6.c) fVar.f();
                int[] iArrD = d(cVar2.f12855b);
                float[] fArr = cVar2.f12854a;
                float f10 = pointFF3.x;
                float f11 = pointFF3.y;
                radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointFF4.x - f10, pointFF4.y - f11), iArrD, fArr, Shader.TileMode.CLAMP);
                eVar2.f(jH2, radialGradient);
            }
        }
        radialGradient.setLocalMatrix(matrix);
        this.f10589i.setShader(radialGradient);
        super.f(canvas, matrix, i10);
    }

    @Override // e6.a, h6.e
    public final void g(n6.c cVar, Object obj) {
        super.g(cVar, obj);
        if (obj == c6.p.D) {
            f6.p pVar = this.f10648y;
            com.airbnb.lottie.model.layer.a aVar = this.f10586f;
            if (pVar != null) {
                aVar.m(pVar);
            }
            if (cVar == null) {
                this.f10648y = null;
                return;
            }
            f6.p pVar2 = new f6.p(cVar, null);
            this.f10648y = pVar2;
            pVar2.a(this);
            aVar.d(this.f10648y);
        }
    }

    @Override // e6.b
    public final String getName() {
        return this.f10640o;
    }

    public final int h() {
        float f10 = this.f10647w.d;
        float f11 = this.f10645u;
        int iRound = Math.round(f10 * f11);
        int iRound2 = Math.round(this.x.d * f11);
        int iRound3 = Math.round(this.f10646v.d * f11);
        int i10 = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }
}
