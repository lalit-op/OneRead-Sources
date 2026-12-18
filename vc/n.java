package vc;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f17264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f17265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f17266c;

    @Deprecated
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f17267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f17268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f17269g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f17270h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f17271b;

        public a(c cVar) {
            this.f17271b = cVar;
        }

        @Override // vc.n.f
        public final void a(Matrix matrix, uc.a aVar, int i10, Canvas canvas) {
            c cVar = this.f17271b;
            float f10 = cVar.f17278f;
            float f11 = cVar.f17279g;
            RectF rectF = new RectF(cVar.f17275b, cVar.f17276c, cVar.d, cVar.f17277e);
            aVar.getClass();
            boolean z10 = f11 < 0.0f;
            Path path = aVar.f16734g;
            int[] iArr = uc.a.f16727k;
            if (z10) {
                iArr[0] = 0;
                iArr[1] = aVar.f16733f;
                iArr[2] = aVar.f16732e;
                iArr[3] = aVar.d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f10, f11);
                path.close();
                float f12 = -i10;
                rectF.inset(f12, f12);
                iArr[0] = 0;
                iArr[1] = aVar.d;
                iArr[2] = aVar.f16732e;
                iArr[3] = aVar.f16733f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f13 = 1.0f - (i10 / fWidth);
            float[] fArr = uc.a.f16728l;
            fArr[1] = f13;
            fArr[2] = ((1.0f - f13) / 2.0f) + f13;
            Paint paint = aVar.f16730b;
            paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z10) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f16735h);
            }
            canvas.drawArc(rectF, f10, f11, true, paint);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f17272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f17273c;
        public final float d;

        public b(d dVar, float f10, float f11) {
            this.f17272b = dVar;
            this.f17273c = f10;
            this.d = f11;
        }

        @Override // vc.n.f
        public final void a(Matrix matrix, uc.a aVar, int i10, Canvas canvas) {
            d dVar = this.f17272b;
            float f10 = dVar.f17281c;
            float f11 = this.d;
            float f12 = dVar.f17280b;
            float f13 = this.f17273c;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f10 - f11, f12 - f13), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(f13, f11);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i10;
            rectF.offset(0.0f, -i10);
            int[] iArr = uc.a.f16725i;
            iArr[0] = aVar.f16733f;
            iArr[1] = aVar.f16732e;
            iArr[2] = aVar.d;
            Paint paint = aVar.f16731c;
            float f14 = rectF.left;
            paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, uc.a.f16726j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            d dVar = this.f17272b;
            return (float) Math.toDegrees(Math.atan((dVar.f17281c - this.d) / (dVar.f17280b - this.f17273c)));
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f17274h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f17275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f17276c;

        @Deprecated
        public float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f17277e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f17278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f17279g;

        public c(float f10, float f11, float f12, float f13) {
            this.f17275b = f10;
            this.f17276c = f11;
            this.d = f12;
            this.f17277e = f13;
        }

        @Override // vc.n.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f17282a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f17274h;
            rectF.set(this.f17275b, this.f17276c, this.d, this.f17277e);
            path.arcTo(rectF, this.f17278f, this.f17279g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f17280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f17281c;

        @Override // vc.n.e
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f17282a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f17280b, this.f17281c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f17282a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f17283a = new Matrix();

        public abstract void a(Matrix matrix, uc.a aVar, int i10, Canvas canvas);
    }

    public n() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        c cVar = new c(f10, f11, f12, f13);
        cVar.f17278f = f14;
        cVar.f17279g = f15;
        this.f17269g.add(cVar);
        a aVar = new a(cVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        float f17 = z10 ? (180.0f + f16) % 360.0f : f16;
        b(f14);
        this.f17270h.add(aVar);
        this.f17267e = f17;
        double d10 = f16;
        this.f17266c = (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))) + ((f10 + f12) * 0.5f);
        this.d = (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))) + ((f11 + f13) * 0.5f);
    }

    public final void b(float f10) {
        float f11 = this.f17267e;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f17266c;
        float f14 = this.d;
        c cVar = new c(f13, f14, f13, f14);
        cVar.f17278f = this.f17267e;
        cVar.f17279g = f12;
        this.f17270h.add(new a(cVar));
        this.f17267e = f10;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f17269g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) arrayList.get(i10)).a(matrix, path);
        }
    }

    public final void d(float f10, float f11) {
        d dVar = new d();
        dVar.f17280b = f10;
        dVar.f17281c = f11;
        this.f17269g.add(dVar);
        b bVar = new b(dVar, this.f17266c, this.d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f17270h.add(bVar);
        this.f17267e = fB2;
        this.f17266c = f10;
        this.d = f11;
    }

    public final void e(float f10, float f11, float f12, float f13) {
        this.f17264a = f10;
        this.f17265b = f11;
        this.f17266c = f10;
        this.d = f11;
        this.f17267e = f12;
        this.f17268f = (f12 + f13) % 360.0f;
        this.f17269g.clear();
        this.f17270h.clear();
    }
}
