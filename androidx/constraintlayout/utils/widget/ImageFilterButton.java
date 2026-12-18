package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageButton;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageFilterView.c f3308c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f3311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewOutlineProvider f3312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RectF f3313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable[] f3314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LayerDrawable f3315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3316l;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterButton imageFilterButton = ImageFilterButton.this;
            int width = imageFilterButton.getWidth();
            int height = imageFilterButton.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * imageFilterButton.f3309e) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ImageFilterButton imageFilterButton = ImageFilterButton.this;
            outline.setRoundRect(0, 0, imageFilterButton.getWidth(), imageFilterButton.getHeight(), imageFilterButton.f3310f);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.f3308c = new ImageFilterView.c();
        this.d = 0.0f;
        this.f3309e = 0.0f;
        this.f3310f = Float.NaN;
        this.f3316l = true;
        a(null);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3308c = new ImageFilterView.c();
        this.d = 0.0f;
        this.f3309e = 0.0f;
        this.f3310f = Float.NaN;
        this.f3316l = true;
        a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3308c = new ImageFilterView.c();
        this.d = 0.0f;
        this.f3309e = 0.0f;
        this.f3310f = Float.NaN;
        this.f3316l = true;
        a(attributeSet);
    }

    private void setOverlay(boolean z10) {
        this.f3316l = z10;
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18509g);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 3) {
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f3316l));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f3314j = drawableArr;
                drawableArr[0] = getDrawable();
                this.f3314j[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f3314j);
                this.f3315k = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.d * 255.0f));
                super.setImageDrawable(this.f3315k);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f3308c.f3334f;
    }

    public float getCrossfade() {
        return this.d;
    }

    public float getRound() {
        return this.f3310f;
    }

    public float getRoundPercent() {
        return this.f3309e;
    }

    public float getSaturation() {
        return this.f3308c.f3333e;
    }

    public float getWarmth() {
        return this.f3308c.f3335g;
    }

    public void setBrightness(float f10) {
        ImageFilterView.c cVar = this.f3308c;
        cVar.d = f10;
        cVar.a(this);
    }

    public void setContrast(float f10) {
        ImageFilterView.c cVar = this.f3308c;
        cVar.f3334f = f10;
        cVar.a(this);
    }

    public void setCrossfade(float f10) {
        this.d = f10;
        if (this.f3314j != null) {
            if (!this.f3316l) {
                this.f3315k.getDrawable(0).setAlpha((int) ((1.0f - this.d) * 255.0f));
            }
            this.f3315k.getDrawable(1).setAlpha((int) (this.d * 255.0f));
            super.setImageDrawable(this.f3315k);
        }
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f3310f = f10;
            float f11 = this.f3309e;
            this.f3309e = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f3310f != f10;
        this.f3310f = f10;
        if (f10 != 0.0f) {
            if (this.f3311g == null) {
                this.f3311g = new Path();
            }
            if (this.f3313i == null) {
                this.f3313i = new RectF();
            }
            if (this.f3312h == null) {
                b bVar = new b();
                this.f3312h = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f3313i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3311g.reset();
            Path path = this.f3311g;
            RectF rectF = this.f3313i;
            float f12 = this.f3310f;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f3309e != f10;
        this.f3309e = f10;
        if (f10 != 0.0f) {
            if (this.f3311g == null) {
                this.f3311g = new Path();
            }
            if (this.f3313i == null) {
                this.f3313i = new RectF();
            }
            if (this.f3312h == null) {
                a aVar = new a();
                this.f3312h = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f3309e) / 2.0f;
            this.f3313i.set(0.0f, 0.0f, width, height);
            this.f3311g.reset();
            this.f3311g.addRoundRect(this.f3313i, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        ImageFilterView.c cVar = this.f3308c;
        cVar.f3333e = f10;
        cVar.a(this);
    }

    public void setWarmth(float f10) {
        ImageFilterView.c cVar = this.f3308c;
        cVar.f3335g = f10;
        cVar.a(this);
    }
}
