package f6;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f11085a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f11086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f11087c;
    public final Matrix d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f11088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a<PointF, PointF> f11089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a<?, PointF> f11090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a<n6.d, n6.d> f11091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a<Float, Float> f11092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a<Integer, Integer> f11093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f11094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f11095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a<?, Float> f11096m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a<?, Float> f11097n;

    public o(i6.i iVar) {
        aa.c cVar = iVar.f12379a;
        this.f11089f = cVar == null ? null : cVar.e();
        i6.j<PointF, PointF> jVar = iVar.f12380b;
        this.f11090g = jVar == null ? null : jVar.e();
        i6.f fVar = iVar.f12381c;
        this.f11091h = fVar == null ? null : fVar.e();
        i6.b bVar = iVar.d;
        this.f11092i = bVar == null ? null : bVar.e();
        i6.b bVar2 = iVar.f12383f;
        c cVar2 = bVar2 == null ? null : (c) bVar2.e();
        this.f11094k = cVar2;
        if (cVar2 != null) {
            this.f11086b = new Matrix();
            this.f11087c = new Matrix();
            this.d = new Matrix();
            this.f11088e = new float[9];
        } else {
            this.f11086b = null;
            this.f11087c = null;
            this.d = null;
            this.f11088e = null;
        }
        i6.b bVar3 = iVar.f12384g;
        this.f11095l = bVar3 == null ? null : (c) bVar3.e();
        i6.d dVar = iVar.f12382e;
        if (dVar != null) {
            this.f11093j = dVar.e();
        }
        i6.b bVar4 = iVar.f12385h;
        if (bVar4 != null) {
            this.f11096m = bVar4.e();
        } else {
            this.f11096m = null;
        }
        i6.b bVar5 = iVar.f12386i;
        if (bVar5 != null) {
            this.f11097n = bVar5.e();
        } else {
            this.f11097n = null;
        }
    }

    public final void a(com.airbnb.lottie.model.layer.a aVar) {
        aVar.d(this.f11093j);
        aVar.d(this.f11096m);
        aVar.d(this.f11097n);
        aVar.d(this.f11089f);
        aVar.d(this.f11090g);
        aVar.d(this.f11091h);
        aVar.d(this.f11092i);
        aVar.d(this.f11094k);
        aVar.d(this.f11095l);
    }

    public final void b(a.InterfaceC0111a interfaceC0111a) {
        a<Integer, Integer> aVar = this.f11093j;
        if (aVar != null) {
            aVar.a(interfaceC0111a);
        }
        a<?, Float> aVar2 = this.f11096m;
        if (aVar2 != null) {
            aVar2.a(interfaceC0111a);
        }
        a<?, Float> aVar3 = this.f11097n;
        if (aVar3 != null) {
            aVar3.a(interfaceC0111a);
        }
        a<PointF, PointF> aVar4 = this.f11089f;
        if (aVar4 != null) {
            aVar4.a(interfaceC0111a);
        }
        a<?, PointF> aVar5 = this.f11090g;
        if (aVar5 != null) {
            aVar5.a(interfaceC0111a);
        }
        a<n6.d, n6.d> aVar6 = this.f11091h;
        if (aVar6 != null) {
            aVar6.a(interfaceC0111a);
        }
        a<Float, Float> aVar7 = this.f11092i;
        if (aVar7 != null) {
            aVar7.a(interfaceC0111a);
        }
        c cVar = this.f11094k;
        if (cVar != null) {
            cVar.a(interfaceC0111a);
        }
        c cVar2 = this.f11095l;
        if (cVar2 != null) {
            cVar2.a(interfaceC0111a);
        }
    }

    public final boolean c(n6.c cVar, Object obj) {
        c cVar2;
        a aVar;
        c cVar3;
        a<?, Float> aVar2;
        if (obj == c6.p.f4981e) {
            aVar = this.f11089f;
            if (aVar == null) {
                this.f11089f = new p(cVar, new PointF());
                return true;
            }
        } else if (obj == c6.p.f4982f) {
            aVar = this.f11090g;
            if (aVar == null) {
                this.f11090g = new p(cVar, new PointF());
                return true;
            }
        } else if (obj == c6.p.f4987k) {
            aVar = this.f11091h;
            if (aVar == null) {
                this.f11091h = new p(cVar, new n6.d());
                return true;
            }
        } else if (obj == c6.p.f4988l) {
            aVar = this.f11092i;
            if (aVar == null) {
                this.f11092i = new p(cVar, Float.valueOf(0.0f));
                return true;
            }
        } else {
            if (obj != c6.p.f4980c) {
                if (obj != c6.p.f4999y || (aVar2 = this.f11096m) == null) {
                    if (obj != c6.p.f5000z || (aVar2 = this.f11097n) == null) {
                        if (obj == c6.p.f4989m && (cVar3 = this.f11094k) != null) {
                            if (cVar3 == null) {
                                this.f11094k = new c(Collections.singletonList(new n6.a(Float.valueOf(0.0f))));
                            }
                            aVar = this.f11094k;
                        } else {
                            if (obj != c6.p.f4990n || (cVar2 = this.f11095l) == null) {
                                return false;
                            }
                            if (cVar2 == null) {
                                this.f11095l = new c(Collections.singletonList(new n6.a(Float.valueOf(0.0f))));
                            }
                            aVar = this.f11095l;
                        }
                    } else if (aVar2 == null) {
                        this.f11097n = new p(cVar, 100);
                        return true;
                    }
                } else if (aVar2 == null) {
                    this.f11096m = new p(cVar, 100);
                    return true;
                }
                aVar2.j(cVar);
                return true;
            }
            aVar = this.f11093j;
            if (aVar == null) {
                this.f11093j = new p(cVar, 100);
                return true;
            }
        }
        aVar.j(cVar);
        return true;
    }

    public final Matrix d() {
        float[] fArr;
        Matrix matrix = this.f11085a;
        matrix.reset();
        a<?, PointF> aVar = this.f11090g;
        if (aVar != null) {
            PointF pointFF = aVar.f();
            float f10 = pointFF.x;
            if (f10 != 0.0f || pointFF.y != 0.0f) {
                matrix.preTranslate(f10, pointFF.y);
            }
        }
        a<Float, Float> aVar2 = this.f11092i;
        if (aVar2 != null) {
            float fFloatValue = aVar2 instanceof p ? aVar2.f().floatValue() : ((c) aVar2).k();
            if (fFloatValue != 0.0f) {
                matrix.preRotate(fFloatValue);
            }
        }
        if (this.f11094k != null) {
            c cVar = this.f11095l;
            float fCos = cVar == null ? 0.0f : (float) Math.cos(Math.toRadians((-cVar.k()) + 90.0f));
            c cVar2 = this.f11095l;
            float fSin = cVar2 == null ? 1.0f : (float) Math.sin(Math.toRadians((-cVar2.k()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.f11094k.k()));
            int i10 = 0;
            while (true) {
                fArr = this.f11088e;
                if (i10 >= 9) {
                    break;
                }
                fArr[i10] = 0.0f;
                i10++;
            }
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f11 = -fSin;
            fArr[3] = f11;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f11086b;
            matrix2.setValues(fArr);
            for (int i11 = 0; i11 < 9; i11++) {
                fArr[i11] = 0.0f;
            }
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f11087c;
            matrix3.setValues(fArr);
            for (int i12 = 0; i12 < 9; i12++) {
                fArr[i12] = 0.0f;
            }
            fArr[0] = fCos;
            fArr[1] = f11;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        a<n6.d, n6.d> aVar3 = this.f11091h;
        if (aVar3 != null) {
            n6.d dVarF = aVar3.f();
            float f12 = dVarF.f14798a;
            if (f12 != 1.0f || dVarF.f14799b != 1.0f) {
                matrix.preScale(f12, dVarF.f14799b);
            }
        }
        a<PointF, PointF> aVar4 = this.f11089f;
        if (aVar4 != null) {
            PointF pointFF2 = aVar4.f();
            float f13 = pointFF2.x;
            if (f13 != 0.0f || pointFF2.y != 0.0f) {
                matrix.preTranslate(-f13, -pointFF2.y);
            }
        }
        return matrix;
    }

    public final Matrix e(float f10) {
        a<?, PointF> aVar = this.f11090g;
        PointF pointFF = aVar == null ? null : aVar.f();
        a<n6.d, n6.d> aVar2 = this.f11091h;
        n6.d dVarF = aVar2 == null ? null : aVar2.f();
        Matrix matrix = this.f11085a;
        matrix.reset();
        if (pointFF != null) {
            matrix.preTranslate(pointFF.x * f10, pointFF.y * f10);
        }
        if (dVarF != null) {
            double d = f10;
            matrix.preScale((float) Math.pow(dVarF.f14798a, d), (float) Math.pow(dVarF.f14799b, d));
        }
        a<Float, Float> aVar3 = this.f11092i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.f().floatValue();
            a<PointF, PointF> aVar4 = this.f11089f;
            PointF pointFF2 = aVar4 != null ? aVar4.f() : null;
            matrix.preRotate(fFloatValue * f10, pointFF2 == null ? 0.0f : pointFF2.x, pointFF2 != null ? pointFF2.y : 0.0f);
        }
        return matrix;
    }
}
