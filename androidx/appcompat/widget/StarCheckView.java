package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public class StarCheckView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f2143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f2144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f2145c;
    public Bitmap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f2146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f2147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f2149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f2150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f2151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f2152k;

    public interface a {
    }

    public StarCheckView(Context context) {
        super(context);
        this.f2148g = false;
        b();
    }

    public StarCheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2148g = false;
        b();
    }

    public StarCheckView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2148g = false;
        b();
    }

    public final void a(Canvas canvas, Bitmap bitmap, int i10) {
        if (bitmap == null || canvas == null) {
            return;
        }
        if (i10 > 255) {
            i10 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        int width = (getWidth() - bitmap.getWidth()) / 2;
        int height = (getHeight() - bitmap.getHeight()) / 2;
        this.f2146e.setAlpha(i10);
        canvas.drawBitmap(bitmap, width, height, this.f2146e);
    }

    public final void b() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.lib_rate_star);
        this.f2145c = bitmapDecodeResource;
        this.f2144b = bitmapDecodeResource;
        this.d = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.lib_rate_star_on);
        this.f2146e = new Paint();
        Paint paint = new Paint();
        this.f2147f = paint;
        paint.setAntiAlias(true);
        this.f2147f.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    public final void c(boolean z10, boolean z11) {
        this.f2148g = z10;
        if (!z10 || !z11) {
            ValueAnimator valueAnimator = this.f2149h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f2149h = null;
            }
            ValueAnimator valueAnimator2 = this.f2151j;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f2151j = null;
            }
            ValueAnimator valueAnimator3 = this.f2150i;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.f2150i = null;
            }
            postInvalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.4f, 1.0f);
        this.f2149h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new q0(this));
        this.f2149h.setDuration(1200L);
        this.f2149h.addListener(new r0(this));
        this.f2149h.setInterpolator(new OvershootInterpolator(2.0f));
        this.f2149h.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.4f);
        this.f2151j = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(400L);
        this.f2151j.addListener(new s0(this));
        this.f2151j.setInterpolator(new OvershootInterpolator(2.0f));
        this.f2151j.start();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.4f, 1.2f);
        this.f2150i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(1200L);
        this.f2150i.addListener(new t0(this));
        this.f2150i.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f2150i.start();
    }

    public final synchronized void d() {
        this.f2144b = this.f2145c;
        postInvalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10;
        int i10;
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        ValueAnimator valueAnimator = this.f2150i;
        if (valueAnimator != null) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float height2 = ((getWidth() > getHeight() ? getHeight() : getWidth()) / 2.0f) * fFloatValue;
            this.f2147f.setAlpha(((int) (((1.2f - fFloatValue) / 1.2f) * 255.0f)) * 2);
            this.f2147f.setShader(new RadialGradient(width, height, height2, new int[]{1728043553, 1728043553, -855647711}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, height2, this.f2147f);
        }
        ValueAnimator valueAnimator2 = this.f2151j;
        int i11 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (valueAnimator2 != null) {
            float fFloatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
            i10 = (int) (FunctionEval.FunctionID.EXTERNAL_FUNC * fFloatValue2);
            canvas.save();
            canvas.scale(fFloatValue2, fFloatValue2, width, height);
            z10 = true;
        } else {
            z10 = false;
            i10 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        if (!this.f2148g) {
            a(canvas, this.f2144b, i10);
        }
        if (z10) {
            canvas.restore();
        }
        ValueAnimator valueAnimator3 = this.f2149h;
        if (valueAnimator3 != null) {
            float fFloatValue3 = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
            i11 = (int) (FunctionEval.FunctionID.EXTERNAL_FUNC * fFloatValue3);
            canvas.scale(fFloatValue3, fFloatValue3, width, height);
        }
        if (this.f2148g) {
            a(canvas, this.d, i11);
        }
    }

    public void setCheck(boolean z10) {
        c(z10, false);
    }

    public synchronized void setInitStarDrawable(int i10) {
        Bitmap bitmap = this.f2143a;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f2143a = BitmapFactory.decodeResource(getContext().getResources(), i10);
        }
        this.f2144b = this.f2143a;
        postInvalidate();
    }

    public void setOnAnimationEnd(a aVar) {
        this.f2152k = aVar;
    }

    public void setPosition(int i10) {
    }
}
