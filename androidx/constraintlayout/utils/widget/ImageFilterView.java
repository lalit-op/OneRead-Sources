package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f3319c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f3323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewOutlineProvider f3324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f3325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable[] f3326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayerDrawable f3327l;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterView imageFilterView = ImageFilterView.this;
            int width = imageFilterView.getWidth();
            int height = imageFilterView.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * imageFilterView.f3321f) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterView imageFilterView = ImageFilterView.this;
            outline.setRoundRect(0, 0, imageFilterView.getWidth(), imageFilterView.getHeight(), imageFilterView.f3322g);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f3330a = new float[20];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ColorMatrix f3331b = new ColorMatrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ColorMatrix f3332c = new ColorMatrix();
        public float d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3333e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3334f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3335g = 1.0f;

        public final void a(ImageView imageView) {
            boolean z10;
            float f10;
            float fLog;
            float fPow;
            float fLog2;
            ColorMatrix colorMatrix = this.f3331b;
            colorMatrix.reset();
            float f11 = this.f3333e;
            float[] fArr = this.f3330a;
            boolean z11 = true;
            if (f11 != 1.0f) {
                float f12 = 1.0f - f11;
                float f13 = 0.2999f * f12;
                float f14 = 0.587f * f12;
                float f15 = f12 * 0.114f;
                fArr[0] = f13 + f11;
                fArr[1] = f14;
                fArr[2] = f15;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = f13;
                fArr[6] = f14 + f11;
                fArr[7] = f15;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = f13;
                fArr[11] = f14;
                fArr[12] = f15 + f11;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix.set(fArr);
                z10 = true;
            } else {
                z10 = false;
            }
            float f16 = this.f3334f;
            ColorMatrix colorMatrix2 = this.f3332c;
            if (f16 != 1.0f) {
                colorMatrix2.setScale(f16, f16, f16, 1.0f);
                colorMatrix.postConcat(colorMatrix2);
                z10 = true;
            }
            float f17 = this.f3335g;
            if (f17 != 1.0f) {
                if (f17 <= 0.0f) {
                    f17 = 0.01f;
                }
                float f18 = (5000.0f / f17) / 100.0f;
                if (f18 > 66.0f) {
                    double d = f18 - 60.0f;
                    fPow = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                    fLog = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
                } else {
                    fLog = (((float) Math.log(f18)) * 99.4708f) - 161.11957f;
                    fPow = 255.0f;
                }
                if (f18 < 66.0f) {
                    fLog2 = f18 > 19.0f ? (((float) Math.log(f18 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
                } else {
                    fLog2 = 255.0f;
                }
                float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
                float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
                float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
                float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
                float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
                float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
                float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
                float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
                fArr[0] = fMin / fMin4;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = fMin2 / fMin5;
                fArr[7] = 0.0f;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = 0.0f;
                fArr[11] = 0.0f;
                fArr[12] = fMin6;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                f10 = 1.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix2.set(fArr);
                colorMatrix.postConcat(colorMatrix2);
                z10 = true;
            } else {
                f10 = 1.0f;
            }
            float f19 = this.d;
            if (f19 != f10) {
                fArr[0] = f19;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f19;
                fArr[7] = 0.0f;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = 0.0f;
                fArr[11] = 0.0f;
                fArr[12] = f19;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                colorMatrix2.set(fArr);
                colorMatrix.postConcat(colorMatrix2);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.f3319c = new c();
        this.d = true;
        this.f3320e = 0.0f;
        this.f3321f = 0.0f;
        this.f3322g = Float.NaN;
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3319c = new c();
        this.d = true;
        this.f3320e = 0.0f;
        this.f3321f = 0.0f;
        this.f3322g = Float.NaN;
        b(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3319c = new c();
        this.d = true;
        this.f3320e = 0.0f;
        this.f3321f = 0.0f;
        this.f3322g = Float.NaN;
        b(attributeSet);
    }

    private void setOverlay(boolean z10) {
        this.d = z10;
    }

    public final void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18509g);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 3) {
                    this.f3320e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 8) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 7) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 5) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 6) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 4) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.d));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f3326k = drawableArr;
                drawableArr[0] = getDrawable();
                this.f3326k[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f3326k);
                this.f3327l = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f3320e * 255.0f));
                super.setImageDrawable(this.f3327l);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f3319c.d;
    }

    public float getContrast() {
        return this.f3319c.f3334f;
    }

    public float getCrossfade() {
        return this.f3320e;
    }

    public float getRound() {
        return this.f3322g;
    }

    public float getRoundPercent() {
        return this.f3321f;
    }

    public float getSaturation() {
        return this.f3319c.f3333e;
    }

    public float getWarmth() {
        return this.f3319c.f3335g;
    }

    public void setBrightness(float f10) {
        c cVar = this.f3319c;
        cVar.d = f10;
        cVar.a(this);
    }

    public void setContrast(float f10) {
        c cVar = this.f3319c;
        cVar.f3334f = f10;
        cVar.a(this);
    }

    public void setCrossfade(float f10) {
        this.f3320e = f10;
        if (this.f3326k != null) {
            if (!this.d) {
                this.f3327l.getDrawable(0).setAlpha((int) ((1.0f - this.f3320e) * 255.0f));
            }
            this.f3327l.getDrawable(1).setAlpha((int) (this.f3320e * 255.0f));
            super.setImageDrawable(this.f3327l);
        }
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f3322g = f10;
            float f11 = this.f3321f;
            this.f3321f = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f3322g != f10;
        this.f3322g = f10;
        if (f10 != 0.0f) {
            if (this.f3323h == null) {
                this.f3323h = new Path();
            }
            if (this.f3325j == null) {
                this.f3325j = new RectF();
            }
            if (this.f3324i == null) {
                b bVar = new b();
                this.f3324i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f3325j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3323h.reset();
            Path path = this.f3323h;
            RectF rectF = this.f3325j;
            float f12 = this.f3322g;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f3321f != f10;
        this.f3321f = f10;
        if (f10 != 0.0f) {
            if (this.f3323h == null) {
                this.f3323h = new Path();
            }
            if (this.f3325j == null) {
                this.f3325j = new RectF();
            }
            if (this.f3324i == null) {
                a aVar = new a();
                this.f3324i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f3321f) / 2.0f;
            this.f3325j.set(0.0f, 0.0f, width, height);
            this.f3323h.reset();
            this.f3323h.addRoundRect(this.f3325j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        c cVar = this.f3319c;
        cVar.f3333e = f10;
        cVar.a(this);
    }

    public void setWarmth(float f10) {
        c cVar = this.f3319c;
        cVar.f3335g = f10;
        cVar.a(this);
    }
}
