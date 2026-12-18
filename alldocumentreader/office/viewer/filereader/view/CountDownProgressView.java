package alldocumentreader.office.viewer.filereader.view;

import alldocumentreader.office.viewer.filereader.view.CountDownProgressView;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;
import n.c;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
public final class CountDownProgressView extends View {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1056e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1059c;
    public final RectF d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownProgressView(Context context) {
        this(context, null, 6, 0);
        f.f(context, b.t("Om9ZdFR4dA==", "7FY71Gsj"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        f.f(context, b.t("EW8AdAB4dA==", "j9vXaG0c"));
    }

    public CountDownProgressView(Context context, AttributeSet attributeSet, int i10) {
        f.f(context, b.t("EW8AdAB4dA==", "ak4OQOvp"));
        new LinkedHashMap();
        super(context, attributeSet, i10);
        Paint paint = new Paint();
        this.f1059c = paint;
        this.d = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f15829c);
        f.e(typedArrayObtainStyledAttributes, b.t("NW82dBN4Pi5fYj5hOm5idCNsEmQxdEJypIDNbCMuO28jbixEGXckUEJvLXI2c0JWM2UAKQ==", "BqVXvJRV"));
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f1057a = dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setDither(true);
    }

    public /* synthetic */ CountDownProgressView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    public final void a(lh.a aVar) {
        b.t("V242bw9uPERfdyRFPWQ=", "Vt8uzH6s");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(360.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(3000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i10 = CountDownProgressView.f1056e;
                String strT = fd.b.t("BmgHc0Ew", "X0LGJ5We");
                CountDownProgressView countDownProgressView = this.f14635a;
                kotlin.jvm.internal.f.f(countDownProgressView, strT);
                kotlin.jvm.internal.f.f(valueAnimator, fd.b.t("E24HbQR0M29u", "QWYJpwa8"));
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uNW5DbkNsWSAGeR5lRWs1dDxpFi4VbAdhdA==", "Zn65sGDa"));
                }
                countDownProgressView.f1058b = ((Float) animatedValue).floatValue();
                countDownProgressView.invalidate();
            }
        });
        valueAnimatorOfFloat.addListener(new c(aVar));
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f10 = this.f1057a / 2.0f;
        RectF rectF = this.d;
        rectF.set(f10, f10, getMeasuredWidth() - f10, getMeasuredHeight() - f10);
        if (canvas != null) {
            canvas.save();
            canvas.rotate(-90.0f, measuredWidth, measuredHeight);
            canvas.drawArc(rectF, 0.0f, this.f1058b, false, this.f1059c);
            canvas.restore();
        }
    }
}
