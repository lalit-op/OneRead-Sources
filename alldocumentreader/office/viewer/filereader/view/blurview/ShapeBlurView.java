package alldocumentreader.office.viewer.filereader.view.blurview;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import fd.b;
import o.c;
import o.d;

/* JADX INFO: loaded from: classes.dex */
public class ShapeBlurView extends View {
    public static int B;
    public static int C;
    public static final StopException D = new StopException(null);
    public final a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1132c;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f1133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f1134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Canvas f1135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f1137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f1138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1141m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f1142n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float[] f1146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Path f1147s;
    public float[] t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f1148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f1149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f1150w;
    public final ColorStateList x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Matrix f1151y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public BitmapShader f1152z;

    public static class StopException extends RuntimeException {
        private StopException() {
        }

        public /* synthetic */ StopException(a aVar) {
            this();
        }
    }

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            boolean z10;
            boolean z11;
            Bitmap bitmap;
            int[] iArr = new int[2];
            ShapeBlurView shapeBlurView = ShapeBlurView.this;
            Bitmap bitmap2 = shapeBlurView.f1134f;
            View view = shapeBlurView.f1139k;
            if (view != null && shapeBlurView.isShown()) {
                c cVar = shapeBlurView.d;
                float f10 = shapeBlurView.f1132c;
                if (f10 == 0.0f) {
                    shapeBlurView.b();
                } else {
                    float f11 = shapeBlurView.f1130a;
                    float f12 = f10 / f11;
                    if (f12 > 25.0f) {
                        f11 = (f11 * f12) / 25.0f;
                        f12 = 25.0f;
                    }
                    int width = shapeBlurView.getWidth();
                    int height = shapeBlurView.getHeight();
                    int iMax = Math.max(1, (int) (width / f11));
                    int iMax2 = Math.max(1, (int) (height / f11));
                    if (shapeBlurView.f1135g == null || (bitmap = shapeBlurView.f1134f) == null || bitmap.getWidth() != iMax || shapeBlurView.f1134f.getHeight() != iMax2) {
                        shapeBlurView.c();
                        try {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                            shapeBlurView.f1133e = bitmapCreateBitmap;
                            if (bitmapCreateBitmap != null) {
                                shapeBlurView.f1135g = new Canvas(shapeBlurView.f1133e);
                                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                                shapeBlurView.f1134f = bitmapCreateBitmap2;
                                if (bitmapCreateBitmap2 != null) {
                                    z11 = true;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        shapeBlurView.b();
                    } else {
                        z11 = false;
                    }
                    z10 = !z11 || cVar.g(shapeBlurView.getContext(), shapeBlurView.f1133e, f12);
                }
                if (z10) {
                    boolean z12 = shapeBlurView.f1134f != bitmap2;
                    view.getLocationOnScreen(iArr);
                    int i10 = -iArr[0];
                    int i11 = -iArr[1];
                    shapeBlurView.getLocationOnScreen(iArr);
                    int i12 = i10 + iArr[0];
                    int i13 = i11 + iArr[1];
                    shapeBlurView.f1133e.eraseColor(shapeBlurView.f1131b & 16777215);
                    int iSave = shapeBlurView.f1135g.save();
                    shapeBlurView.f1136h = true;
                    ShapeBlurView.B++;
                    try {
                        shapeBlurView.f1135g.scale((shapeBlurView.f1133e.getWidth() * 1.0f) / shapeBlurView.getWidth(), (shapeBlurView.f1133e.getHeight() * 1.0f) / shapeBlurView.getHeight());
                        shapeBlurView.f1135g.translate(-i12, -i13);
                        if (view.getBackground() != null) {
                            view.getBackground().draw(shapeBlurView.f1135g);
                        }
                        view.draw(shapeBlurView.f1135g);
                    } catch (StopException unused2) {
                    } catch (Throwable th2) {
                        shapeBlurView.f1136h = false;
                        ShapeBlurView.B--;
                        shapeBlurView.f1135g.restoreToCount(iSave);
                        throw th2;
                    }
                    shapeBlurView.f1136h = false;
                    ShapeBlurView.B--;
                    shapeBlurView.f1135g.restoreToCount(iSave);
                    Bitmap bitmap3 = shapeBlurView.f1133e;
                    Bitmap bitmap4 = shapeBlurView.f1134f;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    shapeBlurView.f1152z = new BitmapShader(bitmap4, tileMode, tileMode);
                    cVar.f(bitmap3, bitmap4);
                    if (z12 || shapeBlurView.f1140l) {
                        shapeBlurView.invalidate();
                    }
                }
            }
            return true;
        }
    }

    public ShapeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1137i = new Rect();
        this.f1138j = new RectF();
        this.f1141m = 0;
        this.f1143o = 0.0f;
        this.f1144p = 0.0f;
        this.f1145q = 0.0f;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.f1146r = fArr;
        this.f1147s = new Path();
        this.f1148u = new RectF();
        this.f1150w = 0.0f;
        this.x = ColorStateList.valueOf(-1);
        this.f1151y = new Matrix();
        this.A = new a();
        this.d = getBlurImpl();
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rb.a.f15832g);
            this.f1132c = typedArrayObtainStyledAttributes.getDimension(10, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
            this.f1130a = typedArrayObtainStyledAttributes.getFloat(7, 4.0f);
            this.f1131b = typedArrayObtainStyledAttributes.getColor(9, 0);
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
            fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, -1);
            fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
            a(dimensionPixelSize);
            this.f1141m = typedArrayObtainStyledAttributes.getInt(8, 0);
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
            this.f1150w = dimensionPixelSize2;
            if (dimensionPixelSize2 < 0.0f) {
                this.f1150w = 0.0f;
            }
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            this.x = colorStateList;
            if (colorStateList == null) {
                this.x = ColorStateList.valueOf(-1);
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        Paint paint = new Paint();
        this.f1142n = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f1149v = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.x.getColorForState(getState(), -1));
        paint2.setStrokeWidth(this.f1150w);
    }

    public final void a(float f10) {
        float[] fArr = this.f1146r;
        int length = fArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            if (fArr[i10] < 0.0f) {
                fArr[i10] = 0.0f;
            } else {
                z10 = true;
            }
        }
        if (!z10) {
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            int length2 = fArr.length;
            for (int i11 = 0; i11 < length2; i11++) {
                fArr[i11] = f10;
            }
        }
        float[] fArr2 = this.t;
        if (fArr2 == null) {
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            this.t = new float[]{fArr[0], fArr[0], f11, f11, f12, f12, f13, f13};
            return;
        }
        fArr2[0] = fArr[0];
        fArr2[1] = fArr[0];
        float f14 = fArr[1];
        fArr2[2] = f14;
        fArr2[3] = f14;
        float f15 = fArr[2];
        fArr2[4] = f15;
        fArr2[5] = f15;
        float f16 = fArr[3];
        fArr2[6] = f16;
        fArr2[7] = f16;
    }

    public final void b() {
        c();
        this.d.release();
    }

    public final void c() {
        Bitmap bitmap = this.f1133e;
        if (bitmap != null) {
            bitmap.recycle();
            this.f1133e = null;
        }
        Bitmap bitmap2 = this.f1134f;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f1134f = null;
        }
        if (this.f1151y != null) {
            this.f1151y = null;
        }
        if (this.f1152z != null) {
            this.f1152z = null;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f1136h) {
            throw D;
        }
        if (B > 0) {
            return;
        }
        super.draw(canvas);
    }

    public View getActivityDecorView() {
        Context context = getContext();
        for (int i10 = 0; i10 < 4 && !(context instanceof Activity) && (context instanceof ContextWrapper); i10++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView();
        }
        return null;
    }

    public c getBlurImpl() {
        if (C == 0) {
            try {
                o.a aVar = new o.a();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                aVar.g(getContext(), bitmapCreateBitmap, 4.0f);
                aVar.release();
                bitmapCreateBitmap.recycle();
                C = 3;
            } catch (Throwable unused) {
            }
        }
        if (C == 0) {
            try {
                getClass().getClassLoader().loadClass(b.t("BW4pcgtpKXgecihuMGU4cwVyP3A2LiFlX2QicipjPmkUdA==", "zdtj1GyL"));
                o.b bVar = new o.b();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                bVar.g(getContext(), bitmapCreateBitmap2, 4.0f);
                bVar.release();
                bitmapCreateBitmap2.recycle();
                C = 1;
            } catch (Throwable unused2) {
            }
        }
        if (C == 0) {
            try {
                getClass().getClassLoader().loadClass(b.t("EG4VcglpEy5DdTpwPHJFLiw4WXIVblJlNHMIci9wDC4jZR9kA3IkY0JpOnQ=", "UuqqfwUc"));
                d dVar = new d();
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                dVar.g(getContext(), bitmapCreateBitmap3, 4.0f);
                dVar.release();
                bitmapCreateBitmap3.recycle();
                C = 2;
            } catch (Throwable unused3) {
            }
        }
        if (C == 0) {
            C = -1;
        }
        int i10 = C;
        if (i10 == 1) {
            return new o.b();
        }
        if (i10 != 2) {
            return i10 != 3 ? new b() : new o.a();
        }
        return new d();
    }

    public int getBlurMode() {
        return this.f1141m;
    }

    public int getBorderColor() {
        return this.x.getDefaultColor();
    }

    public float getBorderWidth() {
        return this.f1150w;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f10 : this.f1146r) {
            fMax = Math.max(f10, fMax);
        }
        return fMax;
    }

    public int[] getState() {
        return StateSet.WILD_CARD;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View activityDecorView = getActivityDecorView();
        this.f1139k = activityDecorView;
        if (activityDecorView == null) {
            this.f1140l = false;
            return;
        }
        activityDecorView.getViewTreeObserver().addOnPreDrawListener(this.A);
        boolean z10 = this.f1139k.getRootView() != getRootView();
        this.f1140l = z10;
        if (z10) {
            this.f1139k.postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f1139k;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.A);
        }
        b();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fWidth;
        super.onDraw(canvas);
        Bitmap bitmap = this.f1134f;
        if (bitmap != null) {
            RectF rectF = this.f1148u;
            Paint paint = this.f1149v;
            Paint paint2 = this.f1142n;
            RectF rectF2 = this.f1138j;
            int i10 = this.f1131b;
            Rect rect = this.f1137i;
            float f10 = this.f1150w;
            int i11 = this.f1141m;
            if (i11 != 1) {
                if (i11 != 2) {
                    try {
                        rectF2.right = getWidth();
                        rectF2.bottom = getHeight();
                        Path path = this.f1147s;
                        path.addRoundRect(rectF2, this.t, Path.Direction.CW);
                        path.close();
                        canvas.clipPath(path);
                        rect.right = bitmap.getWidth();
                        rect.bottom = bitmap.getHeight();
                        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                        paint2.setColor(i10);
                        canvas.drawRect(rectF2, paint2);
                        if (f10 > 0.0f) {
                            paint.setStrokeWidth(f10 * 2.0f);
                            canvas.drawPath(path, paint);
                            return;
                        }
                        return;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return;
                    }
                }
                try {
                    rectF2.right = getWidth();
                    rectF2.bottom = getHeight();
                    paint2.reset();
                    paint2.setAntiAlias(true);
                    if (this.f1152z == null) {
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        this.f1152z = new BitmapShader(bitmap, tileMode, tileMode);
                    }
                    if (this.f1151y == null) {
                        Matrix matrix = new Matrix();
                        this.f1151y = matrix;
                        matrix.postScale(rectF2.width() / bitmap.getWidth(), rectF2.height() / bitmap.getHeight());
                    }
                    this.f1152z.setLocalMatrix(this.f1151y);
                    paint2.setShader(this.f1152z);
                    canvas.drawOval(rectF2, paint2);
                    paint2.reset();
                    paint2.setAntiAlias(true);
                    paint2.setColor(i10);
                    canvas.drawOval(rectF2, paint2);
                    if (f10 > 0.0f) {
                        rectF.set(rectF2);
                        float f11 = f10 / 2.0f;
                        rectF.inset(f11, f11);
                        canvas.drawOval(rectF, paint);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            }
            try {
                rectF2.right = getMeasuredWidth();
                rectF2.bottom = getMeasuredHeight();
                rect.right = bitmap.getWidth();
                rect.bottom = bitmap.getHeight();
                paint2.reset();
                paint2.setAntiAlias(true);
                if (this.f1152z == null) {
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    this.f1152z = new BitmapShader(bitmap, tileMode2, tileMode2);
                }
                if (this.f1151y == null) {
                    Matrix matrix2 = new Matrix();
                    this.f1151y = matrix2;
                    matrix2.postScale(rectF2.width() / rect.width(), rectF2.height() / rect.height());
                }
                this.f1152z.setLocalMatrix(this.f1151y);
                paint2.setShader(this.f1152z);
                if (rectF2.width() >= rect.width()) {
                    this.f1143o = rectF2.width() / 2.0f;
                    this.f1144p = rectF2.height() / 2.0f;
                    this.f1145q = Math.min(rectF2.width(), rectF2.height()) / 2.0f;
                    rectF.set(rectF2);
                } else {
                    this.f1143o = rect.width() / 2.0f;
                    this.f1144p = rect.height() / 2.0f;
                    this.f1145q = Math.min(rect.width(), rect.height()) / 2.0f;
                    rectF.set(rect);
                }
                canvas.drawCircle(this.f1143o, this.f1144p, this.f1145q, paint2);
                paint2.reset();
                paint2.setAntiAlias(true);
                paint2.setColor(i10);
                canvas.drawCircle(this.f1143o, this.f1144p, this.f1145q, paint2);
                if (f10 > 0.0f) {
                    if (rectF.width() <= rectF.height()) {
                        if (rectF.width() < rectF.height()) {
                            float fAbs = Math.abs(rectF.height() - rectF.width()) / 2.0f;
                            rectF.top = fAbs;
                            rectF.right = Math.min(rectF.width(), rectF.height());
                            rectF.bottom = Math.min(rectF.width(), rectF.height()) + fAbs;
                        } else {
                            rectF.right = Math.min(rectF.width(), rectF.height());
                            fWidth = rectF.width();
                        }
                        float f12 = f10 / 2.0f;
                        rectF.inset(f12, f12);
                        canvas.drawOval(rectF, paint);
                    }
                    float fAbs2 = Math.abs(rectF.height() - rectF.width()) / 2.0f;
                    rectF.left = fAbs2;
                    rectF.right = Math.min(rectF.width(), rectF.height()) + fAbs2;
                    fWidth = rectF.width();
                    rectF.bottom = Math.min(fWidth, rectF.height());
                    float f13 = f10 / 2.0f;
                    rectF.inset(f13, f13);
                    canvas.drawOval(rectF, paint);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
