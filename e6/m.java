package e6;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements l, f6.a.InterfaceC0111a, j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6.k f10656c;
    public final PolystarShape.Type d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f6.c f10658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f6.a<?, PointF> f10659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f6.c f10660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f6.c f10661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f6.c f10662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f6.c f10663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f6.c f10664l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10666n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10654a = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final aa.c f10665m = new aa.c();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10667a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f10667a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10667a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public m(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        f6.a<Float, Float> aVarE;
        this.f10656c = kVar;
        this.f10655b = polystarShape.f5225a;
        PolystarShape.Type type = polystarShape.f5226b;
        this.d = type;
        this.f10657e = polystarShape.f5233j;
        f6.a<?, ?> aVarE2 = polystarShape.f5227c.e();
        this.f10658f = (f6.c) aVarE2;
        f6.a<PointF, PointF> aVarE3 = polystarShape.d.e();
        this.f10659g = aVarE3;
        f6.a<?, ?> aVarE4 = polystarShape.f5228e.e();
        this.f10660h = (f6.c) aVarE4;
        f6.a<?, ?> aVarE5 = polystarShape.f5230g.e();
        this.f10662j = (f6.c) aVarE5;
        f6.a<?, ?> aVarE6 = polystarShape.f5232i.e();
        this.f10664l = (f6.c) aVarE6;
        PolystarShape.Type type2 = PolystarShape.Type.STAR;
        if (type == type2) {
            this.f10661i = (f6.c) polystarShape.f5229f.e();
            aVarE = polystarShape.f5231h.e();
        } else {
            aVarE = null;
            this.f10661i = null;
        }
        f6.c cVar = (f6.c) aVarE;
        this.f10663k = cVar;
        aVar.d(aVarE2);
        aVar.d(aVarE3);
        aVar.d(aVarE4);
        aVar.d(aVarE5);
        aVar.d(aVarE6);
        if (type == type2) {
            aVar.d(this.f10661i);
            aVar.d(cVar);
        }
        aVarE2.a(this);
        aVarE3.a(this);
        aVarE4.a(this);
        aVarE5.a(this);
        aVarE6.a(this);
        if (type == type2) {
            this.f10661i.a(this);
            cVar.a(this);
        }
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10666n = false;
        this.f10656c.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            b bVar = (b) arrayList.get(i10);
            if (bVar instanceof r) {
                r rVar = (r) bVar;
                if (rVar.f10698c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f10665m.f255a.add(rVar);
                    rVar.d(this);
                }
            }
            i10++;
        }
    }

    @Override // h6.e
    public final void e(h6.d dVar, int i10, ArrayList arrayList, h6.d dVar2) {
        m6.f.d(dVar, i10, arrayList, dVar2, this);
    }

    @Override // h6.e
    public final void g(n6.c cVar, Object obj) {
        f6.a aVar;
        f6.c cVar2;
        if (obj == c6.p.f4995s) {
            aVar = this.f10658f;
        } else if (obj == c6.p.t) {
            aVar = this.f10660h;
        } else {
            if (obj != c6.p.f4986j) {
                if (obj != c6.p.f4996u || (cVar2 = this.f10661i) == null) {
                    if (obj == c6.p.f4997v) {
                        aVar = this.f10662j;
                    } else if (obj != c6.p.f4998w || (cVar2 = this.f10663k) == null) {
                        if (obj != c6.p.x) {
                            return;
                        } else {
                            aVar = this.f10664l;
                        }
                    }
                }
                cVar2.j(cVar);
                return;
            }
            aVar = this.f10659g;
        }
        aVar.j(cVar);
    }

    @Override // e6.b
    public final String getName() {
        return this.f10655b;
    }

    @Override // e6.l
    public final Path getPath() {
        float fCos;
        float f10;
        double d;
        float f11;
        Path path;
        float f12;
        Path path2;
        float f13;
        float f14;
        float f15;
        double d10;
        boolean z10 = this.f10666n;
        Path path3 = this.f10654a;
        if (z10) {
            return path3;
        }
        path3.reset();
        if (this.f10657e) {
            this.f10666n = true;
            return path3;
        }
        int i10 = a.f10667a[this.d.ordinal()];
        f6.a<?, PointF> aVar = this.f10659g;
        f6.c cVar = this.f10664l;
        f6.c cVar2 = this.f10662j;
        f6.c cVar3 = this.f10660h;
        f6.c cVar4 = this.f10658f;
        if (i10 != 1) {
            if (i10 == 2) {
                int iFloor = (int) Math.floor(cVar4.f().floatValue());
                double radians = Math.toRadians((cVar3 == null ? 0.0d : cVar3.f().floatValue()) - 90.0d);
                double d11 = iFloor;
                float fFloatValue = cVar.f().floatValue() / 100.0f;
                float fFloatValue2 = cVar2.f().floatValue();
                double d12 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d12);
                float fSin = (float) (Math.sin(radians) * d12);
                path3.moveTo(fCos2, fSin);
                double d13 = (float) (6.283185307179586d / d11);
                double d14 = radians + d13;
                double dCeil = Math.ceil(d11);
                double d15 = d13;
                for (int i11 = 0; i11 < dCeil; i11++) {
                    float fCos3 = (float) (Math.cos(d14) * d12);
                    float fSin2 = (float) (Math.sin(d14) * d12);
                    if (fFloatValue != 0.0f) {
                        double d16 = d12;
                        double dAtan2 = (float) (Math.atan2(fSin, fCos2) - 1.5707963267948966d);
                        float fCos4 = (float) Math.cos(dAtan2);
                        float fSin3 = (float) Math.sin(dAtan2);
                        double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                        float f16 = fFloatValue2 * fFloatValue * 0.25f;
                        f15 = fSin2;
                        d10 = d16;
                        path3.cubicTo(fCos2 - (fCos4 * f16), fSin - (fSin3 * f16), (((float) Math.cos(dAtan3)) * f16) + fCos3, (f16 * ((float) Math.sin(dAtan3))) + fSin2, fCos3, f15);
                    } else {
                        f15 = fSin2;
                        d10 = d12;
                        path3.lineTo(fCos3, f15);
                    }
                    double d17 = d14 + d15;
                    fSin = f15;
                    d12 = d10;
                    d15 = d15;
                    aVar = aVar;
                    d14 = d17;
                    fCos2 = fCos3;
                }
                PointF pointFF = aVar.f();
                path3.offset(pointFF.x, pointFF.y);
                path3.close();
            }
            path = path3;
        } else {
            f6.a<?, PointF> aVar2 = aVar;
            float fFloatValue3 = cVar4.f().floatValue();
            double radians2 = Math.toRadians((cVar3 == null ? 0.0d : cVar3.f().floatValue()) - 90.0d);
            double d18 = fFloatValue3;
            float f17 = (float) (6.283185307179586d / d18);
            float f18 = f17 / 2.0f;
            float f19 = fFloatValue3 - ((int) fFloatValue3);
            if (f19 != 0.0f) {
                radians2 += (double) ((1.0f - f19) * f18);
            }
            float fFloatValue4 = cVar2.f().floatValue();
            float fFloatValue5 = this.f10661i.f().floatValue();
            f6.c cVar5 = this.f10663k;
            float fFloatValue6 = cVar5 != null ? cVar5.f().floatValue() / 100.0f : 0.0f;
            float fFloatValue7 = cVar != null ? cVar.f().floatValue() / 100.0f : 0.0f;
            if (f19 != 0.0f) {
                float fB = a.i.b(fFloatValue4, fFloatValue5, f19, fFloatValue5);
                double d19 = fB;
                fCos = (float) (Math.cos(radians2) * d19);
                float fSin4 = (float) (d19 * Math.sin(radians2));
                path3.moveTo(fCos, fSin4);
                f10 = fSin4;
                d = radians2 + ((double) ((f17 * f19) / 2.0f));
                f11 = fB;
            } else {
                double d20 = fFloatValue4;
                fCos = (float) (Math.cos(radians2) * d20);
                float fSin5 = (float) (d20 * Math.sin(radians2));
                path3.moveTo(fCos, fSin5);
                f10 = fSin5;
                d = radians2 + ((double) f18);
                f11 = 0.0f;
            }
            double dCeil2 = Math.ceil(d18) * 2.0d;
            double d21 = 2.0d;
            int i12 = 0;
            double d22 = d;
            boolean z11 = false;
            while (true) {
                double d23 = i12;
                if (d23 >= dCeil2) {
                    break;
                }
                float f20 = z11 ? fFloatValue4 : fFloatValue5;
                float f21 = (f11 == 0.0f || d23 != dCeil2 - d21) ? f18 : (f17 * f19) / 2.0f;
                if (f11 != 0.0f && d23 == dCeil2 - 1.0d) {
                    f20 = f11;
                }
                double d24 = f20;
                f6.a<?, PointF> aVar3 = aVar2;
                float fCos5 = (float) (Math.cos(d22) * d24);
                float fSin6 = (float) (d24 * Math.sin(d22));
                if (fFloatValue6 == 0.0f && fFloatValue7 == 0.0f) {
                    path3.lineTo(fCos5, fSin6);
                    path2 = path3;
                    f14 = f21;
                    f12 = fSin6;
                    f13 = fFloatValue4;
                } else {
                    float f22 = fFloatValue4;
                    float f23 = f10;
                    double dAtan4 = (float) (Math.atan2(f10, fCos) - 1.5707963267948966d);
                    float fCos6 = (float) Math.cos(dAtan4);
                    float fSin7 = (float) Math.sin(dAtan4);
                    float f24 = f21;
                    f12 = fSin6;
                    path2 = path3;
                    double dAtan5 = (float) (Math.atan2(fSin6, fCos5) - 1.5707963267948966d);
                    float fCos7 = (float) Math.cos(dAtan5);
                    float fSin8 = (float) Math.sin(dAtan5);
                    float f25 = z11 ? fFloatValue6 : fFloatValue7;
                    float f26 = z11 ? fFloatValue7 : fFloatValue6;
                    float f27 = (z11 ? fFloatValue5 : f22) * f25 * 0.47829f;
                    float f28 = fCos6 * f27;
                    float f29 = f27 * fSin7;
                    float f30 = (z11 ? f22 : fFloatValue5) * f26 * 0.47829f;
                    float f31 = fCos7 * f30;
                    float f32 = f30 * fSin8;
                    if (f19 != 0.0f) {
                        if (i12 == 0) {
                            f28 *= f19;
                            f29 *= f19;
                        } else if (d23 == dCeil2 - 1.0d) {
                            f31 *= f19;
                            f32 *= f19;
                        }
                    }
                    f13 = f22;
                    path2.cubicTo(fCos - f28, f23 - f29, fCos5 + f31, f12 + f32, fCos5, f12);
                    f14 = f24;
                }
                d22 += (double) f14;
                z11 = !z11;
                i12++;
                d21 = 2.0d;
                fCos = fCos5;
                fFloatValue5 = fFloatValue5;
                fFloatValue4 = f13;
                f11 = f11;
                f17 = f17;
                f18 = f18;
                aVar2 = aVar3;
                f10 = f12;
                path3 = path2;
            }
            PointF pointFF2 = aVar2.f();
            path = path3;
            path.offset(pointFF2.x, pointFF2.y);
            path.close();
        }
        path.close();
        this.f10665m.h(path);
        this.f10666n = true;
        return path;
    }
}
