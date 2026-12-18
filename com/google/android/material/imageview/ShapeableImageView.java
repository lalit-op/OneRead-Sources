package com.google.android.material.imageview;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import sc.c;
import vc.g;
import vc.k;
import vc.l;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeableImageView extends AppCompatImageView implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f7829c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f7830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f7831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f7832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f7833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f7834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f7835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Path f7837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f7838m;

    @TargetApi(21)
    public class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f7839a = new Rect();

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ShapeableImageView shapeableImageView = ShapeableImageView.this;
            if (shapeableImageView.f7835j == null) {
                return;
            }
            RectF rectF = shapeableImageView.d;
            Rect rect = this.f7839a;
            rectF.round(rect);
            shapeableImageView.f7838m.setBounds(rect);
            shapeableImageView.f7838m.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ShapeableImageView), attributeSet, i10);
        this.f7829c = new l();
        this.f7833h = new Path();
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f7832g = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.d = new RectF();
        this.f7830e = new RectF();
        this.f7837l = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a0.a.J, i10, R.style.Widget_MaterialComponents_ShapeableImageView);
        this.f7834i = c.a(context2, typedArrayObtainStyledAttributes, 2);
        this.f7836k = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        Paint paint2 = new Paint();
        this.f7831f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f7835j = k.b(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ShapeableImageView).a();
        this.f7838m = new g(this.f7835j);
        setOutlineProvider(new a());
    }

    public final void b(int i10, int i11) {
        RectF rectF = this.d;
        rectF.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        k kVar = this.f7835j;
        Path path = this.f7833h;
        this.f7829c.a(kVar, 1.0f, rectF, null, path);
        Path path2 = this.f7837l;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f7830e;
        rectF2.set(0.0f, 0.0f, i10, i11);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public k getShapeAppearanceModel() {
        return this.f7835j;
    }

    public ColorStateList getStrokeColor() {
        return this.f7834i;
    }

    public float getStrokeWidth() {
        return this.f7836k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        setLayerType(0, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f7837l, this.f7832g);
        if (this.f7834i == null) {
            return;
        }
        Paint paint = this.f7831f;
        paint.setStrokeWidth(this.f7836k);
        int colorForState = this.f7834i.getColorForState(getDrawableState(), this.f7834i.getDefaultColor());
        if (this.f7836k <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f7833h, paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        b(i10, i11);
    }

    @Override // vc.o
    public void setShapeAppearanceModel(k kVar) {
        this.f7835j = kVar;
        this.f7838m.setShapeAppearanceModel(kVar);
        b(getWidth(), getHeight());
        invalidate();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f7834i = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(s0.a.b(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.f7836k != f10) {
            this.f7836k = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }
}
