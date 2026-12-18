package k5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import f4.j;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k5.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f13276j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f13277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f13278c;
    public ColorFilter d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f13281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f13282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f13283i;

    public static class a extends e {
        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f4.c f13284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f13285f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public f4.c f13286g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f13287h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f13288i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f13289j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f13290k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f13291l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Paint.Cap f13292m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Paint.Join f13293n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f13294o;

        public b() {
            this.f13285f = 0.0f;
            this.f13287h = 1.0f;
            this.f13288i = 1.0f;
            this.f13289j = 0.0f;
            this.f13290k = 1.0f;
            this.f13291l = 0.0f;
            this.f13292m = Paint.Cap.BUTT;
            this.f13293n = Paint.Join.MITER;
            this.f13294o = 4.0f;
        }

        public b(b bVar) {
            super(bVar);
            this.f13285f = 0.0f;
            this.f13287h = 1.0f;
            this.f13288i = 1.0f;
            this.f13289j = 0.0f;
            this.f13290k = 1.0f;
            this.f13291l = 0.0f;
            this.f13292m = Paint.Cap.BUTT;
            this.f13293n = Paint.Join.MITER;
            this.f13294o = 4.0f;
            this.f13284e = bVar.f13284e;
            this.f13285f = bVar.f13285f;
            this.f13287h = bVar.f13287h;
            this.f13286g = bVar.f13286g;
            this.f13308c = bVar.f13308c;
            this.f13288i = bVar.f13288i;
            this.f13289j = bVar.f13289j;
            this.f13290k = bVar.f13290k;
            this.f13291l = bVar.f13291l;
            this.f13292m = bVar.f13292m;
            this.f13293n = bVar.f13293n;
            this.f13294o = bVar.f13294o;
        }

        @Override // k5.f.d
        public final boolean a() {
            return this.f13286g.b() || this.f13284e.b();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0036  */
        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // k5.f.d
        public final boolean b(int[] iArr) {
            boolean z10;
            f4.c cVar = this.f13286g;
            boolean z11 = true;
            if (cVar.b()) {
                ColorStateList colorStateList = cVar.f11015b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != cVar.f11016c) {
                    cVar.f11016c = colorForState;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            f4.c cVar2 = this.f13284e;
            if (cVar2.b()) {
                ColorStateList colorStateList2 = cVar2.f11015b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != cVar2.f11016c) {
                    cVar2.f11016c = colorForState2;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            return z11 | z10;
        }

        public float getFillAlpha() {
            return this.f13288i;
        }

        public int getFillColor() {
            return this.f13286g.f11016c;
        }

        public float getStrokeAlpha() {
            return this.f13287h;
        }

        public int getStrokeColor() {
            return this.f13284e.f11016c;
        }

        public float getStrokeWidth() {
            return this.f13285f;
        }

        public float getTrimPathEnd() {
            return this.f13290k;
        }

        public float getTrimPathOffset() {
            return this.f13291l;
        }

        public float getTrimPathStart() {
            return this.f13289j;
        }

        public void setFillAlpha(float f10) {
            this.f13288i = f10;
        }

        public void setFillColor(int i10) {
            this.f13286g.f11016c = i10;
        }

        public void setStrokeAlpha(float f10) {
            this.f13287h = f10;
        }

        public void setStrokeColor(int i10) {
            this.f13284e.f11016c = i10;
        }

        public void setStrokeWidth(float f10) {
            this.f13285f = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f13290k = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f13291l = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f13289j = f10;
        }
    }

    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: k5.f$f, reason: collision with other inner class name */
    public static class C0146f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Matrix f13309p = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f13310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f13311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f13312c;
        public Paint d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f13313e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f13314f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final c f13315g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f13316h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f13317i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f13318j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f13319k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f13320l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f13321m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Boolean f13322n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final t3.b<String, Object> f13323o;

        public C0146f() {
            this.f13312c = new Matrix();
            this.f13316h = 0.0f;
            this.f13317i = 0.0f;
            this.f13318j = 0.0f;
            this.f13319k = 0.0f;
            this.f13320l = FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.f13321m = null;
            this.f13322n = null;
            this.f13323o = new t3.b<>();
            this.f13315g = new c();
            this.f13310a = new Path();
            this.f13311b = new Path();
        }

        public C0146f(C0146f c0146f) {
            this.f13312c = new Matrix();
            this.f13316h = 0.0f;
            this.f13317i = 0.0f;
            this.f13318j = 0.0f;
            this.f13319k = 0.0f;
            this.f13320l = FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.f13321m = null;
            this.f13322n = null;
            t3.b<String, Object> bVar = new t3.b<>();
            this.f13323o = bVar;
            this.f13315g = new c(c0146f.f13315g, bVar);
            this.f13310a = new Path(c0146f.f13310a);
            this.f13311b = new Path(c0146f.f13311b);
            this.f13316h = c0146f.f13316h;
            this.f13317i = c0146f.f13317i;
            this.f13318j = c0146f.f13318j;
            this.f13319k = c0146f.f13319k;
            this.f13320l = c0146f.f13320l;
            this.f13321m = c0146f.f13321m;
            String str = c0146f.f13321m;
            if (str != null) {
                bVar.put(str, this);
            }
            this.f13322n = c0146f.f13322n;
        }

        public final void a(c cVar, Matrix matrix, Canvas canvas, int i10, int i11) {
            int i12;
            float f10;
            boolean z10;
            cVar.f13295a.set(matrix);
            Matrix matrix2 = cVar.f13295a;
            matrix2.preConcat(cVar.f13303j);
            canvas.save();
            char c4 = 0;
            int i13 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar.f13296b;
                if (i13 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i13);
                if (dVar instanceof c) {
                    a((c) dVar, matrix2, canvas, i10, i11);
                } else {
                    if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f11 = i10 / this.f13318j;
                        float f12 = i11 / this.f13319k;
                        float fMin = Math.min(f11, f12);
                        Matrix matrix3 = this.f13312c;
                        matrix3.set(matrix2);
                        matrix3.postScale(f11, f12);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[c4], fArr[1]);
                        i12 = i13;
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f13 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f13) / fMax : 0.0f;
                        if (fAbs != 0.0f) {
                            eVar.getClass();
                            Path path = this.f13310a;
                            path.reset();
                            g4.c.a[] aVarArr = eVar.f13306a;
                            if (aVarArr != null) {
                                g4.c.a.b(aVarArr, path);
                            }
                            Path path2 = this.f13311b;
                            path2.reset();
                            if (eVar instanceof a) {
                                path2.setFillType(eVar.f13308c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                path2.addPath(path, matrix3);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f14 = bVar.f13289j;
                                if (f14 != 0.0f || bVar.f13290k != 1.0f) {
                                    float f15 = bVar.f13291l;
                                    float f16 = (f14 + f15) % 1.0f;
                                    float f17 = (bVar.f13290k + f15) % 1.0f;
                                    if (this.f13314f == null) {
                                        this.f13314f = new PathMeasure();
                                    }
                                    this.f13314f.setPath(path, false);
                                    float length = this.f13314f.getLength();
                                    float f18 = f16 * length;
                                    float f19 = f17 * length;
                                    path.reset();
                                    if (f18 > f19) {
                                        this.f13314f.getSegment(f18, length, path, true);
                                        f10 = 0.0f;
                                        this.f13314f.getSegment(0.0f, f19, path, true);
                                    } else {
                                        f10 = 0.0f;
                                        this.f13314f.getSegment(f18, f19, path, true);
                                    }
                                    path.rLineTo(f10, f10);
                                }
                                path2.addPath(path, matrix3);
                                f4.c cVar2 = bVar.f13286g;
                                if ((cVar2.f11014a != null) || cVar2.f11016c != 0) {
                                    if (this.f13313e == null) {
                                        Paint paint = new Paint(1);
                                        this.f13313e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    }
                                    Paint paint2 = this.f13313e;
                                    Shader shader = cVar2.f11014a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix3);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(bVar.f13288i * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
                                        int i14 = cVar2.f11016c;
                                        float f20 = bVar.f13288i;
                                        PorterDuff.Mode mode = f.f13276j;
                                        paint2.setColor((i14 & 16777215) | (((int) (Color.alpha(i14) * f20)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    path2.setFillType(bVar.f13308c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(path2, paint2);
                                }
                                f4.c cVar3 = bVar.f13284e;
                                if ((cVar3.f11014a != null) || cVar3.f11016c != 0) {
                                    if (this.d == null) {
                                        z10 = true;
                                        Paint paint3 = new Paint(1);
                                        this.d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    } else {
                                        z10 = true;
                                    }
                                    Paint paint4 = this.d;
                                    Paint.Join join = bVar.f13293n;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = bVar.f13292m;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(bVar.f13294o);
                                    Shader shader2 = cVar3.f11014a;
                                    if (shader2 == null) {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        shader2.setLocalMatrix(matrix3);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(bVar.f13287h * 255.0f));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
                                        int i15 = cVar3.f11016c;
                                        float f21 = bVar.f13287h;
                                        PorterDuff.Mode mode2 = f.f13276j;
                                        paint4.setColor((i15 & 16777215) | (((int) (Color.alpha(i15) * f21)) << 24));
                                    }
                                    paint4.setColorFilter(null);
                                    paint4.setStrokeWidth(bVar.f13285f * fAbs * fMin);
                                    canvas.drawPath(path2, paint4);
                                }
                            }
                        }
                    }
                    i13 = i12 + 1;
                    c4 = 0;
                }
                i12 = i13;
                i13 = i12 + 1;
                c4 = 0;
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f13320l;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f13320l = i10;
        }
    }

    public static class g extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C0146f f13325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f13326c;
        public PorterDuff.Mode d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f13327e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f13328f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f13329g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f13330h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13331i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f13332j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f13333k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint f13334l;

        public g() {
            this.f13326c = null;
            this.d = f.f13276j;
            this.f13325b = new C0146f();
        }

        public g(g gVar) {
            this.f13326c = null;
            this.d = f.f13276j;
            if (gVar != null) {
                this.f13324a = gVar.f13324a;
                C0146f c0146f = new C0146f(gVar.f13325b);
                this.f13325b = c0146f;
                if (gVar.f13325b.f13313e != null) {
                    c0146f.f13313e = new Paint(gVar.f13325b.f13313e);
                }
                if (gVar.f13325b.d != null) {
                    this.f13325b.d = new Paint(gVar.f13325b.d);
                }
                this.f13326c = gVar.f13326c;
                this.d = gVar.d;
                this.f13327e = gVar.f13327e;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f13324a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new f(this);
        }
    }

    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f13335a;

        public h(Drawable.ConstantState constantState) {
            this.f13335a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f13335a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f13335a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            f fVar = new f();
            fVar.f13275a = (VectorDrawable) this.f13335a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f13275a = (VectorDrawable) this.f13335a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f13275a = (VectorDrawable) this.f13335a.newDrawable(resources, theme);
            return fVar;
        }
    }

    public f() {
        this.f13280f = true;
        this.f13281g = new float[9];
        this.f13282h = new Matrix();
        this.f13283i = new Rect();
        this.f13277b = new g();
    }

    public f(g gVar) {
        this.f13280f = true;
        this.f13281g = new float[9];
        this.f13282h = new Matrix();
        this.f13283i = new Rect();
        this.f13277b = gVar;
        this.f13278c = a(gVar.f13326c, gVar.d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f13275a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f13283i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.f13278c;
        }
        Matrix matrix = this.f13282h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f13281g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && h4.a.b(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        g gVar = this.f13277b;
        Bitmap bitmap = gVar.f13328f;
        if (bitmap == null) {
            gVar.f13328f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            gVar.f13333k = true;
        } else {
            if (!(iMin == bitmap.getWidth() && iMin2 == gVar.f13328f.getHeight())) {
                gVar.f13328f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
                gVar.f13333k = true;
            }
        }
        if (this.f13280f) {
            g gVar2 = this.f13277b;
            if (!(!gVar2.f13333k && gVar2.f13329g == gVar2.f13326c && gVar2.f13330h == gVar2.d && gVar2.f13332j == gVar2.f13327e && gVar2.f13331i == gVar2.f13325b.getRootAlpha())) {
                g gVar3 = this.f13277b;
                gVar3.f13328f.eraseColor(0);
                Canvas canvas2 = new Canvas(gVar3.f13328f);
                C0146f c0146f = gVar3.f13325b;
                c0146f.a(c0146f.f13315g, C0146f.f13309p, canvas2, iMin, iMin2);
                g gVar4 = this.f13277b;
                gVar4.f13329g = gVar4.f13326c;
                gVar4.f13330h = gVar4.d;
                gVar4.f13331i = gVar4.f13325b.getRootAlpha();
                gVar4.f13332j = gVar4.f13327e;
                gVar4.f13333k = false;
            }
        } else {
            g gVar5 = this.f13277b;
            gVar5.f13328f.eraseColor(0);
            Canvas canvas3 = new Canvas(gVar5.f13328f);
            C0146f c0146f2 = gVar5.f13325b;
            c0146f2.a(c0146f2.f13315g, C0146f.f13309p, canvas3, iMin, iMin2);
        }
        g gVar6 = this.f13277b;
        if ((gVar6.f13325b.getRootAlpha() < 255) || colorFilter != null) {
            if (gVar6.f13334l == null) {
                Paint paint2 = new Paint();
                gVar6.f13334l = paint2;
                paint2.setFilterBitmap(true);
            }
            gVar6.f13334l.setAlpha(gVar6.f13325b.getRootAlpha());
            gVar6.f13334l.setColorFilter(colorFilter);
            paint = gVar6.f13334l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(gVar6.f13328f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getAlpha() : this.f13277b.f13325b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f13277b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getColorFilter() : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f13275a != null && Build.VERSION.SDK_INT >= 24) {
            return new h(this.f13275a.getConstantState());
        }
        this.f13277b.f13324a = getChangingConfigurations();
        return this.f13277b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f13277b.f13325b.f13317i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f13277b.f13325b.f13316h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        ColorStateList colorStateListA;
        C0146f c0146f;
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        g gVar = this.f13277b;
        gVar.f13325b = new C0146f();
        TypedArray typedArrayF = j.f(resources, theme, attributeSet, k5.a.f13256a);
        g gVar2 = this.f13277b;
        C0146f c0146f2 = gVar2.f13325b;
        int iC = j.c(typedArrayF, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (iC == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (iC != 5) {
            if (iC != 9) {
                switch (iC) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        gVar2.d = mode;
        int i10 = 1;
        if (j.e(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i11 = typedValue.type;
            if (i11 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i11 < 28 || i11 > 31) {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal<TypedValue> threadLocal = f4.b.f11013a;
                try {
                    colorStateListA = f4.b.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e4) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e4);
                    colorStateListA = null;
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        } else {
            colorStateListA = null;
        }
        if (colorStateListA != null) {
            gVar2.f13326c = colorStateListA;
        }
        boolean z10 = gVar2.f13327e;
        if (j.e(xmlPullParser, "autoMirrored")) {
            z10 = typedArrayF.getBoolean(5, z10);
        }
        gVar2.f13327e = z10;
        c0146f2.f13318j = j.b(typedArrayF, xmlPullParser, "viewportWidth", 7, c0146f2.f13318j);
        float fB = j.b(typedArrayF, xmlPullParser, "viewportHeight", 8, c0146f2.f13319k);
        c0146f2.f13319k = fB;
        if (c0146f2.f13318j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fB <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0146f2.f13316h = typedArrayF.getDimension(3, c0146f2.f13316h);
        float dimension = typedArrayF.getDimension(2, c0146f2.f13317i);
        c0146f2.f13317i = dimension;
        if (c0146f2.f13316h <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0146f2.setAlpha(j.b(typedArrayF, xmlPullParser, "alpha", 4, c0146f2.getAlpha()));
        String string = typedArrayF.getString(0);
        if (string != null) {
            c0146f2.f13321m = string;
            c0146f2.f13323o.put(string, c0146f2);
        }
        typedArrayF.recycle();
        gVar.f13324a = getChangingConfigurations();
        gVar.f13333k = true;
        g gVar3 = this.f13277b;
        C0146f c0146f3 = gVar3.f13325b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0146f3.f13315g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z11 = true;
        for (int i12 = 3; eventType != i10 && (xmlPullParser.getDepth() >= depth || eventType != i12); i12 = 3) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                c cVar = (c) arrayDeque.peek();
                boolean zEquals = "path".equals(name);
                t3.b<String, Object> bVar = c0146f3.f13323o;
                c0146f = c0146f3;
                if (zEquals) {
                    b bVar2 = new b();
                    TypedArray typedArrayF2 = j.f(resources, theme, attributeSet, k5.a.f13258c);
                    if (j.e(xmlPullParser, "pathData")) {
                        String string2 = typedArrayF2.getString(0);
                        if (string2 != null) {
                            bVar2.f13307b = string2;
                        }
                        String string3 = typedArrayF2.getString(2);
                        if (string3 != null) {
                            bVar2.f13306a = g4.c.c(string3);
                        }
                        bVar2.f13286g = j.a(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                        bVar2.f13288i = j.b(typedArrayF2, xmlPullParser, "fillAlpha", 12, bVar2.f13288i);
                        int iC2 = j.c(typedArrayF2, xmlPullParser, "strokeLineCap", 8, -1);
                        Paint.Cap cap = bVar2.f13292m;
                        if (iC2 == 0) {
                            cap = Paint.Cap.BUTT;
                        } else if (iC2 == 1) {
                            cap = Paint.Cap.ROUND;
                        } else if (iC2 == 2) {
                            cap = Paint.Cap.SQUARE;
                        }
                        bVar2.f13292m = cap;
                        int iC3 = j.c(typedArrayF2, xmlPullParser, "strokeLineJoin", 9, -1);
                        Paint.Join join = bVar2.f13293n;
                        if (iC3 == 0) {
                            join = Paint.Join.MITER;
                        } else if (iC3 == 1) {
                            join = Paint.Join.ROUND;
                        } else if (iC3 == 2) {
                            join = Paint.Join.BEVEL;
                        }
                        bVar2.f13293n = join;
                        bVar2.f13294o = j.b(typedArrayF2, xmlPullParser, "strokeMiterLimit", 10, bVar2.f13294o);
                        bVar2.f13284e = j.a(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                        bVar2.f13287h = j.b(typedArrayF2, xmlPullParser, "strokeAlpha", 11, bVar2.f13287h);
                        bVar2.f13285f = j.b(typedArrayF2, xmlPullParser, "strokeWidth", 4, bVar2.f13285f);
                        bVar2.f13290k = j.b(typedArrayF2, xmlPullParser, "trimPathEnd", 6, bVar2.f13290k);
                        bVar2.f13291l = j.b(typedArrayF2, xmlPullParser, "trimPathOffset", 7, bVar2.f13291l);
                        bVar2.f13289j = j.b(typedArrayF2, xmlPullParser, "trimPathStart", 5, bVar2.f13289j);
                        bVar2.f13308c = j.c(typedArrayF2, xmlPullParser, "fillType", 13, bVar2.f13308c);
                    }
                    typedArrayF2.recycle();
                    cVar.f13296b.add(bVar2);
                    if (bVar2.getPathName() != null) {
                        bVar.put(bVar2.getPathName(), bVar2);
                    }
                    gVar3.f13324a |= bVar2.d;
                    z11 = false;
                } else {
                    depth = depth;
                    if ("clip-path".equals(name)) {
                        a aVar = new a();
                        if (j.e(xmlPullParser, "pathData")) {
                            TypedArray typedArrayF3 = j.f(resources, theme, attributeSet, k5.a.d);
                            String string4 = typedArrayF3.getString(0);
                            if (string4 != null) {
                                aVar.f13307b = string4;
                            }
                            String string5 = typedArrayF3.getString(1);
                            if (string5 != null) {
                                aVar.f13306a = g4.c.c(string5);
                            }
                            aVar.f13308c = j.c(typedArrayF3, xmlPullParser, "fillType", 2, 0);
                            typedArrayF3.recycle();
                        }
                        cVar.f13296b.add(aVar);
                        if (aVar.getPathName() != null) {
                            bVar.put(aVar.getPathName(), aVar);
                        }
                        gVar3.f13324a |= aVar.d;
                    } else if ("group".equals(name)) {
                        c cVar2 = new c();
                        TypedArray typedArrayF4 = j.f(resources, theme, attributeSet, k5.a.f13257b);
                        cVar2.f13297c = j.b(typedArrayF4, xmlPullParser, CellUtil.ROTATION, 5, cVar2.f13297c);
                        cVar2.d = typedArrayF4.getFloat(1, cVar2.d);
                        cVar2.f13298e = typedArrayF4.getFloat(2, cVar2.f13298e);
                        cVar2.f13299f = j.b(typedArrayF4, xmlPullParser, "scaleX", 3, cVar2.f13299f);
                        cVar2.f13300g = j.b(typedArrayF4, xmlPullParser, "scaleY", 4, cVar2.f13300g);
                        cVar2.f13301h = j.b(typedArrayF4, xmlPullParser, "translateX", 6, cVar2.f13301h);
                        cVar2.f13302i = j.b(typedArrayF4, xmlPullParser, "translateY", 7, cVar2.f13302i);
                        String string6 = typedArrayF4.getString(0);
                        if (string6 != null) {
                            cVar2.f13305l = string6;
                        }
                        cVar2.c();
                        typedArrayF4.recycle();
                        cVar.f13296b.add(cVar2);
                        arrayDeque.push(cVar2);
                        if (cVar2.getGroupName() != null) {
                            bVar.put(cVar2.getGroupName(), cVar2);
                        }
                        gVar3.f13324a = cVar2.f13304k | gVar3.f13324a;
                    }
                }
            } else {
                c0146f = c0146f3;
                depth = depth;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            c0146f3 = c0146f;
            depth = depth;
            i10 = 1;
        }
        if (z11) {
            throw new XmlPullParserException("no path defined");
        }
        this.f13278c = a(gVar.f13326c, gVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.isAutoMirrored() : this.f13277b.f13327e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            g gVar = this.f13277b;
            if (gVar != null) {
                C0146f c0146f = gVar.f13325b;
                if (c0146f.f13322n == null) {
                    c0146f.f13322n = Boolean.valueOf(c0146f.f13315g.a());
                }
                if (c0146f.f13322n.booleanValue() || ((colorStateList = this.f13277b.f13326c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f13279e && super.mutate() == this) {
            this.f13277b = new g(this.f13277b);
            this.f13279e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.f13277b;
        ColorStateList colorStateList = gVar.f13326c;
        if (colorStateList == null || (mode = gVar.d) == null) {
            z10 = false;
        } else {
            this.f13278c = a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        C0146f c0146f = gVar.f13325b;
        if (c0146f.f13322n == null) {
            c0146f.f13322n = Boolean.valueOf(c0146f.f13315g.a());
        }
        if (c0146f.f13322n.booleanValue()) {
            boolean zB = gVar.f13325b.f13315g.b(iArr);
            gVar.f13333k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f13277b.f13325b.getRootAlpha() != i10) {
            this.f13277b.f13325b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f13277b.f13327e = z10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            h4.a.d(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        g gVar = this.f13277b;
        if (gVar.f13326c != colorStateList) {
            gVar.f13326c = colorStateList;
            this.f13278c = a(colorStateList, gVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        g gVar = this.f13277b;
        if (gVar.d != mode) {
            gVar.d = mode;
            this.f13278c = a(gVar.f13326c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f13275a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f13275a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public static class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f13295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<d> f13296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f13297c;
        public float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f13298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f13299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f13300g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f13301h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f13302i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f13303j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f13304k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f13305l;

        public c() {
            this.f13295a = new Matrix();
            this.f13296b = new ArrayList<>();
            this.f13297c = 0.0f;
            this.d = 0.0f;
            this.f13298e = 0.0f;
            this.f13299f = 1.0f;
            this.f13300g = 1.0f;
            this.f13301h = 0.0f;
            this.f13302i = 0.0f;
            this.f13303j = new Matrix();
            this.f13305l = null;
        }

        @Override // k5.f.d
        public final boolean a() {
            int i10 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f13296b;
                if (i10 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i10).a()) {
                    return true;
                }
                i10++;
            }
        }

        @Override // k5.f.d
        public final boolean b(int[] iArr) {
            int i10 = 0;
            boolean zB = false;
            while (true) {
                ArrayList<d> arrayList = this.f13296b;
                if (i10 >= arrayList.size()) {
                    return zB;
                }
                zB |= arrayList.get(i10).b(iArr);
                i10++;
            }
        }

        public final void c() {
            Matrix matrix = this.f13303j;
            matrix.reset();
            matrix.postTranslate(-this.d, -this.f13298e);
            matrix.postScale(this.f13299f, this.f13300g);
            matrix.postRotate(this.f13297c, 0.0f, 0.0f);
            matrix.postTranslate(this.f13301h + this.d, this.f13302i + this.f13298e);
        }

        public String getGroupName() {
            return this.f13305l;
        }

        public Matrix getLocalMatrix() {
            return this.f13303j;
        }

        public float getPivotX() {
            return this.d;
        }

        public float getPivotY() {
            return this.f13298e;
        }

        public float getRotation() {
            return this.f13297c;
        }

        public float getScaleX() {
            return this.f13299f;
        }

        public float getScaleY() {
            return this.f13300g;
        }

        public float getTranslateX() {
            return this.f13301h;
        }

        public float getTranslateY() {
            return this.f13302i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.d) {
                this.d = f10;
                c();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f13298e) {
                this.f13298e = f10;
                c();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f13297c) {
                this.f13297c = f10;
                c();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f13299f) {
                this.f13299f = f10;
                c();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f13300g) {
                this.f13300g = f10;
                c();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f13301h) {
                this.f13301h = f10;
                c();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f13302i) {
                this.f13302i = f10;
                c();
            }
        }

        public c(c cVar, t3.b<String, Object> bVar) {
            e aVar;
            this.f13295a = new Matrix();
            this.f13296b = new ArrayList<>();
            this.f13297c = 0.0f;
            this.d = 0.0f;
            this.f13298e = 0.0f;
            this.f13299f = 1.0f;
            this.f13300g = 1.0f;
            this.f13301h = 0.0f;
            this.f13302i = 0.0f;
            Matrix matrix = new Matrix();
            this.f13303j = matrix;
            this.f13305l = null;
            this.f13297c = cVar.f13297c;
            this.d = cVar.d;
            this.f13298e = cVar.f13298e;
            this.f13299f = cVar.f13299f;
            this.f13300g = cVar.f13300g;
            this.f13301h = cVar.f13301h;
            this.f13302i = cVar.f13302i;
            String str = cVar.f13305l;
            this.f13305l = str;
            this.f13304k = cVar.f13304k;
            if (str != null) {
                bVar.put(str, this);
            }
            matrix.set(cVar.f13303j);
            ArrayList<d> arrayList = cVar.f13296b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                d dVar = arrayList.get(i10);
                if (dVar instanceof c) {
                    this.f13296b.add(new c((c) dVar, bVar));
                } else {
                    if (dVar instanceof b) {
                        aVar = new b((b) dVar);
                    } else {
                        if (!(dVar instanceof a)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        aVar = new a((a) dVar);
                    }
                    this.f13296b.add(aVar);
                    String str2 = aVar.f13307b;
                    if (str2 != null) {
                        bVar.put(str2, aVar);
                    }
                }
            }
        }
    }

    public static abstract class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g4.c.a[] f13306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f13307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13308c;
        public final int d;

        public e() {
            this.f13306a = null;
            this.f13308c = 0;
        }

        public g4.c.a[] getPathData() {
            return this.f13306a;
        }

        public String getPathName() {
            return this.f13307b;
        }

        public void setPathData(g4.c.a[] aVarArr) {
            if (!g4.c.a(this.f13306a, aVarArr)) {
                this.f13306a = g4.c.e(aVarArr);
                return;
            }
            g4.c.a[] aVarArr2 = this.f13306a;
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                aVarArr2[i10].f11450a = aVarArr[i10].f11450a;
                int i11 = 0;
                while (true) {
                    float[] fArr = aVarArr[i10].f11451b;
                    if (i11 < fArr.length) {
                        aVarArr2[i10].f11451b[i11] = fArr[i11];
                        i11++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f13306a = null;
            this.f13308c = 0;
            this.f13307b = eVar.f13307b;
            this.d = eVar.d;
            this.f13306a = g4.c.e(eVar.f13306a);
        }
    }
}
