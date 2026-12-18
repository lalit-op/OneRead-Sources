package h5;

import a.i;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f11768g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u4.b f11769h = new u4.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f11770i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f11771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f11773c;
    public ValueAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11775f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f11776a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f11777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f11778c;
        public final Paint d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f11779e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f11780f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f11781g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f11782h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f11783i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f11784j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f11785k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f11786l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f11787m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f11788n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f11789o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f11790p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f11791q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f11792r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f11793s;
        public int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f11794u;

        public a() {
            Paint paint = new Paint();
            this.f11777b = paint;
            Paint paint2 = new Paint();
            this.f11778c = paint2;
            Paint paint3 = new Paint();
            this.d = paint3;
            this.f11779e = 0.0f;
            this.f11780f = 0.0f;
            this.f11781g = 0.0f;
            this.f11782h = 5.0f;
            this.f11790p = 1.0f;
            this.t = FunctionEval.FunctionID.EXTERNAL_FUNC;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public final void a(int i10) {
            this.f11784j = i10;
            this.f11794u = this.f11783i[i10];
        }
    }

    public d(Context context) {
        context.getClass();
        this.f11773c = context.getResources();
        a aVar = new a();
        this.f11771a = aVar;
        aVar.f11783i = f11770i;
        aVar.a(0);
        aVar.f11782h = 2.5f;
        aVar.f11777b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this, aVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f11768g);
        valueAnimatorOfFloat.addListener(new c(this, aVar));
        this.d = valueAnimatorOfFloat;
    }

    public static void c(float f10, a aVar) {
        int i10;
        if (f10 > 0.75f) {
            float f11 = (f10 - 0.75f) / 0.25f;
            int[] iArr = aVar.f11783i;
            int i11 = aVar.f11784j;
            int i12 = iArr[i11];
            int i13 = iArr[(i11 + 1) % iArr.length];
            int i14 = (i12 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
            int i15 = (i12 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
            int i16 = (i12 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
            int i17 = i12 & FunctionEval.FunctionID.EXTERNAL_FUNC;
            i10 = (i17 + ((int) (f11 * ((i13 & FunctionEval.FunctionID.EXTERNAL_FUNC) - i17)))) | ((i14 + ((int) ((((i13 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) - i14) * f11))) << 24) | ((i15 + ((int) ((((i13 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC) - i15) * f11))) << 16) | ((i16 + ((int) ((((i13 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC) - i16) * f11))) << 8);
        } else {
            i10 = aVar.f11783i[aVar.f11784j];
        }
        aVar.f11794u = i10;
    }

    public final void a(float f10, a aVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f11775f) {
            c(f10, aVar);
            float fFloor = (float) (Math.floor(aVar.f11787m / 0.8f) + 1.0d);
            float f11 = aVar.f11785k;
            float f12 = aVar.f11786l;
            aVar.f11779e = (((f12 - 0.01f) - f11) * f10) + f11;
            aVar.f11780f = f12;
            float f13 = aVar.f11787m;
            aVar.f11781g = i.b(fFloor, f13, f10, f13);
            return;
        }
        if (f10 != 1.0f || z10) {
            float f14 = aVar.f11787m;
            u4.b bVar = f11769h;
            if (f10 < 0.5f) {
                interpolation = aVar.f11785k;
                interpolation2 = (bVar.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f15 = aVar.f11785k + 0.79f;
                interpolation = f15 - (((1.0f - bVar.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f15;
            }
            float f16 = (0.20999998f * f10) + f14;
            float f17 = (f10 + this.f11774e) * 216.0f;
            aVar.f11779e = interpolation;
            aVar.f11780f = interpolation2;
            aVar.f11781g = f16;
            this.f11772b = f17;
        }
    }

    public final void b(float f10, float f11, float f12, float f13) {
        float f14 = this.f11773c.getDisplayMetrics().density;
        float f15 = f11 * f14;
        a aVar = this.f11771a;
        aVar.f11782h = f15;
        aVar.f11777b.setStrokeWidth(f15);
        aVar.f11791q = f10 * f14;
        aVar.a(0);
        aVar.f11792r = (int) (f12 * f14);
        aVar.f11793s = (int) (f13 * f14);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f11772b, bounds.exactCenterX(), bounds.exactCenterY());
        a aVar = this.f11771a;
        RectF rectF = aVar.f11776a;
        float f10 = aVar.f11791q;
        float fMin = (aVar.f11782h / 2.0f) + f10;
        if (f10 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((aVar.f11792r * aVar.f11790p) / 2.0f, aVar.f11782h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f11 = aVar.f11779e;
        float f12 = aVar.f11781g;
        float f13 = (f11 + f12) * 360.0f;
        float f14 = ((aVar.f11780f + f12) * 360.0f) - f13;
        Paint paint = aVar.f11777b;
        paint.setColor(aVar.f11794u);
        paint.setAlpha(aVar.t);
        float f15 = aVar.f11782h / 2.0f;
        rectF.inset(f15, f15);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, aVar.d);
        float f16 = -f15;
        rectF.inset(f16, f16);
        canvas.drawArc(rectF, f13, f14, false, paint);
        if (aVar.f11788n) {
            Path path = aVar.f11789o;
            if (path == null) {
                Path path2 = new Path();
                aVar.f11789o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f17 = (aVar.f11792r * aVar.f11790p) / 2.0f;
            aVar.f11789o.moveTo(0.0f, 0.0f);
            aVar.f11789o.lineTo(aVar.f11792r * aVar.f11790p, 0.0f);
            Path path3 = aVar.f11789o;
            float f18 = aVar.f11792r;
            float f19 = aVar.f11790p;
            path3.lineTo((f18 * f19) / 2.0f, aVar.f11793s * f19);
            aVar.f11789o.offset((rectF.centerX() + fMin2) - f17, (aVar.f11782h / 2.0f) + rectF.centerY());
            aVar.f11789o.close();
            Paint paint2 = aVar.f11778c;
            paint2.setColor(aVar.f11794u);
            paint2.setAlpha(aVar.t);
            canvas.save();
            canvas.rotate(f13 + f14, rectF.centerX(), rectF.centerY());
            canvas.drawPath(aVar.f11789o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11771a.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f11771a.t = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11771a.f11777b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator;
        long j10;
        this.d.cancel();
        a aVar = this.f11771a;
        float f10 = aVar.f11779e;
        aVar.f11785k = f10;
        float f11 = aVar.f11780f;
        aVar.f11786l = f11;
        aVar.f11787m = aVar.f11781g;
        if (f11 != f10) {
            this.f11775f = true;
            valueAnimator = this.d;
            j10 = 666;
        } else {
            aVar.a(0);
            aVar.f11785k = 0.0f;
            aVar.f11786l = 0.0f;
            aVar.f11787m = 0.0f;
            aVar.f11779e = 0.0f;
            aVar.f11780f = 0.0f;
            aVar.f11781g = 0.0f;
            valueAnimator = this.d;
            j10 = 1332;
        }
        valueAnimator.setDuration(j10);
        this.d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.f11772b = 0.0f;
        a aVar = this.f11771a;
        if (aVar.f11788n) {
            aVar.f11788n = false;
        }
        aVar.a(0);
        aVar.f11785k = 0.0f;
        aVar.f11786l = 0.0f;
        aVar.f11787m = 0.0f;
        aVar.f11779e = 0.0f;
        aVar.f11780f = 0.0f;
        aVar.f11781g = 0.0f;
        invalidateSelf();
    }
}
