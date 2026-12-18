package alldocumentreader.office.viewer.filereader.view;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.RotatingArcView;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
public class RotatingArcView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f1125f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f1126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f1127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1128c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f1129e;

    public RotatingArcView(Context context) {
        this(context, null);
    }

    public RotatingArcView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RotatingArcView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1128c = 0.0f;
        this.d = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f15830e);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f1126a = paint;
        paint.setAntiAlias(true);
        this.f1126a.setStyle(Paint.Style.STROKE);
        this.f1126a.setStrokeWidth(dimensionPixelSize);
        this.f1126a.setColor(color);
        this.f1126a.setStrokeCap(Paint.Cap.ROUND);
        this.f1127b = new RectF();
        this.d = context.getResources().getDimensionPixelSize(R.dimen.cm_dp_2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f1129e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatCount(-1);
        this.f1129e.setInterpolator(new LinearInterpolator());
        this.f1129e.setDuration(1000L);
        this.f1129e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i11 = RotatingArcView.f1125f;
                RotatingArcView rotatingArcView = this.f14643a;
                rotatingArcView.getClass();
                rotatingArcView.f1128c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rotatingArcView.invalidate();
            }
        });
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1129e.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1129e.cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        RectF rectF = this.f1127b;
        int i10 = this.d;
        rectF.set(i10, i10, width - i10, height - i10);
        canvas.drawArc(this.f1127b, this.f1128c, 270.0f, false, this.f1126a);
    }
}
